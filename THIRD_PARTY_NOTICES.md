# Third-Party Notices

2026-12-14 复核 · P14 `0.1.3-dev`／未签名 `0.1.3-p14`。源码 [MIT](LICENSE)，Copyright (c) 2026 lcy0121。第三方各依其许可。

## 1. 当前范围与原文
Stage 6.1.0、Spatial SDK 6.2.8。两变体各95个外部制品，A00-T04 仅更新11项 PICO 制品，其余84项坐标与摘要不变。

[清单](app/src/main/assets/legal/dependencies.json)的依赖快照日期为 2026-11-15。两变体已复核坐标和摘要，POM 许可和来源见清单。66条声明共用[两份全文](app/src/main/assets/legal/notices/)。另附[项目 MIT](app/src/main/assets/legal/project-license.txt)与[PICO 工具许可](app/src/main/assets/legal/pico-spatial-tools-license.txt)。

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
AndroidX Activity 1.10.1、Compose 1.10.4、Lifecycle 2.10.0、SavedState 1.4.0、Fragment 1.8.9、Window 1.5.0、JetBrains annotations 23.0.0、JSpecify 1.0.0 等传递依赖逐项见清单。

已核缓存 POM 和制品原文。Guava ListenableFuture 1.0 继承 guava-parent:26.0-android 的 Apache-2.0。PICO foundation-android、ui-android、ui-graphics-android、ui-text-android 2.1.2 并列保留 POM 的 Apache-2.0 和 AAR 内 PICO 专有声明。其余7件6.2.8组件按 SDK 条款登记。

RC1 至 RC3 及 P14 的唯一原生库 `libandroidx.graphics.path.so` 与 AndroidX Graphics Path 1.0.1 AAR 的 `jni/arm64-v8a/` 成员逐字节相同。Copyright 2006、2013、2017、2022 The Android Open Source Project，Apache-2.0。清单 `nativeLibraries` 列来源、SHA-256及全文位置。[上游源码](https://android.googlesource.com/platform/frameworks/support/+/8a05a22af450d589ef911d772a001a49dcb05b71/graphics/graphics-path/src/main/cpp/) · [资源署名](app/src/main/assets/legal/resources.txt)

工具包保留旧 NDA 原文。2026-11-10 官方确认本项目所用 PICO 工具链免签 NDA、可正式外发。独立素材另核。[A00-T03 来源索引](history.md#开发历史)

## 4. 仅开发／构建工具
| 工具 | 版本／来源／许可与保留位置 |
| --- | --- |
| PICO CLI | 0.7.0，官方npm包；PICO Immersive Pte. Ltd.，LICENSE引用[PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，ThirdPartyNoticeText.txt随本机包保留 |
| Editor／Emulator／知识与模板 | 6.2.7／6.2.1／agent-vault 6.2.1，原模板6.1.0，保留6.1工具和 package.xml 旧许可。见第3节澄清 |
| PICO Agent 插件 | 项目 Spatial 0.7.0、用户 General 0.2.0 来自 [PICO-Intelligent-Plugins](https://github.com/Pico-Developer/PICO-Intelligent-Plugins)，按文件许可，下载工具另计 |
| OpenJDK | RC3 用 Homebrew 17.0.21.1，原开发环境用 21；GPLv2 with Classpath Exception 等告知随本机发行包保留 |
| Google Android SDK | [官方目录](https://dl.google.com/android/repository/repository2-1.xml)及[SDK许可](https://developer.android.com/studio/terms)，组件版本见[技术栈](technology_stack.md)。各包 NOTICE 和 licenses/android-sdk-license 在本机 SDK 保留 |
| Gradle／Kotlin | 官方 Wrapper 8.13 脚本保留 Apache-2.0 头，JAR 与发行许可随工具保存。Kotlin JVM／Android 插件2.1.20 |
| Graphify | uv安装0.6.2，实际METADATA为MIT；用户uv tools目录，仅知识查询 |
| 飞书 CLI／技能 | [@larksuite/cli 1.0.99](https://github.com/larksuite/cli)，MIT，Copyright (c) 2026 Lark Technologies Pte. Ltd.。全文在 /opt/homebrew/lib/node_modules/@larksuite/cli/LICENSE。lark-shared 1.1.0／lark-im 1.0.0 固定 8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，均补同版 MIT。2026-11-10 只读验指定话题，聊天及媒体未入包 |
| JVM测试 | junit:junit:4.13.2（实际POM EPL-1.0）、传递org.hamcrest:hamcrest-core:1.3（BSD），仅testImplementation，不进产品APK |
| 数学参考与配乐 | NumPy 2.5.3，BSD-3-Clause AND 0BSD AND MIT AND Zlib AND CC0-1.0，原文及组件告知留本机。用 [eigh](https://numpy.org/doc/stable/reference/generated/numpy.linalg.eigh.html) 生成测试参考，源码与 Python 不入包 |

`~/.pico/bin` 及 CLI 管理目录含 CN APS 0.1.7、Auth 0.1.21、Release 0.1.10、SGS 0.1.13。工具、npm 依赖及其 LICENSE／NOTICE 留本机。Unity CLI 1.0.0 未找到入口。

## 5. 改编代码与阅读参考
工程改编自[官方 Stage 6.1.0 模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)，沿用 PICO 版权和 SDK 条款。保留 SpatialApplication／LaunchActivity／DefaultStage，更换包名、名称、版本、模型、图片和测试，A00-T04 升 SDK。Welcome Space、SpatialUI Samples、Three.js 仅参考。

投影、Jacobi PCA、显式映射、KNN、判题及测试 TSV 原创。[Anderson 报告](https://library.eecs.utk.edu/files/ut-cs-00-454.pdf)仅供数学参考。内容、状态、场景及探针用公开 API。

## 6. 资源与候选
[课程 JSON](app/src/main/assets/content/)含三课、7组数据、13题及双档案，原创 MIT。APK 用系统字体，不带字体文件。

Horizon20182201 用 Python、NumPy、Pillow、CairoSVG 制作 Dimensional-Traces-P10-Art 首稿。保留矢量启动图标、六个 SVG 转制操作图标，P12 自绘 `ic_distance.xml`。[来源包、首稿摘要及虚线转换](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/THIRD_PARTY_NOTICES.md#L64-L70)

[Blender 源](art/p10/)导出[11件 GLB](app/src/main/assets/models/)，含站体、黑石、底座、控制台、观察腔、坐标仪、三件标记和双铭牌。站体重制，档案改近邻仪，P14 细化黑石及仪器。原创几何、星野、刻尺和嵌图按 MIT 分发。Blender 5.3.0 与 glTF 导出器许可见应用包 Contents/Resources/text/。

[Y 系列入选7图](art/p16/selected/Y_station/)，[A–F、X 归档31图](art/p16/archive/)。A–F 用原创插画、课程数据和 RC1 画面，D 用 P10 矢量。X、Y 取 C 海报构图、F 图标和 RC2 四图，Y 沿用 C 海报。A–C 用 Noto Sans/Serif CJK，其余新排文字用简中思源黑体／宋体，均为 SIL OFL 1.1。字体仅排版，栅格图不入包。[来源](art/p16/README.md) · [Noto CJK](https://github.com/notofonts/noto-cjk) · [思源黑体](https://github.com/adobe-fonts/source-han-sans) · [思源宋体](https://github.com/adobe-fonts/source-han-serif)

- [包内资源表](app/src/main/assets/legal/resources.txt)对应 P14 的27段 AAC，含配乐1段、讲解23段、反馈音3段。原创配乐《静轨》由[项目脚本](tools/generate_station_audio.py)合成，无外部采样，MIT。NumPy 2.5.3 和 FFmpeg 9.1 仅供开发。
- 23段原创课文由 [Qwen3-TTS-12Hz-1.7B-CustomVoice](https://huggingface.co/Qwen/Qwen3-TTS-12Hz-1.7B-CustomVoice) 的 Dylan 预设合成，无个人声音克隆。[MLX 社区量化权重](https://huggingface.co/mlx-community/Qwen3-TTS-12Hz-1.7B-CustomVoice-4bit/tree/f35faf19b0cc2160865af64ecf0f22f83d335135)（Apache-2.0）、[MLX Audio](https://github.com/Blaizzy/mlx-audio) 0.6.10、FFmpeg 及辅助校听的 Qwen3-ASR-0.6B 仅供开发。仅分发 AAC。[生成脚本](tools/generate_narration.py) · [文本与成品摘要](tools/narration_manifest.json)
- RC1–RC3 用原创环境音 station。旧脚本按步骤 ID 用 [eSpeak NG](https://github.com/espeak-ng/espeak-ng)、[espeakng-loader 0.2.4](https://pypi.org/project/espeakng-loader/0.2.4/) 朗读23段原创课文，FFmpeg 编码 AAC。引擎适用其 GPL，文本和输出按 MIT 分发。[输出权利说明](https://sourceforge.net/p/espeak/discussion/538920/thread/c6944a60/)
- A00-T08 用 Leon Lin 的 Earshot 1.0.0（2026-11-29）渲染3段反馈音。[脚本](tools/generate_feedback_audio.py)保留种子和配方。工具 MIT，成品可商用、免署名。RC1 单音自制。[固定源码与条款](https://github.com/Leonxlnx/earshot/tree/7a7f7c5c70d4a763a1eca4b3666af7c77e313f97#licence)

三课聚焦框与单次轨迹由项目用 PICO 原生几何实现，参考 [PixelFX Scanner](https://github.com/patch-gg/pixelfx/blob/main/src/fx/scifi/scanner.js) 的开角取景框与 [Elemental Sandbox](https://github.com/achrefelouafi/LinearAbiltyCastingThreeJS) 的路径、边界及时序表现。两库代码、字体、角色、环境图与精灵表均未入包。

Tripo 与 SGS 仅候选，各核额度及权利。2026-11-09 转录的每队5000积分／约200模型及[教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink)无到账或使用记录。

## 7. 登记与发布核对
变更时登记名称、版本／提交、摘要、来源、取得日、权利凭据、用途与路径、修改、入包状态、署名／NOTICE／全文位置及核对日。原创数据记种子／枚举，生成物记工具、输入授权、任务、提示词和原件摘要。

同步包内映射，按成品复核。[RC1](history.md#p15-本地发布候选-rc1) · [RC2](history.md#p15-本地发布候选-rc2) · [RC3 验证](history.md#p16-t01-jdk-17-与-rc3)
