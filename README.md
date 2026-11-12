# 维迹 / Dimensional Traces

**机器学习的几何之旅**

维迹（Dimensional Traces，暂定名）是面向 PICO OS 6 的空间学习产品，围绕投影、PCA 和非线性特征映射，让初学者观察、操作并理解公式背后的数据关系。项目源于 [PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/) 的 Spatial 空间应用创作赛道。

私有仓库：[PICO-Space-Dimensional-Traces](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)。报名名：**维迹空间团队**；单人开发、AI辅助。

**当前状态：P07投影／PCA专题已完成原生对照、四道主线自检和模拟器完整验收；中枢、续学和本机进度沿用P06。P08映射、原空间解析边界和四道自检也已完成模拟器整体验收；最终美术及真机验收仍待后续P项。**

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

上述是正式产品的目标流程，当前调试APK已提供中枢与投影／PCA原生专题；映射提供连续抬升、原空间边界、逐点对照与自检，并通过模拟器整段验收。PICO Emulator 用于开发期运行验证，不代表真机输入、舒适度和性能已通过测试。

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

启动于原生黑石中枢，可直接进入投影或特征映射，并继续各自最近步骤。通过目录任意跳转，独立打开讲解与控制窗口。编号选择、预置、滑块／步进和自检均消费同一学习状态；观察和实验参数分别重置，不自动移动镜头。

投影专题包含原始实心点、空心重构、当前查看样本的残差与独立二维记录板；8个样本形成4个落点时会明确计数。可打开投影数据窗口检查均值、中心化、二维坐标、重构与残差。PCA参考来自当前数据的真实计算，往返查看保留手动平面；参考模式不能替你完成手动题设，查看算法参考会记录为参考解释。主线四题区分精确正确、容差内近似可接受与尚需调整，回顾保留提示／解释使用情况；另有零方差解释。

设置支持减少动态与独立声音开关，当前无自动动画／镜头，音频内容尚未开放；关闭声音不隐藏文字。重置当前实验不清其他进度；清空全部另需确认。未知存档版本停止写入，保存失败提示重试，不把未确认操作发布为已保存。

P07开发验收入口为`python3 tools/verify_p07.py --device emulator-5554 --out app/build/reports/p07`，可加`--smoke`核对入口、样本切换、数据窗口和PCA窗口关闭。先构建`:app:assembleDebug :app:assembleDebugAndroidTest`并在开发模拟器安装两份APK。脚本通过Android公共无障碍动作操作真实原生控件，另核对界面与保存，结束还原原进度与Wi-Fi；全部原件及不存在清单保留在输出目录。空间指针／手柄不由此通过，测试APK不属于产品分发包；完整环境和运行边界见技术栈。

P03脚本是历史实验台入口；P05存储探针仍可独立运行。P06旧单根脚本不证明P07多附件图层定向输入。P08开发验收入口为`python3 tools/verify_p08.py --device emulator-5554 --out app/build/reports/p08`，同样需要当前两份APK并自动恢复原件；P09档案／解谜及P10最终美术仍未交付。10–15分钟为学习体验目标，开发自动化走查耗时不等于学习时长，理解效果留P11试用；模拟器不证明真实手势、佩戴或头显性能。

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
