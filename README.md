# KajiuliBot-Forge-Server

KajiuliBot 的 **Forge / NeoForge** 适配仓库。

## 当前状态：适配中（尚无可用 jar）

Forge 与 NeoForge 没有 Bukkit 那套插件 API（`dispatchCommand`、`PlayerJoinEvent`、`CommandSender` 都不存在），
需要独立的 mod 壳：`ModInitializer` 入口 + Forge 事件总线（`ServerChatEvent` / `PlayerEvent.PlayerLoggedInEvent`）
+ `Commands` 注册 + `server.getCommands().performPrefixedCommand(source, cmd)` 捕获回执。

因此本仓库目前**只有骨架**，`0.1.7` 不提供 `KajiuliBot-Forge-*` 产物。

## 计划

1. Forge 1.20.1（ForgeGradle 6 + 官方映射）
2. NeoForge 1.21.x（NeoGradle 7）
3. 两端共用一份适配器，差异只在构建脚本

## 其它系列

- Bukkit 系：https://github.com/kajiuli/KajiuliBot-Bukkit-Server
- Nukkit 系：https://github.com/kajiuli/KajiuliBot-Nukkit-Server
- Allay：https://github.com/kajiuli/KajiuliBot-Allay-Server
- Fabric / Quilt：https://github.com/kajiuli/KajiuliBot-Fabric-Server
- 代理端：https://github.com/kajiuli/KajiuliBot_Proxy

## 许可

AGPL-3.0，见 `LICENSE`。
