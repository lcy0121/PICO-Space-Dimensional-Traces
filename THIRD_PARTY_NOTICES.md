# Third-Party Notices

更新：2026-11-12。本项目[MIT License](LICENSE)，Copyright (c) 2026 lcy0121；第三方各自条款独立适用，MIT不改变仓库私有性。结构参考[dsh-plugin-compat-check的告知](https://github.com/lcy0121/dsh-plugin-compat-check/blob/main/THIRD_PARTY_NOTICES.md)，未复制其依赖／项目许可。

## 1. 当前范围与原文

当前P08开发工程沿用Stage templates6.1.0／SDK6.1.9，debug／release各**95个唯一物理运行时artifact**，包含直接与传递项，不重复计BOM或解析列表重复项。P02／P04历史为94，P05增加serialization-json-jvm后为95，P06–P08无新增／升级。此为已构建开发变体登记，非P15最终release／原生库／资源完整分发验收。

完整坐标、版本、artifact SHA-256、POM许可与notice来源映射见[dependencies.json](app/src/main/assets/legal/dependencies.json)；取得的原始声明按内容去重保存在[legal/notices](app/src/main/assets/legal/notices/)，与[项目MIT副本](app/src/main/assets/legal/project-license.txt)、[PICO工具原许可](app/src/main/assets/legal/pico-spatial-tools-license.txt)一起进APK。原文不改写，不以SPDX／URL替代必须附带的文本。历史核验和来源原记录见history。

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

完整95项物理组件由上述JSON逐项登记，其中包含直接依赖，不将平台BOM重复算作二进制。主要传递系列为：AndroidX Activity1.10.1、Compose1.10.4、Lifecycle2.10.0、SavedState1.4.0、Fragment1.8.9、Window1.5.0，以及Kotlin协程1.9.0／序列化1.7.3、JetBrains annotations23.0.0、JSpecify1.0.0、Guava ListenableFuture1.0等；其余AndroidX组件保持各自实际版本，不用此摘要替代完整清单。

许可来源已核对实际缓存POM和AAR／JAR内文本。Guava ListenableFuture1.0从父POM `guava-parent:26.0-android`继承Apache-2.0；不能因子POM没列许可证就标记未知或无许可。PICO的4个Compose衍生组件 `com.pico.spatial.ui.foundation:foundation-android:1.2.5` 与 `com.pico.spatial.ui:ui-android`／`ui-graphics-android`／`ui-text-android:1.2.5` 的POM列Apache-2.0，AAR内还附PICO专有声明，原文均保留，不能只登记Apache。其余7个PICO6.1.9运行时组件按SDK条款登记，不从空POM许可推断为MIT。

原始PICO声明仍含旧NDA文字，包括部分AAR内部文本；2026-11-10官方针对原话题明确CLI、Spatial SDK及工具链已正式外发、无需签NDA，并确认文字未删除，A00-T03已关闭。原始文本及[官方答复来源](history.md)同时保留；这不改写其他SDK条款或授予所有独立素材的任意分发权。发布前继续按P15复核最终APK依赖及各原生组件的完整告知。


## 4. 仅开发／构建工具

| 工具 | 版本／来源／许可与保留位置 |
| --- | --- |
| PICO CLI | 0.6.1，官方npm包；PICO Immersive Pte. Ltd.，LICENSE引用[PICO SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，ThirdPartyNoticeText.txt随本机包保留 |
| Editor／Emulator／知识与模板 | 6.1.9／6.1.0／agent-vault6.1.2／templates6.1.0，官方流程；package.xml的pico-spatial-tools-license有旧NDA字样，按第3节具体官方澄清处理，不推定用户签过协议，不改上游原文 |
| PICO Agent插件 | spatial0.6.1／general0.1.1，来自[PICO-Intelligent-Plugins](https://github.com/Pico-Developer/PICO-Intelligent-Plugins)，按各文件许可；公共插件许可不扩展至工具下载包。general5＋spatial1条Codex hook注册来自host-assets/codex/hooks/hooks.json，非APK／Git hooks，注册不表示获批或行为审计通过 |
| OpenJDK | Homebrew21.0.13（实际build21.0.13.0.3），发行包GPLv2 with Classpath Exception等原告知随本机保留，不扩展至应用代码 |
| Google Android SDK | cmdtools23.0（Android CLI1.1.16717390）、platform-tools37.0.1、API35r2、Sources35r1、BuildTools35.0.0；[官方目录](https://dl.google.com/android/repository/repository2-1.xml)，~/Library/Android/sdk，适用[SDK许可](https://developer.android.com/studio/terms)与各包NOTICE；licenses/android-sdk-license由官方流程保存，不打入APK |
| Gradle／Kotlin | Wrapper8.13，本机官方发行生成；脚本Apache-2.0头保留，发行LICENSE／NOTICE留本机。Kotlin JVM／Android插件2.1.20，构建工具不等于应用运行时 |
| Graphify | uv安装0.6.2，实际METADATA为MIT；用户uv tools目录，仅知识查询 |
| 飞书CLI／技能 | [@larksuite/cli1.0.99](https://www.npmjs.com/package/@larksuite/cli/v/1.0.99)，[larksuite/cli](https://github.com/larksuite/cli)，MIT，Copyright (c) 2026 Lark Technologies Pte. Ltd.；全文/opt/homebrew/lib/node_modules/@larksuite/cli/LICENSE。lark-shared1.1.0／lark-im1.0.0固定提交8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，各补同提交MIT；2026-11-10安装并只读验证指定话题，未引入聊天／媒体为产品资源 |
| JVM测试 | junit:junit:4.13.2（实际POM EPL-1.0）、传递org.hamcrest:hamcrest-core:1.3（BSD），仅testImplementation，不进产品APK |
| 独立数学参考 | 本机NumPy2.5.3，License-Expression为BSD-3-Clause AND 0BSD AND MIT AND Zlib AND CC0-1.0，原文／原生组件告知留本机；[eigh文档](https://numpy.org/doc/stable/reference/generated/numpy.linalg.eigh.html)。仅开发生成原创TSV，不复制NumPy源码或打包Python |

## 5. 改编代码与阅读参考

已改编[官方Stage6.1.0模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)：PICO版权及SDK条款，原许可见assets/legal。保留SpatialApplication／LaunchActivity／DefaultStage入口，调整包名、名称、版本并扩展原生场景；移除示例box.usdz、模板PNG／3D图标与占位测试。不能用其他示例仓库Apache／CC许可套用本模板。

Welcome Space／SpatialUI Samples仅阅读核对API，未复制文件；未来引入按具体提交／文件查LICENSE／NOTICE。DataStore为已放弃候选，实际Android AtomicFile是平台API，无新增存储包。Gradle Wrapper原始许可头保留，wrapper.jar由官方Gradle8.13生成。

core数学／判定为原创MIT，自行实现投影、3×3 Jacobi PCA、映射；[Anderson报告](https://library.eecs.utk.edu/files/ut-cs-00-454.pdf)仅数学背景，未复制文献代码、未引数值运行时库。固定种子参考样本／TSV是原创数据和计算结果，不将文献／NumPy许可误套为项目源码许可。

P05–P08加载／状态／存档／输入／Presenter／原生窗口、程序化黑石、点、方框、残差、网格、72段圆及标记均原创，复用PICO公开基础几何／材质API与SpatialUI。测试APK的P07HierarchyProbe只调用Android公共UiAutomation／Accessibility，不复制平台实现、无额外库，不随产品分发。未复制知识库示例业务／美术。

## 6. 资源与候选

已使用：[原创XML图标](app/src/main/res/drawable/ic_launcher.xml)、中文说明／提示／解释与两条内嵌线索、[assets/content](app/src/main/assets/content/)三份JSON及有限确定性枚举数据，均项目原创MIT；无外部字体、模型、纹理、音频或课程数据。正式档案／谜题仍待P09。许可告知本身是第三方原文。

每项新资源登记作者／来源URL、版本／取得日期、具体文件、许可／授权证据、修改、随APK分发权、署名与告知位置；自制随机数据写生成方法／种子，枚举注明无随机。课件、影视、音乐或网络图片可访问不等于可打包。生成产物另记工具、日期、提示词、输入来源、后续修改与项目路径，不自动标开源许可或冒称外部开源项目。

**Tripo未引入：**2026-11-09用户转录公告称每队5000积分／约200模型，[教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink)正文未读到；无到账、API调用、生成／下载或分发许可记录。未来采用再核对服务条件、输入来源、生成记录及模型随包要求，候选不计APK依赖／已获授权。

## 7. 登记与发布核对

正式条目须含：名称／坐标、固定版本／提交／摘要、类别（APK直接／传递、仅开发、改编代码、资源）、来源与取得日期、许可与原版权、证据文件／URL、用途／路径、修改、是否随APK、须保留署名／NOTICE／全文、实际告知位置、核对日期／状态。此格式本身不是实际依赖。

新增／升级／删除／改编／替换时更新本文件与包内映射。P15对最终APK、release闭包、原生库和素材路径复核，未知许可不能标已核对；实际必须附带原文不可只放链接。工具安装、官方澄清和各次95项哈希核对详见history，分支与授权仅按AGENTS／plan，不新增无关根目录报告。
