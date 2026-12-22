# Arrow To Look (ATL) 1.16.x – Fabric

Mod client-side cho **Fabric 1.16.1 – 1.16.5** cho phép xoay camera bằng **các phím mũi tên**.

> Tất cả phiên bản (1.8.9 · 1.12.2 · 1.16.x · 1.20.1): [Deocsten/ArrowToLook](https://github.com/Deocsten/ArrowToLook)

- ↑ / ↓: nhìn lên / xuống, ← / →: quay trái / phải; xoay mượt theo từng khung hình.
- Đổi phím trong **Options → Controls → Arrow To Look (ATL)**.
- Lệnh: `/atl speed <1-1080>`, `/atl invert [on|off]`, `/atl reset`, `/atl help`. Cài đặt lưu ở `config/ArrowToLook.properties`.
- Chỉ chạy phía client, dùng được trên mọi server.

## Cài đặt
1. Cài [Fabric Loader](https://fabricmc.net/use/) và [Fabric API](https://modrinth.com/mod/fabric-api) cho Minecraft 1.16.x của bạn.
2. Tải `ATL-1.16.x-fabric-<phiên bản>.jar` ở trang [Releases](https://github.com/Deocsten/ArrowToLook/releases).
3. Chép vào `.minecraft/mods`.

Một jar dùng cho cả 5 bản 1.16.x. Jar được biên dịch trên 1.16.5, các bản còn lại dựa vào tính ổn định của Fabric trong dòng 1.16.

## Tự build
`./gradlew build` → `build/libs/ATL-1.16.x-fabric-*.jar`.

Ghi chú cho người phát triển: hai mixin (`GameRendererMixin`, `LocalPlayerMixin`) ghi thẳng tên *intermediary* của Fabric (`class_757.method_3192`, `class_746.method_3142`, giống nhau ở 1.16.1–1.16.5) nên không cần file refmap. Vì vậy mixin chỉ chạy trong jar đã build, không chạy trong môi trường dev (`runClient`).

---
## English
Client-side Fabric mod for 1.16.1–1.16.5: rotate the camera with the arrow keys. Rebind in **Options → Controls → Arrow To Look (ATL)**; `/atl speed <1-1080>` sets the speed. One jar for all 1.16.x versions (built against 1.16.5). Requires Fabric API.
