# 技术栈与开发工具

2026-11-23。维迹的 namespace 和 applicationId 均为 `com.lcy.spatiallearning`。产品、待办和验收见[设计](design.md)、[计划](plan.md)、[历史](history.md)。

## 1. 总体路线与边界

原生Kotlin／Compose／PICO Spatial SDK，CLI编排、Gradle构建APK，目标兼容PICO OS6.2及更新版本。产品核心离线、无账号／后端／在线推理／任意数据导入；开发下载依赖和文档需网络。HTML／生成图仅可作临时讨论参考，不是原生交付。

独立core负责Double数学／判定，app负责内容、唯一学习状态／协程Flow、AtomicFile版本存档与SpatialUI／三维适配；不嵌Python／PyTorch。当前只有投影／PCA与映射两专题，两专题音频已随包交付，独立KNN排在P11结束后开发；P09档案／可选匹配的原生验收已通过，详见plan／history。运行时无INTERNET，allowBackup=false；Merged Manifest仅额外生成应用内部signature权限`com.lcy.spatiallearning.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`。

## 2. 安装与验证入口

工具版本与持久路径见第4节，构建命令见[README](README.md)。Spatial项目用CLI setup与configure接入工具，运行前查当前版本help并按[AGENTS](AGENTS.md)保全项目规则。官方入口见[通用初始化](https://developer.picoxr.com/document/pico-cli/quickstart-common/)、[Spatial原生路线](https://developer.picoxr.com/document/pico-cli/quickstart-spatial/)与[PDC说明](https://developer-cn.picoxr.com/document/pico-unity-quickstart/pdc-basic-info/)。

P10 的九件随包模型均有本机 Blender 5.3.0 可编辑源文件。修改相应的 `.blend` 后，在仓库根目录执行以下命令，重新导出到应用的模型目录。

```sh
/Applications/Blender.app/Contents/MacOS/Blender --background --factory-startup --python-exit-code 1 --python tools/export_p10_blender.py
```

## 3. 外部资源、许可及Agent工具

官方初始化与匹配工具来源、早期安装／咨询细节见history原文索引；PICO工具正式外发无需NDA的2026-11-10具体澄清关闭A00-T03，遗留许可原文不改，其他SDK／独立资源条款仍适用，详见[许可告知](THIRD_PARTY_NOTICES.md)。

Tripo赛事公告的每队5000积分／约200模型仍是未验证候选：教程正文未读到，无到账／有效期／调用下载或分发许可证据，不能等同SGS余额。采用前核输入、预算、生成／模型权利，成品离线打包，不改变核心离线。

飞书仅开发上下文：本机lark-cli1.0.99（/opt/homebrew/bin）、lark-shared1.1.0／lark-im1.0.0固定官方提交8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，MIT全文随本机保留。用户自行授权后仅只读指定话题；写scope不等于发言授权，不降级钥匙串，跳过postinstall时只执行已审阅的该包安装脚本。安装／回复ID证据见history，不进入APK。

PICO Codex钩子当前来自General0.2.0的host-assets/codex/hooks/hooks.json，共7注册（UserPromptSubmit1、PreToolUse2、PostToolUse2、PostToolUseFailure2）；Spatial0.7.0不另注册。旧General5＋Spatial1为历史状态。非仓库Git hooks，注册不等于单独批准或完整隐私审计；不据Workflow上传事件默认关闭推断全部CLI／Hook遥测关闭。详见history与notices。

## 4. 已验证版本与持久路径

下表为2026-11-15 A00-T04实际安装／验证状态；P02–P08旧版本证据保留在history，不以当前版本追改旧验收。

| 组件 | 实际版本／位置 | 证据范围 |
| --- | --- | --- |
| 宿主 | macOS26.6(25G72)、arm64 Apple M5、24GiB | 单模拟器，不推定设备性能 |
| Node／npm／Git | 26.13.1／11.20.0／2.56.1，/opt/homebrew/bin | 新登录shell实测；复用已有安装 |
| PICO CLI | public0.7.0，/opt/homebrew/bin/pico-cli | 新登录shell版本／入口通过；官方更新器超时后的同包修复见history |
| SDK | BOM6.2.8，gradle/libs.versions.toml；缓存~/.gradle | 用户明确选择；当前构建与测试见第8节；迁移与原生包归属见history |
| 知识库 | agent-vault6.2.1／knowledge6.2，~/Library/PICO/sdk/6.2/agent-vault/spatial | pull／项目use固定6.2；活跃MCP显式激活→查询→恢复成功，5750节点／105121边 |
| Graphify | 0.6.2，~/.local/bin/graphify，uv环境~/.local/share/uv/tools/graphify-vault | 持久安装，doctor／stdio服务通过 |
| 插件 | General0.2.0用户级~/.codex/plugins/cache/pico-xr/；Spatial0.7.0项目级.agents/skills | 官方setup迁移旧全局Spatial，project configure成功；当前会话可读新技能，必需知识MCP实际可调用 |
| Editor | 6.2.7，~/Library/PICO/sdk/6.2/editor/Spatial Editor.app | 安装校验通过，doctor SUCCESS／usableForBootstrap=true；本轮未启动Editor，旧6.1连接／GUI证据不冒记给6.2 |
| Emulator | 6.2.1，~/Library/PICO/sdk/6.2/emulator；新AVD Dimensional_Traces_6_2在~/.pico/avd | emulator-5554、bootCompleted=true，客体ro.build.display.id=6.2.0，Android API36；应用API35。旧6.1 AVD保留 |
| JDK | Homebrew21.0.13.0.3，注册~/Library/Java/JavaVirtualMachines/openjdk-21.jdk | 新登录shell与实际Gradle通过 |
| Android | ~/Library/Android/sdk；cmdtools23.0（Android CLI1.1.16717390）、platform-tools37.0.1、API35r2、Sources35r1、BuildTools35.0.0 | 构建／ADB／签名／APK元数据通过 |
| 模板／构建 | 原始工程来自Stage templates6.1.0；AGP8.13.2、Kotlin2.1.20、Wrapper8.13及官方SHA | 实际模板替代早期AGP8.8／Gradle8.10.2参考；compile/target/min35、arm64-v8a、JVM11 |

新`/bin/zsh -lc`曾验证JAVA_HOME／ANDROID_HOME／PICO_HOME／PATH；~/.pico/config.json的picoHome指向~/Library/PICO/sdk。Editor／Emulator来自官方中国区sdk_config；不是隔离／临时目录工具。

**本机诊断范围：**A00-T04 root doctor通过现有代理返回PARTIAL、errors=[]：perf依赖、非本项目Unity CLI入口、七文档context警告保留；当时overview旧Emulator信息与随后6.2.1启动分别记录。Editor doctor为usableForBootstrap=true、liveStartupVerified=false，未用旧6.1 GUI证据证明6.2已启动。setup报告Unity CLI1.0.0而后续未找到入口，不追加Unity工程或重跑configure伪造全绿。

`.pico-env.json`为忽略的本机选择：platform=spatial、knowledge6.2、agentVaultWorkspace=6.2/agent-vault/spatial；pull只下载、use才固定选择，磁盘选择与活跃MCP激活分别确认。`.agents/skills`／`.pico`按CLI管理gitignore排除；configure新增根指南已审阅后移除并合入AGENTS。P03–P08旧Codegen契约失败保持历史；0.7只读list／describe不等于托管通过。

**构建标识：**versionCode1／versionName0.1.0-dev、本机debug签名，非发布候选。直接版本／BOM固定、Wrapper校验和固定；**没有Gradle依赖锁文件**。实际debug／release各95个唯一外部物理artifact的坐标／SHA-256／许可映射在assets/legal/dependencies.json（外部解析列表96条含1重复；连自有core为97条，不重复计BOM），P05从94新增JSON后P06–P08未变；A00-T04升级11个PICO物理artifact（7项6.2.8、4项Compose衍生2.1.2），其余84项坐标／SHA不变，全文notice内容仍为原2份，逐项重审并更新快照。P15仍需最终release APK／原生库／素材告知复核。

来源：[CLI0.7.0](https://www.npmjs.com/package/@picoxr/pico-cli/v/0.7.0)、[Stage模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)、[AGP8.13兼容要求](https://developer.android.com/build/releases/agp-8-13-0-release-notes)、[Gradle8.13校验和](https://services.gradle.org/distributions/gradle-8.13-bin.zip.sha256)。失败／恢复／安装摘要见history。

### 4.1 历史实验台及工具选择

P03验证台保留在源码，产品启动走正式中枢。32／64／128点、独立入口与旧工具的实测证据按[原稿](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/technology_stack.md#L63-L76)追溯。

### 4.2 CLI 0.7 的可选工具

CLI 0.7长任务为可选编排；Three.js迁移面向已有WebGL源，SGS为在线模型制作。当前课程离线，无这三项运行时依赖。

## 5. 当前代码结构与入口

```text
gradle/                         版本目录、Wrapper
core/src/main/kotlin/com/lcy/spatiallearning/core/
  math/                         Geometry、ProjectionMath、Pca、FeatureMapping
  lesson/                       通用／投影／映射／档案关系判定（不管理存档进度）
core/src/test/                  数学／判定、独立参考TSV
app/src/main/kotlin/com/lcy/spatiallearning/
  platform/                     Application、LaunchActivity
  content/                      JSON目录与严格校验、旧HomeStage
  state/                        唯一学习状态、Reducer、Service
  data/                         schema3 Codec、Repository、AtomicFile
  spatial/                      场景／输入／生命周期及旧Prototype验证源
  feature/hub/                  中枢／摘要
  feature/projection/           投影呈现、对象池、完成回顾
  feature/mapping/              映射呈现、对象池、完成回顾
  feature/archive/              原生档案、关系匹配、可选结尾
  audio/                        AudioController与前后台资源释放
  ui/                           窗口／设置／退出／主题及旧验证控件
app/src/main/assets/            content四份JSON、legal许可与清单、models九个P10原创GLB、audio十九段离线合成音频
app/src/main/res/               原创启动图标、6个P10线性UI图标、字符串、主题
app/src/test/                   内容／状态／存储／输入／Presenter回归
app/src/androidTest/            P05StorageProbe、P07HierarchyProbe
tools/                         数学参考生成、美术／声音生成、P03／P05–P10及A00-T05／T06验证工具
```

SpatialApplication.launch(::mainApp)→Main.DefaultStage→LearningAccess→HubScene／NativeLearningScene。Main有6个WindowContainer：INFO、CONTROLS、SETTINGS、PROJECTION_DATA、MAPPING_DATA、ARCHIVE；Stage有主内容＋两标题＋结果共4个附件槽，标题／结果按专题复用。Manifest选择Full（style=3），并保留immersion及上下限配置100。KNN入口待P12实现。

P10的 `SceneArt` 声明九个本地GLB，逐个异步加载，黑石和底座成功加载后替换程序化备用几何。控制台、黑石、底座的 Blender 源文件在 [art/p10](art/p10/)，各导出一个网格图元与两张内嵌 PNG。底色贴图也用于微弱反光，另一张贴图提供粗糙度和金属度。观测站单独保留16个网格、局部16位索引和四张内嵌贴图。星球云带为JPEG，甲板、星尘与冰环为PNG。中枢显示黑石、底座与三入口标记；进入课程时隐藏这组实体，环轨背景退至实验仪器后方。控制台、光学观察腔和坐标记录框使用独立安装节点，跟随界面布局；GLB加载成功后才隐藏原有观察衬板。观察腔与坐标仪各有两个图元，共用安装位置的原生网格仍以0.2米为一格。陶瓷记录面在网格后方5毫米，四边细分刻线间隔0.05米。三件立体入口各一个图元。两条虚线游标与原生刻尺指针在初始化时分批创建，两专题复用同一组，状态更新只移动与缩放。外壳无碰撞和交互语义。实验、二维网格与Compose附件共用 `LessonStageLayout`。

`AudioController` 管理环境底噪、反馈音和按步骤ID索引的17段普通话旁白。切步、静音、前后台和离开会更新或释放相应播放器，讲解支持重播。模型、图标、音频生成方式与许可见[第三方告知](THIRD_PARTY_NOTICES.md)。

## 6. 数学与状态约定

- 课程用有界确定性枚举，随机数学参考固定种子；拒绝NaN／Infinity，不把退化静默算成功。
- PCA 使用中心化总体协方差 `C = Σ(x-μ)(x-μ)ᵀ / N`，参考结果采用同一约定。主方向按特征值降序，比较子空间而非向量符号。
- 基础数值测试默认绝对／相对容差 `1e-9 / 1e-8`；退化阈值和题目通过阈值独立配置，不能把机器误差当作操作精度。
- 手动投影使用经过数据均值的正交平面，只调整方向；保留方差为 `trace(BᵀCB)`，重构误差来自实际残差。全零方差时比例显示“不适用”，不除以零。移动世界中的显示对象不改变数学平面的定义。
- 映射 `φₜ(x₁,x₂)=(x₁,x₂,t(x₁²+x₂²))`，`t∈[0,1]`；完全映射时平面 `z=h` 对应 `x₁²+x₂²=h`，中间状态不称为训练进度。
- 一个学习状态驱动三维与二维结果；观察不修改数学参数；重置实验不清除线索或其他专题进度。映射公式的第三坐标在 SDK 中怎样对应世界竖直轴，由渲染适配层统一转换并保证标签一致。
- 设置和进度采用带版本的存储，优先单次事务；提供损坏、迁移和无效参数恢复。检查合并 Manifest，禁用不必要的联网及云备份能力，实际验收离线启动。

以下为当前数学／状态契约；SDK与设备证明范围另见第7节。

### 6.1 正交投影

等权样本以总体均值中心化，正交基 B=[u v]，二维表示 Bᵀ(x−μ)，重构 μ+BBᵀ(x−μ)。总方差等于保留方差加重构MSE。零总方差时比例为空；显示比例、操作容差和浮点精度分别处理。在实验坐标中计算，世界和观察变换仅用于显示。

设计第4.1节列出平面内、箱体、斜向、迁移与常量案例。输入校验、上下溢、退化、基校验以及 A–D 的逐点独立解析结果均可[逐行还原](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/technology_stack.md#L124-L218)；执行规格见[数学实现](core/src/main/kotlin/com/lcy/spatiallearning/core/math/)和[参考测试](core/src/test/)。

### 6.2 P04-T02：三维PCA与等价解

正式实现：`core/math/Pca.kt`。`fitPca(points)`复用投影的中心化总体协方差，返回mean、covariance、降序eigenvalues、对应单位eigenvectors、principalPlane及zeroVariance／nonUniqueAxes／nonUniquePrincipalPlane。不依赖Android／Spatial SDK，app的当前课程消费该模块，P03旧实验台仍不接入计算。

- 原创实现3×3对称最大非对角元Jacobi旋转，先除以矩阵最大绝对项，至归一化最大非对角元≤1e−14或64次上限；未收敛返回NO_CONVERGENCE。使用hypot避免旋转参数无谓上溢，特征对共同排序。算法数学背景参考[Anderson的对称特征值与平面旋转报告](https://library.eecs.utk.edu/files/ut-cs-00-454.pdf)，没有复制报告代码或引入数值运行时库。
- 对归一化谱的轻微负值只在1e−12舍入范围内置0，超出则拒绝。邻接特征值除以最大特征值后的差≤1e−8视为数值上不唯一：λ1≈λ2只影响轴；λ2≈λ3影响主平面。这里λ1为最大特征值；非零、截止处退化时仍提供一个代表平面并明确标记，不能暗示唯一正确方向。
- 完全常量／单样本返回零谱、principalPlane=null、零方差与非唯一标记；返回的标准轴仅是无方向意义的占位基，不据此评分。正负零按同一数值处理。小尺度非零数据不使用固定绝对阈值判零。
- `subspaceDistance(a,b)`为单位法向夹角的正弦；翻转法向、换轴或平面内正交旋转不改变平面。练习判定以目标值为准，不逐元素比较特征向量。
- 超出Double可表达范围时明确NUMERICAL_RANGE；特别检查协方差除scale时非零项被抹为0、平均前的缩放／平方下溢及保留比例下溢。该实现不承诺任意动态范围或任意精度，拒绝边界不能变成零误差或假成功。

独立参考：`tools/generate_math_reference.py`用已存在的本机NumPy2.5.3，固定PCG64种子20261110生成36组项目原创样本。按总体协方差、[numpy.linalg.eigh的LAPACK路径](https://numpy.org/doc/stable/reference/generated/numpy.linalg.eigh.html)生成降序谱与主子空间投影矩阵，保存`core/src/test/resources/pca-reference.tsv`。覆盖1、1e−6、1e6尺度及旋转／平移；Kotlin测试比较协方差、特征值、Cv−λv残差、正交性、投影矩阵及最优目标值。另有手算diag(9,4,1)、重复谱、秩一／秩二、各向同性、零方差和范围错误。NumPy仅是开发验证工具，不随APK分发。

### 6.3 P04-T03：特征映射、边界与判定

`FeatureMapping.kt`实现`lift(points,amount)`、`classify(point,amount,height)`和`boundary(amount,height)`，共用同一映射高度函数。amount必须有限且在[0,1]，height和坐标必须有限；lift可接受空列表，投影／PCA因统计量无定义而拒绝空列表。普通尺度直接按`amount*(x²+y²)`，必要时先缩放再平方避免中间半径溢出，非零高度下溢或不可表示结果返回范围错误。分类严格使用映射高度`>=height`，不夹入用户操作容差。

Boundary2D描述**等值集合**`amount*(x²+y²)=height`，不混称为正类区域：

| 条件 | 返回／分类含义 |
| --- | --- |
| amount>0、height>0 | Circle(sqrt(height/amount))，外部及圆上为正类 |
| amount>0、height=0 | Circle(0)，等值集合为原点；分类处处为正 |
| amount=0、height=0 | WholePlane，分类处处为正 |
| amount=0、height>0 | None(false)，处处为负 |
| height<0 | None(true)，处处为正 |

半径求解避免先计算不可表示的height/amount；最终半径仍不可表示时拒绝，不显示伪造无穷圆。二维原空间判断、lift后的三维高度判断和练习判定共用该`>=`约定。

`core/lesson/Assessment.kt`提供Correct／TryAgain／InvalidInput／NotApplicable。`assessProjection`默认允许相对最优保留方差损失0.02，另有1e−10相对计算容差；二者与1e−8基正交校验独立。最佳子空间的符号／退化等价不误判，零方差为NotApplicable；非法输入或数值范围错误为InvalidInput，不发“正确”。`assessMapping`调用同一classify，无第二套答案公式。提示枚举不写死课程文案，当前P05资源与P07／P08界面负责说明／交互。

数学工厂输出列表使用防御复制和不可修改视图，避免Java List.set或Kotlin强转破坏已计算结果；输入点本身为值对象。core固定Kotlin2.1.20、JDK21工具链、JVM11字节码，唯一直接生产依赖为原有Kotlin标准库；测试复用JUnit4.13.2。验证命令：`./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:lintDebug`；报告位于`core/build/reports/tests/test/`。数学测试不替代原生交互验收。

### 6.4 P05内容、学习状态与存档

`ContentRepository.loadCatalog()`只读APK内4份schemaVersion=1 JSON（P09加入独立archive.json）；稳定LessonId为PROJECTION／MAPPING／DISTANCE。前两项有正式资源及原生专题，DISTANCE为不可用空占位。加载后一次性验证唯一ID、引用、维度、参数、题型／数据一致性与答案；任一失败返回可定位ContentException，不暴露半成品目录。数据、讲解、9题、两级提示和2条内嵌线索文案均原创，P09完整档案／匹配见6.8，映射迁移半径0.5／1.5；无随机或外部数据依赖。

`LearningReducer`消费core，`LearningState`维护每专题最近步骤／参数、浏览、答题帮助／结果、线索与设置。进入任意步骤无先修锁，只有Check判题；重叠题选择两个0起始样本索引并验证实际二维落点，接受全部4对；重试清本次选择，历史帮助／正确记录保留。独立正确、提示使用、解释后正确分别记录。ResetExperiment只复位当前参数／反馈，ClearAll清全进度；Observe／ResetObservation无持久化revision变化，不参与数学计算。

`SpatialApplication`在IO协程中加载一次目录及应用唯一LearningService／ProgressRepository。服务用Mutex串行化动作，写入确认后才发布StateFlow；失败保留旧状态并产生saveError，取消不能落在“磁盘成功、内存未发布”的间隙。正式大厅／课程窗口由LearningAccess消费同一服务及加载／恢复／保护提示；P03验证台自身角度不冒充课程存档。

存档位于Android内部filesDir/progress.json，schemaVersion=3，单份完整状态；AtomicFile＋回读确认，Repository自身加锁，必须每路径只用一个实例。只存必要步骤／参数、选择、帮助／结果、线索和设置；不存当前路由、观察和反馈。启动领域状态回中枢，Continue恢复最近参数并重置默认观察。v1迁移平铺声音／动态设置，v2保留总开关并补齐三轨默认音量；健康迁移不改异常原件副本。不虚构历史发布版本。未知版本停止写入，且每次save重新检查原文件。损坏／可恢复越界先保留一份最新progress.json.recovery，恢复有notice，首次读取不立即覆盖原件；超过1MiB或I/O失败保留原件并阻止操作。过期／冲突revision拒绝覆盖；正常更新不保留无限历史。

验证入口：`./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug`。报告脚本故障测试为`python3 -m unittest discover -s tools -p test_verify_p05.py`，清理／无线恢复失败时总结果必须为失败。Android原生P05StorageProbe只用filesDir/p05-storage-probe；安装测试APK后运行`python3 tools/verify_p05.py --device emulator-5554 --out app/build/reports/p05`，Wi-Fi临时关闭并在finally恢复，测试目录清理，证据留构建目录。不声称头显真机、课程教学效果或最终视觉已通过；过程与实际成绩见history。

### 6.5 P06中枢、输入队列与原生工作区

两专题的原生实体与Compose附件共用`LessonStageLayout`。按视线和各自的深度放置图、标题与读数。正式课程宿主scale3D(20)配合内容／附件逆比例0.05，覆盖宽布局中两侧的原生交互节点。打开辅助窗切换宽间距，切窗按公开id/tag复用中央位置，关窗恢复。观察节点的旋转只作用于实验几何。

当前控件范围：观察yaw±60°／pitch±35°，实验平面yaw±180°／pitch±90°，t∈[0,1]、h∈[−1,12]；与4.1的历史P03平面范围不同。

Application在加载LearningService后创建唯一InputAdapter；所有正式窗口只采集这份StateFlow并提交类型化InputIntent，不创建Repository或各自答案。InputAdapter是非阻塞邮箱，串行消费动作；Set值按控件和InputContext合并，Drag累计增量合并，检查／重置／导航是顺序屏障。Context含lesson／step／generation，导航、重置和停止当前调整后拒绝旧上下文输入。Nudge读取处理时的最新参数；各设置字段分别按最新设置更新，避免不同窗口覆盖彼此。保存失败不发布新领域状态，输入队列保留错误后仍可重试。

`ExperimentPresenter`为纯Kotlin，计算当前场景快照与Euler法向适配；PICO仅接收最终Float坐标。投影以均值为中心按固定原始数据尺度显示，改变平面不缩放点云；映射使用固定0.13m／实验单位及(x,y,z)→(x,z,−y)，第三特征沿世界上方向。观察是整组父变换，平面是其子变换；原样本、数学基和判定不从渲染反读。原始／抬升点和当前平面沿用公共场景，完整投影／映射对照见6.6／6.7。

`NativeLearningScene`在SpatialView.initial建立一份owner和按目录最大数据量分配的点池（当前8点），共享网格／材质／碰撞形状，更新只设enabled、位姿和材质槽。切专题复用池，离开组合销毁owner，无每次进入累积对象或伪FPS统计。ScenePublication在整池就绪前只保留最新快照，初始闭包不覆盖较新更新，释放后拒绝发布；分批让出前后检查存活，不依赖未确认的initial／update回调顺序。交互复用已验证的Tap／Drag及Collision＋Interactable，直接空间手势仍待真机；编号按钮、预置、滑块／步进与重置提供基础通路。

[StationType](app/src/main/kotlin/com/lcy/spatiallearning/ui/theme/StationType.kt)集中定义中枢字标、标题、正文、说明、按钮与读数的字体、字号和行高。字标和标题走系统serif，正文／操作走sans-serif，数值读数启用OpenType `tnum`。默认中文模拟器的系统字体表为两类分别提供Noto Serif CJK及Noto Sans CJK。

`HubScene`承载中枢和学习摘要；PanelPages在原生滚动容器内按实际测量的行高排版，仅溢出时显示翻页栏，滚动停稳后吸附至页首；控制窗口的观察／参数／自检以官方SegmentControl分组，分组仅为界面状态，切组通过同一Mode意图选择拖动对象，不复制答案／参数。讲解／控制／设置通过稳定id和tag=single打开，使用官方SpatialNavigator的id/tag定向关闭，路由变化关闭旧上下文窗口。Main保持薄入口，不更换Full Stage或SDK。P03原验证源保留但不在产品路径；正式操作不读PrototypeController。独立窗口关闭系统底材，使用单层不透明石墨表面，PicoTheme、原生Button／Slider／Switch与主题前景，未导入Material／Material3或HTML。

退出确认区分已确认保存、保存失败与受保护原档；pending归零后均可离开，Blocked不禁用无写入的退出。

设备验证入口`python3 tools/verify_p06.py --device emulator-5554 --out app/build/reports/p06`仅允许开发模拟器；可选`--protected-exit-only`仅检查未知版本退出，`--layout-only`仅切换三组控件并截图，两者互斥。删除设备测试文件前先将原始字节及SHA-256／不存在清单fsync落入输出目录original-progress-*；finally验证整套备份后逐字节还原原progress及异常备份、还原Wi-Fi。备份验证失败则不清设备，传输失败保留完整副本；成功后副本也保留为本机验收证据，不进入APK。UI节点缺layer-id时仅按真实局部根尺寸匹配dumpsys可见应用窗口layerId，歧义即失败；每次删除旧XML防止读取过期节点，不使用FOV坐标猜输入。真实头显操作、佩戴和性能不由此通过。结果与运行问题见history。

### 6.6 P07投影、PCA参考与自检

`feature/projection/ProjectionPresenter.kt`以实际P04数学结果生成原始／重构／二维板和残差快照，尺度为0.72/max(1,max‖x−μ‖)，原始／重构／二维板一致；落点归组用二维距离≤1e−9但保留全部样本ID。零方差及PCA非唯一标志保留。`ProjectionObjects.kt`在既有owner下分批创建有界原生方框／连线与记录板，材质／单位网格复用，更新仅改位姿和enabled。观察父变换只作用于空间模型，二维记录保持独立的(u,v)表示；没有重新拟合投影范围或从渲染反算答案。

`ProjectionInspection`是唯一学习状态中的临时样本焦点／参考模式，SavedProgress明确排除。PCA参考使用真实fitPca，保留手动Parameters，预览检查在控件和Reducer两处保护；编辑手动平面即退出参考，切上下文拒绝旧输入。查看有意义的算法参考时复用既有explanationViewed确认保存，防止误记独立正确；存档字段和schema保持兼容，不另建答案状态。`core/lesson/ProjectionAssessment.kt`按课程目标区分Correct／AcceptedApproximation／TryAgain／NotApplicable；精确等价基与容差通过均用实际指标判定，成功来源继续沿P05记录。

Main仍为Full Stage薄入口，增加固定id/tag的原生投影数据WindowContainer；切步／专题清理旧窗口。Stage原生附件展示标签和紧凑结果，数据窗口承载详细公式／逐点列表，PCA和手动值的来源明确。当前映射的独立对照已在P08接入，见6.7。

设备入口为`python3 tools/verify_p07.py --device emulator-5554 --out app/build/reports/p07`，可加`--smoke`核对入口、样本切换、数据窗和PCA窗口关闭。先构建并安装当前debug与androidTest APK；测试APK包含独立target自身的P07HierarchyProbe（Android／Java公共UiAutomation，读取／操作原生控件，不调用产品服务），与原P05StorageProbe共存。脚本复用P06完整磁盘备份和恢复／总结果合取。

镜像只读节点可能只含最后附件；探针读取全部产品根，根尺寸与实际WMS／input记录对应。Accessibility窗口ID每次连接变化，动作在本次连接中以已观察的唯一根尺寸＋文本／描述定位可点击祖先；重复静态标题不能猜作输入目标。动作返回仍须实际回调、界面及保存验证。镜像--layerid事件未证实跨附件命中，不据此称空间指针或手柄通过。开发自动化耗时包含CLI／探针，不代表学习时长；详细失败和恢复记录见history。

### 6.7 P08显式映射与解析边界

MappingPresenter直接消费lift／classify／boundary；Double数学坐标与固定实验→世界变换分离，输出稳定编号、目标与预测、混淆计数、解析边界和独立探针。MappingObjects在既有owner下分批创建有界原空间点／标记、72条边界线和映射预测标记，全部材质静态绑定，不在分类变化时解绑再复用。观察仅作用于映射组父变换，原空间始终固定。P07对象池、全局点材质持有／释放与ScenePublication继续复用。

Stage沿用既有三个标题／结果附件槽位，按当前专题显示投影或映射内容；映射模型移到与已验收投影相同布局区域。增加固定id/tag的mapping-data WindowContainer（840×760dp），切步／专题关闭旧上下文。MappingInspection仅保存到唯一实时状态，SavedProgress排除，reset／Enter／Continue／ReturnHub清空；无schema迁移。core MappingAssessment按逐点实际classify检查，不用分类容差改变>=；MappingCompletion只汇总4道非可选核心题。

本机公开6.1 mesh／Resource资料与既有Transform API为依据；托管Codegen入口实际返回Unsupported Editor Workflow input contract，没有托管通过声明。现有提供的design.md／plan与已运行架构作为增量设计依据，不另建JSON／HTML设计包或改成新ViewModel层。未增加／升级依赖、下载素材或重新setup工具。

验证入口：先构建／安装当前debug与androidTest APK，再运行`python3 tools/verify_p08.py --device emulator-5554 --out app/build/reports/p08`；可加--smoke缩短为入口／中间表示检查。复用P06完整磁盘备份、Wi-Fi恢复、受保护版本退出与总结果合取，以及P07多根公共无障碍读取／动作／关闭屏障。仅模拟器，无真机指针／手柄／佩戴／性能结论。

新增原生ANR保护将最新系统ANR的时间／Reason与本轮基线比较，检查结束及普通启动恢复均不得出现新的产品ANR；历史ANR与旧系统对话框单独保留。创建映射池和静态网格也在已让出主循环的suspend初始化序列内，不能只分批点池而保留同步网格构造。当前实际debug／release95个物理依赖哈希与许可清单一致，无新增依赖。

中断初始化清理：映射池所有私有Resource在创建时注册InitializationCleanup，轻量实体在首次挂起前归入owner，owner销毁后对仍valid资源主动close。覆盖尚未绑定资源，避免只依赖正常ModelComponent引用计数；清理幂等，某个释放失败仍处理其他项。协议4项先RED后GREEN，实际SDK的valid／close语义依据匹配公开资料，不以协议测试冒称实测原生内存。


### 6.8 P09原生档案与可选关系匹配

第四份内容archive.json（独立schema1）严格校验两条旧clueId、各自唯一可选步骤／专题、文本、行／候选ID及一一对应解。ArchiveRules独立判Incomplete／Mismatch（返回具体行）／Matched／InvalidSelection；结尾按两条指定ID齐备判断，不按数学成绩或任意计数。两份短档案与结尾为原创，用户审看后要求增加科幻悬念，稿件见design第6节。

ArchiveInspection在唯一LearningState保存当前片段、匹配、当前提示级别、结果、重做与结尾路由；仅页面内源项焦点由Compose remember保存。Open／Match／Hint／Review不增加持久revision；两级提示可循环重看，Review仅重开匹配，不清收集来源；正确Check首次新增clues[id]=false，明确直接查看须匹配当前片段才写true，表示“曾直接查看”，后续再匹配不抹去该来源。重复收集幂等，存储确认后才发布；错误／过期档案输入保持当前数学反馈与匹配不变。Enter／Continue／ReturnHub及SavedProgress清临时档案，P09当时沿用schema2，P10保留原clueId。查看／匹配不替代数学练习、无先修锁，重置实验不清已收集片段。

ArchivePanel复用固定learning-archive／single原生WindowContainer，900×800dp；顶部关闭／目录／收集数／反馈固定，正文滚动；未收集／重做时2列点选记录与用途，收集后切紧凑阅读页，可重做或明确查看对应说明。仅按片段／结尾／重做／来源切页复位滚动，不加入强制重绘或离屏合成。中枢与每专题摘要可打开，记录附注步骤直接定位相应片段，换步骤／专题关旧档案窗；开合场短文在主动打开的讲解内，虚构档案明确标注，保持既有实验摘要和镜头。所有新窗口在PicoTheme内，enableMaterialBackground=false，P09时Panel沿用已验收暗蓝不透明单表面，Button／Text为SpatialUI内建，无自制hover。P09原色panel=#142235；P10在LearningPalette改为#1D1E21并增加香槟金细边，不改原生ColorScheme；六处旧collectAsState警告来自Application拥有的StateFlow，未为此引入ViewModel／新依赖。P09改动范围design-style验证0error；旧Prototype控件的全仓字面颜色告警未冒称已消除。

`tools/verify_p09.py`只用CLI0.7的ROM公共interact query／act及实际当前节点与动作，无辅助APK／AccessibilityService／坐标猜测。用途字样也可能出现在源项stateDescription，纯文本会TARGET_AMBIGUOUS；定位本次快照中唯一实际Button，再使用返回node/action pair，performed后不重放；即使CLI因后续观察失败返回非零也不重放，另用UI／磁盘断言核结果。参数分段控件不套Button角色，目录／控制正文通过各自公开语义名滚动；P09当时新增4项ROM动作与4项PNG保护，工具测试26项；当前总数见第8节。正式进度修改前复用ProgressBackup完整六原件／不存在清单、fsync／摘要／finally恢复、Wi-Fi与普通启动／ANR／crash检查。P07／P08旧probe脚本保留其历史用途，不把其路线称为新ROM契约验收。

全仓Spatial契约适配已在A00-T05处理，见6.9。P09当时的3项错误及完整业务验收保持历史归属；普通2D控件成功本身仍不能证明3D或真机辅助能力。

### 6.9 A00-T05 Spatial语义、可见性与动态实例

SDK6.2.8／知识6.2保持。NativeLearningScene与SceneObjects的SOURCE_PARSE_FAILED来自CLI0.7自定义Kotlin解析器对前导小数点、泛型调用、infix until、函数类型注解、带标签lambda／return等合法写法的限制；改用等价语法，保留初始化就绪／销毁与主循环让出协议，不删除源码／移动业务逻辑或改已安装CLI。4个正式附件owner、当前样本池／平面及P03控件owner／样本池／平面均声明AccessibilityComponent和setAccessibilityActions。label／value为当前内容，动作随更新完整替换；禁用池槽位不发布，owner销毁由SDK清动作。样本ID为当前数据组槽位`learning.sample.1..8`，值含专题／步骤／原坐标，切步generation拒绝过期回调；P03为`prototype.sample.1..128`。这些不是跨数据组的不可变样本编号。

样本点击调用同一ToggleSample；平面观察／重置与可调步骤的小步参数调用同一Nudge／Act。无直接move／rotate绕过数学状态。InputAdapter.offer同步返回是否已受理到共享队列，拒绝已知过期／受保护存档／关闭队列；true不保证落盘，后续原生状态与磁盘另核。解释、PCA显示／返回手动与锁定条件使用当前状态；新语义不记数学成绩或自动移镜头。

实际发现SDK虚拟节点的根相对x/y线性边界不等于FOV投影：未处理时点1位于[261,-3143,412,-2992]、平面[-294,-6104,3854,-1956]，宿主2560×1440；runtime-audit能找到节点但普通query标hidden。不得调RestrictTo根、强设visible、用空几何代理或include-hidden过验收。A00-T05当时采用文档公开Modifier.scale3D(10)及真实内容整树／附件位姿与尺寸的逆变换0.1，世界变换积恒等；原实验数据与观察不变。最终包原生1920×1080基准对照99.99769%像素完全一致、全部通道差≤10、平均绝对通道差0.000013；普通公开节点及动作实测通过。该框架仅经当前有限场景模拟器证明，新增场景或其他显示密度须重验，真机边界／命中仍留P14，不外推为SDK通用修复。

`python3 tools/spatial_contract.py`调用官方inventory／contract init，再仅补两条已有真实SDK声明的计算ID家族，保留source anchor／digest、原unresolved与人工审看说明，不生成exemption。静态审计9候选：7直接推导、2由Contract完成，0error／0warning／0排除；inventory仍有2个计算ID提示不代表解析或编译失败。CLI每条动态声明只支持一个标量代表项（第1点），不冒称其自动覆盖全池。`verify_a00_t05.py`另核所有启用实例的唯一ID／描述／值／click、禁用槽位消失及公开动作后业务状态：正式8→4→8，P03 32→128→32。普通query最高100项，大池读取短时ROM公开spatial snapshot，拒绝空／截断／hidden；不读私有ECS。动作按新快照返回node/actionId绑定，不从本地化label猜key；数值化key不能作为`--action`字符串直接传入CLI0.7。

正式产品6个声明与P03保留源码3个声明分别场景审计，合并覆盖全部9项；任一单场景的pending列表不被称为全仓单次绿灯。P03使用临时替换Main中DefaultStage内容的同包构建，入口为`SceneHost(remember { PrototypeController() })`，其余源码不变，构建后立即逐字恢复Main；无额外服务／伴随APK。该包仅验收保留owner／点池，不宣称正式课程或旧验证台所有独立窗口均在此包。随后重建／重装正式产品入口；精确包与恢复证据见history。原生二维控件及课程／档案仍走Android标准语义；TalkBack／Switch Access／Voice Access和头显操作未替代P14人工验收。P03全实例断言已运行，但原始ROM树和规范化快照会被恢复启动查询覆盖；当前报告可核代表项审计、节点数与流程成功，不能事后逐点重读全部128项原始属性。独立审查将分场景快照留存列非阻断Minor，留P13-T02；不把摘要冒作完整原树。


## 7. 原生能力与验证边界

已使用Stage／Full Space、原生几何材质、透明面、暖点光、SpatialUI窗口及Tap／Drag入口；基础控件／公共无障碍动作仅证实模拟器路线。真实手部／控制器／指针、坐姿佩戴、立体深度／暗部／字号和GPU帧时间留P14。体积光、雾散射、反射等未验证，概念图不作能力证据。匹配6.2的手势说明为第4节知识目录下`documentation/spatial-sdk_interaction_spatial-gesture.md`，灯光公开API在`api-reference/com.pico.spatial.core.ecs.md`；[Welcome Space](https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-WelcomeSpace)仍仅阅读参考，[Emulator指南](https://developer.picoxr.com/document/pico-cli/emulator-guide/)补充CLI说明。

共享材质会解绑后再复用时，Kotlin引用不延长原生寿命；cyan／amber／selected用toGlobal持有，owner销毁后close。P07实测2→1→8→1曾复现closed UnlitMaterial后修复；P08中断初始化私有资源由InitializationCleanup覆盖，协议测试不冒称原生内存测量。实体／网格构造均须分批让出主循环，不只分批点池。

真机渠道仅历史核对（2026-11-09）：[FAQ](https://spaceprogram-cn.picoxr.com/#faq)提入围后申请调试，[booking](https://spaceprogram-cn.picoxr.com/api/booking)当时未开放。北京／上海／广州机型、OS构建、SDK、APK安装／日志权限、截止前时段、费用均未落实；普通消费体验不等于OS6开发调试。P14未验收，来源／问题清单见history。

## 8. 可复现验证与交付

本机命令（根目录，JDK21及现有SDK）：

```sh
./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug
python3 -m unittest discover -s tools -p 'test_*.py'
```

主机测试覆盖57项core、133项app。P10固定分支有44项Python测试，含随包控制台净空、观测站离线贴图、网格局部索引、仪器边界与读数面净空，以及同色背景下档案标题的判读。11-19的main整合树有42项，含A00-T06的2项过渡节点测试。P05用独立存储探针，P07／P08需产品与测试两个APK，P09／P10及正式Spatial验证用产品包。命令见[README](README.md)，包摘要和报告见[历史](history.md)。

设备脚本检查原存档、Wi-Fi与普通启动，模式不同则以各自报告为准。P13-T02仍跟进P09准备失败时的收尾，以及P03大点池原始快照分场景留存。P11学习试用、P13长稳、P14头显和屏幕阅读器留在相应任务。

发布需APK＋Commit ID可追溯，复核最终权限、依赖／传递闭包及资源许可；开发Python不随APK。第三方记录见THIRD_PARTY_NOTICES，发布／上传与分支同步遵守AGENTS。
