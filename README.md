# More Coal

More Coal 是一个 Minecraft 模组，新增多种煤炭与煤炭块，并提供可当作剑使用的火把工具。
由DeepSeek V4.1 flash 1214辅助生成

- 模组 ID：`more_coal`
- 当前模组版本：`1.0.3`
- 作者：MCXhuang
- 许可证：MIT（见 `LICENSE`）

## 支持版本

| Minecraft | Fabric | NeoForge |
|---|---|---|
| 1.18.2 | ✓ | — |
| 1.19.2 | ✓ | — |
| 1.20.1 | ✓ | — |
| 1.21 | — | ✓ |
| 1.21.1 | ✓ | ✓ |
| 1.21.2 | — | ✓¹ |
| 1.21.3 | — | ✓ |
| 1.21.4 | — | ✓ |
| 1.21.5 | — | ✓ |
| 1.21.6 | — | ✓¹ |
| 1.21.7 | — | ✓¹ |
| 1.21.8 | — | ✓ |
| 1.21.9 | — | ✓¹ |
| 1.21.10 | — | ✓ |
| 1.21.11 | ✓ | ✓ |
| 26.1.2 | ✓ | ✓ |

¹ 对应 NeoForge 版本在适配时只有 beta 构建（1.21.2、1.21.6、1.21.7、1.21.9）。beta 版本可能带有上游问题，发布前建议复核。

每个单元格对应一个完整的 Gradle 工程：Fabric 在 `fabric/<mc>`，NeoForge 在 `neoforge/<mc>`。各版本独立构建，不共享源码目录。

## Java 版本

| Minecraft 版本 | Java |
|---|---|
| 1.18.2、1.19.2、1.20.1 | 17 |
| 1.21、1.21.1、1.21.2、1.21.3、1.21.4、1.21.5、1.21.6、1.21.7、1.21.8、1.21.9、1.21.10、1.21.11 | 21 |
| 26.1.2 | 25 |

Fabric 1.18.2、1.19.2、1.20.1 的源码使用 Java 17 toolchain；这些版本的 Loom 建议用 JDK 21 启动 Gradle，同时让 Gradle 能发现 JDK 17。仓库的 GitHub Actions 工作流已按这个组合配置。其他版本使用与上表一致的 JDK 即可。

## 目录结构

```text
fabric/
  1.18.2/
  1.19.2/
  1.20.1/
  1.21.1/
  1.21.11/
  26.1.2/
neoforge/
  1.21/
  1.21.1/
  ...
  1.21.11/
  26.1.2/
```

每个版本目录都可以单独打开、单独构建。

## 构建

以 Fabric 1.21.11 为例：

```bash
cd fabric/1.21.11

# Windows
gradlew.bat build

# Linux / macOS / Git Bash
./gradlew build
```

构建产物在 `build/libs/`：

- `more_coal-<mc>-1.0.3.jar`：可安装的模组文件；
- `more_coal-<mc>-1.0.3-sources.jar`：源码包，不能作为模组加载。

Fabric 版本需要安装 Fabric Loader 和对应版本的 Fabric API；NeoForge 版本需要安装对应版本的 NeoForge。把上面的可加载 JAR 放入对应游戏的 `mods/` 目录即可。

## generated 目录说明

NeoForge 工程中的 `src/generated/resources/` 是 DataGen 输出，但 `build.gradle` 已将它作为 `main` 资源目录加入，直接参与 JAR 打包，因此它**需要保留在仓库中**。删掉它后普通 `build` 生成的 JAR 会缺少配方、进度、战利品表和标签。

- `src/generated/resources/` 下实际的 JSON、模型、标签等生成文件需要提交；
- `src/generated/resources/.cache/` 是 DataGen 的增量缓存，不是运行时资源；本仓库通过 `.gitignore` 排除该目录，不提交它；
- 如果修改了数据生成器或资源生成逻辑，应重新生成数据，并提交实际发生变化的生成文件。

Fabric 工程没有 `src/generated`，资源位于 `src/main/resources/`。

## GitHub Actions

`.github/workflows/build.yml` 使用矩阵同时构建全部 19 个版本。工作流会在以下情况运行：

- push；
- pull request；
- 手动 `workflow_dispatch`。

每个目标的构建 JAR 会作为 Actions artifact 上传（不包含 `-sources.jar`）。工作流只验证编译与打包，不会启动客户端或服务器。

## 已知限制

- 没有在真实客户端中自动测试创造模式标签、模型、Tooltip、火把右键放置、火焰命中、铁砧修复等交互。
- Fabric 版本没有移植原 NeoForge MDK 示例的 `Config`、`more_coal-common.toml` 和配置屏幕。
- Fabric 1.21.1、1.21.11、26.1.2 使用 Fabric 的 `AFTER_DAMAGE` 事件；致命一击时的火焰效果与旧版 Mixin 实现、NeoForge 实现可能存在差异。
- Fabric 1.18.2–1.21.1 在注册超过 32767 tick 的燃料时会输出 Fabric API 警告；高值燃料没有做长时烧制自动验证。
- 各版本是独立工程，不是共享源码的一体化多加载器构建；新功能需要同步到对应版本目录。

## 许可证

More Coal 代码以 MIT License 发布，详见 `LICENSE`。NeoForge MDK 模板文件另见 `TEMPLATE_LICENSE.txt`。
