# 维迹 / Dimensional Traces

**机器学习的几何之旅**

面向PICO OS6.2及更新版本的原生空间学习产品：用投影、PCA与显式非线性特征映射连接公式与数据关系。适合懂坐标／向量／基本函数、刚接触机器学习的大学生；可以用内置样本转动投影平面、重构一个点，或把两圈数据抬升到不同高度。

源于[PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/)，报名名“维迹空间团队”，用户与AI辅助开发，同伴参与P10首稿。[仓库](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)保持私有；项目[MIT](LICENSE)，第三方遵循各自[告知](THIRD_PARTY_NOTICES.md)。

**当前P01–P10已完成：**黑石中枢、两主专题、自检、精确控件、本机进度及可选叙事档案已通过模拟器验收。P10黑金环轨观测站与离线声音已在模拟器交付，美术方向已定稿。P11学习试用、P14真机仍待完成；暂无发布APK下载。每个专题的设计时长为10–15分钟，实际用时将在试用中记录。

![环轨观测站中枢，PICO模拟器原生视场](media/p10-observatory.png)

| 内容 | 当前可用／待办 |
| --- | --- |
| 投影／PCA | 8步主线＋2可选；4核心题＋零方差题，含重叠、重构、指标、真实PCA、迁移 |
| 显式特征映射 | 6步主线＋1可选；4核心题，含连续表示、分隔平面、原空间边界与迁移 |
| 叙事档案 | 两份带科幻悬念的可选记录，匹配／提示／直接查看，收集后读短结尾 |
| 距离／KNN、PCA分类反例 | P12待范围决定，当前不可用 |
| 美术／声音 | 炭黑甲板与香槟金轨道环绕黑石，远处可见塔群、星带与带环行星；进入实验后数据有独立暗色衬面。含环境底噪、反馈短音和17段普通话讲解 |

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

## 验证边界

本轮主机回归**189 JVM＋40 Python**、debug／androidTest构建通过；P10的lint为0 error／13 warning／1 hint。新构建不自动继承旧APK的原生验收；确切SHA／报告范围见history。

| 原生入口 | 准备与范围 |
| --- | --- |
| `python3 tools/verify_p07.py --device emulator-5554 --out app/build/reports/p07`；P08替换为`verify_p08.py`与对应out | 先装产品及androidTest两APK；`--smoke`仅缩短路径；P07多根公共UiAutomation，不代表空间手柄／手势 |
| `python3 tools/verify_p09.py --device emulator-5554 --out app/build/reports/p09` | 仅产品APK，ROM公共query／act，无辅助服务；`--learning-only`／`--visual-only`分别核零线索学习／空间截图 |
| `python3 tools/verify_panel_layout.py --device emulator-5554 --out app/build/reports/panel-layout` | 两专题摘要、六个辅助窗口、长正文末页、逐点数据和自检反馈 |
| `python3 tools/verify_p10.py --device emulator-5554 --out app/build/reports/p10` | 开发模拟器，原生FOV截图、模型加载、离线声音、切章、静音与离开应用 |
| `python3 tools/verify_a00_t05.py --device emulator-5554 --out app/build/reports/a00-t05` | 仅当前产品APK，核真实可见owner、全部启用点与动作；不把hidden或契约代表项当全池通过 |

脚本仅用于受信任开发模拟器：先完整备份进度原件／摘要／不存在清单，结束核恢复原件、Wi-Fi与普通启动；副本留本机输出目录，不随Git／APK分发。P05为独立存储探针，P03旧实验台／P06单根脚本不代替当前课程验收。PNG保护只读原件，仅覆盖明显表面／标题丢失，不证明全部视觉质量。P13-T02的两项非阻断工具缺口见plan。

Spatial契约刷新用`python3 tools/spatial_contract.py`，再执行`pico-cli accessibility project-audit --project . --format json`。A00-T05静态0error／0排除；正式Stage与独立临时P03入口包分场景验收全部owner及动态点池，正式产品不提供验证台入口。TalkBack／真机命中仍未验收。CLI长任务可选，默认直接开发；Three.js迁移不用于本原生工程；在线SGS仅P10候选制作工具，未引入生成素材或运行时联网。

## 开发资料

深邃、安静、清楚的黑石中枢，以暖光和知识对象引导；解谜不锁课，原创／适用授权资源，电影文学仅氛围参考。

[设计](design.md)记录产品与体验；[技术栈](technology_stack.md)记录实现／版本；[计划](plan.md)记录P／A／T项与下一批；[历史](history.md)记录过程、验收及可逐字恢复的旧稿；[规则](AGENTS.md)约束开发与逐命令Git权限。[第三方告知](THIRD_PARTY_NOTICES.md)记录实际依赖／资源许可。
