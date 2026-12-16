# Third-Party Notices

2026-12-16 复核[上架源码](history.md#100-复审与交接)对应的 1.0.0 调试、未签名和本地签名包（本地版本码 8）。包内清单及摘要以本地构建为准，平台另行构建签名。[MIT](LICENSE)，Copyright (c) 2026 lcy0121。第三方许可独立。

## 1. 当前范围与原文
Stage 6.1.0、Spatial SDK 6.2.8。两变体各95件外部制品。A00-T04 仅更新11件 PICO 制品，余84件坐标、摘要不变。

坐标、SHA-256 符合[清单](app/src/main/assets/legal/dependencies.json)（2026-11-15，含来源与 POM 许可）。66条声明共用[两份全文](app/src/main/assets/legal/notices/)，另附[项目 MIT](app/src/main/assets/legal/project-license.txt)与[PICO 工具许可](app/src/main/assets/legal/pico-spatial-tools-license.txt)。

## 2. 随 APK 分发的直接依赖
| 依赖 | 解析版本（括注原请求） | 来源、用途及许可 |
| --- | --- | --- |
| `com.pico.spatial:bom` | 6.2.8，平台约束 | 官方 Volcengine Maven，[PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/) |
| `com.pico.spatial.core:core`、`com.pico.spatial.ui:platform`／`foundation`／`design`、`com.pico.spatial.sense:sense`、`com.pico.spatial.tracking:tracking` | 6.2.8 | PICO Immersive Pte. Ltd.及关联方，SDK、SpatialUI、输入运行时，适用SDK条款 |
| `androidx.core:core-ktx`、`androidx.annotation:annotation`、`androidx.appcompat:appcompat` | 1.16.0（1.13.0）、JVM 1.9.1（1.7.0）、1.6.1 | AndroidX／Google Maven，Apache-2.0 |
| Compose UI tooling／preview | 1.10.4 Android | Apache-2.0。分别为 implementation／debugImplementation，两变体均含两者 |
| `org.jetbrains.kotlinx:kotlinx-serialization-json` | 1.7.3，JVM 为 json-jvm | JetBrains／Maven Central，P05 本地 JSON，POM 列 Apache-2.0，JAR 无额外声明 |
| `org.jetbrains.kotlinx:kotlinx-coroutines-core`、Kotlin 标准库 | 1.9.0、2.1.20 | JetBrains／Maven Central，Apache-2.0。P05 事务与 StateFlow 复用 JVM 协程，Kotlin 插件引入标准库 |

## 3. 随 APK 分发的传递依赖
AndroidX Activity 1.10.1、Compose 1.10.4、Lifecycle 2.10.0、SavedState 1.4.0、Fragment 1.8.9、Window 1.5.0、JetBrains annotations 23.0.0、JSpecify 1.0.0 等详见清单。

已核制品与 POM。Guava ListenableFuture 1.0 沿用 guava-parent:26.0-android 的 Apache-2.0。PICO foundation-android、ui-android、ui-graphics-android、ui-text-android 2.1.2 保留 POM 的 Apache-2.0 和 AAR 的 PICO 专有声明。另7件6.2.8组件适用 SDK 条款。

RC1–3、P14、1.0.0 仅含原生库 `libandroidx.graphics.path.so`，字节同 AndroidX Graphics Path 1.0.1 AAR 的 `jni/arm64-v8a/` 同名文件。Copyright 2006、2013、2017、2022 The Android Open Source Project，Apache-2.0。来源、SHA-256 和全文位置见 `nativeLibraries`。[上游源码](https://android.googlesource.com/platform/frameworks/support/+/8a05a22af450d589ef911d772a001a49dcb05b71/graphics/graphics-path/src/main/cpp/) · [资源署名](app/src/main/assets/legal/resources.txt)

工具包留旧 NDA。2026-11-10 官方确认本项目 PICO 工具链免签、可外发，素材另核。[A00-T03 来源索引](history.md#开发历史)

## 4. 仅开发／构建工具
| 工具 | 版本／来源／许可与保留位置 |
| --- | --- |
| PICO CLI | 0.7.0，官方 npm 包，PICO Immersive Pte. Ltd.，LICENSE引用[PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，ThirdPartyNoticeText.txt留本机包 |
| Editor／Emulator／知识与模板 | 6.2.7／6.2.1／agent-vault 6.2.1，原模板6.1.0，保留6.1工具和 package.xml 旧许可。见第3节澄清 |
| PICO Agent 插件 | 项目 Spatial 0.7.0、用户 General 0.2.0 来自 [PICO-Intelligent-Plugins](https://github.com/Pico-Developer/PICO-Intelligent-Plugins)，按文件许可，下载工具另计 |
| OpenJDK | RC3 起用 Homebrew 17.0.21.1，原用21。GPLv2 with Classpath Exception 等告知随本机发行包保留 |
| Google Android SDK | [官方目录](https://dl.google.com/android/repository/repository2-1.xml) · [SDK许可](https://developer.android.com/studio/terms) · [技术栈](technology_stack.md)。NOTICE 和 licenses/android-sdk-license 留本机 SDK |
| Gradle／Kotlin | 官方 Wrapper 8.13 脚本保留 Apache-2.0 头，JAR 与发行许可随工具保存。Kotlin JVM／Android 插件2.1.20 |
| Graphify | uv tools 0.6.2，METADATA 为 MIT，仅查知识 |
| 飞书 CLI／技能 | [@larksuite/cli 1.0.99](https://github.com/larksuite/cli)，MIT，Copyright (c) 2026 Lark Technologies Pte. Ltd.。全文 /opt/homebrew/lib/node_modules/@larksuite/cli/LICENSE。lark-shared 1.1.0／lark-im 1.0.0 固定 8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，均补同版 MIT。2026-11-10 只读核指定话题，聊天、媒体未入包 |
| JVM 测试 | junit:junit:4.13.2（POM EPL-1.0）、传递 org.hamcrest:hamcrest-core:1.3（BSD）。仅 testImplementation，不入产品包 |
| 数学参考与配乐 | NumPy 2.5.3，BSD-3-Clause AND 0BSD AND MIT AND Zlib AND CC0-1.0，原文及组件告知留本机。用 [eigh](https://numpy.org/doc/stable/reference/generated/numpy.linalg.eigh.html) 生成测试参考，源码与 Python 不入包 |

`~/.pico/bin` 及 CLI 管理目录含 CN APS 0.1.7、Auth 0.1.21、Release 0.1.10、SGS 0.1.13。工具、npm 依赖与 LICENSE／NOTICE 留本机。未见 Unity CLI 1.0.0 入口。

## 5. 改编代码与阅读参考
沿用[官方 Stage 6.1.0 模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)的 PICO 版权、SDK 条款及 SpatialApplication／LaunchActivity／DefaultStage。改包名、名称、版本、模型、图片与测试，A00-T04 升 SDK。Welcome Space、SpatialUI Samples、Three.js 仅参考。

投影、Jacobi PCA、显式映射、KNN、判题及测试 TSV 原创。[Anderson 报告](https://library.eecs.utk.edu/files/ut-cs-00-454.pdf)仅供数学参考。内容、状态、场景及探针用公开 API。

## 6. 资源与候选
[课程 JSON](app/src/main/assets/content/)含三课、7组数据、13题与双档案，原创 MIT。Horizon20182201 补交班背景（纯文字）。仅用系统字体。

Horizon20182201 用 Python、NumPy、Pillow、CairoSVG 制作 Dimensional-Traces-P10-Art 首稿。保留六个 SVG 转制操作图标，P12 自绘 `ic_distance.xml`。[来源包、首稿摘要及虚线转换](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/THIRD_PARTY_NOTICES.md#L64-L70)

[Blender 源](art/p10/)导出[11件 GLB](app/src/main/assets/models/)，含重制站体、黑石、底座、控制台、观察腔、坐标仪、三件标记（档案改近邻仪）与双铭牌。P14 细化黑石及仪器。原创几何、星野、刻尺和嵌图用 MIT。Blender 5.3.0 与 glTF 导出器许可见应用包 Contents/Resources/text/。

[Y 系列入选7图](art/p16/selected/Y_station/)，[A–F、X 归档31图](art/p16/archive/)。A–F 用原创画、课程数据与 RC1 实景，D 用 P10 矢量。X、Y 用 C 构图、F 图标、RC2 四图。Y 原海报同 C，1.0.0 改双海报、换四幅模拟器实景。版本码 8 用团队原创 [Y 图标](art/p16/selected/Y_station/icon_1024.jpg)替换 P10 启动矢量，按项目 MIT 分发。A–C、1.0.0 新排字用 Noto Sans/Serif CJK，其余新排字用简中思源黑体／宋体。SIL OFL 1.1，除 Y 图标外，参赛图与字体均不入包。[来源](art/p16/README.md) · [Noto CJK](https://github.com/notofonts/noto-cjk) · [思源黑体](https://github.com/adobe-fonts/source-han-sans) · [思源宋体](https://github.com/adobe-fonts/source-han-serif)

- [包内资源表](app/src/main/assets/legal/resources.txt)列27段 AAC（配乐1、讲解23、反馈3）。[原创《静轨》](tools/generate_station_audio.py)用 NumPy 2.5.3、FFmpeg 9.1 离线合成，MIT，无外部采样。
- 原创讲解用 [Qwen3-TTS-12Hz-1.7B-CustomVoice](https://huggingface.co/Qwen/Qwen3-TTS-12Hz-1.7B-CustomVoice) 预设 Dylan，无人声克隆。[MLX 社区量化权重](https://huggingface.co/mlx-community/Qwen3-TTS-12Hz-1.7B-CustomVoice-4bit/tree/f35faf19b0cc2160865af64ecf0f22f83d335135)（Apache-2.0）、[MLX Audio](https://github.com/Blaizzy/mlx-audio) 0.6.10、FFmpeg 及校听用 Qwen3-ASR-0.6B 仅供开发，只分发 AAC。[生成脚本](tools/generate_narration.py) · [文本与成品摘要](tools/narration_manifest.json)
- RC1–RC3 用原创环境音 station。按步 ID 用 [eSpeak NG](https://github.com/espeak-ng/espeak-ng)、[espeakng-loader 0.2.4](https://pypi.org/project/espeakng-loader/0.2.4/) 朗读23段原创课文，FFmpeg 编码 AAC。引擎适用其 GPL，文本和输出用 MIT。[输出权利说明](https://sourceforge.net/p/espeak/discussion/538920/thread/c6944a60/)
- A00-T08 用 Leon Lin 的 Earshot 1.0.0（2026-11-29）制3段反馈音。[脚本](tools/generate_feedback_audio.py)存种子与配方。工具 MIT，成品可商用、免署名。RC1 单音自制。[固定源码与条款](https://github.com/Leonxlnx/earshot/tree/7a7f7c5c70d4a763a1eca4b3666af7c77e313f97#licence)

三课原生几何聚焦框与单次轨迹参考 [PixelFX Scanner](https://github.com/patch-gg/pixelfx/blob/main/src/fx/scifi/scanner.js) 的开角取景框和 [Elemental Sandbox](https://github.com/achrefelouafi/LinearAbiltyCastingThreeJS) 的路径、边界与时序。两库代码、字体、角色、环境图、精灵表不入包。

Tripo、SGS 仅候选，各核额度与权利。2026-11-09 转录每队5000积分／约200模型及[教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink)，无到账或使用记录。

## 7. 登记与发布核对
变更登记名称、版本／提交、摘要、来源、取得日、权利凭据、用途及路径、修改、入包、署名／NOTICE／全文位置、核对日。数据记种子／枚举，生成物记工具、输入授权、任务、提示词及原件摘要。

同步包内映射，按成品核对。[RC1](history.md#p15-本地发布候选-rc1) · [RC2](history.md#p15-本地发布候选-rc2) · [RC3 验证](history.md#p16-t01-jdk-17-与-rc3)
