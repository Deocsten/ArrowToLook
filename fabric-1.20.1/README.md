# Arrow To Look (ATL) 1.20.1 – Fabric

Mod client-side cho Minecraft **Fabric 1.20.1** cho phép xoay camera bằng **các phím mũi tên** (↑ ↓ ← →).

> Tất cả phiên bản (1.8.9 · 1.12.2 · 1.16.x · 1.20.1): [Deocsten/ArrowToLook](https://github.com/Deocsten/ArrowToLook)

## Tính năng
- ↑ / ↓: nhìn lên / nhìn xuống, ← / →: quay trái / phải.
- Xoay mượt theo từng khung hình (không phụ thuộc FPS), dùng cùng cơ chế với chuột nên không bị giật.
- **Đổi phím trong Options → Controls → Key Binds**, mục **Arrow To Look (ATL)**. Có thể gán cả nút chuột.
- **Chỉnh tốc độ bằng lệnh** (xem bên dưới) hoặc trong file `config/ArrowToLook.properties`.
- Chỉ chạy phía client, dùng được trên mọi server.

## Lệnh
| Lệnh | Tác dụng |
|---|---|
| `/atl speed` | Xem tốc độ hiện tại |
| `/atl speed <1-1080>` | Đặt tốc độ xoay (độ/giây), mặc định 180 |
| `/atl invert [on\|off]` | Đảo chiều lên/xuống (không ghi tham số = bật/tắt) |
| `/atl reset` | Khôi phục mặc định |
| `/atl help` | Hiển thị trợ giúp |

`/arrowtolook` là tên gọi khác của `/atl`. Có gợi ý lệnh tự động. Cài đặt được lưu tự động.

## Cài đặt
1. Cài [Fabric Loader](https://fabricmc.net/use/) cho 1.20.1 và [Fabric API](https://modrinth.com/mod/fabric-api).
2. Tải `ATL-1.20.1-fabric-<phiên bản>.jar` ở trang [Releases](https://github.com/Deocsten/ArrowToLook/releases).
3. Chép vào thư mục `.minecraft/mods` rồi mở game.

## Tự build
Cần JDK 25: `./gradlew build` → `build/libs/ATL-1.20.1-fabric-*.jar`.

---

## English
Arrow To Look (ATL) is a client-side Fabric 1.20.1 mod (requires Fabric API) for rotating the camera with the arrow keys. Rebind keys in **Options → Controls → Key Binds → Arrow To Look (ATL)**. Change speed with `/atl speed <1-1080>` (degrees/second), toggle inverted pitch with `/atl invert`, reset with `/atl reset`.

Released under the Unlicense. Based on [FabricMC/fabric-example-mod](https://github.com/FabricMC/fabric-example-mod) (CC0).
