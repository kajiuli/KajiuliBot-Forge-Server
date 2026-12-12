# KajiuliBot-Forge-Server

KajiuliBot 的 **Forge** 适配仓库（v0.1.7，Minecraft **1.20.1**）。

## 覆盖平台

| 平台 | 状态 | 产物 |
| --- | --- | --- |
| Forge 1.20.1（47.x） | ✅ 已适配 | `KajiuliBot-Forge-0.1.7.jar` |
| NeoForge 1.21.x | ⏳ 待适配（另起 NeoGradle 构建） | — |

## 构建

需要 **JDK 17**（Forge 1.20.1 的运行时就是 17），另需一个 **JDK 8** 给 `common-Bot` / `AdapterCommon` 的 toolchain。

```bash
export JAVA_HOME=/path/to/jdk-17
./gradlew :server-Forge:fatJar \
  -Dorg.gradle.java.installations.paths=/path/to/jdk-17,/path/to/jdk-8
```

产物：`server/Forge/build/libs/KajiuliBot-Forge-0.1.7.jar`

> 注意：ForgeGradle 6 不支持 Gradle 配置缓存，本仓库 `gradle.properties` 里已把
> `org.gradle.configuration-cache` 设为 `false`，别改回去。第一次构建会下载并反混淆
> Minecraft 1.20.1 + Forge 47.4.29，耗时几分钟。

## 安装

1. 服务端是 Forge 1.20.1（47.x）。
2. jar 放进 **`mods/`**。
3. 启动一次，生成 `config/kajiulibot/config.yml`。
4. 二选一：
   - 独立模式：填 `appid` / `secret`，走 QQ 扫码授权。
   - 子服模式（推荐，配代理端）：填与代理端相同的 Redis，机器人由代理端统一登录，本模组只收发。

## 游戏内命令

| 命令 | 说明 |
| --- | --- |
| `/kajiuli reload\|info` | 管理（别名 `/kb`，需要 OP） |

## 实现说明

Forge 没有 Bukkit 那套插件 API，所以这个模组是独立实现：

- 入口 `agent.forge.KajiuliForge`（`@Mod("kajiulibot")`），只做事件转发，逻辑在 `ForgeAdapter`（Kotlin）
- 事件：`ServerChatEvent`（聊天）、`PlayerEvent.PlayerLoggedIn/OutEvent`（上下线）、`TickEvent.ServerTickEvent`（调度器）
- 命令：`RegisterCommandsEvent` 注册，执行走 `MinecraftServer.getCommands().performPrefixedCommand(...)`
- 回执：命令源换成自定义 `CommandSource` 捕获输出，`performPrefixedCommand` 返回 0 或输出命中失败关键字（`Unknown command` / `未知` / `不存在` / `参数`…）就回「执行失败：原因（命令：/xxx）」，否则「执行成功：/xxx」
- 配置：与其它系列同一套 YAML + Redis key（`huhobot:config`、`huhobot:servers`、`huhobot:server:<服名>`、`huhobot:groups:main`）

## 其它系列

- Bukkit 系：https://github.com/kajiuli/KajiuliBot-Bukkit-Server
- Nukkit 系：https://github.com/kajiuli/KajiuliBot-Nukkit-Server
- Allay：https://github.com/kajiuli/KajiuliBot-Allay-Server
- Fabric / Quilt：https://github.com/kajiuli/KajiuliBot-Fabric-Server
- 代理端：https://github.com/kajiuli/KajiuliBot_Proxy

## 更新检查

`https://github.com/kajiuli/KajiuliBot-Forge-Server/releases`

## 许可

AGPL-3.0，见 `LICENSE`。
