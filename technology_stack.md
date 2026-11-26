# 技术栈与开发工具

2026-11-27。维迹的 namespace 和 applicationId 均为 `com.lcy.spatiallearning`。产品、待办和验收见[设计](design.md)、[计划](plan.md)、[历史](history.md)。

## 1. 总体路线与边界

Kotlin／Compose＋PICO Spatial SDK。CLI编排、Gradle构建，目标为PICO OS 6.2及更新版本。纯JVM `core` 用Double计算数学和判定，`app` 负责内容、单一学习状态、AtomicFile存档及原生空间显示。三专题、档案、模型和旁白均可离线使用。无账号、后端、在线推理或任意数据导入。合并Manifest禁备份，无INTERNET；自定义权限为应用内部signature级 `com.lcy.spatiallearning.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`。

## 2. 安装与验证入口

工具版本与持久路径见第4节，构建命令见[README](README.md)。Spatial项目用CLI setup与configure接入工具，运行前查当前版本help并按[AGENTS](AGENTS.md)保全项目规则。官方入口见[通用初始化](https://developer.picoxr.com/document/pico-cli/quickstart-common/)、[Spatial原生路线](https://developer.picoxr.com/document/pico-cli/quickstart-spatial/)与[PDC说明](https://developer-cn.picoxr.com/document/pico-unity-quickstart/pdc-basic-info/)。

修改 `art/p10/` 中的Blender 5.3.0源文件后，在仓库根目录导出十一件随包模型。

```sh
/Applications/Blender.app/Contents/MacOS/Blender --background --factory-startup --python-exit-code 1 --python tools/export_p10_blender.py
```

## 3. 外部资源、许可及Agent工具

2026-11-10官方确认本项目采用的PICO工具无需NDA，A00-T03关闭。Tripo与SGS各自核额度、输入及分发权。[安装与答复](history.md) · [工具与许可](THIRD_PARTY_NOTICES.md)

飞书CLI与技能仅供开发话题查询。General 0.2.0注册7个Codex hook（UserPromptSubmit 1、PreToolUse 2、PostToolUse 2、PostToolUseFailure 2）；Spatial 0.7.0无独立注册。包版本、来源与hooks位置见告知，历史5＋1配置、安装和查询记录可从history追溯。

## 4. 已验证版本与持久路径

A00-T04于2026-11-15验证下列持久安装。安装、诊断和故障恢复细节见[环境原始记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/2df1c248a2dc2de55edb86011315cb2a21c06318/technology_stack.md#L27-L50)，P02–P08的旧版本见历史。

| 组件 | 已验证版本与位置 |
| --- | --- |
| 宿主与命令行 | macOS 26.6 (25G72)，arm64 Apple M5、24GiB；单模拟器。Node 26.13.1、npm 11.20.0、Git 2.56.1及PICO CLI public 0.7.0在 `/opt/homebrew/bin`，新登录shell已核。 |
| SDK与插件 | BOM 6.2.8，见 `gradle/libs.versions.toml`，制品缓存在 `~/.gradle`。General 0.2.0在用户级 `~/.codex/plugins/cache/pico-xr/`，Spatial 0.7.0在项目 `.agents/skills/`。 |
| 知识 | agent-vault 6.2.1／knowledge 6.2在 `~/Library/PICO/sdk/6.2/agent-vault/spatial`。pull下载，use固定项目版本；实际MCP激活、查询及恢复成功，5,750节点／105,121边。Graphify 0.6.2在 `~/.local/bin/graphify`，uv环境为 `~/.local/share/uv/tools/graphify-vault`，doctor与stdio通过。 |
| Editor与Emulator | 在 `~/Library/PICO/sdk/6.2/` 下，Editor 6.2.7为 `editor/Spatial Editor.app`（doctor可引导），Emulator 6.2.1在 `emulator/`。AVD `~/.pico/avd/Dimensional_Traces_6_2.avd` 对应测试设备emulator-5554，启动完成，客体显示6.2.0、Android API 36。旧6.1 AVD保留。 |
| JDK与Android | Homebrew 21.0.13.0.3在 `~/Library/Java/JavaVirtualMachines/openjdk-21.jdk`；Android SDK在 `~/Library/Android/sdk`，cmdtools 23.0（Android CLI 1.1.16717390）、platform-tools 37.0.1、API 35 r2、Sources 35 r1、Build Tools 35.0.0。 |
| 模板与构建 | Stage templates 6.1.0、AGP 8.13.2、Kotlin 2.1.20、Gradle Wrapper 8.13（固定官方SHA）。compile／target／min均为35，arm64-v8a，JVM 11。 |

新登录shell核过JAVA_HOME、ANDROID_HOME、PICO_HOME和PATH。`~/.pico/config.json` 指向 `~/Library/PICO/sdk`，忽略的 `.pico-env.json` 选择spatial／knowledge 6.2。CLI管理的技能与 `.pico/` 留在本机。当时root doctor为PARTIAL、errors=[]（perf、Unity入口及context提示）；setup报告安装Unity CLI 1.0.0，未找到入口。6.2 Editor GUI待验证，6.1 GUI与P03–P08 Codegen失败记录见历史。

`versionCode=1`、`versionName=0.1.0-dev`，本机debug签名；直接依赖、BOM及Wrapper校验和固定，无Gradle依赖锁。debug／release各95种外部物理artifact（96条解析记录含重复项，计入项目core共97条）。坐标、摘要、告知映射见[运行时清单](app/src/main/assets/legal/dependencies.json)。P15复核最终release包。

来源：[CLI0.7.0](https://www.npmjs.com/package/@picoxr/pico-cli/v/0.7.0)、[Stage模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)、[AGP8.13兼容要求](https://developer.android.com/build/releases/agp-8-13-0-release-notes)、[Gradle8.13校验和](https://services.gradle.org/distributions/gradle-8.13-bin.zip.sha256)。失败／恢复／安装摘要见history。

### 4.1 历史实验台及工具选择

P03验证台保留在源码，产品启动走正式中枢。32／64／128点、独立入口与旧工具的实测证据按[原稿](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/technology_stack.md#L63-L76)追溯。

### 4.2 CLI 0.7 的可选工具

CLI 0.7长任务为可选编排；Three.js迁移面向已有WebGL源，SGS为在线模型制作。当前课程离线，无这三项运行时依赖。

## 5. 当前代码结构与入口

```text
gradle/                         版本目录、Wrapper
core/src/main/kotlin/com/lcy/spatiallearning/core/
  math/                         Geometry、ProjectionMath、Pca、FeatureMapping、Knn
  lesson/                       通用／投影／映射／档案关系判定（不管理存档进度）
core/src/test/                  数学／判定、独立参考TSV
app/src/main/kotlin/com/lcy/spatiallearning/
  platform/                     Application、LaunchActivity
  content/                      JSON目录与严格校验、旧HomeStage
  state/                        唯一学习状态、Reducer、Service
  data/                         schema4 Codec、Repository、AtomicFile
  spatial/                      场景／输入／生命周期及旧Prototype验证源
  feature/hub/                  中枢／摘要
  feature/projection/           投影呈现、对象池、完成回顾
  feature/mapping/              映射呈现、对象池、完成回顾
  feature/distance/             近邻排序、空间邻域与独立课程读数
  feature/archive/              原生档案、关系匹配、可选结尾
  audio/                        AudioController与前后台资源释放
  ui/                           窗口／设置／退出／主题及旧验证控件
app/src/main/assets/            content四份schema1 JSON、legal清单／许可、models十一件GLB、audio十九段M4A
art/p10/、media/                 十一份内嵌纹理的Blender源文件；六张模拟器原图、一张铭牌局部、两张Blender细节图
app/src/main/res/               原创启动图标、6个P10线性UI图标、字符串、主题
app/src/test/                   内容／状态／存储／输入／Presenter回归
app/src/androidTest/            P05StorageProbe、P07HierarchyProbe
tools/                         数学参考生成、美术／声音生成、P03／P05–P10及A00-T05／T06验证工具
```

Manifest指定LaunchActivity为Spatial启动壳；SpatialApplication调用launch(::mainApp)，在IO协程初始化共享学习服务和输入队列。DefaultStage由LearningAccess呈现中枢或课程。Main有7个WindowContainer：INFO、CONTROLS、SETTINGS、PROJECTION_DATA、MAPPING_DATA、DISTANCE_DATA、ARCHIVE；Stage有主内容＋两标题＋结果共4个附件槽，标题／结果按专题复用。Manifest选择Full（style=3），并保留immersion及上下限配置100。三课共用中枢选课、存档与导航。

`SceneArt` 逐件异步加载十一件本地GLB。站体16个图元、4张内嵌图，控制台／黑石／底座各1图元、2张图，观察腔／坐标仪各2图元，三件入口标记与两块铭牌各1图元。进入课程隐藏黑石、底座与标记，站体位于实验区后方。石体与观察衬板在对应模型就绪后切换。仪器外壳仅承担显示，数据与点选仍由原生实体驱动。双导轨坐标台的主网格0.2m、边尺0.05m；`CoordinateCursor` 分批建两条虚线和两个指针，跟随当前查看样本更新。三专题的铭牌模型与原生文字附件共用 `LessonStageLayout` 锚点。左侧光圈短牌宽480dp，右侧双轴读数条宽640dp，均高108dp。

`AudioController` 管理环境底噪、反馈音和按步骤ID索引的23段普通话旁白。切步、静音、前后台和离开会更新或释放相应播放器，讲解支持重播。模型、图标、音频生成方式与许可见[第三方告知](THIRD_PARTY_NOTICES.md)。

## 6. 数学与状态约定

课程样本按有界规则枚举；独立数学参考固定种子。数值测试常用绝对／相对容差1e−9／1e−8，另设退化阈值与操作门槛。拒绝非有限输入及无法表示的结果。单一学习状态驱动三维和二维结果，观察只改变视图。

### 6.1 正交投影

等权样本以总体均值中心化，正交基 B=[u v]，二维表示 Bᵀ(x−μ)，重构 μ+BBᵀ(x−μ)。总体协方差 C=Σ(x−μ)(x−μ)ᵀ/N；保留方差 trace(BᵀCB)，总方差等于保留方差加残差MSE。零总方差时比例为空；显示比例、操作容差和浮点精度分别处理。在实验坐标中计算，世界和观察变换仅用于显示。

设计第4.1节列出平面内、箱体、斜向、迁移与常量案例。输入校验、上下溢、退化、基校验以及 A–D 的逐点独立解析结果均可[逐行还原](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/technology_stack.md#L124-L218)；执行规格见[数学实现](core/src/main/kotlin/com/lcy/spatiallearning/core/math/)和[参考测试](core/src/test/)。

### 6.2 P04-T02：三维PCA与等价解

`fitPca` 返回均值、总体协方差、降序谱、单位特征向量、主平面及退化标记。原创3×3对称Jacobi按最大绝对项缩放，最大非对角元≤1e−14或迭代64次退出；未收敛报NO_CONVERGENCE。归一化负特征值只在1e−12舍入范围归零。相对谱隙≤1e−8时标记轴／主平面非唯一；常量或单样本返回零谱和空主平面。范围溢出或有效分量下溢报NUMERICAL_RANGE。比较平面可用法向夹角的正弦；课程按目标值评分。

独立参考由 `tools/generate_math_reference.py` 用NumPy 2.5.3、PCG64种子20261110和 `eigh` 生成36组数据，覆盖三种尺度、旋转和平移。Kotlin测试核协方差、降序谱、残差、正交性、子空间和目标值。手算退化案例、算法出处与数值边界见[实现记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L119-L129)。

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

边界半径也采用缩放计算，超出可表示范围时报错。`AssessmentResult` 有 Correct、AcceptedApproximation、TryAgain、InvalidInput、NotApplicable 五种结果。通用投影默认允许相对最优损失0.02，另有1e−10计算余量；课程门槛见设计第4节。公开数学结果列表不可修改。core仅依赖Kotlin标准库，JUnit用于测试。

### 6.4 P05内容、学习状态与存档

`ContentRepository.loadCatalog()` 加载APK四份schema 1 JSON，一次校验ID、引用、维度、参数、题型、数据与答案。任一出错返回可定位的ContentException。PROJECTION、MAPPING、DISTANCE 均可学。原创枚举数据与讲解覆盖13题、每题两级提示和两条内嵌线索；独立archive.json见6.8，映射迁移半径为0.5／1.5。

`LearningReducer` 调用core，`LearningState` 保留各课最近步骤与参数、浏览、答题、帮助、线索及设置。步骤自由进入，只有Check判题。重叠题选两个从0起算的样本索引，按二维落点接受全部4对。Retry清选择、保留历史帮助与成绩，独立正确和看解释后正确分别记录。ResetExperiment恢复当前步骤参数、清反馈与临时查看状态，ClearAll清进度。Observe／ResetObservation只改视图，不递增存档revision。

`SpatialApplication` 在IO协程加载一次目录及唯一LearningService／ProgressRepository。服务用Mutex串行动作，写入确认后发布StateFlow；保存失败保留旧状态并报saveError，写盘成功到内存发布间推迟取消。大厅与课程共用LearningAccess的加载、恢复与保护提示。P03验证台角度单独管理。

Android内部 `filesDir/progress.json` 使用schema 4、AtomicFile与回读确认。每个路径只设一个加锁的Repository。持久化上述进度，路由、观察、临时反馈留在内存。启动回中枢，Continue恢复最近参数及默认视角。v1迁移平铺的声音／动态设置，v2保留总开关并补三轨音量，v3保留两课历史并初始化第三课。KNN 的 K 与横轴尺度随步骤保存。每次保存前重读旧档，拒绝未知版本、过期或冲突revision。遇损坏／可恢复越界，先留一份最新 `progress.json.recovery`，带提示恢复，首次读不覆盖原件。健康迁移保留已有异常备份。超1MiB或I/O失败时保留原件并阻止操作。

P05自定义Runner只操作 `filesDir/p05-storage-probe`，测试APK与 `tools/verify_p05.py` 配套，结束检查测试目录清理、Wi-Fi恢复；清理失败计入失败。其他设备入口见[README](README.md)。

### 6.5 P06中枢、输入队列与原生工作区

三课原生实体与Compose附件共用`LessonStageLayout`，按视线和深度排图、铭牌、摘要与读数。开辅助窗时拉开双图，窗口按公开id/tag复用中央位置，关闭恢复。九视点测试计入壳体厚度；宿主与内容的缩放见6.9。

当前控件范围：观察yaw±60°／pitch±35°，实验平面yaw±180°／pitch±90°，t∈[0,1]、h∈[−1,12]；与4.1的历史P03平面范围不同。

`InputAdapter`是应用唯一的串行输入队列。Set按控件与上下文合并，Drag累计，检查／重置／导航为顺序屏障。上下文含lesson、step、generation；过期动作丢弃，Nudge读最新参数。存储失败时保留旧状态和可重试错误。

`ExperimentPresenter` 在实验坐标计算，渲染转Float并适配世界方向。观察旋转只作用于三维实验，二维板、控件与答案独立。

`NativeLearningScene`持有一个owner、最多8点的池及共享网格、材质和碰撞体。分批创建；`ScenePublication`在池就绪前保留最新快照，销毁后拒绝发布。Tap／Drag、编号、预置、滑块和步进共用输入队列。P03原型独立于正式入口。

[StationType](app/src/main/kotlin/com/lcy/spatiallearning/ui/theme/StationType.kt)定义宋体字标／章节标题、黑体正文／操作及等宽数字。图例牌在ChartLegend里派生33sp宋体，普通条目标题用28sp黑体；模拟器ROM提供Noto Serif／Sans CJK。

`HubScene`承载中枢与摘要。PanelPages按原生实际行高分页，溢出才显示翻页，滚动停稳吸附页首。SegmentControl切换观察、参数、自检，仅保存界面状态，拖动对象由同一Mode意图选择。SpatialNavigator按稳定id和single标签开关窗口，上下文变化关闭旧窗。窗口关闭系统底材，使用石墨表面、PicoTheme及原生Button／Slider／Switch。退出提示区分已保存、保存失败、受保护；pending归零即可离开。

`verify_p06.py` 可选 `--protected-exit-only` 或 `--layout-only`。磁盘修改前保存含摘要的原件／不存在清单并fsync，验证备份后逐字节恢复。窗口无layer-id时按真实根尺寸唯一匹配可见窗口，重取XML后再操作。

### 6.6 P07投影、PCA参考与自检

`ProjectionPresenter` 将原始点、重构与二维记录按 `0.72/max(1,max‖x−μ‖)` 缩放，按数据坐标二维距离≤1e−9归组合点，保留样本ID。观察变换仅作用于三维组。残差可同时显示两个样本；当前查看样本单独驱动游标、图例牌与详情。`ProjectionObjects` 分批建方框、网格和连线，更新只改位姿与可见性。

`ProjectionInspection` 保存临时焦点／参考模式，不入存档。PCA预览调用 `fitPca`，保留手动平面；编辑即退预览，检查受UI与Reducer双重保护。查看参考记录帮助来源。精确、近似、重试和零方差反馈按实际指标给出。

`verify_p07.py` 可走全程或 `--smoke`。产品与测试APK配合，`P07HierarchyProbe` 用公开UiAutomation读取全部产品根，按当前唯一根和目标控件执行，再核界面与存档。

### 6.7 P08显式映射与解析边界

`MappingPresenter` 用同一组 `lift`、`classify`、`boundary` 产生目标／预测、混淆计数、解析边界及独立探针。三维坐标每单位0.13m，映射为 `(0.13x,0.13z−0.65,−0.13y)`；右板每单位0.18m，保持原(x,y)。`MappingObjects` 预建点、标记和72段圆，半径大于4时隐藏完整圆。观察仅作用于三维组。临时焦点不入存档，回顾只计4道核心题。

映射池与静态网格分批建立。`InitializationCleanup` 登记未绑定资源及早建实体，owner销毁后逐件关闭，支持重复清理。`verify_p08.py` 与P07共用测试探针、备份及恢复流程，结束／恢复启动对照本轮ANR基线。P08时6.1公开API资料、Codegen契约失败、异常清理与评审详见[原记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L195-L207)。

### 6.8 P09原生档案与可选关系匹配

`archive.json` 将两份档案与各自可选课程步骤、clueId、匹配行及唯一答案关联。`ArchiveRules` 判不完整、错配、匹配或非法选择，结尾以两个指定ID齐备为条件。`ArchiveInspection` 管当前片段、匹配、提示与重做，离开上下文清理。首次匹配记 `clues[id]=false`；“直接查看”或“查看对应说明”置true，后续匹配或重读保留该标记。重复执行同一收集动作幂等，写入确认后发布。成绩与档案独立。

`ArchivePanel` 用固定 `learning-archive`／`single` 窗口，未收集时两列匹配，收集后阅读或重做。讲解、提示、目录与关闭均使用原生控件。`verify_p09.py` 从ROM公开快照定位唯一节点，对返回的node／action执行一次并核UI、磁盘与图片。保存原件、Wi-Fi、普通启动及ANR／crash有各自断言。PNG探针以最大连通底面定位档案标题。历史P09的配色、空间契约和工具结果见[原记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L212-L220)。

### 6.9 A00-T05 Spatial语义、可见性与动态实例

正式场景6个声明（4个附件owner、样本池、平面），保留的P03场景3个。真实实体发布当前label、value和可用动作，禁用槽位消失。`learning.sample.1..8` 与 `prototype.sample.1..128` 是本组槽位。`InputAdapter.offer` 只确认入队，仍须观察业务状态与落盘。过期上下文、保护档或关闭队列拒绝输入。

SDK 6.2.8按宿主根x/y线性换算公开边界。正式场景用公开scale3D(20)与0.05逆变换，世界坐标、内容尺寸和相机保持原值。A00-T05早期10×0.1的原图对比、CLI解析器限制与修正见[原始证据](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L224-L232)。

`tools/spatial_contract.py` 由官方inventory／contract init刷新契约，再补两个计算ID家族。静态9项（7直接＋2契约），0排除。`verify_a00_t05.py` 另核投影8→4→8、映射8、KNN五个信标及原型32→128→32实例的公开属性与实际动作；query最多100项，大池取有界公开snapshot。P03用临时原型入口，随后恢复正式包。P13 为原型 32→128→32 各存一份原始 ROM 树、一份规范化树及实查数，头显与屏幕阅读器列P14。

### 6.10 P12 距离与 KNN

纯 JVM 的 `classifyNeighbors` 计算加权欧氏距离，用距离和稳定信标 ID 排序，返回排名、前 K 项、票数和预测。DistanceFrame 同时驱动观察窗、原坐标板、选样与距离表，观察旋转独立于度量。左图按每单位 0.43 m 显示加权坐标，右图按 0.30 m 显示原坐标。右图等距椭圆的横纵半轴为第 K 近邻距离除以横轴尺度、该距离。每课共享池，图元分批建立并随场景释放。预测题在检查前隐藏邻域、排名和票数，错误预测揭示后的重做保留帮助来源。

## 7. 原生能力与验证边界

已使用Stage／Full Space、原生几何材质、透明面、暖点光、SpatialUI窗口及Tap／Drag入口；基础控件／公共无障碍动作仅证实模拟器路线。真实手部／控制器／指针、坐姿佩戴、立体深度／暗部／字号和GPU帧时间留P14。体积光、雾散射、反射等未验证，概念图不作能力证据。匹配6.2的手势说明为第4节知识目录下`documentation/spatial-sdk_interaction_spatial-gesture.md`，灯光公开API在`api-reference/com.pico.spatial.core.ecs.md`；[Welcome Space](https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-WelcomeSpace)仍仅阅读参考，[Emulator指南](https://developer.picoxr.com/document/pico-cli/emulator-guide/)补充CLI说明。

共享材质会解绑后再复用时，Kotlin引用不延长原生寿命；cyan／amber／selected用toGlobal持有，owner销毁后close。P07实测2→1→8→1曾复现closed UnlitMaterial后修复；P08中断初始化私有资源由InitializationCleanup覆盖，协议测试不冒称原生内存测量。实体／网格构造均须分批让出主循环，不只分批点池。

真机渠道仅历史核对（2026-11-09）：[FAQ](https://spaceprogram-cn.picoxr.com/#faq)提入围后申请调试，[booking](https://spaceprogram-cn.picoxr.com/api/booking)当时未开放。北京／上海／广州机型、OS构建、SDK、APK安装／日志权限、截止前时段、费用均未落实；普通消费体验不等于OS6开发调试。P14未验收，来源／问题清单见history。

## 8. 可复现验证与交付

构建、lint、模拟器与设备命令见[README](README.md)。P13 验证含 60 项 core、136 项 app 和 48 项 Python 测试。Python 回归覆盖准备阶段读写失败时的恢复和三组点池证据分别留存。P11 结项基线为 57／133／46 项。P05配存储探针，P07／P08配层级探针；P09／P10与正式Spatial回归使用产品包。各轮结果及APK摘要见[历史](history.md)。

设备脚本检查原存档、Wi-Fi与普通启动，模式不同则以各自报告为准。P09 与后续课程共用存档备份和还原流程，读取原件或写备份失败时保留原因、原件状态及普通启动结果。P11首轮试用已结项。P13 在 OS 6.2 模拟器连续运行 1,808.39 秒，三课共 58 轮，进程 PID 一致。头显与屏幕阅读器列 P14。

发布需APK＋Commit ID可追溯，复核最终权限、依赖／传递闭包及资源许可；开发Python不随APK。第三方记录见THIRD_PARTY_NOTICES，发布／上传与分支同步遵守AGENTS。
