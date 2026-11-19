# Third-Party Notices

2026-11-18。项目源码采用[MIT](LICENSE)，Copyright (c) 2026 lcy0121。第三方组件保留各自的许可与声明。

## 1. 当前范围与原文

当前工程源自Stage templates6.1.0，SDK6.2.8；debug／release各**95个唯一外部物理运行时artifact**，含直接／传递项，不重复计BOM／重复解析行。A00-T04替换11个PICO组件（7项6.2.8、4项Compose衍生2.1.2），其余84项不变；P09／A00-T05未增加或升级外部依赖。历史94→95及逐轮证据归history，不代表P15最终release／原生库／资源分发验收。

完整坐标、版本、artifact SHA-256、POM许可与notice来源映射见[dependencies.json](app/src/main/assets/legal/dependencies.json)；取得的原始声明按内容去重保存在[legal/notices](app/src/main/assets/legal/notices/)，与[项目MIT副本](app/src/main/assets/legal/project-license.txt)、[PICO工具原许可](app/src/main/assets/legal/pico-spatial-tools-license.txt)一起进APK。原文不改写，不以SPDX／URL替代必须附带的文本。历史核验和来源原记录见history。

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

完整95项物理组件由上述JSON逐项登记，其中包含直接依赖，不将平台BOM重复算作二进制。主要传递系列为：AndroidX Activity1.10.1、Compose1.10.4、Lifecycle2.10.0、SavedState1.4.0、Fragment1.8.9、Window1.5.0，以及Kotlin协程1.9.0／序列化1.7.3、JetBrains annotations23.0.0、JSpecify1.0.0、Guava ListenableFuture1.0等；其余AndroidX组件保持各自实际版本，不用此摘要替代完整清单。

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

setup0.7额外安装的开发工具：托管CN APS0.1.7、Auth0.1.21、Release0.1.10、SGS0.1.13，来源为该CLI的固定工具目录，位于`~/.pico/bin`及CLI管理的包目录，保留发行包附带LICENSE／NOTICE；它们不进入APK。本轮仅验证安装与版本目录，没有登录、生成、积分／交易查询、上传或发布，也未接受新的收费／素材分发条件。Unity CLI1.0.0由setup报告安装，但后续入口探测未找到，状态据实列在技术文档，不称Unity开发已配置。CLI内新增Agent协议／适配器等npm依赖仅供开发，CLI0.7的LICENSE／ThirdPartyNoticeText.txt随本机原包保留，不套作产品运行时许可。

## 5. 改编代码与阅读参考

已改编[官方Stage6.1.0模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)：PICO版权及SDK条款，原许可见assets/legal。保留SpatialApplication／LaunchActivity／DefaultStage入口，调整包名、名称、版本并扩展原生场景；移除示例box.usdz、模板PNG／3D图标与占位测试。不能用其他示例仓库Apache／CC许可套用本模板。

Welcome Space／SpatialUI Samples仅阅读核对API，未复制文件；未来引入按具体提交／文件查LICENSE／NOTICE。DataStore为已放弃候选，实际Android AtomicFile是平台API，无新增存储包。Gradle Wrapper原始许可头保留，wrapper.jar由官方Gradle8.13生成。

A00-T04未复制新模板／Three.js示例或引入生成素材；原Stage改编代码及其6.1.0来源许可继续保留，依赖升级不改写旧来源。

core数学／判定为原创MIT，自行实现投影、3×3 Jacobi PCA、映射；[Anderson报告](https://library.eecs.utk.edu/files/ut-cs-00-454.pdf)仅数学背景，未复制文献代码、未引数值运行时库。固定种子参考样本／TSV是原创数据和计算结果，不将文献／NumPy许可误套为项目源码许可。

P05–P09加载／状态／存档／输入／Presenter／原生窗口、程序化黑石、点、方框、残差、网格、72段圆及标记均原创，复用PICO公开基础几何／材质API与SpatialUI。测试APK的P07HierarchyProbe只调用Android公共UiAutomation／Accessibility，不复制平台实现、无额外库，不随产品分发。未复制知识库示例业务／美术。A00-T05的语义绑定、输入受理及契约／ROM检查为项目原创，复用已登记SDK6.2.8与Android公开API；SDK解析器诊断及字节码只读研究留系统临时目录，没有复制进产品或替换第三方库。P09的PanelSurfaceProbe仅在开发主机用既有JDK标准ImageIO只读PNG，无新外部包，不随APK分发。

## 6. 资源与候选

项目原创并按MIT分发的资源包括[四份课程JSON](app/src/main/assets/content/)、确定性枚举数据、中文文案、两份档案、两套配对及结尾。外部字体、课程数据和录音均未引入。

**模型与图标。** 同伴提供的 `Dimensional-Traces-P10-Art` 首稿用Python、NumPy、Pillow和CairoSVG生成，来源包与首稿摘要见[原始清单](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/THIRD_PARTY_NOTICES.md#L64-L70)。保留原创矢量启动图标与六个由SVG转制的操作图标；投影虚线展开为逐段路径。当前[模型目录](app/src/main/assets/models/)有九个GLB，包括三个入口标记、黑曜石碑monolith、阶梯底座plinth、observatory与下述三件仪器。观测站替换首稿megastructure，几何、配色和甲板纹理由[仓库脚本](tools/generate_observatory.py)生成。

**黑石与仪器（2026-11-19）。** 黑石的圆角几何、抛光表面、粗糙度与反光纹理，以及配套底座，均由本项目的[黑石生成脚本](tools/generate_monolith.py)制作。 本项目用[生成脚本](tools/generate_instruments.py)和原有GLB写入器制作 `console_chassis`、`optical_chamber`、`coordinate_comparator`。外壳、镜片、百叶、紧固件、分度线及顶点配色均为原创；使用Python标准库生成，随APK依项目MIT分发。

新增assets/audio下station.m4a（合成机械环境声）、signal.m4a（短反馈）及17份以课程步骤ID命名的CMN中文讲解，原文来自项目原创lessons.json。tools/generate_station_audio.py在开发机使用[eSpeak NG](https://github.com/espeak-ng/espeak-ng)、[espeakng-loader 0.2.4](https://pypi.org/project/espeakng-loader/0.2.4/)与FFmpeg AAC编码；APK仅含生成音频。项目按MIT分发自有文本与音频，[eSpeak作者关于合成输出权利的说明](https://sourceforge.net/p/espeak/discussion/538920/thread/c6944a60/)区分文本／音频权利与引擎本身GPL许可。本次未使用外部音效库、在线语音或生成服务。

Tripo赛事公告与SGS是候选资源通路。2026-11-09转录的“每队5000积分／约200模型”及[教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink)未形成到账、使用或分发记录。二者的额度和条件分别核实。

## 7. A00-T04实际依赖复核

A00-T04逐项重审两种变体、POM、AAR／JAR与嵌套声明。SDK迁移涉及11个PICO坐标，其余84项不变；66个内嵌声明条目对应两份去重全文。快照登记日期见JSON，复核日期与范围见[历史](history.md)。

## 8. 登记与发布核对

正式条目须含：名称／坐标、固定版本／提交／摘要、类别（APK直接／传递、仅开发、改编代码、资源）、来源与取得日期、许可与原版权、证据文件／URL、用途／路径、修改、是否随APK、须保留署名／NOTICE／全文、实际告知位置、核对日期／状态。自制数据另记种子或枚举方法；生成资源另记工具、输入授权、任务／提示词、原件摘要和修改。

新增／升级／删除／改编／替换时更新本文件与包内映射。P15对最终APK、release闭包、原生库和素材路径复核，未知许可不能标已核对；实际必须附带原文不可只放链接。工具安装、官方澄清和各次95项哈希核对详见history，分支与授权仅按AGENTS／plan，不新增无关根目录报告。
