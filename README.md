# 维迹 / Dimensional Traces

**机器学习的几何之旅**

维迹（Dimensional Traces，暂定名）是面向 PICO OS 6 的空间学习产品，围绕投影、PCA 和非线性特征映射，让初学者观察、操作并理解公式背后的数据关系。项目源于 [PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/) 的 Spatial 空间应用创作赛道。

私有仓库：[PICO-Space-Dimensional-Traces](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)。报名名：**维迹空间团队**；单人开发、AI辅助。

**当前状态：P05两主专题内容、学习状态与本地存档已实现。原生界面仍为P03实验台，增加离线加载／异常提示；课程大厅、专题可视化和最终美术尚未交付，真机未测试。**

## 适合谁

正在学习第一门机器学习课程，理解坐标、向量和基本函数，希望把公式与数据空间联系起来的大学生。没有机器学习基础也可进入专题，产品将提供必要讲解。

它提供精选主题的空间直觉训练，不替代整门课程，也不提供任意数据集分析。

## 可学到什么

| 专题 | 你将探索的问题 | 首版定位 |
| --- | --- | --- |
| 投影与 PCA | 压成二维时丢掉了什么？怎样选择保留方差的方向？ | 重点专题 |
| 非线性特征映射 | 换一种表示，原本分不开的数据为何可能被平面分开？ | 重点专题 |
| 距离与 KNN | 谁影响了预测？特征尺度为何改变邻居？ | 较短入门 |
| PCA 与分类取舍 | 保留更多方差，为什么不一定更容易分类？ | 可选进阶 |

每个重点专题预计约 10–15 分钟，随后可继续自由探索。具体内容以实际交付版本为准。

## 一个可探索的知识世界

你以探索者身份进入黑石中枢，在少量暖光指引下选择专题。关键概念通过数据和空间的变化展开；档案片段逐渐揭示背景。

- 讲解、演示、操作与解释相互对应。
- 直接操作空间对象，也可使用精确控件。
- 主动检查练习结果，获取提示、重试或查看解释。
- 解谜不锁住课程，可自由进入任何已交付专题。
- 原地或坐着即可完成核心任务，支持减少动态效果。

视觉追求深邃、安静和清晰：黑石与空间具有可辨认的轮廓，知识对象和文字始终可读。电影与文学提供氛围参考，正式美术采用原创或适用授权资源。

## 如何使用

正式版本发布后，将提供兼容 PICO OS 6 设备可安装的 APK 及具体安装说明。预期流程是：

1. 启动应用，进入中枢，选择投影或特征映射专题。
2. 阅读必要概念，按照演示调整对象与参数。
3. 主动检查练习，按提示再次尝试；也可直接探索其他专题。
4. 自愿收集线索、查看档案；退出后在下次启动时继续。

核心学习无需网络或账号，进度保存在本机。重新安装或清除应用数据可能移除本地进度；最终恢复行为以交付版本说明为准。

上述是正式产品的目标流程，当前调试APK提供原生空间实验台。PICO Emulator 用于开发期运行验证，不代表真机输入、舒适度和性能已通过测试。

## 开发版构建与启动

环境：Node.js≥20、PICO CLI0.6.1、JDK21、Android SDK35及Build Tools35.0.0；Gradle8.13由仓库Wrapper提供。Android Studio／PDC不是当前CLI路线的必装项。具体已验证版本和路径见[技术栈](technology_stack.md)。PICO官方已澄清公开工具链无需另签NDA，来源见[历史记录](history.md)。

在已按官方路线配置好工具的本机终端，从仓库根目录执行：

```sh
./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:lintDebug
pico-cli emulator start --avd Dimensional_Traces_6_1 --bundle-version 6.1.0 --source cn --yes
pico-cli device list --format json
```

首次使用、无该AVD时，先执行 `pico-cli emulator create --avd Dimensional_Traces_6_1 --bundle-version 6.1.0 --source cn --yes`。从设备列表确认目标ID后安装、启动；将下例 `emulator-5554` 替换为实际ID：

```sh
pico-cli app install app/build/outputs/apk/debug/app-debug.apk --replace --device emulator-5554
pico-cli app stop com.lcy.spatiallearning --device emulator-5554
pico-cli app launch com.lcy.spatiallearning --device emulator-5554
```

结束体验时执行 `pico-cli app stop com.lcy.spatiallearning --device emulator-5554`。

开发版versionName为 `0.1.0-dev`，最低Android API35，使用本机debug签名；不提供发布下载链接。初次构建需联网取得依赖。core是独立Kotlin/JVM模块，提供投影、PCA、特征映射及练习判定，测试不依赖Android或头显。P05的内容、状态、存档测试已接入同一命令。第三方组件与包内告知见[THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。

## 产品效果

2026-11-10在PICO Emulator6.1.0中核对原生黑石轮廓、暖色标记、真实球体点云与双面透明平面。实验台可切换点数，通过滑块和5°步进调整平面，分别重置平面和观察方向，并打开／关闭说明与控制窗口。窗口重开保留本进程参数，退出进程后恢复初始值；验证台参数不作为课程进度保存；P05学习存档服务已接入应用，课程操作将在P06–P08接入。

当前实验台只验证空间呈现与操作通路，尚未显示core已经实现的二维投影、方差或PCA结果。点选样本／拖动平面是已接入的增强操作，真实手柄／手势、佩戴与性能仍待真机；所有核心调整均有基础控件通路。减少动态开关已接入，当前版本本身无自动动画或镜头移动。

本机模拟器集成检查：`python3 tools/verify_p03.py --device emulator-5554 --out app/build/reports/p03`。它依据实际原生节点和镜像支持的`--layerid`定向输入验证面板，不模拟空间手势；输出真实截图、内存记录和验证JSON。该入口只用于已配置好的开发模拟器。

P04数学计算已通过解析案例、独立NumPy参考及边界测试。P05已打包投影10步、映射7步（含可选档案）、9题与原创精选数据；学习动作支持自由进入、主动检查、提示／解释、点对选择和继续探索。资源和服务已就绪，尚不能从当前界面进入课程。

存档包含最近步骤、参数、帮助／答题记录、线索与设置，重开使用默认观察；保存失败不发布成功状态，损坏会保留异常原件，未知版本停止写入。PICO Emulator上已验证Wi-Fi关闭、强停重开、半写入恢复及异常保护；不代表真机或教学体验验收。开发者可构建并安装androidTest APK后运行`tools/verify_p05.py`复现，详见技术栈第6.4节。

## 面向开发者

采用 Kotlin、Compose／SpatialUI 和 PICO Spatial SDK，生成原生 APK。数学计算与呈现分离，内容与进度本地处理。

- [产品设计](design.md)：用户、内容、世界与交互。
- [技术栈](technology_stack.md)：架构、工具和版本状态。
- [开发计划](plan.md)：P项、T项、下一批待办和验收标准。
- [第三方告知](THIRD_PARTY_NOTICES.md)：依赖与资源来源及许可。

分支：每P项一个、每A项-T项各一个，修订复用；映射见开发计划。

Stage工程与P03原生实验台已有模拟器验证；安装后的stop→launch顺序用于清理更新后旧任务状态。

## 项目与许可状态

项目采用 [MIT License](LICENSE)，仓库当前保持私有。第三方项目保留各自许可，实际使用情况以 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) 为准。
