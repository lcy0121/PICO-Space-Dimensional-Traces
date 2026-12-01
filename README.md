# 维迹 / Dimensional Traces

**机器学习的几何之旅**

转动平面观察投影损失，抬升同心环寻找分隔平面，改变近邻数或尺度看信标分类翻转。三课并列，适合懂坐标、向量和基本函数的初学者。目标平台为 PICO OS 6.2 起。

“维迹空间团队”的 [PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/) 参赛项目。用户与AI开发，同伴参与P10美术首稿。[私有仓库](https://github.com/lcy0121/PICO-Space-Dimensional-Traces) · [MIT](LICENSE) · [第三方许可](THIRD_PARTY_NOTICES.md)

![RC1 模拟器原生中枢，黑石旁并列显示三个专题入口](media/p15-rc1-hub.png)

| 专题 | 步骤 | 自检 | RC1 实际画面（PICO OS 6.2 模拟器原图） |
| --- | --- | --- | --- |
| 投影与 PCA | 8 主线＋2 可选 | 重叠、重构、保留方差、迁移，另有可选零方差题 | [8 个样本投到 4 个位置](media/p15-rc1-projection.png) |
| 显式特征映射 | 6 主线＋1 可选 | 抬升、分隔平面、原空间边界、迁移 | [抬升后，8 个样本全部符合目标](media/p15-rc1-mapping.png) |
| 距离与 KNN | 6 主线 | 最近信标、多数票、尺度翻转、新查询点预测 | [K＝3、横轴尺度 0.50，三票投 A](media/p15-rc1-knn.png) |

参赛美术有 A–F 六套候选，每套含图标、宽幅海报、方形海报和详情图。[六套对比](art/p16/previews/overview.png) · [逐套查看与素材来源](art/p16/README.md)

## 安装本地试用版 RC1

向项目团队取得 `Dimensional-Traces-0.1.0-rc1.apk`。本工作区的成品位于 `app/build/outputs/p15/`。包名为 `com.lcy.spatiallearning`，versionCode 为 2，架构为 arm64-v8a，最低 Android API 35。目标为 PICO OS 6.2 起，当前已在 6.2 模拟器验证，兼容头显机型及佩戴效果待 P14 实测。

在安装了 PICO CLI 的电脑上连接获准的测试设备或启动专用模拟器。将下例中的 APK 路径和设备 ID 换成实际值。先核对 SHA-256，正确值为 `c1e3e02dba30e8701168e4d035f605fb9834b6700756f6186f5a23a1e770530f`。

```sh
RC=app/build/outputs/p15/Dimensional-Traces-0.1.0-rc1.apk
shasum -a 256 "$RC"
pico-cli device list --format json
DEVICE_ID=在这里填入列表中的设备ID
pico-cli app install "$RC" --device "$DEVICE_ID"
pico-cli app launch com.lcy.spatiallearning --device "$DEVICE_ID"
```

RC1 使用独立的本地试用签名。已有开发版的设备请保留原安装与存档，另选空白测试设备或专用模拟器。同签名候选包升级可在安装命令中加入 `--replace`。应用支持断网运行，随包资源说明可离线读取，命令为 `unzip -p "$RC" assets/legal/resources.txt`。

## 使用

首次进入黑石中枢，任选一门课点「开始探索」。下次打开时选「继续上次探索」恢复最近的步骤与参数，也可以从三张课程卡分别续学。按「上一步／下一步」浏览，也可从目录跳步。左侧做实验，右侧读坐标，正文可滚动或翻页。观察和实验可分别复位。

- **投影**　点选或按编号选样本，对照共享落点、重构与残差。数据窗列均值、中心化坐标与误差。看过PCA参考后回到手动平面再检查，反馈区分精确、近似和零方差。
- **映射**　用预置、滑块或步进调抬升程度 t 和分隔高度 h。右板方块、球分别标出负、正类，浅框标预测正类。边界题的十字探针固定在 (2,0)。
- **近邻**　先猜类别，点「检查」揭示邻居。到「实验控制 → 参数」改 K 或横轴尺度，在「距离排序」查看五颗信标。左图显示加权坐标，右图的金色等距线经过第 K 近邻。
- **档案与声音**　两份附注可匹配、循环提示、直接查看或重做，收齐开放结尾。每步都可读、可朗读重播。环境、反馈、旁白分别调音，可保存静音与减少动态设置。

「检查」才记录尝试，回顾区分独立作答与使用帮助。离线免账号，重启回中枢续最近步骤和参数。保存失败可重试，损坏原件有备份，未知版本可保留原档退出。重置实验保留档案，清空进度须确认，卸载或清数据可能移除进度。

投影与映射已完成首轮试用，三课已在 P13 模拟器同档离线走完。PCA 分类反例已延期。头显坐姿、手势／手柄、字号与深度、屏幕阅读器和性能待 P14 实测。[正文原像素局部](media/a07-projection-reading.png) · [早期中枢](media/p12-three-topics.png) · [KNN 早期实验](media/p12-knn-scale.png) · [美术与仪器图集](media/)

## 开发版构建与运行

在仓库根目录执行下列命令。需 Node≥20、PICO CLI 0.7.0、JDK 21、Android SDK 35／Build Tools 35.0.0、Gradle Wrapper 8.13、Spatial SDK 6.2.8、Editor 6.2.7、Emulator 6.2.1。首次获取依赖需联网，Android Studio／PDC可选。[本机路径](technology_stack.md)

```sh
./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug
python3 -m unittest discover -s tools -p 'test_*.py'
pico-cli emulator start --avd Dimensional_Traces_6_2 --version 6.2 --yes
pico-cli device list --format json
```

AVD不存在时先执行`pico-cli emulator create --avd Dimensional_Traces_6_2 --version 6.2 --yes`。确认目标后，以实际设备ID替换下例：

```sh
pico-cli app install app/build/outputs/apk/debug/app-debug.apk --replace --device emulator-5554
pico-cli app stop com.lcy.spatiallearning --device emulator-5554
pico-cli app launch com.lcy.spatiallearning --device emulator-5554
```

更新后用 stop → launch 清理旧任务，结束时用 stop。开发包为 `0.1.0-dev`、本机debug签名、API 35起、arm64-v8a。core测试可单独在JVM运行。

## 验证

设备用例执行 `python3 tools/脚本名 --device emulator-5554 --out 输出目录`，每次单独保存报告与备份。

| 脚本 | 设备验证内容 |
| --- | --- |
| `verify_p07.py`、`verify_p08.py` | 两课全程；另装androidTest APK，`--smoke` 走短程。 |
| `verify_p13.py` | `--case package` 核两包资源与release权限。`fresh-install`、`flow`、`soak` 在专用模拟器验断网首装、三课往返、连续30分钟。 |
| `verify_p15.py`、`verify_p15_device.py` | 前者核签名 APK 内的资源、依赖与许可。后者在空白专用模拟器断网首装，核三课、KNN 翻转和重启续学。命令见[候选构建与核对](technology_stack.md#p15-候选构建与核对)。 |
| `verify_p12.py` | KNN 全程、邻居与两次翻转、语音、新点预测及重启续学。 |
| `verify_p09.py` | 默认收齐档案；`--learning-only` 零线索学习，`--visual-only` 核档案画面，`--protected-only` 核保护档退出。 |
| `verify_panel_layout.py` | 三课摘要、七个辅助窗、正文翻页、样本清单、自检反馈及切窗。 |
| `verify_p10.py` | 模型、原生视场、离线声音、静音与退出。 |
| `verify_a00_t05.py` | 公开空间节点、全体启用样本、点选与调参。 |

P13 `package` 先运行 `./gradlew --offline :app:assembleDebug :app:assembleRelease`，验证时只需 `--case package --out 输出目录`。`fresh-install` 需未装过本应用的AVD。刷新契约用 `python3 tools/spatial_contract.py`，静态核查用 `pico-cli accessibility project-audit --project . --format json`。[APK摘要与验收](history.md)

## 开发资料

[设计](design.md) · [技术栈](technology_stack.md) · [计划](plan.md) · [历史及旧稿](history.md) · [规则](AGENTS.md) · [许可](THIRD_PARTY_NOTICES.md)
