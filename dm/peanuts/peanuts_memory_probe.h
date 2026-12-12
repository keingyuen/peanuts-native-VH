// PEANUTS: test the map/unmap/placed-remap sequence used for guest pools, not just an extension bit.
#pragma once
#include <sys/mman.h>
#include <stdint.h>
#include <stdio.h>
#include <string.h>
#include <unistd.h>

// Confirm [lo, lo + n) is still mapped as anonymous PROT_NONE before unmapping a reserved range after vkFreeMemory.
// Protects against drivers (e.g. proprietary Adreno) whose vkFreeMemory tears down a placed range even after
// VK_MEMORY_UNMAP_RESERVE_BIT_EXT, where another thread (such as RenderThread) may already own [lo, lo + n).
static int peanuts_range_is_prot_none(uintptr_t lo, size_t n) {
    if (!n || msync((void *)lo, n, MS_ASYNC)) return 0;
    FILE *f = fopen("/proc/self/maps", "re");
    if (!f) return 0;
    uintptr_t cur = lo, hi = lo + n;
    char ln[512];
    while (cur < hi && fgets(ln, sizeof ln, f)) {
        int eol = strchr(ln, '\n') != NULL;
        unsigned long x = 0, y = 0, ino = 0; char perms[8] = "";
        int parsed = sscanf(ln, "%lx-%lx %7s %*lx %*x:%*x %lu", &x, &y, perms, &ino);
        while (!eol) {
            char tail[256];
            if (!fgets(tail, sizeof tail, f)) break;
            if (strchr(tail, '\n')) eol = 1;
        }
        if (parsed != 4) continue;
        if ((uintptr_t)y <= cur) continue;
        if ((uintptr_t)x > cur) break;
        if (strcmp(perms, "---p") != 0 || ino != 0) break;
        cur = (uintptr_t)y < hi ? (uintptr_t)y : hi;
    }
    fclose(f);
    return cur == hi;
}

// vka_fd_alias.h supplies the guest buffer's usage flags. The caller enables placed maps when advertised.
// When unmap_reserve is non-zero (memoryUnmapReserve enabled on dev), vkUnmapMemory2KHR preserves the PROT_NONE
// reservation atomically; otherwise vkUnmapMemory2KHR unmaps [at, at + placed_sz) itself and we must not munmap it again.
static int peanuts_placed_probe(vka_fns *f, VkDevice dev, uint32_t type, int bda, size_t align, int unmap_reserve, char *why, size_t whyn) {
    VkBuffer buf = VK_NULL_HANDLE; VkDeviceMemory mem = VK_NULL_HANDLE;
    void *reservation = MAP_FAILED, *mapped = NULL; size_t reserved = 0;
    int ok = 0, placed = 0, resv_owned = 0, resv_verify = 0;
    VkResult r = VK_ERROR_FEATURE_NOT_PRESENT; const char *phase = "entry points";
    if (!f->vkMapMemory2KHR || !f->vkUnmapMemory2KHR || type == UINT32_MAX) goto done;
    VkBufferCreateInfo bi = {VK_STRUCTURE_TYPE_BUFFER_CREATE_INFO, .size = 65536, .usage = vka_guest_usage(bda), .sharingMode = VK_SHARING_MODE_EXCLUSIVE};
    phase = "create buffer"; if ((r = f->vkCreateBuffer(dev, &bi, NULL, &buf))) goto done;
    VkMemoryRequirements mr; f->vkGetBufferMemoryRequirements(dev, buf, &mr);
    phase = "memory type"; if (!(mr.memoryTypeBits & (1u << type))) { r = VK_ERROR_FEATURE_NOT_PRESENT; goto done; }
    VkMemoryAllocateFlagsInfo af = {VK_STRUCTURE_TYPE_MEMORY_ALLOCATE_FLAGS_INFO, .flags = VK_MEMORY_ALLOCATE_DEVICE_ADDRESS_BIT};
    VkMemoryAllocateInfo ai = {VK_STRUCTURE_TYPE_MEMORY_ALLOCATE_INFO, .pNext = bda ? &af : NULL, .allocationSize = mr.size, .memoryTypeIndex = type};
    phase = "allocate"; if ((r = f->vkAllocateMemory(dev, &ai, NULL, &mem))) goto done;
    phase = "bind buffer"; if ((r = f->vkBindBufferMemory(dev, buf, mem, 0))) goto done;
    phase = "initial map"; if ((r = f->vkMapMemory(dev, mem, 0, VK_WHOLE_SIZE, 0, &mapped)) || !mapped) goto done;
    volatile uint32_t *w = mapped; size_t last = (size_t)mr.size / sizeof *w - 1;
    w[0] = 0x5eed1234; w[last] = 0xc0ffee00;
    f->vkUnmapMemory(dev, mem); mapped = NULL;
    long pg_l = sysconf(_SC_PAGESIZE);
    size_t pg = pg_l > 4096 ? (size_t)pg_l : 4096;
    if (align < pg) align = pg;
    align = ((align + pg - 1) / pg) * pg;
    size_t placed_sz = (((size_t)mr.size + pg - 1) / pg) * pg;
    size_t raw_sz = placed_sz + align;
    void *raw = mmap(NULL, raw_sz, PROT_NONE, MAP_PRIVATE | MAP_ANONYMOUS, -1, 0);
    phase = "reserve address"; if (raw == MAP_FAILED) { r = VK_ERROR_MEMORY_MAP_FAILED; goto done; }
    uintptr_t a = (uintptr_t)raw, at = a + (align - a % align) % align;
    size_t prefix = (size_t)(at - a), suffix = raw_sz - prefix - placed_sz;
    if (prefix) munmap(raw, prefix);
    if (suffix) munmap((void *)(at + placed_sz), suffix);
    reservation = (void *)at; reserved = placed_sz; resv_owned = 1;
    VkMemoryMapPlacedInfoEXT pi = {VK_STRUCTURE_TYPE_MEMORY_MAP_PLACED_INFO_EXT, .pPlacedAddress = (void *)at};
    VkMemoryMapInfoKHR mi = {VK_STRUCTURE_TYPE_MEMORY_MAP_INFO_KHR, .pNext = &pi, .flags = VK_MEMORY_MAP_PLACED_BIT_EXT, .memory = mem, .size = VK_WHOLE_SIZE};
    phase = "placed remap"; if ((r = f->vkMapMemory2KHR(dev, &mi, &mapped))) goto done;
    placed = 1;
    phase = "exact address"; if (mapped != (void *)at) goto done;
    resv_owned = 0;   // placed map replaced our PROT_NONE reservation at [at, at + reserved)
    w = mapped;
    phase = "preserved bytes"; if (w[0] != 0x5eed1234 || w[last] != 0xc0ffee00) goto done;
    w[0] = 0xc0ffee00; w[last] = 0x5eed1234;
    VkMemoryUnmapInfoKHR ui = {VK_STRUCTURE_TYPE_MEMORY_UNMAP_INFO_KHR, .flags = unmap_reserve ? VK_MEMORY_UNMAP_RESERVE_BIT_EXT : 0, .memory = mem};
    phase = "placed unmap"; if ((r = f->vkUnmapMemory2KHR(dev, &ui))) goto done;
    mapped = NULL; placed = 0;
    if (unmap_reserve) { resv_owned = 1; resv_verify = 1; }
    phase = "readback map"; if ((r = f->vkMapMemory(dev, mem, 0, VK_WHOLE_SIZE, 0, &mapped)) || !mapped) goto done;
    w = mapped; phase = "readback bytes"; ok = w[0] == 0xc0ffee00 && w[last] == 0x5eed1234;
done:
    if (mapped) {
        if (placed) {
            int use_resv = unmap_reserve && mapped == reservation;
            VkMemoryUnmapInfoKHR ui = {VK_STRUCTURE_TYPE_MEMORY_UNMAP_INFO_KHR, .flags = use_resv ? VK_MEMORY_UNMAP_RESERVE_BIT_EXT : 0, .memory = mem};
            if (f->vkUnmapMemory2KHR(dev, &ui) == VK_SUCCESS) {
                if (use_resv) { resv_owned = 1; resv_verify = 1; }
            } else if (use_resv) {
                ui.flags = 0; f->vkUnmapMemory2KHR(dev, &ui);
            }
        } else f->vkUnmapMemory(dev, mem);
    }
    if (buf) f->vkDestroyBuffer(dev, buf, NULL);
    if (mem) f->vkFreeMemory(dev, mem, NULL);
    if (reservation != MAP_FAILED && resv_owned && (!resv_verify || peanuts_range_is_prot_none((uintptr_t)reservation, reserved)))
        munmap(reservation, reserved);
    snprintf(why, whyn, "%s guest-buffer map/remap (%s, %d)", ok ? "passed" : "failed", phase, r);
    return ok;
}
