# 维迹 / Dimensional Traces

**机器学习的几何之旅**

面向PICO OS6.2及更新版本的原生空间学习产品，用投影、PCA与显式非线性特征映射连接公式和数据关系，源于[PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/)。面向懂坐标／向量／基本函数的大学生，无需已有机器学习知识；提供精选直觉训练，不替代整门课程，不接受任意数据导入。

私有[仓库](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)，报名名“维迹空间团队”，单人开发、AI辅助。暂定产品名“维迹”。项目[MIT](LICENSE)，第三方遵循各自[许可告知](THIRD_PARTY_NOTICES.md)，仓库保持私有。

**当前P01–P09已完成：**黑石中枢、投影／PCA与特征映射两主专题、精确控件、自检、本机进度，已在PICO Emulator通过完整课程与存档恢复验收。P09档案／匹配、短结尾与自由浏览也已通过模拟器验收；P10最终美术音频、P11学习试用及P14真机尚未完成。暂无发布APK下载。

| 内容 | 当前可用／目标 |
| --- | --- |
| 投影／PCA | 8步主线＋2可选，4核心题＋零方差题；重叠、重构、指标、真实PCA、迁移 |
| 显式特征映射 | 6步主线＋1可选，4核心题；连续表示、分隔平面、原空间解析边界、迁移 |
| 距离／KNN、PCA分类反例 | P12待范围决定，当前不可用 |
| 叙事档案 | 两份带科幻悬念的可选记录、关系匹配／提示／直接查看、收集后短结尾；模拟器验收通过 |
| 视觉／声音 | 有黑石原生基线；最终美术与音频待P10 |

重点专题各10–15分钟是待试用目标；开发自动化走查耗时不代表学习时长或效果。

## 当前如何使用

启动进入中枢，选择任一可用专题或继续最近步骤；目录可自由跳转，无答对／解谜前置锁。打开讲解、控制、设置或专题数据窗口；预置、编号、滑块／步进和检查共用同一学习状态。观察与调参分别重置，不自动移动镜头。探索显示客观变化，主动检查才记答题；可重试、取提示／看解释，回顾保留帮助来源，不将看解释称独立完成。

投影同时显示原始实心点、空心重构、当前查看样本残差及二维记录板，区分8样本／4落点；数据窗可看均值、中心化、二维、重构与误差。真实PCA预览保留手动平面，返回手动后检查；精确与近似可接受有不同解释，零方差比例不适用。

映射同步显示三维抬升、原空间、平面与解析圆／退化边界、逐点目标和预测，t表示变换程度，非训练SVM。原空间负类方块／正类球，预测正类有浅外框；边界探针单独计，不加入样本总数。

中枢或专题内打开“中枢档案”，可按任意顺序把记录与用途对应，也可直接查看；两份附注收集后可读短结尾，已收集片段以紧凑阅读页重看，可重做对应，两级提示可循环查看。虚构档案与数学说明分开，解谜／查看不计数学自检正确，关闭后可继续课程，重置实验保留附注。

核心离线、无账号，进度在本机；启动回中枢，继续恢复各专题步骤／参数。重置当前实验保留其他进度，清空全部需确认。保存失败维持上次确认状态并提示重试，未来版本存档受保护停止写入，退出仍可无写入离开。卸载／清数据可能移除进度。减少动态与声音开关已保存，当前无自动动画／镜头或音频播放，关声音不隐藏文字。

原地／坐姿与自然输入为设计目标，实际佩戴、手势／指针／手柄、字号深度与头显性能仍待真机；模拟器通过不能替代这些验收。

## 开发版构建与运行

当前工具线：Node≥20、PICO CLI0.7.0、JDK21、Android SDK35／BuildTools35.0.0，仓库Wrapper8.13；Android Studio／PDC非必装。SDK6.2.8、Editor6.2.7、Emulator6.2.1已安装；详细路径、版本与官方无需NDA澄清见[技术栈](technology_stack.md)／[历史](history.md)。首次构建需联网取依赖。

在配置好的本机终端、仓库根目录执行：

```sh
./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug
python3 -m unittest discover -s tools -p 'test_*.py'
pico-cli emulator start --avd Dimensional_Traces_6_2 --version 6.2 --yes
pico-cli device list --format json
```

若尚无该AVD，先运行`pico-cli emulator create --avd Dimensional_Traces_6_2 --version 6.2 --yes`。确认实际设备ID，再将下例emulator-5554替换为所选目标：

```sh
pico-cli app install app/build/outputs/apk/debug/app-debug.apk --replace --device emulator-5554
pico-cli app stop com.lcy.spatiallearning --device emulator-5554
pico-cli app launch com.lcy.spatiallearning --device emulator-5554
```

体验结束用同一stop命令。stop→launch用于清理更新后旧任务状态。调试包0.1.0-dev、最低API35、arm64-v8a、本机debug签名；core纯Kotlin/JVM测试无需Android／头显。

当前主机回归为184项JVM＋40项Python通过，debug／androidTest构建及lint通过（有警告）。原生验收入口：`python3 tools/verify_p07.py --device emulator-5554 --out app/build/reports/p07`／`verify_p08.py`（对应out改p08），可加--smoke但仅缩短路径。先构建并安装两份APK；脚本只允许开发模拟器，以公共Android无障碍操作原生控件，结束核对恢复原进度、Wi-Fi与普通启动，完整原件／不存在清单保留在输出目录；测试APK不属产品分发。P05为独立存储探针，P03旧实验台与P06单根脚本不替代当前多窗口课程验收；具体限制见技术栈。

P09原生档案验收入口：`python3 tools/verify_p09.py --device emulator-5554 --out app/build/reports/p09`。只需安装当前产品APK，使用ROM公开控件／动作；同样先备份并在结束还原原进度、Wi-Fi与普通启动，不用测试APK；可加--visual-only／--learning-only分别验证空间截图与零线索学习。截图保护直接读取原PNG，不修改图片；其阈值仅覆盖明显面／标题缺失，不能代替内容及真机视觉验收。A00-T05已完成当前源码Spatial契约适配：静态审计0error／0排除；正式Stage与保留P03验证台分别实测全部owner及动态点池。当前模拟器的公开点选／平面小步动作可用，详细作用域见技术栈；TalkBack、头显辅助输入与空间命中仍待P14。

Spatial契约可用`python3 tools/spatial_contract.py`刷新，再运行`pico-cli accessibility project-audit --project . --format json`。当前产品原生回归：`python3 tools/verify_a00_t05.py --device emulator-5554 --out app/build/reports/a00-t05`，先安装当前产品APK；只用受信任模拟器及ROM公共接口，逐一核点池，不把代表项或hidden节点当全体通过。P03临时入口包与正式产品包分开记录，正式产品不提供验证台入口。

## CLI0.7／SDK6.2更新

2026-11-15 A00-T04升级CLI0.7.0、General0.2.0／Spatial0.7.0、SDK6.2.8与匹配工具，运行目标为PICO OS6.2或更新版本。已有课程、数学、进度schema2和离线无账号路线继续沿用；迁移后两个专题完整模拟器回归均通过，原进度、Wi-Fi与正常启动已恢复；无崩溃／新增ANR，真机仍待P14。详细证据见[history](history.md)。本机debug APK仍为0.1.0-dev，不是发布包。

CLI新增长任务编排是可选开发模式，本项目默认直接开发；Three.js迁移不用于当前原生工程；在线SGS生成仅作为P10候选，当前无生成素材／播放音频或在线功能加入应用。P09→P10后续顺序不变，完整视觉与真机目标继续保留。

## 产品方向与开发资料

深邃、安静、清楚的黑石中枢，以暖光和知识对象引导；少量档案揭示背景，解谜不锁课程。最终美术采用原创／适用授权资源，电影文学仅氛围参考，视觉与理解同等重要。

- [design.md](design.md)：用户、内容、体验与设计取舍。
- [technology_stack.md](technology_stack.md)：真实架构、工具、数学／状态规格和验证边界。
- [plan.md](plan.md)：全部P／A／T项、固定分支、验收与下一批。
- [history.md](history.md)：实际过程、结果、失败／修复与可追溯原始记录。
- [AGENTS.md](AGENTS.md)：单人AI辅助开发规则；每P项一个、每A项-T项各一个固定分支，修订复用。
