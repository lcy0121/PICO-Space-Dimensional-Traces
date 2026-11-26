# 维迹 / Dimensional Traces

**机器学习的几何之旅**

在 PICO 空间里，用同一组样本转动投影平面、比较重构误差，或把两圈数据抬升到不同高度。适合懂坐标、向量和基本函数的机器学习初学者。目标系统为 PICO OS 6.2 及更新版本。两门课各按10–15分钟设计，已通过模拟器验收。P11观察真实学习者，P14验证头显。

[PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/) 参赛作品，报名名“维迹空间团队”。用户与AI开发，同伴参与P10首稿。[仓库](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)为私有，项目采用[MIT](LICENSE)，第三方组件见[许可告知](THIRD_PARTY_NOTICES.md)。

![环轨观测站中枢，PICO模拟器原生视场](media/p10-observatory.png)

[课程铭牌近看（模拟器原图局部）](media/p10-lesson-nameplates.png) · [投影测角仪](media/p10-projection-instrument.png) · [特征映射与双轴坐标读数](media/p10-mapping-instrument.png) · [轴承与导轨细部（Blender 渲染）](media/p10-chart-detail.png)

[右舷拱廊与环行星](media/p10-observation-bay.png) · [黑石与控制台侧面](media/p10-monolith.png) · [档案窗口与中文排版](media/p10-archive-type.png) · [光圈、鳍片与指针表（Blender 模型近景）](media/p10-optics-detail.png)

| 内容 | 当前可用／待办 |
| --- | --- |
| 投影／PCA | 8步主线＋2可选；4核心题＋零方差题，含重叠、重构、指标、真实PCA、迁移 |
| 显式特征映射 | 6步主线＋1可选；4核心题，含连续表示、分隔平面、原空间边界与迁移 |
| 叙事档案 | 两份带科幻悬念的可选记录，匹配／提示／直接查看，收集后读短结尾 |
| 后续专题 | 独立KNN近邻观测台排在P11试用之后；PCA分类反例待选 |
| 美术／声音 | 黑金环轨观测站与黑石中枢，光圈控制台、测角环、双导轨坐标仪和随样本移动的游标。内置环境声、反馈音及17段普通话讲解 |

## 使用

从中枢任选一课，或继续上次探索。用目录跳步，用「上一步／下一步」换课内步骤，长正文可滚动或翻页。三维实验在左，二维记录在右，辅助窗在中间打开。可用编号、点选、预置、滑块或步进操作，分别重置观察和实验。点「检查」记录尝试，回顾页区分独立答对、提示和查看解释。

- **投影**。选8个样本中的一个，看它对应4个落点中的哪一个。实心点是原样本，空心框是重构，细线是残差。数据窗列出均值、中心化、二维坐标、重构与误差。可切到真实PCA结果，再回手动检查。反馈区分精确与近似，零方差的比例显示“不适用”。
- **映射**。调节 t 改变样本高度，调节 h 移动分隔平面，同时对照原空间边界和预测。原空间方块／球表示目标负／正类，浅色外框标出预测正类。十字探针可查指定位置。
- **档案**。两份附注可按任意顺序匹配或直接查看。两级提示可循环，收齐后开放结尾。已收集的附注可重读、重做，重置实验仍保留。

核心离线，无需账号。重启回中枢，可续学最近步骤和参数。保存失败可重试，损坏原件先留存，遇到未来版本可保留原档退出。清空进度需确认，卸载或清数据可能移除进度。「讲解与目录」可朗读、重播本步。设置可保存总静音、三路音量与减少动态；所有讲解均有文字。

坐姿／原地操作、手势／手柄、字号与深度、屏幕阅读器及头显性能在P14验收。

## 开发版构建与运行

使用 Node≥20、PICO CLI 0.7.0、JDK 21、Android SDK 35／Build Tools 35.0.0、Wrapper 8.13。项目用 Spatial SDK 6.2.8、Editor 6.2.7、Emulator 6.2.1。首次取依赖需联网，Android Studio／PDC可选。安装路径与官方许可澄清见[技术栈](technology_stack.md)。在仓库根目录运行：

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
| `verify_p07.py`、`verify_p08.py` | 两个完整专题；需同时安装产品和 androidTest APK。加 `--smoke` 只走简短路径。 |
| `verify_p09.py` | 默认走完整档案收集。`--learning-only` 验证零线索学习，`--visual-only` 核对档案画面，`--protected-only` 核对受保护存档退出。 |
| `verify_panel_layout.py` | 两专题摘要、六个辅助窗、翻页、样本清单、自检反馈和切窗。 |
| `verify_p10.py` | 美术加载、原生视场、离线声音、静音和退出。 |
| `verify_a00_t05.py` | 当前公开空间节点、全体启用样本和实际点选／调参。 |

设备脚本用于受信任的开发模拟器，结果及进度原件保存在本机。契约刷新用 `python3 tools/spatial_contract.py`，再运行 `pico-cli accessibility project-audit --project . --format json`。安装包摘要及验收见[历史](history.md)。

## 开发资料

[设计](design.md) · [技术栈](technology_stack.md) · [计划](plan.md) · [历史及旧稿](history.md) · [规则](AGENTS.md) · [许可](THIRD_PARTY_NOTICES.md)
