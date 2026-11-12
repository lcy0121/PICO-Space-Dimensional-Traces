# Third-Party Notices

更新：2026-11-12。

本文件记录项目实际引入或分发的第三方软件、代码和资源。项目采用根目录的 [MIT License](LICENSE)，版权为 Copyright (c) 2026 lcy0121；第三方内容保留其自身许可证、版权与告知要求。

结构参考 [dsh-plugin-compat-check 的 THIRD_PARTY_NOTICES.md](https://github.com/lcy0121/dsh-plugin-compat-check/blob/main/THIRD_PARTY_NOTICES.md)，不复制该项目的依赖清单、版本、项目许可证或与项目无关的许可正文。

## 1. 当前清单范围

2026-11-11已构建P05开发APK，沿用官方Stage6.1.0模板与SDK6.1.9。当前清单依据实际Gradle debug／release运行时各95个物理组件；这是开发构建的依赖登记，不替代P15对发布APK、原生库和最终资源的分发核对。

全部坐标、版本、实际artifact SHA-256、POM许可与包内notice来源映射见 [dependencies.json](app/src/main/assets/legal/dependencies.json)。保留取得的原文位于 [legal/notices](app/src/main/assets/legal/notices/)，按内容去重，不改写文本；它们和项目MIT文本及原始PICO工具许可同时打入APK的assets/legal。

## 2. 随 APK 分发的直接依赖

| 依赖 | 本次实际版本 | 许可／来源与用途 |
| --- | --- | --- |
| `com.pico.spatial:bom` | 6.1.9（平台约束，不是二进制） | [PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，通过官方Volcengine Maven仓库解析 |
| `com.pico.spatial.core:core`；`com.pico.spatial.ui:platform`／`foundation`／`design`；`com.pico.spatial.sense:sense`；`com.pico.spatial.tracking:tracking` | 6.1.9 | PICO Immersive Pte. Ltd.及关联方；SDK／SpatialUI／输入运行时，不能视为项目MIT代码 |
| `androidx.core:core-ktx` | 请求1.13.0，实际1.16.0 | Apache-2.0；AndroidX／Google Maven |
| `androidx.annotation:annotation` | 请求1.7.0，实际JVM组件1.9.1 | Apache-2.0；AndroidX／Google Maven |
| `androidx.appcompat:appcompat` | 1.6.1 | Apache-2.0；AndroidX／Google Maven |
| Compose UI tooling／preview | 1.10.4 Android组件 | Apache-2.0；官方模板引入，当前debug／release解析均包含tooling，不声称发布包已精简 |
| `org.jetbrains.kotlinx:kotlinx-serialization-json` | 1.7.3（JVM实际组件json-jvm） | Apache-2.0；JetBrains／Maven Central，P05本地JSON解析；POM许可已核对，JAR无额外内嵌notice |
| `org.jetbrains.kotlinx:kotlinx-coroutines-core` | 1.9.0（复用原有JVM运行时） | Apache-2.0；JetBrains／Maven Central，P05事务与StateFlow |
| Kotlin标准库 | 2.1.20 | Apache-2.0；JetBrains／Maven Central，由Kotlin插件引入 |

## 3. 随 APK 分发的传递依赖

完整94项物理组件由上述JSON逐项登记，其中包含直接依赖，不将平台BOM重复算作二进制。主要传递系列为：AndroidX Activity1.10.1、Compose1.10.4、Lifecycle2.10.0、SavedState1.4.0、Fragment1.8.9、Window1.5.0，以及Kotlin协程1.9.0／序列化1.7.3、JetBrains annotations23.0.0、JSpecify1.0.0、Guava ListenableFuture1.0等；其余AndroidX组件保持各自实际版本，不用此摘要替代完整清单。

许可来源已核对实际缓存POM和AAR／JAR内文本。Guava ListenableFuture1.0从父POM `guava-parent:26.0-android`继承Apache-2.0；不能因子POM没列许可证就标记未知或无许可。PICO的4个Compose衍生组件 `com.pico.spatial.ui.foundation:foundation-android:1.2.5` 与 `com.pico.spatial.ui:ui-android`／`ui-graphics-android`／`ui-text-android:1.2.5` 的POM列Apache-2.0，AAR内还附PICO专有声明，原文均保留，不能只登记Apache。其余7个PICO6.1.9运行时组件按SDK条款登记，不从空POM许可推断为MIT。

原始PICO声明仍含旧NDA文字，包括部分AAR内部文本；2026-11-10官方针对原话题明确CLI、Spatial SDK及工具链已正式外发、无需签NDA，并确认文字未删除，A00-T03已关闭。原始文本及[官方答复来源](history.md)同时保留；这不改写其他SDK条款或授予所有独立素材的任意分发权。发布前继续按P15复核最终APK依赖及各原生组件的完整告知。

## 4. 开发与构建工具

已本机安装 PICO CLI0.6.1 与 Homebrew OpenJDK21.0.13，均为开发工具，不是 APK 运行时组件。CLI 来源为官方 npm 包，版权 PICO Immersive Pte. Ltd.，LICENSE 引用 [PICO SDK License Terms](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，包内另有 ThirdPartyNoticeText.txt，随本机包保留；OpenJDK 来源 Homebrew openjdk@21，遵循其发行包所附 GPLv2 with Classpath Exception 等告知，不把其许可扩展到应用代码。已引入的项目运行时依赖见第2、3节。Editor6.1.9／Emulator6.1.0 元数据引用含 NDA 前置条件的 `pico-spatial-tools-license`，该遗留文本按第3节官方澄清处理，不推定用户曾签署NDA；SDK不随项目变为MIT。

已安装的 Google Android 开发组件：Command-line Tools23.0（含Android CLI1.1.16717390）、platform-tools37.0.1、Android API35 r2、Sources35 r1、Build Tools35.0.0。来源为 [Google官方工具目录](https://dl.google.com/android/repository/repository2-1.xml)，均在本机 `~/Library/Android/sdk`，遵循 [Android SDK License](https://developer.android.com/studio/terms) 及各包随附的 NOTICE／许可；`licenses/android-sdk-license` 已由官方安装流程保存，不随项目当作APK组件分发。

公共 PICO 插件spatial0.6.1／general0.1.1已注册到本机Codex，来自 [PICO-Intelligent-Plugins](https://github.com/Pico-Developer/PICO-Intelligent-Plugins)，按各文件／插件随附许可使用；它们的公共许可不扩展到工具下载数据包。agent-vault6.1.2和templates6.1.0已由官方流程下载到本机，实际package.xml同样引用含NDA前置的许可；此前暂停查询／构建，现依据官方答复恢复；这不替代实际引入资源及APK依赖的分发许可核对。本轮已导入官方Stage模板必需入口与构建配置，示例box.usdz和模板图标未采用。Gradle8.13作为Wrapper构建工具，生成脚本保留Apache-2.0头部；完整发行包LICENSE／NOTICE留在本机分发目录。新增的Editor6.1.9／Emulator6.1.0也只作为本机开发工具，不进入APK。Graphify0.6.2通过uv安装，实际METADATA标为MIT，运行时位于用户uv tools目录，仅用于开发知识查询。

飞书上下文读取开发工具已于2026-11-10安装到用户本机：`@larksuite/cli@1.0.99`，来自[官方npm包](https://www.npmjs.com/package/@larksuite/cli/v/1.0.99)与[larksuite/cli](https://github.com/larksuite/cli)，MIT，Copyright (c) 2026 Lark Technologies Pte. Ltd.。CLI完整LICENSE保留在 `/opt/homebrew/lib/node_modules/@larksuite/cli/LICENSE`。配套 `lark-shared`、`lark-im`技能来自同仓库固定提交8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，安装于用户Codex技能目录，各自补存同提交的MIT LICENSE。本条归类为仅开发工具与Agent技能，不是改编入产品的代码或APK组件；用户已自行完成账号授权，本轮已只读验证指定外部比赛群话题；未引入飞书聊天或媒体为产品资源。

P03新增的JVM测试仅使用`junit:junit:4.13.2`及其`org.hamcrest:hamcrest-core:1.3`传递依赖，分别按实际缓存POM的EPL-1.0和BSD许可登记；只在testImplementation中，不进入应用运行时或APK。原生几何、控件文案和验证脚本为项目原创；未复制知识库示例文件或引入模型／纹理／音频。

## 5. 参考或改编的代码

已改编官方Stage6.1.0生成模板：来源为[官方模板包](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)，PICO版权及SDK条款适用；原始工具许可保留在 `assets/legal/pico-spatial-tools-license.txt`。保留SpatialApplication／LaunchActivity／DefaultStage入口，调整包名、应用名称及版本，增加最小空间启动面板，移除示例模型、模板图片与占位测试。原生调用依据本机6.1知识库和模板，不将其他示例仓库的Apache／CC许可套用到本模板。

Welcome Space／SpatialUI Samples仍仅阅读参考，未复制；若后续引入，逐文件核对对应提交的LICENSE／NOTICE。DataStore为已放弃的早期候选，P05采用平台AtomicFile，当前未加入DataStore。生成的Gradle Wrapper保留其原始脚本许可头；`gradle-wrapper.jar`由本机官方Gradle8.13生成。

## 6. 模型、图片、材质、字体、声音与数据

当前产品图标为项目原创XML矢量几何（`app/src/main/res/drawable/ic_launcher.xml`，项目MIT），启动文字为原创文案。官方模板box.usdz、PNG图标和3D图标未保留，未引入外部字体、声音、纹理、课程数据。许可告知资源是第三方原文，见前节。引入每项新资源时记录：作者／来源 URL、版本或下载日期、具体文件、许可文本或授权证据、随应用分发权限、署名要求及修改情况。免费不等于无授权条件。

自制数据标明生成方法和种子；外部数据单独核对许可。课程课件、影视、音乐和互联网图片不能因可访问而直接打包。

生成式工具产物另行记录工具、生成日期、提示词、输入来源、后续修改和项目文件路径，不自动标为某个开源许可证，也不冒称为外部开源项目。

**候选服务，未引入：Tripo API赛事积分。**用户2026-11-09提供的比赛群公告称每队5000积分、可生成200个3D模型，附[积分发放教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink)。项目无额度到账、API调用或生成／下载模型的记录，无Tripo资源。教程正文本轮未能读取，免费额度不等于模型已获分发许可；实际采用时再记录服务适用条款、生成记录、输入来源、模型文件及随包使用要求。不把候选额度登记为APK依赖或已取得的授权。

## 7. 每项正式登记格式

以下为填写格式，不是实际依赖：

```text
名称／坐标：
锁定版本／提交／文件摘要：
类别：APK 直接／APK 传递／仅开发／改编代码／资源
来源与取得日期：
许可证及原始版权：
许可证据文件或 URL：
用途与本项目路径：
是否修改及修改说明：
是否随 APK 分发：
要求保留的署名、NOTICE、许可全文：
实际告知位置：
核对日期与状态：
```

## 8. 许可正文与发布核对

已取得的完整许可正文保存在app/src/main/assets/legal并随当前APK打包，具体原文路径与逐组件映射见第1节。依赖新增或变化时继续保留实际要求的完整文本，不只用SPDX名称或URL替代须随分发提供的声明。当前资源不代替发布前对最终变体、原生库及素材告知的复核。

在引入、升级、删除、改编依赖或更换资源时同步更新本文件。发布前核对实际 APK、Gradle 发布闭包和素材路径；未知许可条目不得在“已核对”状态下分发。项目根目录不因此新增无关报告文件。

分支：每P项一个、每A项-T项各一个，修订复用；映射见plan，过程见history。

PICO插件的宿主钩子也属于开发工具引入范围：general0.1.1带5条Codex hook注册，spatial0.6.1另带1条。来源为已安装插件的 `host-assets/codex/hooks/hooks.json`，不属于APK依赖，也不是本仓库Git钩子。本条仅记录来源与数量，不表示这些钩子已获用户批准或已完成行为审查。

P04依赖核对（2026-11-10）：新增core为项目原创MIT代码，自行实现投影、3×3 Jacobi PCA、映射与判定，不引入第三方运行时数值库。app依赖自有core模块；debug／release各94个外部运行时artifact的坐标与SHA-256重新核对，均与dependencies.json一致，未因新增模块扩大第三方APK闭包。core测试复用JUnit4.13.2／Hamcrest1.3，Kotlin JVM插件与既有2.1.20一致。

独立参考生成工具使用本机已有NumPy2.5.3（NumPy Developers，本机发行包License-Expression为`BSD-3-Clause AND 0BSD AND MIT AND Zlib AND CC0-1.0`，原文及原生组件告知保留于本机安装目录），来源[NumPy官方文档](https://numpy.org/doc/stable/reference/generated/numpy.linalg.eigh.html)。仅在开发时运行，不进入Gradle运行时或APK。固定种子样本和参考TSV为本项目原创数据／计算结果；未复制NumPy源代码。Jacobi数学背景参考[Anderson报告](https://library.eecs.utk.edu/files/ut-cs-00-454.pdf)，Kotlin实现原创，未复制文献代码，不将文献或工具许可套用为项目源码许可。

P05内容资源`assets/content/`的中文讲解、提示、解释、档案与有限数据均为本项目原创确定性枚举，不复制课件或外部数据。JSON库新增物理artifact的坐标／SHA-256记录在dependencies.json，其余既有运行时artifact未变；Android AtomicFile为平台API，不引入DataStore或额外存储包。

P06沿用同一SDK／运行时，不新增第三方库、字体、图标、模型、纹理或音频。黑石与数据点等程序化几何、输入适配及窗口代码为项目原创，主题仍消费PICO SpatialUI。公开文档与示例仅用于核对API，未复制示例业务／美术资产；构建产物许可登记仍按实际运行时闭包复核。

P07投影呈现、原生记录板／方框／残差、自检与PCA参考适配为项目原创，沿用P04算法和独立参考数据。仅测试APK的P07HierarchyProbe调用Android公共UiAutomation／Accessibility API，不引入第三方库或复制平台实现。产品debug／release运行时仍为同一95个物理artifact；未新增字体、图标、模型、纹理、音频或网络服务。

P08（2026-11-12）：原空间方块／球、网格、72段解析圆和映射标记均为项目原创程序化几何，复用既有PICO公开基础网格／材质API及原创固定数据，没有新增模型、纹理、字体、声音或运行时依赖。测试复用已登记的Android公共UiAutomation与既有依赖；无新增第三方资源分发。
