# 维迹 / Dimensional Traces

**机器学习的几何之旅**

转动平面看投影损失，把两圈样本抬到不同高度，或改变近邻数看同一个信标的类别翻转。三门并列主课面向熟悉坐标、向量和基本函数的初学者。目标为 PICO OS 6.2 及更新版本。首轮试用覆盖投影与映射，KNN 已在模拟器走完六步和四道自检。

[PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/) 参赛作品，报名名“维迹空间团队”。用户与AI开发，同伴参与P10首稿。[仓库](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)为私有，项目采用[MIT](LICENSE)，第三方组件见[许可告知](THIRD_PARTY_NOTICES.md)。

![环轨观测站中枢，PICO模拟器原生视场](media/p12-three-topics.png)

[课程正文近看（模拟器原图局部）](media/a07-projection-reading.png) · [KNN 近邻与尺度翻转（模拟器原图）](media/p12-knn-scale.png) · [课程铭牌近看（模拟器原图局部）](media/p10-lesson-nameplates.png) · [投影测角仪](media/p10-projection-instrument.png) · [特征映射与双轴坐标读数](media/p10-mapping-instrument.png) · [轴承与导轨细部（Blender 渲染）](media/p10-chart-detail.png)

[右舷拱廊与环行星](media/p10-observation-bay.png) · [黑石与控制台侧面](media/p10-monolith.png) · [档案窗口与中文排版](media/p10-archive-type.png) · [光圈、鳍片与指针表（Blender 模型近景）](media/p10-optics-detail.png)

| 内容 | 当前可用／待办 |
| --- | --- |
| 投影／PCA | 8步主线＋2可选；4核心题＋零方差题，含重叠、重构、指标、真实PCA、迁移 |
| 显式特征映射 | 6步主线＋1可选；4核心题，含连续表示、分隔平面、原空间边界与迁移 |
| 距离／KNN | 6步、4题。观察五颗信标，切换 K 和横轴尺度，对照距离排序与票数，再预测新查询点。 |
| 叙事档案 | 两份带科幻悬念的可选记录，匹配／提示／直接查看，收集后读短结尾 |
| 美术／声音 | 黑金环轨观测站与黑石中枢，光圈控制台、测角环、双导轨坐标仪和随样本移动的游标。内置环境声、反馈音及23段普通话讲解 |

## 使用

从中枢选课或续学。用目录跳步，或按「上一步／下一步」浏览。左侧做三维实验，右侧读二维坐标，中央辅助窗可滚动或翻页。观察和实验可分别复位。

- **投影**　点选样本或按编号选择，比较原样本位置、共享落点、重构和残差。数据窗列均值、中心化坐标与误差。查看PCA参考后，回到手动平面检查答案；反馈区分精确、近似与零方差。
- **映射**　用预置、滑块或步进改变抬升程度 t 与分隔高度 h。方块／球表示目标负／正类，浅框标出预测正类。边界题的十字探针固定在 (2,0)。
- **近邻**　在「距离与 KNN」中先预测，再点「检查」揭示邻居。用「实验控制 → 参数」改 K 和横轴尺度，在「距离排序」逐项查看信标。左图显示加权坐标，右图保留原坐标，金色等距线经过第 K 近邻。
- **档案**　两份附注可任选顺序，支持匹配、两级循环提示、直接查看与重做。收齐开放结尾，重置实验保留档案。

点击「检查」才记尝试。回顾列出独立作答与所用帮助。核心离线、免账号；重启回中枢，可续最近步骤和参数。保存失败可重试，损坏原件有备份，遇到未知版本可保留原档退出。清空进度须确认，卸载或清数据可能移除进度。讲解可读、可朗读重播；静音、三路音量及减少动态可保存。

坐姿、手势／手柄、字号与深度、屏幕阅读器和头显性能待P14实测。

## 开发版构建与运行

工具链为 Node≥20、PICO CLI 0.7.0、JDK 21、Android SDK 35／Build Tools 35.0.0、Gradle Wrapper 8.13、Spatial SDK 6.2.8、Editor 6.2.7、Emulator 6.2.1。首次取依赖需联网，Android Studio／PDC可选。以下命令在仓库根目录执行。[本机路径与许可说明](technology_stack.md)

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

原生回归脚本使用 `python3 tools/脚本名 --device emulator-5554 --out 输出目录`，作用如下。

| 脚本 | 设备验证内容 |
| --- | --- |
| `verify_p07.py`、`verify_p08.py` | 两课全程；另装androidTest APK，`--smoke` 走短程。 |
| `verify_p13.py` | `--case package` 核对两个 APK 的资源与发布权限。专用模拟器的 `fresh-install`、`flow`、`soak` 分别验证断网首次安装、三课往返、连续 30 分钟运行。 |
| `verify_p12.py` | KNN 全程、邻居与两次翻转、语音、新点预测及重启续学。 |
| `verify_p09.py` | 默认收齐档案；`--learning-only` 零线索学习，`--visual-only` 核档案画面，`--protected-only` 核保护档退出。 |
| `verify_panel_layout.py` | 三课摘要、七个辅助窗、正文翻页、样本清单、自检反馈及切窗。 |
| `verify_p10.py` | 模型、原生视场、离线声音、静音与退出。 |
| `verify_a00_t05.py` | 公开空间节点、全体启用样本、点选与调参。 |

P13 的 `package` 需先执行 `./gradlew --offline :app:assembleDebug :app:assembleRelease`，给验证器传 `--out` 即可。首次安装用一台从未安装本应用的 AVD；其余设备用例传 `--device` 和独立的 `--out` 目录。报告与进度备份留本机。刷新契约用 `python3 tools/spatial_contract.py`，静态检查用 `pico-cli accessibility project-audit --project . --format json`。[APK摘要与验收](history.md)

## 开发资料

[设计](design.md) · [技术栈](technology_stack.md) · [计划](plan.md) · [历史及旧稿](history.md) · [规则](AGENTS.md) · [许可](THIRD_PARTY_NOTICES.md)
