# 维迹 / Dimensional Traces

**机器学习的几何之旅**

维迹（Dimensional Traces，暂定名）是面向 PICO OS 6 的空间学习产品，围绕投影、PCA 和非线性特征映射，让初学者观察、操作并理解公式背后的数据关系。项目源于 [PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/) 的 Spatial 空间应用创作赛道。

GitHub 仓库：[PICO-Space-Dimensional-Traces](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)，当前保持私有。

参赛开发者／团队名称：**维迹空间团队**。项目按独立开发、AI辅助执行推进。

**当前状态：P02工程闭环已完成。开发版可在Emulator6.1.0启动原生空间提示面板，课程内容与最终视觉仍在开发，真机尚未测试。**

## 适合谁

正在学习第一门机器学习课程，理解坐标、向量和基本函数，希望把公式与数据空间联系起来的大学生。没有机器学习基础也可以进入专题，产品将提供必要讲解。

它提供精选主题的空间直觉训练，不替代整门课程，也不提供任意数据集分析。

## 可以学到什么

| 专题 | 你将探索的问题 | 首版定位 |
| --- | --- | --- |
| 投影与 PCA | 压成二维时丢掉了什么？怎样选择保留方差的方向？ | 重点专题 |
| 非线性特征映射 | 换一种表示，原本分不开的数据为何可能被平面分开？ | 重点专题 |
| 距离与 KNN | 谁影响了预测？特征尺度为何改变邻居？ | 较短入门 |
| PCA 与分类取舍 | 保留更多方差，为什么不一定更容易分类？ | 可选进阶 |

每个重点专题预计约 10–15 分钟，随后可以继续自由探索。具体内容以实际交付版本为准。

## 一个可以探索的知识世界

你以探索者身份进入黑石中枢，在少量暖光指引下选择专题。关键概念通过数据和空间的变化展开；档案片段逐渐揭示背景。

- 讲解、演示、操作与解释相互对应。
- 直接操作空间对象，也可以使用精确控件。
- 主动检查练习结果，获取提示、重试或查看解释。
- 解谜不锁住课程，可以自由进入任何已交付专题。
- 原地或坐着即可完成核心任务，支持减少动态效果。

视觉追求深邃、安静和清晰：黑石与空间具有可辨认的轮廓，知识对象和文字始终可读。电影与文学提供氛围参考，正式美术采用原创或适用授权资源。

## 如何使用

正式版本发布后，将提供兼容 PICO OS 6 设备可安装的 APK 及具体安装说明。预期流程是：

1. 启动应用，进入中枢，选择投影或特征映射专题。
2. 阅读必要概念，按照演示调整对象与参数。
3. 主动检查练习，按提示再次尝试；也可以直接探索其他专题。
4. 自愿收集线索、查看档案；退出后在下次启动时继续。

核心学习无需网络或账号，进度保存在本机。重新安装或清除应用数据可能移除本地进度；最终恢复行为以交付版本说明为准。

上述是正式产品的目标流程，当前调试APK只显示工程验证入口。PICO Emulator 用于开发期运行验证，不代表真机输入、舒适度和性能已通过测试。

## 开发版构建与启动

环境：Node.js≥20、PICO CLI0.6.1、JDK21、Android SDK35及Build Tools35.0.0；Gradle8.13由仓库Wrapper提供。Android Studio／PDC不是当前CLI路线的必装项。具体已验证版本和路径见[技术栈](technology_stack.md)。PICO官方已澄清公开工具链无需另签NDA，来源见[历史记录](history.md)。

在已按官方路线配置好工具的本机终端，从仓库根目录执行：

```sh
./gradlew :app:assembleDebug :app:lintDebug
pico-cli emulator start --avd Dimensional_Traces_6_1 --bundle-version 6.1.0 --source cn --yes
pico-cli device list --format json
```

首次使用、尚无该AVD时，先执行 `pico-cli emulator create --avd Dimensional_Traces_6_1 --bundle-version 6.1.0 --source cn --yes`。从设备列表确认目标ID后安装、启动；将下例 `emulator-5554` 替换为实际ID：

```sh
pico-cli app install app/build/outputs/apk/debug/app-debug.apk --replace --device emulator-5554
pico-cli app stop com.lcy.spatiallearning --device emulator-5554
pico-cli app launch com.lcy.spatiallearning --device emulator-5554
```

结束体验时执行 `pico-cli app stop com.lcy.spatiallearning --device emulator-5554`。

开发版versionName为 `0.1.0-dev`，最低Android API35，使用本机debug签名；不提供发布下载链接。初次构建需要联网取得依赖。当前不要求建立core模块或运行尚不存在的课程测试；数学模块在对应任务加入。第三方组件与包内告知见[THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。

## 产品效果

2026-11-10在PICO Emulator6.1.0实测：原生Stage中的“维迹 / Dimensional Traces”面板可见，安装、启动、停止和重启通过，观察期间crash缓冲区未报告启动崩溃。该结果只验证工程启动；黑石、点云、课程、习题及学习效果尚未实现或验收。

## 面向开发者

计划采用 Kotlin、Compose／SpatialUI 和 PICO Spatial SDK，生成原生 APK。数学计算与呈现分离，内容与进度本地处理。

- [产品设计](design.md)：用户、内容、世界与交互。
- [技术栈](technology_stack.md)：架构、工具和版本状态。
- [开发计划](plan.md)：P项、T项、下一批待办和验收标准。
- [第三方告知](THIRD_PARTY_NOTICES.md)：依赖与资源来源及许可。

开发分支约定：每个P项只使用一个固定分支，其全部T项和后续修订都在该分支继续；每个A项下的每个T项各用一个固定分支，修订也继续原分支。不为修订另开分支，当前分支映射见开发计划。

官方Stage模板和构建配置已入库，本机模拟器启动闭环已验证。重装开发APK后先停止应用再启动，可避免本轮遇到的更新后旧任务状态；具体构建及运行命令见上文。

## 项目与许可状态

项目采用 [MIT License](LICENSE)，仓库当前保持私有。第三方项目保留各自许可，实际使用情况以 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) 为准。
