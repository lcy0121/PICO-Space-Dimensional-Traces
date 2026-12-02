# Third-Party Notices

2026-12-01。源码[MIT](LICENSE)，Copyright (c) 2026 lcy0121。第三方组件依各自许可及声明。

## 1. 当前范围与原文

Stage 模板 6.1.0，Spatial SDK 6.2.8。每变体含 95 个唯一外部制品；A00-T04 更新 11 个 PICO 组件，沿用其余 84 项坐标与摘要。[核对记录](history.md)

[随包清单](app/src/main/assets/legal/dependencies.json)列坐标、变体、SHA-256、POM许可和声明来源。66条内嵌声明复用[两份全文](app/src/main/assets/legal/notices/)，另附[项目MIT](app/src/main/assets/legal/project-license.txt)与[PICO工具许可](app/src/main/assets/legal/pico-spatial-tools-license.txt)。

## 2. 随 APK 分发的直接依赖

| 依赖 | 本次实际版本 | 许可／来源与用途 |
| --- | --- | --- |
| `com.pico.spatial:bom` | 6.2.8（平台约束，不是二进制） | [PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，通过官方Volcengine Maven仓库解析 |
| `com.pico.spatial.core:core`；`com.pico.spatial.ui:platform`／`foundation`／`design`；`com.pico.spatial.sense:sense`；`com.pico.spatial.tracking:tracking` | 6.2.8 | PICO Immersive Pte. Ltd.及关联方；SDK／SpatialUI／输入运行时，适用SDK条款 |
| `androidx.core:core-ktx` | 请求1.13.0，实际1.16.0 | Apache-2.0；AndroidX／Google Maven |
| `androidx.annotation:annotation` | 请求1.7.0，实际JVM组件1.9.1 | Apache-2.0；AndroidX／Google Maven |
| `androidx.appcompat:appcompat` | 1.6.1 | Apache-2.0；AndroidX／Google Maven |
| Compose UI tooling／preview | 1.10.4 Android组件 | Apache-2.0；模板将tooling列为implementation、preview列为debugImplementation。两运行时均含两者 |
| `org.jetbrains.kotlinx:kotlinx-serialization-json` | 1.7.3（JVM实际组件json-jvm） | Apache-2.0；JetBrains／Maven Central，P05本地JSON解析；POM许可已核对，JAR无额外内嵌notice |
| `org.jetbrains.kotlinx:kotlinx-coroutines-core` | 1.9.0（复用原有JVM运行时） | Apache-2.0；JetBrains／Maven Central，P05事务与StateFlow |
| Kotlin标准库 | 2.1.20 | Apache-2.0；JetBrains／Maven Central，由Kotlin插件引入 |

## 3. 随 APK 分发的传递依赖

AndroidX Activity 1.10.1、Compose 1.10.4、Lifecycle 2.10.0、SavedState 1.4.0、Fragment 1.8.9、Window 1.5.0、协程1.9.0／序列化1.7.3、JetBrains annotations 23.0.0、JSpecify 1.0.0、Guava ListenableFuture 1.0 等传递依赖的逐项许可见随包清单。

已核缓存 POM、AAR／JAR 原文。Guava 继承父 POM `guava-parent:26.0-android` 的 Apache-2.0。PICO 的 `com.pico.spatial.ui.foundation:foundation-android` 与 `com.pico.spatial.ui:{ui-android,ui-graphics-android,ui-text-android}` 均为 2.1.2，保留 POM 所列 Apache-2.0 和 AAR 内 PICO 专有声明。其余 7 个 6.2.8 组件按 PICO SDK 条款登记。

RC1 至 RC3 的唯一原生库 `libandroidx.graphics.path.so` 与 AndroidX Graphics Path 1.0.1 AAR 的 `jni/arm64-v8a/` 成员逐字节相同。Copyright 2006、2013、2017、2022 The Android Open Source Project，Apache-2.0。清单 `nativeLibraries` 列来源、SHA-256及全文位置。[上游源码](https://android.googlesource.com/platform/frameworks/support/+/8a05a22af450d589ef911d772a001a49dcb05b71/graphics/graphics-path/src/main/cpp/) · [资源署名](app/src/main/assets/legal/resources.txt)

保留工具包旧NDA原文。2026-11-10官方确认本项目所用CLI、Spatial SDK及工具链可正式外发，无需签NDA。独立素材按各自许可。[A00-T03答复](history.md)

## 4. 仅开发／构建工具

| 工具 | 版本／来源／许可与保留位置 |
| --- | --- |
| PICO CLI | 0.7.0，官方npm包；PICO Immersive Pte. Ltd.，LICENSE引用[PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，ThirdPartyNoticeText.txt随本机包保留 |
| Editor／Emulator／知识与模板 | 当前6.2.7／6.2.1／agent-vault6.2.1；工程原模板6.1.0，旧6.1工具保留；官方package.xml保留pico-spatial-tools-license旧NDA原文，采用版本适用第3节澄清 |
| PICO Agent插件 | 项目Spatial 0.7.0、用户General 0.2.0，来自[PICO-Intelligent-Plugins](https://github.com/Pico-Developer/PICO-Intelligent-Plugins)，按文件许可，工具下载包另计。General的host-assets/codex/hooks/hooks.json注册7条hook，Spatial无独立注册（旧配置5＋1）。权限与行为另验。 |
| OpenJDK | RC3 用 Homebrew OpenJDK 17.0.21.1，既有开发环境使用 JDK 21。JDK 的 GPLv2 with Classpath Exception 等告知随本机发行包保留 |
| Google Android SDK | cmdtools23.0（Android CLI1.1.16717390）、platform-tools37.0.1、API35r2、Sources35r1、BuildTools35.0.0；[官方目录](https://dl.google.com/android/repository/repository2-1.xml)，~/Library/Android/sdk，适用[SDK许可](https://developer.android.com/studio/terms)与各包NOTICE；licenses/android-sdk-license由官方流程保存，不打入APK |
| Gradle／Kotlin | Wrapper 8.13脚本和JAR由官方发行生成；脚本保留Apache-2.0头，发行LICENSE／NOTICE留本机。Kotlin JVM／Android插件2.1.20，构建工具不等于应用运行时 |
| Graphify | uv安装0.6.2，实际METADATA为MIT；用户uv tools目录，仅知识查询 |
| 飞书CLI／技能 | [@larksuite/cli1.0.99](https://www.npmjs.com/package/@larksuite/cli/v/1.0.99)，[larksuite/cli](https://github.com/larksuite/cli)，MIT，Copyright (c) 2026 Lark Technologies Pte. Ltd.；全文/opt/homebrew/lib/node_modules/@larksuite/cli/LICENSE。lark-shared1.1.0／lark-im1.0.0固定提交8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，各补同提交MIT；2026-11-10安装并只读验证指定话题，未引入聊天／媒体为产品资源 |
| JVM测试 | junit:junit:4.13.2（实际POM EPL-1.0）、传递org.hamcrest:hamcrest-core:1.3（BSD），仅testImplementation，不进产品APK |
| 独立数学参考 | 本机NumPy2.5.3，License-Expression为BSD-3-Clause AND 0BSD AND MIT AND Zlib AND CC0-1.0，原文／原生组件告知留本机；[eigh文档](https://numpy.org/doc/stable/reference/generated/numpy.linalg.eigh.html)。仅开发生成原创TSV，不复制NumPy源码或打包Python |

开发端 CN APS 0.1.7、Auth 0.1.21、Release 0.1.10、SGS 0.1.13 位于 `~/.pico/bin` 及 CLI 管理目录。版本已验，原包 LICENSE／NOTICE 和 CLI 的 ThirdPartyNoticeText.txt 留本机。setup 报装 Unity CLI 1.0.0，未找到入口。这些工具及 npm 依赖不入 APK。

## 5. 改编代码与阅读参考

工程改编自[官方Stage 6.1.0模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)，沿用PICO版权及SDK条款。保留SpatialApplication／LaunchActivity／DefaultStage，改包名、名称、版本，替换示例模型、PNG、图标、占位测试。A00-T04升级SDK沿用模板来源。Welcome Space、SpatialUI Samples与Three.js仅供阅读。

投影、3×3 Jacobi PCA、显式映射、KNN、判题及参考 TSV 均为原创。NumPy 生成测试数据，[Anderson 报告](https://library.eecs.utk.edu/files/ut-cs-00-454.pdf)供数学参考。内容、状态、场景、档案、语义和动作使用公开 API；存档用 Android AtomicFile，无 DataStore。测试包 P07HierarchyProbe 用 UiAutomation，主机 PanelSurfaceProbe 用 JDK ImageIO 读图。

## 6. 资源与候选

[四份原创课程JSON](app/src/main/assets/content/)含确定性数据、中文讲解、双档案配对及结尾，按MIT分发。

同伴用Python、NumPy、Pillow、CairoSVG制作 `Dimensional-Traces-P10-Art` 首稿。保留矢量启动图标、六个SVG转制操作图标；P12另绘近邻图标 `ic_distance.xml`。[来源包、首稿摘要及虚线转换](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/THIRD_PARTY_NOTICES.md#L64-L70)

[十一份Blender源](art/p10/)对应[十一件GLB](app/src/main/assets/models/)：站体、黑石、底座、控制台、观察腔、坐标仪、三件中枢标记、光圈短牌、双轴读数牌。站体替换首稿megastructure。原创几何、星野、刻尺与内嵌底色／金属粗糙度贴图按MIT分发。Blender 5.3.0及glTF导出器的版权许可在应用包 `Contents/Resources/text/`。[导出脚本](tools/export_p10_blender.py)

界面用PICO OS系统字体，APK不带字体。

P16 定稿采用 [Y 系列 7 图](art/p16/selected/Y_station/)，A–F 和 X 保存在[落选归档](art/p16/archive/)。A–F 采用项目原创插画、课程数据和 RC1 模拟器截图，D 沿用 P10 启动矢量。X、Y 复用 C 的海报构图和 F 的图标造型，四张详情图分别取自中枢和三课的 RC2 模拟器截图。A–C 用 Noto Sans/Serif CJK，D–F 及 X、Y 的新增排版用思源黑体和思源宋体简中版。上述字体采用 SIL OFL 1.1。Y 的海报沿用 C 原件。仓库收录字形已栅格化的图片，字体仅用于开发端排版。这批素材独立于 APK。[素材与来源](art/p16/README.md) · [Noto CJK](https://github.com/notofonts/noto-cjk) · [思源黑体](https://github.com/adobe-fonts/source-han-sans) · [思源宋体](https://github.com/adobe-fonts/source-han-serif)

环境音 station 由项目合成。23段普通话讲解按步骤ID命名，由 `tools/generate_station_audio.py` 使用 [eSpeak NG](https://github.com/espeak-ng/espeak-ng)、[espeakng-loader 0.2.4](https://pypi.org/project/espeakng-loader/0.2.4/) 朗读原创课文，FFmpeg编码AAC；引擎适用其GPL，项目文本及输出按MIT分发。[输出权利说明](https://sourceforge.net/p/espeak/discussion/538920/thread/c6944a60/)

A00-T08 用 Leon Lin 的 Earshot 1.0.0（2026-11-29取用）在开发机渲染三段反馈音。[脚本](tools/generate_feedback_audio.py)保留配方、种子、响度和编码。代码 MIT，成品可商用、免署名。APK 只含 AAC，资源表记来源。RC1 的单一反馈音由项目合成。[固定源码与条款](https://github.com/Leonxlnx/earshot/tree/7a7f7c5c70d4a763a1eca4b3666af7c77e313f97#licence)

三课聚焦框与一次性轨迹由项目用PICO原生几何编写。参考 [PixelFX Scanner](https://github.com/patch-gg/pixelfx/blob/main/src/fx/scifi/scanner.js) 的开角取景框与 [Elemental Sandbox](https://github.com/achrefelouafi/LinearAbiltyCastingThreeJS) 的路径、边界及时序表现。两库代码、字体、角色、环境图与精灵表均未入包。

Tripo赛事公告与SGS是候选资源通路。2026-11-09转录的“每队5000积分／约200模型”及[教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink)未形成到账、使用或分发记录。二者的额度和条件分别核实。

## 7. 登记与发布核对

按直接／传递依赖、工具、改编代码和资源登记名称、版本／提交／摘要、来源与取得日、版权许可及证据、用途／路径、修改、入包状态、署名／NOTICE／全文位置、核对日及状态。原创数据记种子或枚举；生成资源记工具、输入授权、任务／提示词、原件摘要与修改。

变更依赖、素材或发布包时，同步本文件与包内映射，按成品复核。[RC1](history.md#p15-本地发布候选-rc1) · [RC2](history.md#p15-本地发布候选-rc2) · [RC3 验证](history.md#p16-t01-jdk-17-与-rc3)
