# 维迹 / Dimensional Traces

**机器学习的几何之旅**

转动平面看投影损失，抬升同心环找分隔平面，改近邻数或尺度看分类翻转。三课并列，面向懂坐标、向量和基本函数的初学者。

维迹空间团队参加 [PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/)。用户与 AI 开发，同伴交付 P10 美术首稿及 P16 参赛素材。[公开源码](https://github.com/lcy0121/PICO-Space-Dimensional-Traces) · [MIT](LICENSE) · [第三方许可](THIRD_PARTY_NOTICES.md)

**中国区 Vibe Lab 已上架《维迹 / Dimensional Traces》，线上版本为 `0.1.1-rc3`。** [上架记录](history.md#12-06--rc3-上架与赛事官网确认)

![RC2 模拟器原生中枢，黑石旁并列显示三个专题入口](media/p15-rc2-hub.png)

| 专题 | 步骤 | 自检 | RC2 实际画面（PICO OS 6.2 模拟器原图） |
| --- | --- | --- | --- |
| 投影与 PCA | 8 主线＋2 可选 | 重叠、重构、保留方差、迁移，另有可选零方差题 | [8 个样本投到 4 个位置](media/p15-rc2-projection.png) |
| 显式特征映射 | 6 主线＋1 可选 | 抬升、分隔平面、原空间边界、迁移 | [抬升后，8 个样本全部符合目标](media/p15-rc2-mapping.png) |
| 距离与 KNN | 6 主线 | 最近信标、多数票、尺度翻转、新查询点预测 | [K＝3、横轴尺度 0.50，三票投 A](media/p15-rc2-knn.png) |

参赛选用 Y「黑金观测站」图标、并列三课的双海报及中枢、三课的 RC2 模拟器详情图。[7 张入选图](art/p16/selected/Y_station/) · [素材与来源](art/p16/README.md)

## 安装本地试用版 RC3

向团队获取签名 RC3。包名 `com.lcy.spatiallearning`，versionCode 4，arm64-v8a，最低 API 35，目标 PICO OS 6.2 起。

连接测试设备或启动专用模拟器，替换包路径与设备 ID。预期 SHA-256 为 `a7c9f1ea3140606c15daacfe9b18c9bce3de779f69a888f41a0992c06f4e6bf7`。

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

中枢选课后点「开始探索」，重开可从最近步骤或课程卡续学。上下步或目录导航，正文可滚动翻页。左侧实验、右侧读数，观察和实验分别复位。

- **投影**　点选或按编号选样本，对照共享落点、重构与残差。数据窗列均值、中心化坐标与误差。看过PCA参考后回到手动平面再检查，反馈区分精确、近似和零方差。
- **映射**　用预置、滑块或步进调抬升程度 t 和分隔高度 h。右板方块、球分别标出负、正类，浅框标预测正类。边界题的十字探针固定在 (2,0)。
- **近邻**　先猜类别，点「检查」揭示邻居。到「实验控制 → 参数」改 K 或横轴尺度，在「距离排序」查看五颗信标。左图显示加权坐标，右图的金色等距线经过第 K 近邻。
- **档案与声音**　两份附注可匹配、循环提示、直接查看或重做，收齐开放结尾。每步都可读、可朗读重播。环境、反馈、旁白分别调音，可保存静音与减少动态设置。

点「检查」记录尝试，回顾区分独立作答与使用帮助。离线免账号，重启可续最近步骤和参数。保存失败可重试，损坏原件有备份，未知版可保档退出。重置实验保留档案；清空进度须确认，卸载或清数据可能移除进度。

投影、映射已完成首轮试用。断网模拟器上，RC3 同档走完 23 步、通过 13 题，正常退出再冷启可读回成绩、续到 KNN 回顾。独立长测 30 分 8 秒、70 轮，未见崩溃或无响应。[RC3 实测](history.md#p16-t01-rc3-全流程与长测)

PCA 分类反例延期。上海真机预约已获批，头显坐姿、手势／手柄、字号、深度、屏幕阅读器与性能待测。[正文原像素局部](media/a07-projection-reading.png) · [早期中枢](media/p12-three-topics.png) · [早期 KNN](media/p12-knn-scale.png) · [美术与仪器](media/)

## 开发版构建与运行

在仓库根目录构建。RC3 使用 JDK 17、Gradle 8.13、Android SDK 35／Build Tools 35.0.0、Spatial SDK 6.2.8。首次解析依赖需联网。PICO CLI 0.7.0 需 Node≥20。模拟器已验 6.2.1；Editor 6.2.7、Android Studio、PDC 可选。下例单次指定本机 JDK。 [工具路径](technology_stack.md) · [RC3 验证](history.md#p16-t01-jdk-17-与-rc3)

```sh
JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home ./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug
python3 -m unittest discover -s tools -p 'test_*.py'
pico-cli emulator start --avd Dimensional_Traces_6_2 --version 6.2 --yes
pico-cli device list --format json
```

缺少 AVD 时执行`pico-cli emulator create --avd Dimensional_Traces_6_2 --version 6.2 --yes`。下例换为实际设备 ID。

```sh
pico-cli app install app/build/outputs/apk/debug/app-debug.apk --replace --device emulator-5554
pico-cli app stop com.lcy.spatiallearning --device emulator-5554
pico-cli app launch com.lcy.spatiallearning --device emulator-5554
```

更新后 stop → launch 清理旧任务，退出用 stop。开发版 `0.1.1-dev`（versionCode 4，API 35 起，arm64-v8a）用本机 debug 签名。core 可单独做 JVM 测试。

RC2 起，右板开角标出所查坐标，投影显示残差与重构点，映射显示抬升高度。KNN 固定查询点和 K＝3，横轴尺度 1→0.5 时 A2、A3 替换 B1、B2，预测 B→A。关闭默认开启的「减少动态」可看亮点沿计算路径移动一次。切步、答对、复查各有提示音，静音仍可读数。[投影](media/a08-projection.png) · [映射](media/a08-mapping.png) · [KNN 尺度 1](media/a08-knn-unit.png) · [尺度 0.5](media/a08-knn-half.png)

## 验证

以下脚本位于 `tools/`。模拟器用例传 `--device 设备ID --out 独立报告目录`；P13 另选用例，P15／P16 加候选参数。

| 脚本 | 设备验证内容 |
| --- | --- |
| `verify_p05.py` | 配合 androidTest APK 验存储、中断写入与旧档迁移；清理探针数据、恢复 Wi-Fi。 |
| `verify_p07.py`、`verify_p08.py` | 另装 androidTest APK，验投影与映射全程；`--smoke` 走短程。 |
| `verify_p13.py` | `package` 核两包资源与 release 权限；`fresh-install`、`flow`、`soak` 验断网首装、三课往返、连续30分钟。 |
| `verify_p15.py`、`verify_p15_device.py` | 核包内资源、依赖、许可；空白 AVD 验断网首装、三课、KNN 翻转与续学。`--upgrade-from` 验带档升级，`--check-instrument-feedback` 验新版读数。签名用 apksigner。[命令](technology_stack.md#p15-候选构建与核对) |
| `verify_p16_device.py` | 签名包断网23步13题、正常退出、冷启动续学及同进程30分钟长测。[复跑与交接](technology_stack.md#p16-维护交接) |
| `verify_a00_t08.py` | 三课轨迹、KNN揭示与尺度对照、三种反馈音、减少动态、静音及续学。 |
| `verify_p12.py` | KNN 全程、邻居与两次翻转、语音、新点预测及重启续学。 |
| `verify_p09.py` | 默认收齐档案；`--learning-only` 零线索学习，`--visual-only` 核档案画面，`--protected-only` 核保护档退出。 |
| `verify_panel_layout.py` | 三课摘要、七个辅助窗、正文翻页、样本清单、自检反馈及切窗。 |
| `verify_p10.py` | 模型、原生视场、离线声音、静音与退出。 |
| `verify_a00_t05.py` | 公开空间节点、全体启用样本、点选与调参。 |

P13 `package` 先运行 `./gradlew --offline :app:assembleDebug :app:assembleRelease`，验证时只需 `--case package --out 输出目录`。`fresh-install` 需未装过本应用的AVD。刷新契约用 `python3 tools/spatial_contract.py`，静态核查用 `pico-cli accessibility project-audit --project . --format json`。[APK摘要与验收](history.md)

## 开发资料

[设计](design.md) · [技术栈](technology_stack.md) · [计划](plan.md) · [历史及旧稿](history.md) · [规则](AGENTS.md) · [许可](THIRD_PARTY_NOTICES.md)
