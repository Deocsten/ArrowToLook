# Arrow To Look (ATL) 1.12.2

Mod client-side cho Minecraft **Forge 1.12.2** cho phép xoay camera bằng **các phím mũi tên** (↑ ↓ ← →).

> Các phiên bản khác: [Forge 1.8.9](https://github.com/Deocsten/ArrowToLook-1.8.9) · [Fabric 1.20.1](https://github.com/Deocsten/ArrowToLook-1.20.1-fabric)

## Tính năng
- ↑ / ↓: nhìn lên / nhìn xuống, ← / →: quay trái / phải.
- Xoay mượt theo từng khung hình (không phụ thuộc FPS), dùng cùng cơ chế với chuột nên không bị giật.
- **Đổi phím trong Options → Controls**, mục **Arrow To Look (ATL)**. Có thể gán cả nút chuột và phím bổ trợ (Ctrl/Shift/Alt).
- **Chỉnh tốc độ bằng lệnh** (xem bên dưới), hoặc trong Mods → Arrow To Look → Config, hoặc file `config/ArrowToLook.cfg`.
- Chỉ chạy phía client, dùng được trên mọi server.

## Lệnh
| Lệnh | Tác dụng |
|---|---|
| `/atl speed` | Xem tốc độ hiện tại |
| `/atl speed <1-1080>` | Đặt tốc độ xoay (độ/giây), mặc định 180 |
| `/atl invert [on\|off]` | Đảo chiều lên/xuống (không ghi tham số = bật/tắt) |
| `/atl reset` | Khôi phục mặc định |
| `/atl help` | Hiển thị trợ giúp |

`/arrowtolook` là tên gọi khác của `/atl`. Có hỗ trợ Tab để gợi ý lệnh. Cài đặt được lưu tự động.

## Cài đặt
1. Cài Minecraft Forge 1.12.2 (14.23.5.2847 trở lên khuyến nghị).
2. Tải `ATL-1.12.2-<phiên bản>.jar` ở trang [Releases](../../releases).
3. Chép vào thư mục `.minecraft/mods` rồi mở game.

## Tự build
Cần JDK 25 để chạy Gradle (Gradle tự tải JDK 8 để biên dịch): `./gradlew build` → `build/libs/ATL-1.12.2-*.jar`.

---

## English
Arrow To Look (ATL) is a client-side Forge 1.12.2 mod for rotating the camera with the arrow keys. Rebind keys in **Options → Controls → Arrow To Look (ATL)**. Change speed with `/atl speed <1-1080>` (degrees/second), toggle inverted pitch with `/atl invert`, reset with `/atl reset`.

Mod code is released under the Unlicense (`LICENSE`). Build scripts come from [CleanroomMC/TemplateDevEnv](https://github.com/CleanroomMC/TemplateDevEnv) (MIT, see `LICENSE-TEMPLATE`).
