# 维迹 / Dimensional Traces

**下一班观察者 · 开发版**

「按落点清点，今天只来了四个样本。」接班时，先选中一个样本，看看有没有另一份记录落在同一个位置。

懂坐标、向量和基本函数即可任选一课。转平面看投影损失，抬升同心环找分隔平面，改近邻数或尺度看分类翻转。

维迹空间团队参加 [PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/)。用户与 AI 开发，同伴交付 P10 美术初稿、P14 文案和性能优化、P16 素材。[公开源码](https://github.com/lcy0121/PICO-Space-Dimensional-Traces) · [MIT](LICENSE) · [第三方许可](THIRD_PARTY_NOTICES.md)

**12 月 6 日已核实 `0.1.1-rc3` 在中国区 Vibe Lab 上架。** [上架记录](history.md#12-06--rc3-上架与赛事官网确认)

**P14 开发版 `0.1.3-dev`** 根据 PICO Space Pro 初试反馈更新仪器、交班文案、离线 AI 男声和配乐。RC3 保留原文案、旧朗读与环境音。[试听新版配乐《静轨》](app/src/main/assets/audio/station.m4a) · [声音设置](media/p14-voice-settings.png)

![P14 原生中枢，纯黑石碑旁并列显示三课及各自的浏览进度](media/p14-voice-hub.png)

| 专题 | 步骤 | 自检 | P14 实际画面（PICO OS 6.2 模拟器原图） |
| --- | --- | --- | --- |
| 投影与 PCA | 8 主线＋2 可选 | 重叠、重构、保留方差、迁移，另有可选零方差题 | [8 个样本投到 4 个位置](media/p14-voice-projection.png) |
| 特征映射（显式） | 6 主线＋1 可选 | 抬升、分隔平面、原空间边界、迁移 | [抬升后，8 个样本全部符合目标](media/p14-voice-mapping.png) |
| 距离与 KNN | 6 主线 | 最近信标、多数票、尺度翻转、新查询点预测 | [K＝3、横轴尺度 0.50，三票投 A](media/p14-voice-knn.png) |

Y「黑金观测站」7 图含 Vibe Lab 图标、宽幅海报、中枢与三课详情（RC2 模拟器），另备赛事方形海报。[入选图](art/p16/selected/Y_station/) · [来源](art/p16/README.md)

## 安装本地试用版 RC3

向团队获取签名包，连接设备或启动专用模拟器，替换路径和设备 ID。包名 `com.lcy.spatiallearning`，versionCode 4，arm64-v8a，最低 API 35，目标 PICO OS 6.2 起。SHA-256 为 `a7c9f1ea3140606c15daacfe9b18c9bce3de779f69a888f41a0992c06f4e6bf7`。

```sh
RC=app/build/outputs/p15/Dimensional-Traces-0.1.1-rc3.apk
shasum -a 256 "$RC"
pico-cli device list --format json
DEVICE_ID=在这里填入列表中的设备ID
pico-cli app install "$RC" --device "$DEVICE_ID"
pico-cli app launch com.lcy.spatiallearning --device "$DEVICE_ID"
```

RC1–RC3 同用本地试用证书。已有 RC2 时用 `pico-cli app install "$RC" --replace --device "$DEVICE_ID"` 升级，可续学。异签名开发版请保留原档，另选空白设备／模拟器。离线查看资源告知用 `unzip -p "$RC" assets/legal/resources.txt`。

## 使用

开发版任选一课，点「接班核对」，在「实验控制」调参，进「自检」答题，可看提示或「查看依据」。重启或[升级旧档](media/p14-voice-upgrade.png)后，点「回到上次记录」或课卡「继续核对」续学。RC3 入口为「开始探索」。

上一步、下一步或目录切步，正文可滚动、翻页。左侧实验、右侧读数，观察和实验可独立复位。

- **投影**　点选或按编号比较共享落点、重构和残差。数据窗列均值、中心化坐标及误差。查看 PCA 参考后回手动平面检查，反馈区分精确、近似与零方差。
- **映射**　先把同一平面上的两圈点抬起来，再换一批样本试试旧刻度。用「对照」里的预置或「参数」里的滑块与步进调节 t 和 h。右板以方块、球标负、正类，浅框标预测正类。边界题的十字探针固定在 (2,0)。
- **近邻**　先猜类别，点「核对判断」揭示邻居。在「实验控制 → 参数」改 K 或横轴尺度，到「距离排序」查五颗信标。左图显示加权坐标，右图金色等距线经过第 K 近邻。
- **档案与讲解**　两份附注可匹配、循环提示、直接查看或重做，收齐解锁结尾。23 步均有正文。点「播放讲解」可听本步、暂停或继续，在「讲解与目录」重播或停止。切步结束上一段。试听 [投影](app/src/main/assets/audio/projection.entry.m4a) · [映射](app/src/main/assets/audio/mapping.separate.m4a) · [近邻](app/src/main/assets/audio/distance.ranking.m4a)。
- **声音**　中枢进「设置与进度」，课内进「设置」。「声音」控制全部音频。新档默认开启背景音乐（25%）、反馈音（50%），讲解默认点播（75%），可开「自动讲解」。每档调 25%，0% 静音。单关音乐保留切步和自检提示，重开沿用原音量。讲解时配乐减弱，暂停或结束后恢复。

点「核对判断」才记尝试，回顾区分独立作答与帮助。离线免账号，重启保留步骤与参数。保存失败可重试，损坏有备份，未知版可保档退出。重置实验保留档案，清空进度须确认。卸载或清数据可能移除进度。

投影、映射已完成首轮试用。RC3 在断网模拟器同档走完 23 步、通过 13 题，正常退出再冷启可读回成绩、续到 KNN 回顾。独立长测 30 分 8 秒、70 轮，未见崩溃或无响应。[实测](history.md#p16-t01-rc3-全流程与长测)

PCA 分类反例延期。团队在 PICO Space Pro 初试时未发现核心逻辑问题，现场版本未留完整记录。改版后的 23 段讲解已在模拟器[逐步验播](history.md#p14-三课离线男声讲解)。新版未在头显复测，实际听感、视距、佩戴舒适度、输入、屏幕阅读器和帧时间缺少实测结论。[第二轮试用进行中](history.md#p14-真机工作收尾与第二轮试用)。

[正文原像素局部](media/a07-projection-reading.png) · [早期中枢](media/p12-three-topics.png) · [早期 KNN](media/p12-knn-scale.png) · [美术与仪器](media/)

## 开发版构建与运行

在仓库根目录用 JDK 17、Gradle 8.13、Android SDK 35／Build Tools 35.0.0、Spatial SDK 6.2.8 构建，首次解析需联网。PICO CLI 0.7.0 需 Node≥20。已验模拟器 6.2.1，Editor 6.2.7、Android Studio、PDC 可选。完整音频测试需 `ffmpeg`、`ffprobe`。[工具路径](technology_stack.md) · [RC3 验证](history.md#p16-t01-jdk-17-与-rc3)

首次缺少 AVD 时，先用 `pico-cli emulator create --avd Dimensional_Traces_6_2 --version 6.2.1 --yes` 创建。

```sh
JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home ./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug
python3 -m unittest discover -s tools -p 'test_*.py'
pico-cli emulator start --avd Dimensional_Traces_6_2 --version 6.2.1 --yes
pico-cli device list --format json
```

选空白或同签名开发设备，替换设备 ID。

```sh
DEVICE_ID=模拟器设备ID
pico-cli app install app/build/outputs/apk/debug/app-debug.apk --replace --device "$DEVICE_ID"
pico-cli app stop com.lcy.spatiallearning --device "$DEVICE_ID"
pico-cli app launch com.lcy.spatiallearning --device "$DEVICE_ID"
```

更新后用 stop → launch 清旧任务，退出用 stop。开发包用本机 debug 签名（versionCode 6，API 35 起，arm64-v8a）。首次保存迁至 schema 6，旧版无法读取。core 可单独跑 JVM 测试。

RC2 起，右板开角定位所查坐标，投影标残差与重构点，映射标抬升高度。固定查询点与 K＝3，横轴尺度 1→0.5 时 A2、A3 替换 B1、B2，预测 B→A。关闭默认的「减少动态」可看亮点走一次计算路径。切步、答对、复查各有提示音，静音可读数。[投影](media/a08-projection.png) · [映射](media/a08-mapping.png) · [KNN 尺度 1](media/a08-knn-unit.png) · [尺度 0.5](media/a08-knn-half.png)

## 验证

`tools/` 模拟器用例传 `--device 设备ID --out 独立报告目录`。P13 另选用例，P15／P16 加候选参数。复跑 RC3 用 `88959b8` 的整套脚本，当前脚本按 P14 文案定位。

| 脚本 | 设备验证内容 |
| --- | --- |
| `verify_p05.py` | 配合 androidTest APK 验存储、中断写入与旧档迁移；清理探针数据、恢复 Wi-Fi。 |
| `verify_p07.py`、`verify_p08.py` | 另装 androidTest APK，验投影与映射全程；`--smoke` 走短程。 |
| `verify_p13.py` | `package` 核两包资源与 release 权限；`fresh-install`、`flow`、`soak` 验断网首装、三课往返、连续30分钟。 |
| `verify_p15.py`、`verify_p15_device.py` | 核包内资源、依赖、许可；空白 AVD 验断网首装、三课、KNN 翻转与续学。`--upgrade-from` 验带档升级，`--check-instrument-feedback` 验新版读数。签名用 apksigner。[命令](technology_stack.md#p15-候选构建与核对) |
| `verify_p16_device.py` | 签名包断网23步13题、正常退出、冷启动续学及同进程30分钟长测。[复跑与交接](technology_stack.md#p16-维护交接) |
| `verify_a00_t08.py` | 三课轨迹、KNN揭示与尺度对照、三种反馈音、减少动态、静音及续学。 |
| `verify_p12.py` | KNN 全程、邻居与两次翻转、文字与语音讲解、音乐、新点预测及重启续学。 |
| `verify_p09.py` | 默认收齐档案；`--learning-only` 零线索学习，`--visual-only` 核档案画面，`--protected-only` 核保护档退出。 |
| `verify_panel_layout.py` | 三课摘要、七个辅助窗、正文翻页、样本清单、自检反馈及切窗。 |
| `verify_p10.py` | 模型、原生视场、讲解点播与自动播放、背景音乐独立开关、音量记忆、静音与退出。`--all-steps` 核三课 23 段自动讲解。 |
| `verify_a00_t05.py` | 公开空间节点、全体启用样本、点选与调参。 |

P13 `package` 先运行 `./gradlew --offline :app:assembleDebug :app:assembleRelease`，验证时只需 `--case package --out 输出目录`。`fresh-install` 需未装过本应用的AVD。刷新契约用 `python3 tools/spatial_contract.py`，静态核查用 `pico-cli accessibility project-audit --project . --format json`。[APK摘要与验收](history.md)

## 开发资料

[设计](design.md) · [技术栈](technology_stack.md) · [计划](plan.md) · [历史及旧稿](history.md) · [规则](AGENTS.md) · [许可](THIRD_PARTY_NOTICES.md)
