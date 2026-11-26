# Third-Party Notices

2026-11-26。项目源码采用[MIT](LICENSE)，Copyright (c) 2026 lcy0121。第三方组件保留各自的许可与声明。

## 1. 当前范围与原文

原生工程改编自Stage templates 6.1.0，运行时SDK 6.2.8。debug与release各95个唯一外部物理artifact，BOM仅提供版本约束。A00-T04升级11个PICO组件，其余84个坐标和摘要沿用。11月23日复核见[历史](history.md)。

[包内清单](app/src/main/assets/legal/dependencies.json)逐项列出坐标、变体、SHA-256、POM许可及内嵌声明来源。66条内嵌声明按内容归为[两份全文](app/src/main/assets/legal/notices/)，与[项目MIT](app/src/main/assets/legal/project-license.txt)、[PICO工具原许可](app/src/main/assets/legal/pico-spatial-tools-license.txt)一同打包。

## 2. 随 APK 分发的直接依赖

| 依赖 | 本次实际版本 | 许可／来源与用途 |
| --- | --- | --- |
| `com.pico.spatial:bom` | 6.2.8（平台约束，不是二进制） | [PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，通过官方Volcengine Maven仓库解析 |
| `com.pico.spatial.core:core`；`com.pico.spatial.ui:platform`／`foundation`／`design`；`com.pico.spatial.sense:sense`；`com.pico.spatial.tracking:tracking` | 6.2.8 | PICO Immersive Pte. Ltd.及关联方；SDK／SpatialUI／输入运行时，不能视为项目MIT代码 |
| `androidx.core:core-ktx` | 请求1.13.0，实际1.16.0 | Apache-2.0；AndroidX／Google Maven |
| `androidx.annotation:annotation` | 请求1.7.0，实际JVM组件1.9.1 | Apache-2.0；AndroidX／Google Maven |
| `androidx.appcompat:appcompat` | 1.6.1 | Apache-2.0；AndroidX／Google Maven |
| Compose UI tooling／preview | 1.10.4 Android组件 | Apache-2.0；官方模板引入，当前debug／release解析均包含tooling，不声称发布包已精简 |
| `org.jetbrains.kotlinx:kotlinx-serialization-json` | 1.7.3（JVM实际组件json-jvm） | Apache-2.0；JetBrains／Maven Central，P05本地JSON解析；POM许可已核对，JAR无额外内嵌notice |
| `org.jetbrains.kotlinx:kotlinx-coroutines-core` | 1.9.0（复用原有JVM运行时） | Apache-2.0；JetBrains／Maven Central，P05事务与StateFlow |
| Kotlin标准库 | 2.1.20 | Apache-2.0；JetBrains／Maven Central，由Kotlin插件引入 |

## 3. 随 APK 分发的传递依赖

上述JSON逐项登记直接和传递组件。主要传递系列包括AndroidX Activity1.10.1、Compose1.10.4、Lifecycle2.10.0、SavedState1.4.0、Fragment1.8.9、Window1.5.0，以及Kotlin协程1.9.0／序列化1.7.3、JetBrains annotations23.0.0、JSpecify1.0.0、Guava ListenableFuture1.0。

许可来源已核对实际缓存POM和AAR／JAR内文本。Guava ListenableFuture1.0从父POM `guava-parent:26.0-android`继承Apache-2.0；不能因子POM没列许可证就标记未知或无许可。PICO的4个Compose衍生组件 `com.pico.spatial.ui.foundation:foundation-android:2.1.2` 与 `com.pico.spatial.ui:ui-android`／`ui-graphics-android`／`ui-text-android:2.1.2` 的POM列Apache-2.0，AAR内还附PICO专有声明，原文均保留，不能只登记Apache。其余7个PICO6.2.8运行时组件按SDK条款登记，不从空POM许可推断为MIT。

原始PICO声明仍含旧NDA文字，包括部分AAR内部文本；2026-11-10官方针对原话题明确CLI、Spatial SDK及工具链已正式外发、无需签NDA，并确认文字未删除，A00-T03已关闭。原始文本及[官方答复来源](history.md)同时保留；这不改写其他SDK条款或授予所有独立素材的任意分发权。发布前继续按P15复核最终APK依赖及各原生组件的完整告知。

## 4. 仅开发／构建工具

| 工具 | 版本／来源／许可与保留位置 |
| --- | --- |
| PICO CLI | 0.7.0，官方npm包；PICO Immersive Pte. Ltd.，LICENSE引用[PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，ThirdPartyNoticeText.txt随本机包保留 |
| Editor／Emulator／知识与模板 | 当前6.2.7／6.2.1／agent-vault6.2.1；工程原模板6.1.0，旧6.1工具保留；官方流程；package.xml的pico-spatial-tools-license有旧NDA字样，按第3节具体官方澄清处理，不推定用户签过协议，不改上游原文 |
| PICO Agent插件 | 项目级spatial0.7.0／用户级general0.2.0，来自[PICO-Intelligent-Plugins](https://github.com/Pico-Developer/PICO-Intelligent-Plugins)，按各文件许可；公共插件许可不扩展至工具下载包。当前General7条Codex hook注册来自host-assets/codex/hooks/hooks.json，Spatial不再单独注册；旧5＋1为历史状态，非APK／Git hooks，注册不表示获批或行为审计通过 |
| OpenJDK | Homebrew21.0.13（实际build21.0.13.0.3），发行包GPLv2 with Classpath Exception等原告知随本机保留，不扩展至应用代码 |
| Google Android SDK | cmdtools23.0（Android CLI1.1.16717390）、platform-tools37.0.1、API35r2、Sources35r1、BuildTools35.0.0；[官方目录](https://dl.google.com/android/repository/repository2-1.xml)，~/Library/Android/sdk，适用[SDK许可](https://developer.android.com/studio/terms)与各包NOTICE；licenses/android-sdk-license由官方流程保存，不打入APK |
| Gradle／Kotlin | Wrapper8.13，本机官方发行生成；脚本Apache-2.0头保留，发行LICENSE／NOTICE留本机。Kotlin JVM／Android插件2.1.20，构建工具不等于应用运行时 |
| Graphify | uv安装0.6.2，实际METADATA为MIT；用户uv tools目录，仅知识查询 |
| 飞书CLI／技能 | [@larksuite/cli1.0.99](https://www.npmjs.com/package/@larksuite/cli/v/1.0.99)，[larksuite/cli](https://github.com/larksuite/cli)，MIT，Copyright (c) 2026 Lark Technologies Pte. Ltd.；全文/opt/homebrew/lib/node_modules/@larksuite/cli/LICENSE。lark-shared1.1.0／lark-im1.0.0固定提交8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，各补同提交MIT；2026-11-10安装并只读验证指定话题，未引入聊天／媒体为产品资源 |
| JVM测试 | junit:junit:4.13.2（实际POM EPL-1.0）、传递org.hamcrest:hamcrest-core:1.3（BSD），仅testImplementation，不进产品APK |
| 独立数学参考 | 本机NumPy2.5.3，License-Expression为BSD-3-Clause AND 0BSD AND MIT AND Zlib AND CC0-1.0，原文／原生组件告知留本机；[eigh文档](https://numpy.org/doc/stable/reference/generated/numpy.linalg.eigh.html)。仅开发生成原创TSV，不复制NumPy源码或打包Python |

托管工具CN APS 0.1.7、Auth 0.1.21、Release 0.1.10、SGS 0.1.13位于 `~/.pico/bin` 及CLI管理目录，随原包保留LICENSE／NOTICE和CLI的ThirdPartyNoticeText.txt。安装记录仅覆盖版本探测。Unity CLI 1.0.0由setup报告安装，随后未找到入口。这些开发工具及其npm依赖均不随APK分发。

## 5. 改编代码与阅读参考

改编自[官方Stage 6.1.0模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)，适用PICO版权及SDK条款。保留SpatialApplication／LaunchActivity／DefaultStage入口，调整包名、名称与版本，替换示例模型、PNG、图标和占位测试。A00-T04迁移SDK沿用原模板来源。Welcome Space、SpatialUI Samples及Three.js示例未进入产品。

core投影、3×3 Jacobi PCA、映射、判定与参考TSV为项目原创。[Anderson报告](https://library.eecs.utk.edu/files/ut-cs-00-454.pdf)仅作数学背景；NumPy用于开发机生成数据。存档使用Android AtomicFile，未引入DataStore。

应用的内容、状态、场景、档案、语义绑定和公开动作适配为原创，调用PICO与Android公开API。P07HierarchyProbe仅在测试APK中使用Android UiAutomation；PanelSurfaceProbe只在主机用JDK ImageIO读图。Gradle Wrapper 8.13脚本保留原Apache许可头，JAR由官方发行生成。

## 6. 资源与候选

项目原创并按MIT分发的资源包括[四份课程JSON](app/src/main/assets/content/)、确定性枚举数据、中文文案、两份档案、两套配对及结尾。外部字体、课程数据和录音均未引入。

同伴的 `Dimensional-Traces-P10-Art` 首稿以Python、NumPy、Pillow和CairoSVG生成。当前保留原创矢量启动图标与六个由SVG转制的操作图标。来源包、首稿摘要及投影虚线转换见[原始清单](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/THIRD_PARTY_NOTICES.md#L64-L70)。

十一份[原创Blender源文件](art/p10/)对应十一件[随包GLB](app/src/main/assets/models/)：站体、黑石、底座、控制台、观察腔、坐标仪、三件入口标记、光圈短牌和双轴坐标铭牌。站体替换首稿megastructure，几何、星野、刻尺、金属／粗糙度和底色贴图均为原创，纹理内嵌。项目以MIT分发模型。工具为Blender 5.3.0及随附glTF导出器，[项目脚本](tools/export_p10_blender.py)负责导出；本机应用包在 `Contents/Resources/text/` 附copyright及各许可全文。界面使用PICO OS系统字体，APK无字体文件。

新增assets/audio下station.m4a（合成机械环境声）、signal.m4a（短反馈）及17份以课程步骤ID命名的CMN中文讲解，原文来自项目原创lessons.json。tools/generate_station_audio.py在开发机使用[eSpeak NG](https://github.com/espeak-ng/espeak-ng)、[espeakng-loader 0.2.4](https://pypi.org/project/espeakng-loader/0.2.4/)与FFmpeg AAC编码；APK仅含生成音频。项目按MIT分发自有文本与音频，[eSpeak作者关于合成输出权利的说明](https://sourceforge.net/p/espeak/discussion/538920/thread/c6944a60/)区分文本／音频权利与引擎本身GPL许可。本次未使用外部音效库、在线语音或生成服务。

Tripo赛事公告与SGS是候选资源通路。2026-11-09转录的“每队5000积分／约200模型”及[教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink)未形成到账、使用或分发记录。二者的额度和条件分别核实。

## 7. 登记与发布核对

正式条目须含：名称／坐标、固定版本／提交／摘要、类别（APK直接／传递、仅开发、改编代码、资源）、来源与取得日期、许可与原版权、证据文件／URL、用途／路径、修改、是否随APK、须保留署名／NOTICE／全文、实际告知位置、核对日期／状态。自制数据另记种子或枚举方法；生成资源另记工具、输入授权、任务／提示词、原件摘要和修改。

依赖或素材变更时同步本文件与包内映射。P15以最终release APK复核闭包、原生库、素材路径和须附全文；未知许可保持待核。历次实际核对见[历史](history.md)。
