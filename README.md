# 维迹 / Dimensional Traces

**机器学习的几何之旅**

转动平面观察投影损失，抬升同心环寻找分隔平面，改变近邻数或尺度看信标分类翻转。三课并列，适合懂坐标、向量和基本函数的初学者。目标平台为 PICO OS 6.2 起。

“维迹空间团队”的 [PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/) 参赛项目。用户与AI开发，同伴参与P10美术首稿。[私有仓库](https://github.com/lcy0121/PICO-Space-Dimensional-Traces) · [MIT](LICENSE) · [第三方许可](THIRD_PARTY_NOTICES.md)

![环轨观测站中枢，PICO模拟器原生视场](media/p12-three-topics.png)

新版正文见 [A00-T07 原像素局部](media/a07-projection-reading.png)。上图与 [KNN 尺度翻转](media/p12-knn-scale.png) 摄于 P12。P10 模拟器原图包括 [全站](media/p10-observatory.png)、[拱廊](media/p10-observation-bay.png)、[黑石](media/p10-monolith.png)、[档案窗](media/p10-archive-type.png)、[测角仪](media/p10-projection-instrument.png)、[双轴读数](media/p10-mapping-instrument.png)及[铭牌局部](media/p10-lesson-nameplates.png)。Blender 细节图见[轴承导轨](media/p10-chart-detail.png)和[光圈仪表](media/p10-optics-detail.png)。

| 专题 | 步骤 | 自检 |
| --- | --- | --- |
| 投影与 PCA | 8 主线＋2 可选 | 重叠、重构、保留方差、迁移，另有可选零方差题 |
| 显式特征映射 | 6 主线＋1 可选 | 抬升、分隔平面、原空间边界、迁移 |
| 距离与 KNN | 6 主线 | 最近信标、多数票、尺度翻转、新查询点预测 |

## 使用

从黑石中枢选课或续学，按「上一步／下一步」浏览，也可从目录跳步。左侧做实验，右侧读坐标，中央窗口可滚动或翻页。观察和实验可分别复位。

- **投影**　点选或按编号选样本，对照共享落点、重构与残差。数据窗列均值、中心化坐标与误差。看过PCA参考后回到手动平面再检查，反馈区分精确、近似和零方差。
- **映射**　用预置、滑块或步进调抬升程度 t 和分隔高度 h。右板方块、球分别标出负、正类，浅框标预测正类。边界题的十字探针固定在 (2,0)。
- **近邻**　先猜类别，点「检查」揭示邻居。到「实验控制 → 参数」改 K 或横轴尺度，在「距离排序」查看五颗信标。左图显示加权坐标，右图的金色等距线经过第 K 近邻。
- **档案与声音**　两份附注可匹配、循环提示、直接查看或重做，收齐开放结尾。每步都可读、可朗读重播。环境、反馈、旁白分别调音，可保存静音与减少动态设置。

「检查」才记录尝试，回顾区分独立作答与使用帮助。离线免账号，重启回中枢续最近步骤和参数。保存失败可重试，损坏原件有备份，未知版本可保留原档退出。重置实验保留档案，清空进度须确认，卸载或清数据可能移除进度。

投影与映射已完成首轮试用，三课已在模拟器同档离线走完。头显坐姿、手势／手柄、字号与深度、屏幕阅读器和性能待P14实测。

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
| `verify_p12.py` | KNN 全程、邻居与两次翻转、语音、新点预测及重启续学。 |
| `verify_p09.py` | 默认收齐档案；`--learning-only` 零线索学习，`--visual-only` 核档案画面，`--protected-only` 核保护档退出。 |
| `verify_panel_layout.py` | 三课摘要、七个辅助窗、正文翻页、样本清单、自检反馈及切窗。 |
| `verify_p10.py` | 模型、原生视场、离线声音、静音与退出。 |
| `verify_a00_t05.py` | 公开空间节点、全体启用样本、点选与调参。 |

P13 `package` 先运行 `./gradlew --offline :app:assembleDebug :app:assembleRelease`，验证时只需 `--case package --out 输出目录`。`fresh-install` 需未装过本应用的AVD。刷新契约用 `python3 tools/spatial_contract.py`，静态核查用 `pico-cli accessibility project-audit --project . --format json`。[APK摘要与验收](history.md)

## 开发资料

[设计](design.md) · [技术栈](technology_stack.md) · [计划](plan.md) · [历史及旧稿](history.md) · [规则](AGENTS.md) · [许可](THIRD_PARTY_NOTICES.md)
