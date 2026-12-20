# Arrow Camera (Forge 1.8.9)

Mod client-side cho Minecraft **Forge 1.8.9** cho phép xoay camera bằng **các phím mũi tên** (↑ ↓ ← →) thay vì chỉ dùng chuột.

## Tính năng
- ↑ / ↓: nhìn lên / nhìn xuống, ← / →: quay trái / phải.
- Xoay mượt theo từng khung hình (không phụ thuộc FPS), dùng cùng cơ chế với chuột nên không bị giật.
- **Đổi phím trong Options → Controls**, mục **Arrow Camera** (Look Up / Look Down / Look Left / Look Right). Có thể gán cả nút chuột.
- Chỉnh **tốc độ xoay** (độ/giây) và **đảo chiều lên/xuống** trong Mods → Arrow Camera → Config, hoặc file `config/arrowcamera.cfg`.
- Chỉ chạy phía client, dùng được trên mọi server.

## Cài đặt
1. Cài Minecraft Forge 1.8.9 (11.15.1.2318 hoặc mới hơn).
2. Tải `arrowcamera-1.0.0.jar` ở trang [Releases](../../releases) (hoặc artifact trong tab Actions).
3. Chép file vào thư mục `.minecraft/mods` rồi mở game.

## Tự build
Cần JDK 17 (Gradle tự tải JDK 8 để biên dịch):
```bash
./gradlew build
```
File jar nằm ở `build/libs/`.

---

## English
Client-side Forge 1.8.9 mod that lets you rotate the camera with the arrow keys. Rebind keys in **Options → Controls → Arrow Camera**; adjust speed / invert pitch in the mod config screen. Build with `./gradlew build` (JDK 17).

Built on the [Forge1.8.9Template](https://github.com/nea89o/Forge1.8.9Template) (Unlicense).
