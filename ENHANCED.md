# Peanuts Native Enhanced (v0.2.3 · dựa trên Peanuts Native v0.2.3-1)

Bản vá cộng đồng tối ưu cảm ứng, hiển thị màn hình rộng (21:9), làm mát / tối ưu 60 FPS, tự cập nhật trong ứng dụng và giải thích cài đặt Tiếng Việt cho **[Peanuts Native](https://github.com/igawa6/peanuts-native)** (dựa trên gốc `v0.2.3-1`, commit `cd676cc6d`, bao trọn bản phát hành `4d7476d6` và bản vá `.pnk` Build kits ngay sau đó).

> **Giấy phép / License**: Tuân thủ giấy phép gốc **GPL-3.0-or-later** của `igawa6/peanuts-native`. Toàn bộ 56 tệp thay đổi mã nguồn được cung cấp công khai trong tệp [`peanuts-native-0.2.3-Enhanced.patch`](peanuts-native-0.2.3-Enhanced.patch).
>
> **Lưu ý pháp lý**: Kho lưu trữ và bản phát hành này **không** chứa `prod.keys`, firmware, game dump hay `Lossless.dll`.

---

## Tính năng mới giữ nguyên 100% từ Peanuts Native `v0.2.3-1`
- Hệ thống **`.pnk` Build kits** mới (`PnkStore` + thư viện Rust `libpeanuts_pack.so`).
- **In-game Menu dạng thẻ mới** (*Performance*, *Display*, *Controls*, *General*, *Peanuts tab* với **Save timeline**, **Doctor**, **Session card**).
- **ZeroFG Frame Generation** tích hợp sẵn (không cần `Lossless.dll`) song song với **LSFG**.
- Tối ưu hiệu năng mới của upstream (`class_note` `#3229`, whole-memory texel-buffer pending `#3578`, host-DCVS).
- Tay cầm ảo nâng cấp của `0.2.3`: đảo trục cần phải (*Invert right stick*), nút **Hold / Turbo / Macro**, tùy chỉnh độ rộng nhánh D-pad chữ thập, và các mức rung phản hồi (`PressFeel`).

---

## Tính năng nổi bật của bản Enhanced (`v0.2.3`)

### 1. Cảm ứng & Điều khiển mượt hơn (Touch Controls)
- **Left Stick**: Giảm deadzone gốc (`STICK_DEAD = 0.0f`), tự dọn pointer bị kẹt, bật `requestUnbufferedDispatch` giảm độ trễ chạm, bù deadzone `15%`, độ nhạy mặc định `150%`, hỗ trợ **Dynamic Follow / Leash** (chỉnh live ngay trong thẻ *On-screen controls* của *Quick Menu › Controls*).
- **Right Stick (kiểu Genshin / FPS)**: Bỏ vùng chết `1.0r–1.5r`, `0px` slop, lọc mượt EMA `18ms`, bù deadzone `18%`, dừng mượt khi nhấc tay.
- **Ẩn hoàn toàn Right Stick**: Khi chọn chế độ `Hidden`, vòng tròn Right Stick ẩn hoàn toàn ngay cả khi đang vuốt xoay camera.
- **Tối ưu lớp vẽ HWUI / Skia OpenGL (0 ms trễ cảm ứng)**:
  - Bỏ **100% lệnh `invalidate()` thừa** khi sử dụng stick không vẽ hình (`Right Stick = Hidden` hoặc `Swipe`), và chỉ cập nhật text log trong `GameActivity.tail()` khi log đang hiển thị.
  - Giữ nguyên **100% đường gửi input `Native.touch2()` tức thì ở `120–240 Hz`**, giới hạn vẽ lại hình minh họa stick đang di chuyển ở `~30 Hz` (`33 ms`) và cache `RadialGradient` bằng `Matrix` trong `ControlsPainter`.

### 2. Hiển thị 21:9 / Đa tỉ lệ & Zelda: BotW 1.9.0
- Đơn giản hóa mục **Display / Shape** còn **2 chế độ rõ ràng `Fit · Fill`**: **`Fit`** trả gọn về tỉ lệ `16:9` chuẩn gốc không méo menu/chữ/icon/bản đồ; **`Fill`** tự bật tràn viền theo màn máy (`Screen shape`, mở lại game) với game hỗ trợ hoặc kéo tràn màn hình với game còn lại.
- Mở rộng menu **Aspect ratio** (cả trong *Game Settings* và *Quick Menu › Display*): `16:9 (Default)`, `Screen shape`, `21:9`, `20:9`, `16:10`, `4:3`, `10:9`, `1:1` kèm banner nhắc bấm Stop → mở lại game khi đổi tỉ lệ.
- Bảo vệ 4 điểm camera 3D `aspect_plan` của **Zelda: Breath of the Wild 1.9.0** (`01007EF00011E000`) trong cả `Kits.mergeApkAspectPlan()` lẫn `PnkStore.overlayIndex()` để `.pnk` Build kit từ xa không ghi đè mất.
- Sửa lỗi nháy đen `CrackedPeanut` trên `SurfaceView`.

### 3. Cool Mode — Giảm nhiệt, tiết kiệm pin & tối ưu 60 FPS
- Công tắc **Cool mode** (`DM_VK_COOL_MODE=1`, mặc định BẬT, chỉnh live trong *Quick Menu › Performance* và *Settings › Graphics › Speed*).
- Cắt vòng lặp chờ WFE của `vk-enc` (`spin=0`), giữ nguyên ngưỡng tách lệnh `CHUNK=150, CHUNK_PASS=150` an toàn GMEM, bật chủ động `ADPF power-eff` kèm van an toàn `14 ms`, hãm luồng `peanuts-tick` xuống `5 Hz` khi ẩn màn phụ, tắt polling `DM_LONGFRAME_THREADS` mặc định khi bật Cool Mode.
- Tối ưu CPU per-draw (`DM_VK_TEX_ONCE`, cache `prep_write` 8 MiB, `gw_img` early-out, `g_regver`, prefetch command record) hòa hợp hoàn toàn với các bản sửa `#3229` & `#3578` của `0.2.3`.
- Hòa hợp ngưỡng bảo vệ nhiệt GPU với **host-DCVS** mới (`gpb_gpu_ms`), và bỏ qua blit + optical flow của **ZeroFG / LSFG** khi game đã đạt FPS mục tiêu (`ng == 0`).

### 4. Đồ họa Docked sắc nét + 3D Render Scale
- Mở menu **3D render scale** (`DM_RENDER_SCALE`: `0.50x → 1.00x`) trong *Game › Graphics › Picture* cho các game hỗ trợ (như BotW 1.9.0): giữ chữ/HUD sắc nét 1080p ở chế độ **Docked** trong khi hạ riêng độ phân giải 3D (`0.75x–0.80x`) để nhẹ GPU và mát máy.

### 5. Nút `[?]` giải thích từng mục cài đặt bằng Tiếng Việt (`HelpVi.java`)
- Gắn nút **`[?]`** vào từng mục trong **Settings**, **Game Settings**, **On-screen controller (`TouchPage`)**, **Controllers › Sticks** (`Dead zone`, `Range`) và **Quick Menu dạng thẻ mới của `0.2.3`** (gồm cả *Peanuts tab*, *Performance*, *Display*, *Controls*, *General*).
- Bổ sung đầy đủ giải thích Tiếng Việt cho các tính năng mới của `0.2.3`: **ZeroFG**, **`.pnk` Build kits**, **Save timeline**, **Learn shaders while playing**, **Vibration / Vibration strength**, **Invert right stick**, **Arrange screens**, v.v.

### 6. Vá crash `SIGSEGV` VMA lúc mở game & Tự cập nhật trong APK
- Giữ trọn bản vá race condition double-`munmap` VMA trong `peanuts_placed_probe` / `vka_placed_probe` (`peanuts_memory_probe.h`, `vka_readiness.c`, `vka_dev.c`) kèm bài kiểm thử hồi quy `test_placed_memory_probe.py`.
- Kết nối sẵn bộ kiểm tra cập nhật trong ứng dụng (*Settings › App › Check for updates*) cho gói `dev.nxnative.android.peanutspatch` trỏ trực tiếp tới **GitHub Releases** của `keingyuen/peanuts-native-VH` (tự động bỏ qua tag `v1.0.1` cũ của bản `0.2.0`).

---

## Cấu hình khuyến nghị (Snapdragon 8 Gen 2 / 3 / Elite)
- **Console mode**: `Docked`
- **Resolution scale**: `1x`
- **3D render scale**: `0.75x` hoặc `0.80x` (với game hỗ trợ)
- **Upscaler**: `Bilinear` (nhẹ và mát nhất) hoặc `SGSR 1`
- **Cool mode**: `On`
- **Frame rate cap**: `60 fps` (mượt nhất), `40 fps` (chia chẵn 3 nhịp màn 120Hz — rất mượt, mát máy), hoặc `30 fps` (siêu mát, tiết kiệm pin, có thể kết hợp **ZeroFG** hoặc **LSFG 2x**)

---

## Cài đặt & Kiểm tra toàn vẹn (SHA-256)
- Tải `PeanutsNative-0.2.3-Enhanced.apk` trong mục **Releases** (hoặc cập nhật trực tiếp trong app ở các bản sau).
- Package ID riêng: `dev.nxnative.android.peanutspatch` (tên hiển thị **Peanuts Native Patch**), cài đè giữ nguyên save từ bản `v1.0.1` / `0.2.2.1-Enhanced` (khớp chứng chỉ ký SHA-256 `4bd228a9a6873add599cd5e3f7d446cd314e2cf4a196e9c23043bd2d8071c275`).
- Kiểm tra mã `SHA-256` trong tệp `SHA256SUMS.txt` đi kèm bản phát hành.
