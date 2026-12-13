# Third-Party Notices

2026-12-13 复核 P14 `0.1.3-dev` 与未签名 `0.1.3-p14`。RC3 见[12 月 6 日记录](history.md#12-06--rc3-上架与赛事官网确认)。源码 [MIT](LICENSE)，Copyright (c) 2026 lcy0121。第三方各依其许可。

## 1. 当前范围与原文

Stage 模板 6.1.0，Spatial SDK 6.2.8。两变体各95个外部制品，A00-T04仅更新11项 PICO 制品，其余84项坐标与摘要不变。[核对记录](history.md)

[随包清单](app/src/main/assets/legal/dependencies.json)列坐标、变体、摘要、POM许可与声明来源。66条内嵌声明共用[两份全文](app/src/main/assets/legal/notices/)，另附[项目MIT](app/src/main/assets/legal/project-license.txt)与[PICO工具许可](app/src/main/assets/legal/pico-spatial-tools-license.txt)。

## 2. 随 APK 分发的直接依赖

| 依赖 | 解析版本（括号内为不同的请求值） | 来源、用途及许可 |
| --- | --- | --- |
| `com.pico.spatial:bom` | 6.2.8，平台约束 | 官方 Volcengine Maven，[PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/) |
| `com.pico.spatial.core:core`、`com.pico.spatial.ui:platform`／`foundation`／`design`、`com.pico.spatial.sense:sense`、`com.pico.spatial.tracking:tracking` | 6.2.8 | PICO Immersive Pte. Ltd.及关联方，SDK、SpatialUI、输入运行时，适用SDK条款 |
| `androidx.core:core-ktx`、`androidx.annotation:annotation`、`androidx.appcompat:appcompat` | 1.16.0（1.13.0）、JVM 1.9.1（1.7.0）、1.6.1 | AndroidX／Google Maven，Apache-2.0 |
| Compose UI tooling／preview | 1.10.4 Android | Apache-2.0。模板分别列 implementation／debugImplementation，两运行时均含两者 |
| `org.jetbrains.kotlinx:kotlinx-serialization-json` | 1.7.3，JVM 为 json-jvm | JetBrains／Maven Central，P05 本地 JSON，POM 列 Apache-2.0，JAR 无额外声明 |
| `org.jetbrains.kotlinx:kotlinx-coroutines-core`、Kotlin标准库 | 1.9.0、2.1.20 | JetBrains／Maven Central，Apache-2.0。P05 事务与 StateFlow 复用 JVM 协程，标准库由 Kotlin 插件引入 |

## 3. 随 APK 分发的传递依赖

AndroidX Activity 1.10.1、Compose 1.10.4、Lifecycle 2.10.0、SavedState 1.4.0、Fragment 1.8.9、Window 1.5.0、协程1.9.0／序列化1.7.3、JetBrains annotations 23.0.0、JSpecify 1.0.0、Guava ListenableFuture 1.0 等传递依赖的逐项许可见随包清单。

已核缓存 POM、AAR／JAR 原文。Guava 继承父 POM `guava-parent:26.0-android` 的 Apache-2.0。PICO 的 `com.pico.spatial.ui.foundation:foundation-android` 与 `com.pico.spatial.ui:{ui-android,ui-graphics-android,ui-text-android}` 均为 2.1.2，保留 POM 所列 Apache-2.0 和 AAR 内 PICO 专有声明。其余 7 个 6.2.8 组件按 PICO SDK 条款登记。

RC1 至 RC3 及 P14 的唯一原生库 `libandroidx.graphics.path.so` 与 AndroidX Graphics Path 1.0.1 AAR 的 `jni/arm64-v8a/` 成员逐字节相同。Copyright 2006、2013、2017、2022 The Android Open Source Project，Apache-2.0。清单 `nativeLibraries` 列来源、SHA-256及全文位置。[上游源码](https://android.googlesource.com/platform/frameworks/support/+/8a05a22af450d589ef911d772a001a49dcb05b71/graphics/graphics-path/src/main/cpp/) · [资源署名](app/src/main/assets/legal/resources.txt)

工具包保留旧 NDA 原文。2026-11-10 官方确认本项目的 CLI、Spatial SDK 及工具链可正式外发，免签 NDA。独立素材依各自许可。[A00-T03](history.md)

## 4. 仅开发／构建工具

| 工具 | 版本／来源／许可与保留位置 |
| --- | --- |
| PICO CLI | 0.7.0，官方npm包；PICO Immersive Pte. Ltd.，LICENSE引用[PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，ThirdPartyNoticeText.txt随本机包保留 |
| Editor／Emulator／知识与模板 | 当前6.2.7／6.2.1／agent-vault6.2.1；工程原模板6.1.0，旧6.1工具保留；官方package.xml保留pico-spatial-tools-license旧NDA原文，采用版本适用第3节澄清 |
| PICO Agent插件 | 项目Spatial 0.7.0、用户General 0.2.0，来自[PICO-Intelligent-Plugins](https://github.com/Pico-Developer/PICO-Intelligent-Plugins)，按文件许可，工具下载包另计。General的host-assets/codex/hooks/hooks.json注册7条hook，Spatial无独立注册（旧配置5＋1）。权限与行为另验。 |
| OpenJDK | RC3 用 Homebrew 17.0.21.1，原开发环境用 21；GPLv2 with Classpath Exception 等告知随本机发行包保留 |
| Google Android SDK | cmdtools23.0（Android CLI1.1.16717390）、platform-tools37.0.1、API35r2、Sources35r1、BuildTools35.0.0；[官方目录](https://dl.google.com/android/repository/repository2-1.xml)，~/Library/Android/sdk，适用[SDK许可](https://developer.android.com/studio/terms)与各包NOTICE；licenses/android-sdk-license由官方流程保存，不打入APK |
| Gradle／Kotlin | Wrapper 8.13脚本和JAR由官方发行生成；脚本保留Apache-2.0头，发行LICENSE／NOTICE留本机。Kotlin JVM／Android插件2.1.20，构建工具不等于应用运行时 |
| Graphify | uv安装0.6.2，实际METADATA为MIT；用户uv tools目录，仅知识查询 |
| 飞书CLI／技能 | [@larksuite/cli1.0.99](https://www.npmjs.com/package/@larksuite/cli/v/1.0.99)，[larksuite/cli](https://github.com/larksuite/cli)，MIT，Copyright (c) 2026 Lark Technologies Pte. Ltd.；全文/opt/homebrew/lib/node_modules/@larksuite/cli/LICENSE。lark-shared1.1.0／lark-im1.0.0固定提交8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，各补同提交MIT；2026-11-10安装并只读验证指定话题，未引入聊天／媒体为产品资源 |
| JVM测试 | junit:junit:4.13.2（实际POM EPL-1.0）、传递org.hamcrest:hamcrest-core:1.3（BSD），仅testImplementation，不进产品APK |
| 独立数学参考与配乐 | 本机NumPy2.5.3，License-Expression为BSD-3-Clause AND 0BSD AND MIT AND Zlib AND CC0-1.0，原文／原生组件告知留本机；[eigh文档](https://numpy.org/doc/stable/reference/generated/numpy.linalg.eigh.html)。仅开发生成原创 TSV 和配乐，不复制NumPy源码或打包Python |

CN APS 0.1.7、Auth 0.1.21、Release 0.1.10、SGS 0.1.13 已验，位于 `~/.pico/bin` 及 CLI 管理目录。原包 LICENSE／NOTICE、CLI ThirdPartyNoticeText.txt 留本机。setup 报装 Unity CLI 1.0.0，入口未找到。工具及 npm 依赖均不入 APK。

## 5. 改编代码与阅读参考

工程改编自[官方 Stage 6.1.0 模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)，沿用 PICO 版权及 SDK 条款。保留 SpatialApplication／LaunchActivity／DefaultStage，改包名、名称与版本，替换模型、PNG、图标和占位测试。A00-T04 升级 SDK。Welcome Space、SpatialUI Samples、Three.js 仅供阅读。

投影、3×3 Jacobi PCA、显式映射、KNN、判题及参考 TSV 原创。NumPy 生成测试数据，[Anderson 报告](https://library.eecs.utk.edu/files/ut-cs-00-454.pdf)供数学参考。内容、状态、场景、档案、语义与动作用公开 API。存档用 AtomicFile，无 DataStore。P07HierarchyProbe 用 UiAutomation，主机 PanelSurfaceProbe 用 JDK ImageIO。

## 6. 资源与候选

[原创课程JSON](app/src/main/assets/content/)含三课、7组枚举数据、13题、双档案配对与结尾，按MIT分发。

同伴用Python、NumPy、Pillow、CairoSVG制作 `Dimensional-Traces-P10-Art` 首稿。保留矢量启动图标、六个SVG转制操作图标；P12另绘近邻图标 `ic_distance.xml`。[来源包、首稿摘要及虚线转换](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/THIRD_PARTY_NOTICES.md#L64-L70)

[十一份Blender源](art/p10/)导出[11件GLB](app/src/main/assets/models/)，含站体、黑石、底座、控制台、观察腔、坐标仪、三件中枢标记、光圈短牌、双轴读数牌。站体替换首稿megastructure，档案摆件改为近邻仪。P14 重做黑石切面、材质并细化控制台、观察腔和坐标仪。原创几何、星野、刻尺与内嵌底色／金属粗糙度贴图按MIT分发。Blender 5.3.0及glTF导出器的版权许可在应用包 `Contents/Resources/text/`。[导出脚本](tools/export_p10_blender.py)

APK 用 PICO OS 系统字体，不带字体文件。

[Y 系列入选7图](art/p16/selected/Y_station/)，[A–F、X 归档31图](art/p16/archive/)。A–F 使用原创插画、课程数据与 RC1 原图，D 沿用 P10 启动矢量。X、Y 取 C 的海报构图、F 的图标，四幅详情取自 RC2 中枢及三课；Y 海报沿用 C 原件。A–C 用 Noto Sans/Serif CJK，D–F、X、Y 新排文字用简中思源黑体／宋体，均为 SIL OFL 1.1。字体仅用于开发排版，栅格图独立于 APK。[来源](art/p16/README.md) · [Noto CJK](https://github.com/notofonts/noto-cjk) · [思源黑体](https://github.com/adobe-fonts/source-han-sans) · [思源宋体](https://github.com/adobe-fonts/source-han-serif)

[包内资源表](app/src/main/assets/legal/resources.txt)列 27 段 AAC。《静轨》由[项目脚本](tools/generate_station_audio.py)逐样本合成，无外部采样，按 MIT 分发。NumPy 2.5.3 与 FFmpeg 9.1 仅供开发机渲染、编码。

三课 23 段原创课文用 [Qwen3-TTS-12Hz-1.7B-CustomVoice](https://huggingface.co/Qwen/Qwen3-TTS-12Hz-1.7B-CustomVoice) 的 Dylan 预设合成，未克隆个人声音。开发机用 [MLX 社区量化权重](https://huggingface.co/mlx-community/Qwen3-TTS-12Hz-1.7B-CustomVoice-4bit/tree/f35faf19b0cc2160865af64ecf0f22f83d335135)（Apache-2.0）、[MLX Audio](https://github.com/Blaizzy/mlx-audio) 0.6.10 和 FFmpeg。见[生成脚本](tools/generate_narration.py)及[文本与成品摘要](tools/narration_manifest.json)。本机 Qwen3-ASR-0.6B 辅助校听。按步骤 ID 仅分发音频，模型与引擎不入包。

RC1–RC3 用原创环境音 station。旧脚本按步骤 ID 用 [eSpeak NG](https://github.com/espeak-ng/espeak-ng)、[espeakng-loader 0.2.4](https://pypi.org/project/espeakng-loader/0.2.4/) 朗读23段原创课文，FFmpeg 编码 AAC。引擎适用其 GPL，文本和输出按 MIT 分发。[输出权利说明](https://sourceforge.net/p/espeak/discussion/538920/thread/c6944a60/)

A00-T08 用 Leon Lin 的 Earshot 1.0.0（2026-11-29取用）本地渲染3段反馈音。[脚本](tools/generate_feedback_audio.py)保留配方、种子、响度和编码。代码 MIT，成品可商用、免署名。仅音频入包，来源见资源表。RC1 的单一反馈音由项目合成。[固定源码与条款](https://github.com/Leonxlnx/earshot/tree/7a7f7c5c70d4a763a1eca4b3666af7c77e313f97#licence)

三课聚焦框与单次轨迹由项目用 PICO 原生几何实现，参考 [PixelFX Scanner](https://github.com/patch-gg/pixelfx/blob/main/src/fx/scifi/scanner.js) 的开角取景框与 [Elemental Sandbox](https://github.com/achrefelouafi/LinearAbiltyCastingThreeJS) 的路径、边界及时序表现。两库代码、字体、角色、环境图与精灵表均未入包。

Tripo、SGS 均为候选，额度与条件分别核实。2026-11-09转录的“每队5000积分／约200模型”及[教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink)无到账、使用或分发记录。

## 7. 登记与发布核对

按直接／传递依赖、工具、改编代码、资源登记名称、版本／提交／摘要、来源与取得日、权利及凭据、用途与路径、修改、入包、署名／NOTICE／全文位置、核对日及状态。原创数据记种子或枚举；生成资源记工具、输入授权、任务／提示词、原件摘要与修改。

变更依赖、素材或发布包时，同步本文件与包内映射，按成品复核。[RC1](history.md#p15-本地发布候选-rc1) · [RC2](history.md#p15-本地发布候选-rc2) · [RC3 验证](history.md#p16-t01-jdk-17-与-rc3)
