# EnderDragonDropElytra

一个简单的 Minecraft 服务器插件，当玩家击败末影龙时奖励一个鞘翅（Elytra）。

## 功能特性

- **必掉鞘翅**：玩家击杀末影龙后，必定获得一个鞘翅。
- **直发背包**：鞘翅会直接发放到击杀者的物品栏中，防止掉入虚空或遗失。
- **全面支持**：同时支持自然生成的末影龙（主线剧情或重生仪式）以及通过指令 `/summon` 召唤的末影龙。
- **安全兜底**：如果击杀者物品栏已满，或无法判定击杀者，鞘翅将安全掉落在死亡位置（针对自然生成的龙包含防虚空掉落逻辑）。

## 安装说明

1. 从 Release 页面下载最新的 `.jar` 文件。
2. 将文件放入服务器的 `plugins` 文件夹中。
3. 重启服务器。

## 环境要求

- Java 17 或更高版本
- Spigot, Paper 或兼容的服务器核心 (Minecraft 1.20+)

## 使用方法

无需额外配置，直接去末地击杀末影龙即可！给予最后一击的玩家将收到鞘翅和提示消息。

## 源码构建

如果你想自己编译本项目，需要安装 JDK 17。

1. 克隆仓库：
   ```bash
   git clone https://github.com/ddaodan/EnderDragonDropElytra.git
   ```
2. 进入项目目录：
   ```bash
   cd EnderDragonDropElytra
   ```
3. 使用 Gradle 构建：
   - Windows: `.\gradlew.bat build`
   - Linux/macOS: `./gradlew build`
4. 编译好的插件文件位于 `build/libs/` 目录下。

## 开源协议

本项目采用 MIT 协议开源 - 详见 [LICENSE](LICENSE) 文件。
