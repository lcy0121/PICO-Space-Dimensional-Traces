# Third-Party Notices

2026-11-27。项目源码采用[MIT](LICENSE)，Copyright (c) 2026 lcy0121。第三方组件适用各自许可与声明。

## 1. 当前范围与原文

Stage模板6.1.0，运行时SDK 6.2.8。debug／release各95个唯一外部制品，A00-T04升级11个PICO组件，其余84个坐标与摘要沿用。[核对记录](history.md)

[包内清单](app/src/main/assets/legal/dependencies.json)列坐标、变体、SHA-256、POM许可和声明来源。66条内嵌声明归为[两份全文](app/src/main/assets/legal/notices/)，随包另附[项目MIT](app/src/main/assets/legal/project-license.txt)和[PICO工具许可](app/src/main/assets/legal/pico-spatial-tools-license.txt)。

## 2. 随 APK 分发的直接依赖

| 依赖 | 本次实际版本 | 许可／来源与用途 |
| --- | --- | --- |
| `com.pico.spatial:bom` | 6.2.8（平台约束，不是二进制） | [PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，通过官方Volcengine Maven仓库解析 |
| `com.pico.spatial.core:core`；`com.pico.spatial.ui:platform`／`foundation`／`design`；`com.pico.spatial.sense:sense`；`com.pico.spatial.tracking:tracking` | 6.2.8 | PICO Immersive Pte. Ltd.及关联方；SDK／SpatialUI／输入运行时，适用SDK条款 |
| `androidx.core:core-ktx` | 请求1.13.0，实际1.16.0 | Apache-2.0；AndroidX／Google Maven |
| `androidx.annotation:annotation` | 请求1.7.0，实际JVM组件1.9.1 | Apache-2.0；AndroidX／Google Maven |
| `androidx.appcompat:appcompat` | 1.6.1 | Apache-2.0；AndroidX／Google Maven |
| Compose UI tooling／preview | 1.10.4 Android组件 | Apache-2.0；模板将tooling列为implementation、preview列为debugImplementation。实际两种运行时均解析到两者 |
| `org.jetbrains.kotlinx:kotlinx-serialization-json` | 1.7.3（JVM实际组件json-jvm） | Apache-2.0；JetBrains／Maven Central，P05本地JSON解析；POM许可已核对，JAR无额外内嵌notice |
| `org.jetbrains.kotlinx:kotlinx-coroutines-core` | 1.9.0（复用原有JVM运行时） | Apache-2.0；JetBrains／Maven Central，P05事务与StateFlow |
| Kotlin标准库 | 2.1.20 | Apache-2.0；JetBrains／Maven Central，由Kotlin插件引入 |

## 3. 随 APK 分发的传递依赖

主要传递依赖有 AndroidX Activity 1.10.1、Compose 1.10.4、Lifecycle 2.10.0、SavedState 1.4.0、Fragment 1.8.9、Window 1.5.0，Kotlin协程1.9.0／序列化1.7.3，JetBrains annotations 23.0.0、JSpecify 1.0.0、Guava ListenableFuture 1.0。逐项许可见包内清单。

许可按缓存POM和AAR／JAR原文核对。Guava继承自父POM `guava-parent:26.0-android` 的Apache-2.0。PICO衍生的 `com.pico.spatial.ui.foundation:foundation-android` 及 `com.pico.spatial.ui:{ui-android,ui-graphics-android,ui-text-android}` 均为2.1.2，POM列Apache-2.0，AAR另附PICO专有声明，两者均保留。其余7个PICO 6.2.8组件按SDK条款登记。

RC1 的 ARM64 原生库仅有 `libandroidx.graphics.path.so`，来自 AndroidX Graphics Path 1.0.1，逐字节对应 AAR 内 `jni/arm64-v8a/` 成员。Copyright 2006、2013、2017、2022 The Android Open Source Project，Apache-2.0。包内 `assets/legal/dependencies.json` 的 `nativeLibraries` 记录来源、SHA-256 和许可全文位置。[1.0.1 发布源码](https://android.googlesource.com/platform/frameworks/support/+/8a05a22af450d589ef911d772a001a49dcb05b71/graphics/graphics-path/src/main/cpp/) · [资源署名](app/src/main/assets/legal/resources.txt)

工具包保留旧NDA原文。2026-11-10官方确认本项目版本的CLI、Spatial SDK及工具链正式外发、无需签NDA，A00-T03关闭。独立素材按各自许可。[答复记录](history.md)

## 4. 仅开发／构建工具

| 工具 | 版本／来源／许可与保留位置 |
| --- | --- |
| PICO CLI | 0.7.0，官方npm包；PICO Immersive Pte. Ltd.，LICENSE引用[PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，ThirdPartyNoticeText.txt随本机包保留 |
| Editor／Emulator／知识与模板 | 当前6.2.7／6.2.1／agent-vault6.2.1；工程原模板6.1.0，旧6.1工具保留；官方package.xml保留pico-spatial-tools-license旧NDA原文，采用版本适用第3节澄清 |
| PICO Agent插件 | 项目级spatial0.7.0／用户级general0.2.0，来自[PICO-Intelligent-Plugins](https://github.com/Pico-Developer/PICO-Intelligent-Plugins)，按各文件许可；公共插件许可不扩展至工具下载包。General在host-assets/codex/hooks/hooks.json注册7条Codex hook，Spatial无独立注册（旧配置5＋1）。这些是开发端注册记录；权限批准与行为审计另验 |
| OpenJDK | Homebrew21.0.13（实际build21.0.13.0.3），发行包GPLv2 with Classpath Exception等原告知随本机保留，不扩展至应用代码 |
| Google Android SDK | cmdtools23.0（Android CLI1.1.16717390）、platform-tools37.0.1、API35r2、Sources35r1、BuildTools35.0.0；[官方目录](https://dl.google.com/android/repository/repository2-1.xml)，~/Library/Android/sdk，适用[SDK许可](https://developer.android.com/studio/terms)与各包NOTICE；licenses/android-sdk-license由官方流程保存，不打入APK |
| Gradle／Kotlin | Wrapper 8.13脚本和JAR由官方发行生成；脚本保留Apache-2.0头，发行LICENSE／NOTICE留本机。Kotlin JVM／Android插件2.1.20，构建工具不等于应用运行时 |
| Graphify | uv安装0.6.2，实际METADATA为MIT；用户uv tools目录，仅知识查询 |
| 飞书CLI／技能 | [@larksuite/cli1.0.99](https://www.npmjs.com/package/@larksuite/cli/v/1.0.99)，[larksuite/cli](https://github.com/larksuite/cli)，MIT，Copyright (c) 2026 Lark Technologies Pte. Ltd.；全文/opt/homebrew/lib/node_modules/@larksuite/cli/LICENSE。lark-shared1.1.0／lark-im1.0.0固定提交8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，各补同提交MIT；2026-11-10安装并只读验证指定话题，未引入聊天／媒体为产品资源 |
| JVM测试 | junit:junit:4.13.2（实际POM EPL-1.0）、传递org.hamcrest:hamcrest-core:1.3（BSD），仅testImplementation，不进产品APK |
| 独立数学参考 | 本机NumPy2.5.3，License-Expression为BSD-3-Clause AND 0BSD AND MIT AND Zlib AND CC0-1.0，原文／原生组件告知留本机；[eigh文档](https://numpy.org/doc/stable/reference/generated/numpy.linalg.eigh.html)。仅开发生成原创TSV，不复制NumPy源码或打包Python |

CN APS 0.1.7、Auth 0.1.21、Release 0.1.10、SGS 0.1.13保存在 `~/.pico/bin` 及CLI管理目录，原包保留LICENSE／NOTICE和CLI的ThirdPartyNoticeText.txt，仅验过版本。setup报告安装Unity CLI 1.0.0，随后未找到入口。以上工具及npm依赖仅用于开发。

## 5. 改编代码与阅读参考

工程改编自[官方Stage 6.1.0模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)，沿用PICO版权及SDK条款。保留SpatialApplication／LaunchActivity／DefaultStage，改包名、名称、版本，替换示例模型、PNG、图标、占位测试。A00-T04升级SDK沿用模板来源。Welcome Space、SpatialUI Samples与Three.js仅供阅读。

投影、3×3 Jacobi PCA、显式映射、KNN、判题与参考TSV为项目原创。NumPy仅生成测试数据，[Anderson报告](https://library.eecs.utk.edu/files/ut-cs-00-454.pdf)为数学参考。原创内容、状态、场景、档案、语义及动作使用公开API。存档用Android AtomicFile，无DataStore依赖。测试APK内P07HierarchyProbe调用UiAutomation，主机PanelSurfaceProbe用JDK ImageIO读图。

## 6. 资源与候选

[四份原创课程JSON](app/src/main/assets/content/)含确定性数据、中文讲解、双档案配对及结尾，按MIT分发。

同伴用Python、NumPy、Pillow、CairoSVG制作 `Dimensional-Traces-P10-Art` 首稿。保留矢量启动图标、六个SVG转制操作图标；P12另绘近邻图标 `ic_distance.xml`。[来源包、首稿摘要及虚线转换](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/THIRD_PARTY_NOTICES.md#L64-L70)

[十一份Blender源](art/p10/)对应[十一件GLB](app/src/main/assets/models/)：站体、黑石、底座、控制台、观察腔、坐标仪、三件中枢标记、光圈短牌、双轴读数牌。站体替换首稿megastructure。原创几何、星野、刻尺与内嵌底色／金属粗糙度贴图按MIT分发。Blender 5.3.0及glTF导出器的版权许可在应用包 `Contents/Resources/text/`。[导出脚本](tools/export_p10_blender.py)

界面用PICO OS系统字体，APK不含字体文件。

P16 参赛美术候选单独保存在 `art/p16/`。A–F 采用项目原创插画、课程数据和 RC1 模拟器截图，D 沿用 P10 启动矢量。A–C 用 Noto Sans/Serif CJK，D–F 用思源黑体和思源宋体简中版，均以 SIL OFL 1.1 发布。仓库收录字形已栅格化的图片，字体仅用于开发端排版。这批素材独立于 APK。[素材与来源](art/p16/README.md) · [Noto CJK](https://github.com/notofonts/noto-cjk) · [思源黑体](https://github.com/adobe-fonts/source-han-sans) · [思源宋体](https://github.com/adobe-fonts/source-han-serif)

随包M4A含环境声station、反馈音signal及按步骤ID命名的23段普通话讲解。生成脚本 `tools/generate_station_audio.py` 在开发机用 [eSpeak NG](https://github.com/espeak-ng/espeak-ng)、[espeakng-loader 0.2.4](https://pypi.org/project/espeakng-loader/0.2.4/) 和FFmpeg AAC编码原创声音与lessons.json文案，仅成品入包。项目文本及音频按MIT分发，引擎适用其GPL许可。未用外部音效库或在线生成。[输出权利说明](https://sourceforge.net/p/espeak/discussion/538920/thread/c6944a60/)

Tripo赛事公告与SGS是候选资源通路。2026-11-09转录的“每队5000积分／约200模型”及[教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink)未形成到账、使用或分发记录。二者的额度和条件分别核实。

## 7. 登记与发布核对

条目记名称／坐标、版本／提交／摘要、类别、来源与取得日、许可与原版权、证据、用途／路径、修改、是否入包、应保留署名／NOTICE／全文、告知位置、核对日及状态。类别分APK直接／传递、开发工具、改编代码和资源。原创数据另记种子／枚举，生成资源另记工具、输入授权、任务／提示词、原件摘要及修改。

RC1 已按签名 APK 核对发布依赖、原生库、素材路径及许可全文。以后变更依赖、资源或发布包时，同步本文件和包内映射并重新核对。[RC1 核对记录](history.md#p15-本地发布候选-rc1)
