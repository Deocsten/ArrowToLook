# Arrow To Look (ATL)

Mod client-side cho Minecraft cho phép **xoay camera bằng các phím mũi tên** (↑ ↓ ← →). Mọi phiên bản nằm chung một repo.

| Minecraft | Loader | Tải về | Mã nguồn |
|---|---|---|---|
| 1.8.9 | Forge | [v1.1.0](https://github.com/Deocsten/ArrowToLook/releases/tag/v1.1.0) · [v1.0.0](https://github.com/Deocsten/ArrowToLook/releases/tag/v1.0.0) | [`forge-1.8.9/`](forge-1.8.9) |
| 1.12.2 | Forge | [Releases `forge-1.12.2-v*`](https://github.com/Deocsten/ArrowToLook/releases?q=forge-1.12.2) | [`forge-1.12.2/`](forge-1.12.2) |
| **1.16.1 – 1.16.5** | Fabric (cần Fabric API) | [Releases `fabric-1.16.x-v*`](https://github.com/Deocsten/ArrowToLook/releases?q=fabric-1.16.x) | [`fabric-1.16.x/`](fabric-1.16.x) |
| 1.20.1 | Fabric (cần Fabric API) | [Releases `fabric-1.20.1-v*`](https://github.com/Deocsten/ArrowToLook/releases?q=fabric-1.20.1) | [`fabric-1.20.1/`](fabric-1.20.1) |

## Tính năng
- ↑ / ↓ nhìn lên / xuống, ← / → quay trái / phải; xoay mượt theo từng khung hình, không phụ thuộc FPS.
- Đổi phím trong **Options → Controls**, mục **Arrow To Look (ATL)**.
- Chỉnh tốc độ bằng lệnh, chỉ chạy phía client, dùng được trên mọi server.

| Lệnh | Tác dụng |
|---|---|
| `/atl speed` | Xem tốc độ hiện tại |
| `/atl speed <1-1080>` | Đặt tốc độ xoay (độ/giây), mặc định 180 |
| `/atl invert [on\|off]` | Đảo chiều lên/xuống |
| `/atl reset` | Khôi phục mặc định |
| `/atl help` | Trợ giúp (`/arrowtolook` là tên khác của `/atl`) |

## Cài đặt
1. Cài Forge (1.8.9, 1.12.2) hoặc Fabric Loader + Fabric API (1.16.x, 1.20.1) đúng phiên bản Minecraft.
2. Tải file `.jar` tương ứng ở trang [Releases](https://github.com/Deocsten/ArrowToLook/releases).
3. Chép vào thư mục `mods` rồi mở game.

### Về bản 1.16.x (Fabric)
Một file `ATL-1.16.x-fabric-<phiên bản>.jar` dùng cho **1.16.1, 1.16.2, 1.16.3, 1.16.4 và 1.16.5**; cần Fabric Loader và Fabric API. File được biên dịch trên 1.16.5; các bản còn lại dựa vào việc Fabric giữ ổn định tên hàm trong dòng 1.16. Nếu bản nào của bạn lỗi, hãy mở issue kèm `latest.log`.

## Build & phát hành
Mỗi thư mục là một project Gradle độc lập (`cd <thư mục> && ./gradlew build`). CI (`.github/workflows/build.yml`) build tất cả; để phát hành, đẩy tag dạng `<thư mục>-v<phiên bản>`:

```bash
git tag fabric-1.16.x-v1.1.0 && git push origin fabric-1.16.x-v1.1.0
```

CI sẽ tạo release và đính kèm file jar tương ứng.

## English
Arrow To Look (ATL) rotates the camera with the arrow keys. All versions live in this repo (Forge 1.8.9, Forge 1.12.2, Fabric 1.16.1–1.16.5, Fabric 1.20.1). Rebind the keys in **Options → Controls → Arrow To Look (ATL)**, change speed with `/atl speed <1-1080>`. New release tags use the scheme `<project>-v<version>`, e.g. `forge-1.12.2-v1.1.0` (the old 1.8.9 releases keep their original tags `v1.0.0` / `v1.1.0`).

Public domain ([Unlicense](LICENSE)).
