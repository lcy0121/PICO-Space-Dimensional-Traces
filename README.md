# 维迹 / Dimensional Traces

**机器学习的几何之旅**

面向PICO OS 6.2及更新版本的原生空间课程，适合懂坐标、向量和基本函数的机器学习初学者。用内置样本转动投影平面、重构点，或把两圈数据抬升到不同高度。

源于[PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/)，报名名“维迹空间团队”，用户与AI辅助开发，同伴参与P10首稿。[仓库](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)保持私有；项目[MIT](LICENSE)，第三方遵循各自[告知](THIRD_PARTY_NOTICES.md)。

当前版本已在PICO模拟器验收。两门专题各设计为10–15分钟，接下来是P11学习者试用，P14验证头显。

![环轨观测站中枢，PICO模拟器原生视场](media/p10-observatory.png)

[投影测角仪](media/p10-projection-instrument.png) · [特征映射与坐标仪](media/p10-mapping-instrument.png) · [轴承与导轨细部（Blender 渲染）](media/p10-chart-detail.png)

[右舷拱廊与环行星](media/p10-observation-bay.png) · [黑石与控制台侧面](media/p10-monolith.png) · [档案窗口与中文排版](media/p10-archive-type.png) · [光圈、鳍片与指针表（Blender 模型近景）](media/p10-optics-detail.png)

| 内容 | 当前可用／待办 |
| --- | --- |
| 投影／PCA | 8步主线＋2可选；4核心题＋零方差题，含重叠、重构、指标、真实PCA、迁移 |
| 显式特征映射 | 6步主线＋1可选；4核心题，含连续表示、分隔平面、原空间边界与迁移 |
| 叙事档案 | 两份带科幻悬念的可选记录，匹配／提示／直接查看，收集后读短结尾 |
| 后续专题 | 独立KNN近邻观测台排在P11试用之后；PCA分类反例待选 |
| 美术／声音 | 环轨拱廊、分瓣天线和带环行星围绕黑石中枢。中枢仪器台带九叶光圈、散热鳍片和机械指针表，实验用测角环和双导轨坐标仪对照数据，游标跟随当前查看的样本。内置环境声、反馈音和17段普通话讲解 |

## 使用

从中枢任选专题或继续最近步骤，也可以从目录跳到任一步。长内容可点「正文下页／正文上页」或滚动阅读，页码显示目前位置。「上一步／下一步」切换课程步骤。三维实验在左，二维网格在右。讲解、控制、设置和数据窗口在中间打开，关窗后回到并排视图。编号、预置、滑块／步进、点选与检查共用同一状态。观察角度和实验参数可分别重置。点「检查」记录一次尝试。回顾页会显示哪些题是独立答对的，哪些用过提示或解释。

投影显示实心原始点、空心重构、当前查看组残差与二维记录板，明确8样本／4落点；数据窗可查均值、中心化、二维、重构和误差。真实PCA预览保留手动平面，返回手动再检查；精确／近似接受分开解释，零方差比例显示“不适用”。

映射对照三维抬升与原空间，显示平面、解析圆／退化边界和逐点目标／预测。调节t改变样本高度，调节h移动分隔平面。原空间里方块和球分别表示目标负类和正类，浅色外框标出预测正类。十字探针用来查看指定位置的判别结果。

“中枢档案”可按任意顺序点选记录与用途，或直接查看。两份附注收集后读结尾，紧凑阅读页可重看／重做，两级提示可循环。重置实验后仍可重读已收集的附注。

核心离线、无账号，进度仅在本机：重启回中枢，可续各专题步骤／参数。保存失败保持上次确认状态并提示重试；未来版本存档停止写入，仍可无写入退出；损坏原件先留存。清空全部需确认，卸载／清数据可能移除进度。在「讲解与目录」点「朗读／重播本步讲解」可听当前步骤。设置里可关闭全部声音，也能分别调整环境、反馈、讲解音量；选择会保存。关声音后仍可读完整讲解，开启减少动态后仍可完成实验。

坐姿／原地可做是设计目标；佩戴、手势／指针／手柄、字号深度、屏幕阅读器和头显性能仍待P14。

## 开发版构建与运行

工具：Node≥20、PICO CLI0.7.0、JDK21、Android SDK35／BuildTools35.0.0、仓库Wrapper8.13；SDK6.2.8、Editor6.2.7、Emulator6.2.1。Android Studio／PDC非必装。持久路径、固定版本及官方无需NDA澄清见[技术栈](technology_stack.md)／[历史](history.md)；首次构建需联网取依赖。

在配置好的终端、仓库根目录执行：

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

stop→launch清理更新后旧任务状态，结束也用stop。当前为0.1.0-dev、本机debug签名、最低API35、arm64-v8a，非发布包；core纯JVM测试无需Android／头显。

## 验证

原生回归脚本使用 `python3 tools/脚本名 --device emulator-5554 --out 输出目录`，作用如下。

| 脚本 | 设备验证内容 |
| --- | --- |
| `verify_p07.py`、`verify_p08.py` | 两个完整专题；需同时安装产品和 androidTest APK。加 `--smoke` 只走简短路径。 |
| `verify_p09.py` | 默认走完整档案收集；`--learning-only` 验证零线索学习，`--visual-only` 核对档案画面。 |
| `verify_panel_layout.py` | 两专题摘要、六个辅助窗、翻页、样本清单、自检反馈和切窗。 |
| `verify_p10.py` | 美术加载、原生视场、离线声音、静音和退出。 |
| `verify_a00_t05.py` | 当前公开空间节点、全体启用样本和实际点选／调参。 |

设备脚本用于受信任的开发模拟器，结果及进度原件保存在本机。契约刷新用 `python3 tools/spatial_contract.py`，再运行 `pico-cli accessibility project-audit --project . --format json`。安装包摘要及验收见[历史](history.md)。

## 开发资料

[设计](design.md) · [技术栈](technology_stack.md) · [计划](plan.md) · [历史及旧稿](history.md) · [规则](AGENTS.md) · [许可](THIRD_PARTY_NOTICES.md)
