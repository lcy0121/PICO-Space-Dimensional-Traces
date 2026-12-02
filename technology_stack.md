# 技术栈与开发工具

2026-12-01。namespace／applicationId 均为 `com.lcy.spatiallearning`。[设计](design.md) · [计划](plan.md) · [验收](history.md)

## 1. 总体路线与边界

目标PICO OS 6.2起。CLI编排，Gradle构建。JVM core用Double计算与判题，Kotlin／Compose及Spatial SDK实现原生app、课程状态与AtomicFile存档。三课、档案、模型和旁白离线，无账号、后端、在线推理或任意导入。Manifest禁备份，无INTERNET，仅申请内部signature权限 `com.lcy.spatiallearning.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`。

## 2. 安装与验证入口

安装版本见第4节，构建见[README](README.md)。运行CLI setup／configure前查help并按[AGENTS](AGENTS.md)保全根指南。[通用初始化](https://developer.picoxr.com/document/pico-cli/quickstart-common/) · [Spatial原生路线](https://developer.picoxr.com/document/pico-cli/quickstart-spatial/) · [PDC](https://developer-cn.picoxr.com/document/pico-unity-quickstart/pdc-basic-info/)

修改 `art/p10/` 中的Blender 5.3.0源文件后，在仓库根目录导出十一件随包模型。

```sh
/Applications/Blender.app/Contents/MacOS/Blender --background --factory-startup --python-exit-code 1 --python tools/export_p10_blender.py
```

## 3. 外部资源、许可及Agent工具

2026-11-10官方确认本项目采用的PICO工具无需NDA，A00-T03关闭。Tripo与SGS各自核额度、输入及分发权。[安装与答复](history.md) · [工具与许可](THIRD_PARTY_NOTICES.md)

飞书CLI／技能仅供开发话题查询。General 0.2.0的7条hook按UserPromptSubmit／PreToolUse／PostToolUse／PostToolUseFailure分为1／2／2／2；Spatial 0.7.0无独立注册。路径见告知，旧5＋1配置与实查见历史。

## 4. 已验证版本与持久路径

A00-T04 于 11月15日核实 SDK 工具，P16 于 12月1日补验 JDK 17。安装、诊断、恢复及 P02–P08 旧版本见[环境原始记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/2df1c248a2dc2de55edb86011315cb2a21c06318/technology_stack.md#L27-L50)及 history。

| 组件 | 已验证版本与位置 |
| --- | --- |
| 宿主与命令行 | macOS 26.6 (25G72)，arm64 Apple M5、24GiB；单模拟器。Node 26.13.1、npm 11.20.0、Git 2.56.1及PICO CLI public 0.7.0在 `/opt/homebrew/bin`，新登录shell已核。 |
| SDK与插件 | BOM 6.2.8，见 `gradle/libs.versions.toml`，制品缓存在 `~/.gradle`。General 0.2.0在用户级 `~/.codex/plugins/cache/pico-xr/`，Spatial 0.7.0在项目 `.agents/skills/`。 |
| 知识 | agent-vault 6.2.1／knowledge 6.2在 `~/Library/PICO/sdk/6.2/agent-vault/spatial`。pull下载，use固定项目版本；实际MCP激活、查询及恢复成功，5,750节点／105,121边。Graphify 0.6.2在 `~/.local/bin/graphify`，uv环境为 `~/.local/share/uv/tools/graphify-vault`，doctor与stdio通过。 |
| Editor与Emulator | `~/Library/PICO/sdk/6.2/` 下有 Editor 6.2.7（`editor/Spatial Editor.app`，doctor可引导）和 Emulator 6.2.1（`emulator/`）。开发AVD `~/.pico/avd/Dimensional_Traces_6_2.avd` 曾以 emulator-5554 启动，客体 OS 6.2.0／API 36；每次运行核实际设备 ID。保留旧6.1 AVD。 |
| JDK与Android | 本轮 Homebrew JDK 17.0.21.1 在 `/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home`；开发工具仍可用原有 JDK 21；Android SDK在 `~/Library/Android/sdk`，cmdtools 23.0（Android CLI 1.1.16717390）、platform-tools 37.0.1、API 35 r2、Sources 35 r1、Build Tools 35.0.0。 |
| 模板与构建 | Stage templates 6.1.0、AGP 8.13.2、Kotlin 2.1.20、Gradle Wrapper 8.13（固定官方SHA）。compile／target／min均为35，arm64-v8a。app 与 core 的 Java／Kotlin 字节码目标均为 11，core 使用启动 Gradle 的 JDK。 |

Vibe Lab 的 Android Spatial 云端使用 JDK 17，编译目标及 toolchain 上限均为 17。RC3 移除 `jvmToolchain(21)` 后已在纯 JDK 17 环境从干净归档构建。Unity 6（6000.x）及以上限 Unity 导出路线。[官方要求](https://developer-cn.picoxr.com/document/distribute/pico-vibelab-requirements/) · [RC3 验证](history.md#p16-t01-jdk-17-与-rc3)

新登录shell核过JAVA_HOME、ANDROID_HOME、PICO_HOME、PATH。`~/.pico/config.json` 指向 `~/Library/PICO/sdk`；本机忽略的 `.pico-env.json` 选Spatial／knowledge 6.2，CLI技能与 `.pico/` 留本机。A00-T04当时doctor为PARTIAL、errors=[]（perf、Unity入口、context提示）；setup报装Unity CLI 1.0.0，未找到入口。6.2 Editor GUI待验，6.1 GUI及P03–P08 Codegen故障见历史。

versionCode 4 对应 `0.1.1-dev`／`0.1.1-rc3`；3 对应 A00-T08、`0.1.1-preview` 及 RC2；2 对应 `0.1.0-dev`／`0.1.0-rc1`；A00-T07 及更早为 1。直接依赖、BOM、Wrapper 摘要固定，release 运行时用[严格锁](app/gradle.lockfile)。每变体含 core 共 97 条记录，外部 96 条、95 个唯一制品。[坐标、摘要与许可](app/src/main/assets/legal/dependencies.json)

来源：[CLI0.7.0](https://www.npmjs.com/package/@picoxr/pico-cli/v/0.7.0)、[Stage模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)、[AGP8.13兼容要求](https://developer.android.com/build/releases/agp-8-13-0-release-notes)、[Gradle8.13校验和](https://services.gradle.org/distributions/gradle-8.13-bin.zip.sha256)。失败／恢复／安装摘要见history。

### 4.1 历史实验台及工具选择

源码保留P03验证台，产品从中枢启动。32／64／128点、独立入口与旧工具的实测证据按[原稿](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/technology_stack.md#L63-L76)追溯。

### 4.2 CLI 0.7 的可选工具

CLI 0.7长任务为可选编排；Three.js迁移面向已有WebGL源，SGS为在线模型制作。当前课程离线，无这三项运行时依赖。

## 5. 当前代码结构与入口

| 路径 | 内容 |
| --- | --- |
| `gradle/`、`core/src/` | 版本目录与Wrapper；core的 `math/` 实现几何、投影、PCA、映射与KNN，`lesson/` 判定练习及档案关系。测试含独立参考TSV。 |
| `app/src/main/kotlin/com/lcy/spatiallearning/` | `platform/` 启动，`content/` 载入并校验目录（含旧HomeStage），`state/` 集中归约，`data/` 编解码与原子存储，`spatial/` 管场景、输入、生命周期并保留P03原型。 |
| 同包 `feature/`、`ui/`、`audio/` | hub／projection／mapping／distance／archive 分别呈现中枢、三课及档案。ui含窗口、主题、设置、退出与旧验证控件，audio管理播放与前后台释放。 |
| `app/src/main/assets/` | content四份schema 1 JSON，legal许可清单与全文，models十一件GLB，audio共27段M4A（23旁白、1环境、3反馈）。 |
| `art/p10/`、`media/`、`app/src/main/res/` | 十一份Blender源，24张图（20张模拟器原图、2张原图局部、2张Blender图）。res含启动图标、六个P10操作图标、P12近邻图标、字符串与主题。 |
| `app/src/test/`、`app/src/androidTest/` | 内容／状态／存储／输入及呈现测试；设备探针P05StorageProbe、P07HierarchyProbe。 |
| `tools/` | 数学参考、模型与音频生成，P03、P05–P10、P12–P13、窗口布局及A00空间契约／同名控件回归，P15候选包许可核对和断网首装验收。 |

LaunchActivity是启动壳，SpatialApplication.onCreate调用 `launch(::mainApp)`。IO协程初始化共享学习服务与输入队列，DefaultStage经LearningAccess显示中枢或课程。Full（style=3）保留immersion及上下限100。Stage复用主内容、两标题、结果四个附件。Main声明INFO、CONTROLS、SETTINGS、PROJECTION_DATA、MAPPING_DATA、DISTANCE_DATA、ARCHIVE七窗。

SceneArt异步载入11个GLB。站体16图元／4张嵌图，控制台、黑石、底座各1／2，观察腔、坐标仪各2／3，三件中枢标记和两块铭牌各1／2。入课隐藏黑石、底座和中枢标记，站体在实验区后。石体和观察衬板待模型就绪切换；原生实体处理数据及点选。双导轨主网格0.2m、边尺0.05m，CoordinateCursor分批建两条虚线和两个指针跟随所查样本。共用LessonStageLayout锚点，左右铭牌480×108、640×108dp。

AudioController按步骤ID索引23段旁白，另管环境、反馈。切步、静音、前后台及退出更新／释放播放器，支持重播。[生成方式与许可](THIRD_PARTY_NOTICES.md)

## 6. 数学与状态约定

课程样本按有界规则枚举；独立数学参考固定种子。数值测试常用绝对／相对容差1e−9／1e−8，另设退化阈值与操作门槛。拒绝非有限输入及无法表示的结果。单一学习状态驱动三维和二维结果，观察只改变视图。

### 6.1 正交投影

等权样本以总体均值中心化，正交基 B=[u v]，二维表示 Bᵀ(x−μ)，重构 μ+BBᵀ(x−μ)。总体协方差 C=Σ(x−μ)(x−μ)ᵀ/N；保留方差 trace(BᵀCB)，总方差等于保留方差加残差MSE。零总方差时比例为空；显示比例、操作容差和浮点精度分别处理。在实验坐标中计算，世界和观察变换仅用于显示。

设计第4.1节列出平面内、箱体、斜向、迁移与常量案例。输入校验、上下溢、退化、基校验以及 A–D 的逐点独立解析结果均可[逐行还原](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/technology_stack.md#L124-L218)；执行规格见[数学实现](core/src/main/kotlin/com/lcy/spatiallearning/core/math/)和[参考测试](core/src/test/)。

### 6.2 P04-T02：三维PCA与等价解

`fitPca` 返回均值、总体协方差、降序谱、单位特征向量、主平面及退化标记。原创3×3对称Jacobi按最大绝对项缩放，最大非对角元≤1e−14或迭代64次退出；未收敛报NO_CONVERGENCE。归一化负特征值只在1e−12舍入范围归零。相对谱隙≤1e−8时标记轴／主平面非唯一；常量或单样本返回零谱和空主平面。范围溢出或有效分量下溢报NUMERICAL_RANGE。比较平面可用法向夹角的正弦；课程按目标值评分。

独立参考由 `tools/generate_math_reference.py` 用NumPy 2.5.3、PCG64种子20261110和 `eigh` 生成36组数据，覆盖三种尺度、旋转和平移。Kotlin测试核协方差、降序谱、残差、正交性、子空间和目标值。手算退化案例、算法出处与数值边界见[实现记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L119-L129)。

### 6.3 P04-T03：特征映射、边界与判定

FeatureMapping 的 `lift`、`classify`、`boundary` 共用 t(x²+y²)。t∈[0,1]，参数及坐标须有限；lift可空，投影／PCA须非空。必要时缩放后平方，非零高度下溢或不可表示报范围错误。按高度≥h判正，独立于操作容差。

| 参数 | Boundary2D等值集合／正类 |
| --- | --- |
| t>0，h>0 | Circle(√(h/t))，圆上及圆外 |
| t>0，h=0 | Circle(0)，等值集合仅原点，全平面判正 |
| t=0，h=0 | WholePlane，全正 |
| t=0，h>0 | None(false)，全负 |
| h<0 | None(true)，全正 |

边界半径也采用缩放计算，超出可表示范围时报错。`AssessmentResult` 有 Correct、AcceptedApproximation、TryAgain、InvalidInput、NotApplicable 五种结果。通用投影默认允许相对最优损失0.02，另有1e−10计算余量；课程门槛见设计第4节。公开数学结果列表不可修改。core仅依赖Kotlin标准库，JUnit用于测试。

### 6.4 P05内容、学习状态与存档

ContentRepository加载四份schema 1 JSON，校验ID、引用、维度、参数、题型、数据与答案，失败抛出可定位的ContentException。三课共7组数据、23步、13题，每题两级提示。两条课程线索关联archive.json的两份档案（6.8）。

LearningReducer调用core。仅Check判题。重叠题用零基索引选四对共享落点之一。Retry清选择，保留帮助和成绩。ResetExperiment还原当前步参数、清反馈和临时查看，ClearAll清进度。Observe／ResetObservation只改视图，不增revision。

SpatialApplication在IO协程只加载一次目录、LearningService和ProgressRepository。Mutex串行动作，确认写盘才向StateFlow发布，中间推迟取消。失败保留旧状态并报saveError。LearningAccess统一处理加载、恢复和保护提示，P03角度单独管理。

`filesDir/progress.json` 用schema 4、AtomicFile与回读确认，每路径一个加锁仓库。每课保存最近一步、参数（含K与横轴尺度）、浏览、答题与帮助；另存线索和设置。路由、观察、临时反馈留内存。启动回中枢，Continue恢复最近参数和默认视角，Enter采用目标步初值。v1迁移平铺设置，v2补三轨音量，v3保留两课进度并初始化第三课。写前重读，拒绝未知版本、过期或冲突revision。损坏／可恢复越界先留最新 `progress.json.recovery`，提示恢复，首次读不覆盖原件。健康迁移保留异常备份。超1MiB或I/O失败时保全原件并阻止操作。

P05 Runner只操作 `filesDir/p05-storage-probe`，配测试APK与verify_p05.py；结束核清理及Wi-Fi，清理失败即失败。

### 6.5 P06中枢、输入队列与原生工作区

三课原生实体与Compose附件共用 `LessonStageLayout`。开辅助窗时双图让位，窗口按公开id/tag复用，关闭复位。九视点测试计入壳厚，宿主缩放见6.9。

观察yaw±60°／pitch±35°，实验平面yaw±180°／pitch±90°，t∈[0,1]，h∈[−1,12]。P03原型另见4.1。

`InputAdapter`是应用唯一的串行输入队列。Set按控件与上下文合并，Drag累计，检查／重置／导航为顺序屏障。上下文含lesson、step、generation；过期动作丢弃，Nudge读最新参数。存储失败时保留旧状态和可重试错误。

`ExperimentPresenter` 在实验坐标计算，渲染转Float并适配世界方向。观察旋转只作用于三维实验，二维板、控件与答案独立。

`NativeLearningScene`持有一个owner、最多8点的池及共享网格、材质和碰撞体。分批创建；`ScenePublication`在池就绪前保留最新快照，销毁后拒绝发布。Tap／Drag、编号、预置、滑块和步进共用输入队列。P03原型独立于正式入口。

[StationType](app/src/main/kotlin/com/lcy/spatiallearning/ui/theme/StationType.kt)用ROM Noto Serif／Sans CJK，读数启用等宽数字。ChartLegend派生铭牌样式。[字号与空间排布](design.md#7-空间交互与舒适度)

HubScene承载中枢及摘要。PanelPages按实测行高分页，溢出时翻页，滚动停稳吸附页首。实验控制含观察、参数、自检、对照，界面选项不入档，Mode选择拖动对象。SpatialNavigator以稳定id和single标签复用窗口，切上下文关旧窗。石墨表面关闭系统底材，使用PicoTheme、Button／Slider／Switch。退出按保存、失败、保护状态提示，pending归零可离开。

`verify_p06.py` 可选 `--protected-exit-only` 或 `--layout-only`。磁盘修改前保存含摘要的原件／不存在清单并fsync，验证备份后逐字节恢复。窗口无layer-id时按真实根尺寸唯一匹配可见窗口，重取XML后再操作。

### 6.6 P07投影、PCA参考与自检

`ProjectionPresenter` 将原始点、重构与二维记录按 `0.72/max(1,max‖x−μ‖)` 缩放，按数据坐标二维距离≤1e−9归组合点，保留样本ID。观察变换仅作用于三维组。残差可同时显示两个样本；当前查看样本驱动游标、图例牌与详情。`ProjectionObjects` 分批建方框、网格和连线，更新只改位姿与可见性。

`ProjectionInspection` 保存临时焦点／参考模式，不入存档。PCA预览调用 `fitPca`，保留手动平面；编辑即退预览，检查受UI与Reducer双重保护。查看参考记录帮助来源。精确、近似、重试和零方差反馈按实际指标给出。

`verify_p07.py` 可走全程或 `--smoke`。产品与测试APK配合，`P07HierarchyProbe` 用公开UiAutomation读取全部产品根，按当前唯一根和目标控件执行，再核界面与存档。

### 6.7 P08显式映射与解析边界

`MappingPresenter` 用同一组 `lift`、`classify`、`boundary` 产生目标／预测、混淆计数、解析边界及独立探针。三维坐标每单位0.13m，映射为 `(0.13x,0.13z−0.65,−0.13y)`；右板每单位0.18m，保持原(x,y)。`MappingObjects` 预建点、标记和72段圆，半径大于4时隐藏完整圆。观察仅作用于三维组。临时焦点不入存档，回顾只计4道核心题。

映射池与静态网格分批建立。`InitializationCleanup` 登记未绑定资源及早建实体，owner销毁后逐件关闭，支持重复清理。`verify_p08.py` 与P07共用测试探针、备份及恢复流程，结束／恢复启动对照本轮ANR基线。P08时6.1公开API资料、Codegen契约失败、异常清理与评审详见[原记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L195-L207)。

### 6.8 P09原生档案与可选关系匹配

`archive.json` 将两份档案与各自可选课程步骤、clueId、匹配行及唯一答案关联。`ArchiveRules` 判不完整、错配、匹配或非法选择，结尾以两个指定ID齐备为条件。`ArchiveInspection` 管当前片段、匹配、提示与重做，离开上下文清理。首次匹配记 `clues[id]=false`；“直接查看”或“查看对应说明”置true，后续匹配或重读保留该标记。重复执行同一收集动作幂等，写入确认后发布。成绩与档案独立。

`ArchivePanel` 用固定 `learning-archive`／`single` 窗口，未收集时两列匹配，收集后阅读或重做。讲解、提示、目录与关闭均使用原生控件。`verify_p09.py` 从ROM快照定位唯一公开节点，按node／action执行一次，核UI、磁盘与图片。保存原件、Wi-Fi、普通启动及ANR／crash有各自断言。PNG探针以最大连通底面定位档案标题。历史P09的配色、空间契约和工具结果见[原记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L212-L220)。

### 6.9 A00-T05 Spatial语义、可见性与动态实例

正式场景6个声明（4个附件owner、样本池、平面），保留的P03场景3个。真实实体发布当前label、value和可用动作，禁用槽位消失。`learning.sample.1..8` 与 `prototype.sample.1..128` 是本组槽位。`InputAdapter.offer` 只确认入队，仍须观察业务状态与落盘。过期上下文、保护档或关闭队列拒绝输入。

SDK 6.2.8按宿主根x/y线性换算公开边界。正式场景用公开scale3D(20)与0.05逆变换，世界坐标、内容尺寸和相机保持原值。A00-T05早期10×0.1的原图对比、CLI解析器限制与修正见[原始证据](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L224-L232)。

`tools/spatial_contract.py` 由官方inventory／contract init刷新契约，再补两个计算ID家族。静态9项（7直接＋2契约），0排除。`verify_a00_t05.py` 另核投影8→4→8、映射8、KNN五个信标及原型32→128→32实例的公开属性与实际动作；query最多100项，大池取有界公开snapshot。P03用临时原型入口，再恢复正式包。P13为原型 32→128→32 各存一份原始 ROM 树、一份规范化树及实查数，头显与屏幕阅读器列P14。

### 6.10 P12 距离与 KNN

`classifyNeighbors` 按加权欧氏距离、稳定信标ID排序，取前K项等权投票。DistanceFrame驱动左右图、点选及排序表。左图加权坐标每单位0.43m，右图原坐标每单位0.30m；等距线横、纵半轴分别为第K邻距离除以横轴尺度、该距离。跨步骤复用实体池，分批创建、随场景释放。初始和迁移预测题在检查前隐藏邻域、排名和票数，揭示后重做保留帮助记录。

### 6.11 A00-T08 选样与反馈

坐标板共用 `CoordinateCursor` 的四个开角。实验实体按当前帧提供静态几何；可选亮点复用一个无碰撞体，取自所查点的投影残差、映射高度或按实际距离排序的K条线段。路径切换、减少动态和销毁会取消进行中的轨迹。声音按三类事件派发，经现有音量、生命周期及旁白优先规则播放；开发期的Earshot工具不进入Gradle依赖。

## 7. 原生能力与验证边界

模拟器已验证Stage／Full Space、原生几何和材质、透明面、暖点光、SpatialUI、Tap／Drag、精确控件及公共无障碍动作。真实输入、坐姿佩戴、深度／暗部／字号与GPU帧时间留P14。体积光、雾散射、反射未验证。匹配6.2的知识目录见第4节，手势为 `documentation/spatial-sdk_interaction_spatial-gesture.md`，灯光为 `api-reference/com.pico.spatial.core.ecs.md`。[Welcome Space参考](https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-WelcomeSpace) · [Emulator指南](https://developer.picoxr.com/document/pico-cli/emulator-guide/)

解绑材质复用前以toGlobal持有，owner销毁后close。P07的2→1→8→1高亮曾触发closed UnlitMaterial，修复后复验。P08用InitializationCleanup清理未绑定资源，协议测试与原生内存测量分列。池与静态网格均分批构造。

P14 首选上海。11月26日推送称京沪穗工区开放时间另行公布，12月1日复核预约接口仍为 `open=false`。FAQ另列入围后申请。机型、OS／SDK、安装与日志权限、时段及费用待确认。[推送](https://mp.weixin.qq.com/s/nd1ZRdwUVR_mZbsrjt6V2A) · [预约](https://spaceprogram-cn.picoxr.com/api/booking) · [FAQ](https://spaceprogram-cn.picoxr.com/#faq)

## 8. 可复现验证与交付

RC3 的 core／app／Python 单测为60／137（每变体）／48，P11为57／133／46。Python覆盖备份失败恢复及原型三组点池取证。P05存储、P07／P08层级探针和产品回归见[入口](README.md)及[证据](history.md)。

P09及后续开发包用例按范围备份、还原存档、Wi-Fi与普通启动，备份失败也须保全原件。P13同一PID长测58轮、1,808.39秒。P15／P16 用空白专用模拟器验候选包断网首装、续学、升级与网络还原。P14验头显和屏幕阅读器。

发布须留 APK、Commit ID，复核最终权限、依赖闭包、原生库与素材许可。开发Python不入包。告知与Git授权分别见THIRD_PARTY_NOTICES和AGENTS。

### P15 候选构建与核对

RC3 产品提交 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec`，RC2 为 `22b0fa6f74355b18a8357ec386a830cd84e13e58`，RC1 为 `d63bb1e`。从相应提交的干净副本构建，release 默认未签名。以下变量指向仓库外的候选签名库和仅持有人可读的密码文件；同包名、同证书可覆盖升级。

```sh
JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home ./gradlew --offline --no-build-cache assembleRelease :app:releaseNoticeInputs
mkdir -p app/build/outputs/p15
BT="$ANDROID_HOME/build-tools/35.0.0"
RC=app/build/outputs/p15/Dimensional-Traces-0.1.1-rc3.apk
"$BT/apksigner" sign --ks "$DT_RC_KEYSTORE" --ks-key-alias candidate --ks-pass "file:$DT_RC_PASS_FILE" --v4-signing-enabled false --out "$RC" app/build/outputs/apk/release/app-release-unsigned.apk
"$BT/apksigner" verify --verbose --print-certs "$RC"
"$BT/zipalign" -c -P 16 4 "$RC"
python3 tools/verify_p15.py --apk "$RC"
shasum -a 256 "$RC"
```

`releaseNoticeInputs` 在本机 build 目录列出锁定制品路径，`verify_p15` 逐件核摘要、声明、原生库和资源。空白专用模拟器执行 `python3 tools/verify_p15_device.py --device 设备ID --avd 专用AVD名 --apk 候选APK --out 新报告目录`。RC2 起加 `--check-instrument-feedback` 核三课读数；另从空白环境加 `--upgrade-from 上一候选APK`，验三课进度、成绩、KNN 步号／尺度及新版读数。两轮均验断网与网络还原。

### P16 维护交接

- **接手基线。** RC3 的 APK、完整源码提交、签名与构建回执见上节及 [RC3 版本记录](history.md#p16-t01-jdk-17-与-rc3)。本地签名包供试用，签名材料由持有人单独保管。Vibe Lab 按团队提交的源码另行构建签名。选用 [Y 系列 7 图](art/p16/selected/Y_station/)，作品字段从[投稿文案](art/p16/submission_copy_draft.md)取用。
- **定位问题。** 课程步骤、样本与选项在 [content](app/src/main/assets/content/)，数学和判题在 [core](core/src/main/kotlin/com/lcy/spatiallearning/core/)，窗口、实验呈现和输入在 [app](app/src/main/kotlin/com/lcy/spatiallearning/)。修订后复验受影响的专题，再核对截图与入选素材。三课均可单独从中枢进入。
- **存档和覆盖升级。** 本地存档为 schema 4，支持 v1–v3 迁移。同包名同证书可覆盖安装，已有 RC2 到 RC3 的带档升级记录。保存失败时先保留原档并重试，遇到未知版本时按界面提示退出。排查从 [ProgressRepository](app/src/main/kotlin/com/lcy/spatiallearning/data/ProgressRepository.kt) 与 [ProgressCodec](app/src/main/kotlin/com/lcy/spatiallearning/data/ProgressCodec.kt) 开始，核对进度、题目记录、KNN 参数及最近一步。
- **验收和交付。** 开发版的构建与单测见 README，候选包签名与验包见上节，签名包回归用下方命令。P14 在头显验证坐姿、阅读、手柄／手势、性能并收集第二轮反馈。P16 由组长确认主要模型、表单字段与锁定版本，办理平台读取权限、云打包及官网确认。[开发版测试命令](README.md#开发版构建与运行) · [任务与未决条件](plan.md) · [第三方告知](THIRD_PARTY_NOTICES.md)

**复跑签名包全流程和长测。** 在仓库根目录准备签名 APK、对应的 SHA-256 和独立空白的 PICO 模拟器。将下例的设备 ID、AVD 名称和报告路径替换为本轮实际值，各用例使用新报告目录。脚本先核 AVD 和空安装状态，再核安装后 base.apk 的摘要。它经公开界面操作产品，用例结束后还原网络并移除本轮在空白 AVD 上的测试安装。

```sh
RC=app/build/outputs/p15/Dimensional-Traces-0.1.1-rc3.apk
RC_SHA=a7c9f1ea3140606c15daacfe9b18c9bce3de779f69a888f41a0992c06f4e6bf7
pico-cli device list --format json
DEVICE_ID=模拟器设备ID
AVD_NAME=专用AVD名
python3 tools/verify_p16_device.py --device "$DEVICE_ID" --avd "$AVD_NAME" --apk "$RC" --sha256 "$RC_SHA" --case flow --out app/build/reports/p16-repeat/flow
python3 tools/verify_p16_device.py --device "$DEVICE_ID" --avd "$AVD_NAME" --apk "$RC" --sha256 "$RC_SHA" --case soak --out app/build/reports/p16-repeat/soak
```

`flow` 逐步检查三课、13 道自检、正常退出及重启恢复。`soak` 在同一产品进程往返三课至少 30 分钟，每轮改变步号、打开数据窗口、记录 PSS，随后冷启动核对进度。两者各留 `verification.json`、产品 PID 日志与 ANR 基线，长测还留 `samples.jsonl`。模拟器结果与 P14 实机帧时间分别记录。
