# Peanuts Native Enhanced (v0.2.0-1 · v1.0.1)

Bản vá cộng đồng tối ưu cảm ứng, hiển thị màn hình rộng (21:9), làm mát / tối ưu 60 FPS và giải thích cài đặt Tiếng Việt cho **[Peanuts Native](https://github.com/igawa6/peanuts-native)** (dựa trên gốc `v0.2.0-1`, commit `24f42e1b`).

> **Giấy phép / License**: Tuân thủ giấy phép gốc **GPL-3.0-or-later** của `igawa6/peanuts-native`. Toàn bộ thay đổi mã nguồn được cung cấp công khai trong tệp [`peanuts-native-0.2.0-Enhanced.patch`](peanuts-native-0.2.0-Enhanced.patch) (55 tệp).
>
> **Lưu ý pháp lý**: Kho lưu trữ và bản phát hành này **không** chứa `prod.keys`, firmware, game dump hay `Lossless.dll`.

---

## Tính năng nổi bật (v1.0.1)

### 1. Cảm ứng & Điều khiển mượt hơn (Touch Controls)
- **Left Stick**: Giảm deadzone gốc (`STICK_DEAD = 0.0f`), tự dọn pointer bị kẹt, bật `requestUnbufferedDispatch` giảm độ trễ chạm, bù deadzone `15%`, độ nhạy mặc định `150%`, hỗ trợ **Dynamic Follow / Leash** (chỉnh live trong *Quick Menu › Controls*).
- **Right Stick (kiểu Genshin / FPS)**: Bỏ vùng chết `1.0r–1.5r`, `0px` slop, lọc mượt EMA `18ms`, bù deadzone `18%`, dừng mượt khi nhấc tay.
- **Ẩn hoàn toàn Right Stick**: Khi chọn chế độ `Hidden`, vòng tròn Right Stick ẩn hoàn toàn ngay cả khi đang vuốt xoay camera.
- **Tối ưu triệt để lớp vẽ HWUI / Skia OpenGL (0 ms trễ cảm ứng)**:
  - Bỏ **100% lệnh `invalidate()` thừa** khi sử dụng stick không vẽ hình (`Right Stick = Hidden` hoặc `Swipe`), và chỉ cập nhật text log trong `GameActivity.tail()` khi log đang hiển thị.
  - Giữ nguyên **100% đường gửi input `Native.touch2()` tức thì ở `120–240 Hz`** và vẽ sáng nút bấm/D-pad ngay lập tức (`0 ms` trễ), đồng thời giới hạn tần suất vẽ lại hình minh họa stick đang di chuyển ở `~30 Hz` (`33 ms`, bỏ qua rung sub-pixel `< 0.025` / leash `< 2 px`) và cache `RadialGradient` bằng `Matrix` trong `ControlsPainter`.
  - **Đo thực tế trên Snapdragon 8 Elite (Honor Magic7 Pro, BotW 1.9.0 · 60 FPS)**: xoay camera bằng Right Stick `Hidden` giảm từ `45–120 FPS` Skia OpenGL xuống **`0` frame (`~0% RenderThread`, UI `:game` còn `2.1%`, cắt ~`12.4%` CPU & 100% GPU Skia thừa)**; di chuyển liên tục bằng Left Stick giảm xuống **`~20 FPS` Skia (`0` jank, `RenderThread` `2.5%` + UI `2.9%`, GPU Skia p90 `4 ms → 2 ms`)**.

### 2. Hiển thị 21:9 / Đa tỉ lệ & Zelda: BotW 1.9.0
- Đơn giản hóa mục **Display / Picture** còn **2 chế độ rõ ràng `Fit · Fill`** (tự động tối ưu theo game): **`Fit`** trả gọn về tỉ lệ `16:9` chuẩn gốc không méo menu/chữ/icon/bản đồ; **`Fill`** tự bật tràn viền theo màn máy (`Screen shape`, mở lại game) với game hỗ trợ hoặc kéo tràn màn hình với game còn lại.
- Mở rộng menu **Aspect ratio**: `16:9 (Default)`, `Screen shape`, `21:9`, `20:9`, `16:10`, `4:3`, `10:9`, `1:1` với nhãn gọn sạch và ghi chú trung thực về lớp 2D UI (menu/chữ/icon/bản đồ 2D của game Switch vẫn kéo theo khung hình trừ khi cài thêm mod UI ngoài), giữ nguyên khung đang chạy tránh méo và hiển thị banner nhắc bấm Stop → mở lại game khi đổi tỉ lệ.
- Sửa lỗi nháy đen màn hình game khi mở tab **Peanuts** đầu tiên trong Quick Menu (tắt software layer & vòng lặp vẽ 120Hz của `CrackedPeanut` trên `SurfaceView`) và sửa nút `[?]` rơi dòng ở thanh trượt `Size`.
- Sửa `Kits.mergeApkAspectPlan()` để kit tải từ xa không ghi đè mất `aspect_plan` của APK.
- Tinh chỉnh **Zelda: Breath of the Wild 1.9.0** (`01007EF00011E000`) chỉ vá 4 điểm camera 3D, tránh lỗi cắt nửa Minimap và hở viền màn hình Game Over ở tỉ lệ 21:9.

### 3. Cool Mode — Giảm nhiệt, tiết kiệm pin & tối ưu 60 FPS
- Công tắc **Cool mode** (`DM_VK_COOL_MODE=1`, mặc định BẬT, chỉnh live trong *Quick Menu › Performance* và *Settings › Graphics › Speed*).
- **≤ 35 FPS**: Chuyển command encoder sang inline 1 core (có van an toàn tự bật lại parallel encoder khi ghi lệnh > 24 ms), giữ nguyên ngưỡng tách lệnh `CHUNK=150, CHUNK_PASS=150` như bản gốc (an toàn với Turnip GMEM trên cả Adreno 7xx lẫn Adreno 830 — upstream `#1358`), bật `ADPF power efficiency` + `ADPF span 33.3 ms`.
- **40 / 45 FPS & 60 FPS native**:
  - **Bật chủ động `ADPF power-eff` từ `thermal == 0` kèm van an toàn**: chạy cụm nhân CPU ở dải xung/điện áp tối ưu ngay từ phút đầu thay vì đợi nóng lên ~40°C (giảm ~`1.0 W` công suất khi chơi 60 FPS liên tục trên BotW); tự động nhả sang `PERF` nếu thời gian ghi lệnh `rec_ema > 14.0 ms` liên tục 20 frame khi máy còn mát (`thermal < 2`) để chống rớt FPS trên cảnh cực nặng hoặc máy yếu hơn.
  - **Tối ưu CPU per-draw (tích hợp từ upstream PR `#2691`)**: gộp tra cứu texture 3× → 1× (`DM_VK_TEX_ONCE`), cache `prep_write` theo cửa sổ 8 MiB, bỏ quét fence/tbuf thừa, cắt sớm vòng tìm ảnh `g_gw`, tra đăng ký texture theo serial, và prefetch command record (giảm ~7% lệnh `vk-replay` và ~3% luồng game mà không đổi bất kỳ lệnh vẽ/đồ họa nào).
  - **Hãm luồng `peanuts-tick` (Companion) khi ẩn màn phụ**: khi Cool Mode bật và không mở màn hình phụ, hạ nhịp thức từ `60 Hz → 5 Hz` và giãn lịch đọc `/proc/self/maps` từ `2 s → 15 s` (cắt ~`4–5%` CPU nền và bỏ các pha spike `27–34 ms`); tự bật lại `60 Hz` tức thì khi mở màn hình phụ.
  - **Giữ nguyên mặc định gốc `CHUNK=150, CHUNK_PASS=150` trên mọi máy & driver**: đo thực tế trên Snapdragon 8 Elite (Adreno 830 + Turnip T30) ở `0.75x` cho thấy nâng lên `250` không tiết kiệm thêm GPU/CPU ms hay Watt nào mà làm kích hoạt sớm lỗi GMEM của Turnip (`>=165` draw gây đen nhân vật & mờ nền trong đền thờ BotW — upstream `#1358`), trong khi hạ xuống `50/80` lại tụt FPS ngoài trời Zora's Domain (`52.7 → 60.0 fps`); giữ `150/150` đảm bảo sạch lỗi GMEM, giữ cứng 60 FPS ngoài trời và tương thích mọi GPU/driver (Adreno 7xx/8xx, Qualcomm, Mali).
  - Chỉ bật `ADPF span` ở ≤35 FPS; ở 60 FPS dùng `present period` chuẩn (tránh báo giả trễ deadline mọi khung hình gây tăng nhiệt nền).
  - Khai báo đầy đủ `DM_VK_COOL_MODE`, `DM_VK_ADPF_POWER`, `DM_VK_TEX_ONCE` trong `env_switches.tsv` và `advanced_settings.tsv` (sạch cảnh báo log).
  - Tinh chỉnh ngưỡng **KGSL 100% highest clock** trên kernel `highest clock only`: khi mát/ấm nhẹ (`thermal <= 1`) kích khi `gpu_p90 > per * 0.62`, nhả `< 0.45` sau ≥60 frame; khi máy ấm (`thermal == 2`) nâng ngưỡng lên `0.80` / nhả `< 0.65` để tránh ép max xung GPU lúc đang nghẽn CPU; chỉ cắt hẳn boost ở `thermal >= Severe`.
  - Bỏ qua blit + optical flow của LSFG khi đang chạy 60 FPS native (`ng == 0`).

### 4. Đồ họa Docked sắc nét + 3D Render Scale
- Mở menu **3D render scale** (`DM_RENDER_SCALE`: `0.50x → 1.00x`) trong *Game › Graphics › Picture* cho các game hỗ trợ (như BotW 1.9.0): giữ chữ/HUD sắc nét 1080p ở chế độ **Docked** trong khi hạ riêng độ phân giải 3D (`0.75x–0.80x`) để nhẹ GPU và mát máy.

### 5. Nút `[?]` giải thích từng mục cài đặt bằng Tiếng Việt
- Gắn nút **`[?]`** khung vuông bo góc vào từng mục trong **Settings**, **Game Settings**, **On-screen controller (`TouchPage`)**, **Controllers › Sticks** (`Dead zone`, `Range`) và **Quick Menu trong game** (gồm cả tab *Peanuts*, *Performance*, *Display*, *Controls*, *General*).
- Bổ sung giải thích rõ ràng theo cặp **• Tăng / • Giảm** (tác dụng và đánh đổi hiệu năng/pin/độ chính xác) cho toàn bộ 33 mục thanh trượt và chọn mức.

### 6. Sửa lỗi crash `SIGSEGV` ngẫu nhiên lúc vừa mở game (áp dụng đa thiết bị)
- Khắc phục triệt để lỗi race condition double-`munmap` vùng địa chỉ ảo VMA trong `peanuts_placed_probe` (`peanuts_memory_probe.h`, `vka_readiness.c`, `vka_dev.c`) và `vka_placed_probe` (`vka_dev.c`) khi luồng kiểm tra Vulkan khởi động chạy song song với `RenderThread` (`libGLESv2_adreno.so`):
  - **Driver có `memoryUnmapReserve` (Turnip / PanVK / Vulkan 1.4)**: truyền `VK_MEMORY_UNMAP_RESERVE_BIT_EXT` khi `vkUnmapMemory2KHR` để giữ vùng `PROT_NONE` nguyên tử (không mở lỗ VMA), đồng thời xác minh lại `/proc/self/maps` (`---p` ẩn danh) sau `vkFreeMemory` để bảo vệ cả các driver Qualcomm gốc tự tháo vùng trong `vkFreeMemory`.
  - **Driver không có `memoryUnmapReserve` hoặc placed-map ẩn (`vka_placed_probe`)**: cắt gọn phần đệm căn lề trước khi đặt map và tuyệt đối không gọi `munmap` trùng lần 2 lên vùng đã được `vkUnmapMemory2KHR` giải phóng.
  - Bổ sung bộ test hồi quy C (`test_placed_memory_probe.py`) kiểm chứng đủ cả 3 kịch bản driver và xác nhận không rò VMA.

---

## Cấu hình khuyến nghị (Snapdragon 8 Gen 2 / 3 / Elite)
- **Console mode**: `Docked`
- **Resolution scale**: `1x`
- **3D render scale**: `0.75x` hoặc `0.80x` (với game hỗ trợ)
- **Upscaler**: `Bilinear` (nhẹ và mát nhất) hoặc `SGSR 1`
- **Cool mode**: `On`
- **Frame rate cap**: `60 fps` (mượt nhất), `40 fps` (chia chẵn 3 nhịp màn 120Hz — rất mượt, mát máy, không tụt ở làng), hoặc `30 fps` (siêu mát, tiết kiệm pin, có thể kết hợp LSFG 2x)

---

## Cài đặt & Kiểm tra toàn vẹn (SHA-256)
- Tải `PeanutsNative-0.2.0-Enhanced-v1.0.1.apk` trong mục **Releases**.
- Ứng dụng dùng package ID riêng (`dev.nxnative.android.peanutspatch`, tên hiển thị **Peanuts Native Patch**), cài song song không ghi đè bản chính thức.
- Kiểm tra mã `SHA-256` trong tệp `SHA256SUMS.txt` đi kèm bản phát hành.



