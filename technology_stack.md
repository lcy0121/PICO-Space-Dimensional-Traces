# 技术栈与开发工具

2026-12-13。namespace／applicationId 均为 `com.lcy.spatiallearning`。 [设计](design.md) · [计划](plan.md) · [验收](history.md)

## 1. 总体路线与边界

目标 PICO OS 6.2 起。CLI 编排、Gradle 构建。JVM core 用 Double 计算与判题，原生 app 用 Kotlin／Compose、Spatial SDK 和 AtomicFile。三课、档案、模型、语音与音乐离线，免账号，无后端、在线推理或任意导入。成品禁备份、无 INTERNET，只申请内部 signature 权限 `com.lcy.spatiallearning.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`。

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
| 宿主与命令行 | macOS 26.6 (25G72)，arm64 Apple M5、24GiB。Node 26.13.1、npm 11.20.0、Git 2.56.1、PICO CLI public 0.7.0 在 `/opt/homebrew/bin`，已验新登录 shell。常规开发单模拟器，RC3 全流程与长测各用独立 AVD。 |
| SDK与插件 | BOM 6.2.8，见 `gradle/libs.versions.toml`，制品缓存在 `~/.gradle`。General 0.2.0在用户级 `~/.codex/plugins/cache/pico-xr/`，Spatial 0.7.0在项目 `.agents/skills/`。 |
| 知识 | agent-vault 6.2.1／knowledge 6.2在 `~/Library/PICO/sdk/6.2/agent-vault/spatial`。pull下载，use固定项目版本；实际MCP激活、查询及恢复成功，5,750节点／105,121边。Graphify 0.6.2在 `~/.local/bin/graphify`，uv环境为 `~/.local/share/uv/tools/graphify-vault`，doctor与stdio通过。 |
| Editor与Emulator | `~/Library/PICO/sdk/6.2/` 下有 Editor 6.2.7（`editor/Spatial Editor.app`，doctor可引导）和 Emulator 6.2.1（`emulator/`）。开发AVD `~/.pico/avd/Dimensional_Traces_6_2.avd` 曾以 emulator-5554 启动，客体 OS 6.2.0／API 36；每次运行核实际设备 ID。保留旧6.1 AVD。 |
| JDK与Android | 本轮 Homebrew JDK 17.0.21.1 在 `/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home`；开发工具仍可用原有 JDK 21；Android SDK在 `~/Library/Android/sdk`，cmdtools 23.0（Android CLI 1.1.16717390）、platform-tools 37.0.1、API 35 r2、Sources 35 r1、Build Tools 35.0.0。 |
| 模板与构建 | Stage templates 6.1.0、AGP 8.13.2、Kotlin 2.1.20、Gradle Wrapper 8.13（固定官方SHA）。compile／target／min均为35，arm64-v8a。app 与 core 的 Java／Kotlin 字节码目标均为 11，core 使用启动 Gradle 的 JDK。 |

Vibe Lab 的 Android Spatial 云端使用 JDK 17，编译目标及 toolchain 上限均为 17。RC3 移除 `jvmToolchain(21)` 后已在纯 JDK 17 环境从干净归档构建。Unity 6（6000.x）及以上限 Unity 导出路线。[官方要求](https://developer-cn.picoxr.com/document/distribute/pico-vibelab-requirements/) · [RC3 验证](history.md#p16-t01-jdk-17-与-rc3)

新登录shell核过JAVA_HOME、ANDROID_HOME、PICO_HOME、PATH。`~/.pico/config.json` 指向 `~/Library/PICO/sdk`；本机忽略的 `.pico-env.json` 选Spatial／knowledge 6.2，CLI技能与 `.pico/` 留本机。A00-T04当时doctor为PARTIAL、errors=[]（perf、Unity入口、context提示）；setup报装Unity CLI 1.0.0，未找到入口。6.2 Editor GUI待验，6.1 GUI及P03–P08 Codegen故障见历史。

P14 当前 versionCode 6 对应 `0.1.3-dev`／`0.1.3-p14`（未签名 release）。旧开发版 5 对应 `0.1.2-dev`／`0.1.2-p14`（未签名 release）。versionCode 4 对应 `0.1.1-dev`／`0.1.1-rc3`；3 对应 A00-T08、`0.1.1-preview` 及 RC2；2 对应 `0.1.0-dev`／`0.1.0-rc1`；A00-T07 及更早为 1。直接依赖、BOM、Wrapper 摘要固定，release 运行时用[严格锁](app/gradle.lockfile)。每变体含 core 共 97 条记录，外部 96 条、95 个唯一制品。[坐标、摘要与许可](app/src/main/assets/legal/dependencies.json)

来源：[CLI0.7.0](https://www.npmjs.com/package/@picoxr/pico-cli/v/0.7.0)、[Stage模板](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)、[AGP8.13兼容要求](https://developer.android.com/build/releases/agp-8-13-0-release-notes)、[Gradle8.13校验和](https://services.gradle.org/distributions/gradle-8.13-bin.zip.sha256)。失败／恢复／安装摘要见history。

### 4.1 历史实验台及工具选择

源码保留P03验证台，产品从中枢启动。32／64／128点、独立入口与旧工具的实测证据按[原稿](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/technology_stack.md#L63-L76)追溯。

### 4.2 CLI 0.7 的可选工具

CLI 0.7 长任务可选；Three.js 迁移需已有 WebGL 源，SGS 用于在线制模。离线课程运行时均不依赖。

## 5. 当前代码结构与入口

| 路径 | 内容 |
| --- | --- |
| `gradle/`、`core/src/` | 版本目录与Wrapper；core的 `math/` 实现几何、投影、PCA、映射与KNN，`lesson/` 判定练习及档案关系。测试含独立参考TSV。 |
| `app/src/main/kotlin/com/lcy/spatiallearning/` | `platform/` 启动，`content/` 载入并校验目录（含旧HomeStage），`state/` 集中归约，`data/` 编解码与原子存储，`spatial/` 管场景、输入、生命周期并保留P03原型。 |
| 同包 `feature/`、`ui/`、`audio/` | hub／projection／mapping／distance／archive 分别呈现中枢、三课及档案。ui含窗口、主题、设置、退出与旧验证控件，audio管理播放与前后台释放。 |
| `app/src/main/assets/` | content 四份 JSON，legal许可清单与全文，models十一件GLB，audio共27段M4A（23旁白、1配乐、3反馈）。 |
| `art/p10/`、`art/p16/`、`media/`、`app/src/main/res/` | 11份 Blender 源；Y 入选与七套归档分开。media 的24图含20张模拟器原图、2张原图局部、2张 Blender 图。res 含启动图标、6个P10操作图标、P12近邻图标、字符串与主题。 |
| `app/src/test/`、`app/src/androidTest/` | 内容／状态／存储／输入及呈现测试；设备探针P05StorageProbe、P07HierarchyProbe。 |
| `tools/` | 数学参考、模型／音频生成，P03、P05–P10、P12–P13、窗口布局及 A00 空间契约／同名控件回归。P15 核许可、首装及升级，P16 核签名包全程与长测。 |

LaunchActivity 启动，SpatialApplication.onCreate 调用 `launch(::mainApp)`。IO 协程初始化共享服务与输入队列，DefaultStage 经 LearningAccess 呈现中枢或课程。Full（style=3）保留 immersion、上下限100。Stage 复用主内容、两标题和结果四个附件。Main 的七窗为 INFO、CONTROLS、SETTINGS、PROJECTION_DATA、MAPPING_DATA、DISTANCE_DATA、ARCHIVE。

SceneArt 异步加载11个GLB。站体16图元／4张嵌图，控制台、底座和黑石各1／2，观察腔与坐标仪各2／3，三件中枢标记及两块铭牌各1／2。入课隐藏黑石、底座和中枢标记，站体在实验区后。石体及观察衬板待模型就绪切换，数据和点选用原生实体。双导轨主格0.2m、边尺0.05m。CoordinateCursor 分批建两条虚线和两个指针跟随样本。LessonStageLayout 统一锚点，左右铭牌480×108、640×108dp。

AudioController 在各窗口共享音乐、反馈、讲解三条 MediaPlayer 音轨。按步骤 ID 点播，自动模式只在进入步骤时触发。讲解准备及播放期间音乐在 160 ms 内降至所选增益的 28%，暂停或停止时在 550 ms 内恢复。异步准备，释放后忽略过期回调，音乐淡入且调音不重启。切步可换提示音，音乐独立开关不动反馈音。总静音、无前台 Activity 或关闭 Stage 时释放播放器。用 NumPy 和 FFmpeg 运行 `python3 tools/generate_station_audio.py` 可重制 48 kHz 双声道《静轨》，不会改写反馈音或讲解。开发机用 Python 3.12、MLX Audio 0.6.10 与本地 Qwen3-TTS 权重运行 `python3 tools/generate_narration.py --model 权重目录 --out 试听目录`。逐步核听 24 kHz 单声道 AAC，验收后同步成品与 `tools/narration_manifest.json` 中口播稿和音频的 SHA-256。[生成及许可](THIRD_PARTY_NOTICES.md)

## 6. 数学与状态约定

课程样本按有界规则枚举；独立数学参考固定种子。数值测试常用绝对／相对容差1e−9／1e−8，另设退化阈值与操作门槛。拒绝非有限输入及无法表示的结果。单一学习状态驱动三维和二维结果。ExperimentFrames 只缓存当前实验，Stage、控制窗与数据窗共享。相机变化只换观察变换，调音复用计算，步骤、参数、选样及 KNN 揭示状态变化重新计算。

### 6.1 正交投影

等权样本以总体均值中心化，正交基 B=[u v]，二维表示 Bᵀ(x−μ)，重构 μ+BBᵀ(x−μ)。总体协方差 C=Σ(x−μ)(x−μ)ᵀ/N；保留方差 trace(BᵀCB)，总方差等于保留方差加残差MSE。零总方差时比例为空；显示比例、操作容差和浮点精度分别处理。在实验坐标中计算，世界和观察变换仅用于显示。

设计第4.1节列出平面内、箱体、斜向、迁移与常量案例。输入校验、上下溢、退化、基校验以及 A–D 的逐点独立解析结果均可[逐行还原](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/technology_stack.md#L124-L218)；执行规格见[数学实现](core/src/main/kotlin/com/lcy/spatiallearning/core/math/)和[参考测试](core/src/test/)。

### 6.2 P04-T02：三维PCA与等价解

`fitPca` 返回均值、总体协方差、降序谱、单位特征向量、主平面与退化标记。3×3 对称 Jacobi 按最大绝对项缩放，最大非对角元≤1e−14或满64轮退出，未收敛报 NO_CONVERGENCE。仅将1e−12舍入范围内的归一化负特征值归零；相对谱隙≤1e−8标记轴／主平面非唯一。单样本或常量返回零谱、空主平面。溢出或有效分量下溢报 NUMERICAL_RANGE。法向夹角正弦可比较子空间，课程按目标值评分。

`tools/generate_math_reference.py` 用 NumPy 2.5.3、PCG64 种子20261110及 `eigh` 生成36组独立参考，涵盖三种尺度、旋转和平移。Kotlin 核协方差、谱、残差、正交性、子空间及目标。[退化手算、出处与边界](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L119-L129)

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

ContentRepository 校验四份 JSON 的 ID、引用、维度、参数、题型、数据和答案，失败抛 ContentException。课程与练习采用内容 schema 2。`lessons.json` 提供课程引语 question 和每步 title，摘要、目录、回顾和无障碍描述共用步骤标题。`exercises.json` 提供逐题 success／retry，由 AssessmentMessage 结合判题结果与实验读数显示。数据集和档案仍用内容 schema 1。三课7组数据、23步、13题，各两级提示；两条可选线索对应 archive.json（6.8）。

LearningReducer 调用 core，仅 Check 判题，重叠题按零基索引选四对中的一对。Retry 清选择并保留帮助与成绩。ResetExperiment 还原本步参数、清反馈与临时查看，ClearAll 清进度。Observe／ResetObservation 仅改视图，revision 不变。

SpatialApplication 在 IO 协程一次加载目录、LearningService、ProgressRepository。Mutex 串行处理动作，写入期间推迟取消，确认落盘才发布 StateFlow，失败保旧状态并报 saveError。LearningAccess 统一加载、恢复和保护提示，P03 角度单管。

`filesDir/progress.json` 使用 schema 6、AtomicFile 和回读确认，每路径单仓加锁。按课存最近步骤、参数（含 K 与尺度）、浏览、作答和帮助，另存线索与设置。路由、观察和临时反馈留内存。重启回中枢，Continue 恢复最近参数与默认视角，Enter 取目标步初值。v1 迁移平铺设置，v1／v2 补默认音量，v3 保两课进度并初始化第三课。v3／v4 保留三轨音量（含零值），环境音量转音乐。v5 保留 musicEnabled 与音乐、反馈两档，补默认讲解音量。v6 增加 autoNarrate，旧档默认关闭，levels 依次为音乐、反馈、讲解。写前重读，拒绝未知版及过期／冲突 revision。损坏或可恢复越界时存最新 `progress.json.recovery` 并提示，首次读保原件，健康迁移保异常备份。超1MiB或I/O失败则保原件并阻止操作。

P05 Runner 仅操作 `filesDir/p05-storage-probe`，搭配测试APK及 verify_p05.py。结束核清理与 Wi-Fi，清理失败即判失败。

### 6.5 P06中枢、输入队列与原生工作区

三课共用 `LessonStageLayout`。辅助窗以公开 id/tag 复用，开窗双图让位，关闭归位。九视点计入壳厚，宿主缩放见6.9。观察 yaw±60°／pitch±35°，实验平面 yaw±180°／pitch±90°，t∈[0,1]，h∈[−1,12]。P03 独立原型见4.1。

`InputAdapter` 是唯一串行输入队列。Set 按控件与上下文合并，Drag 累计，检查／重置／导航保序。以课、步、generation 淘汰过期动作，Nudge 读最新参数。保存失败保旧状态并可重试。`ExperimentPresenter` 在实验坐标计算，渲染转 Float、适配世界方向，观察旋转仅作用于三维组。

`NativeLearningScene` 单 owner，最多8点，共享网格、材质与碰撞体并分批建池。`ScenePublication` 就绪前保最新快照，销毁后拒绝发布。Tap／Drag 与编号、预置、滑块、步进走同一队列。

HubScene 承载中枢与摘要，PanelPages 据实测行高分页，滚动停稳吸附页首。控制分观察、参数、自检、对照，Mode 选拖动对象，界面选项不入档。SpatialNavigator 以稳定 id 和 single 标签复用，切上下文关旧窗。石墨表面关闭系统底材，使用 PicoTheme、Button／Slider／Switch。退出区分已保存、失败与保护，pending 归零可离开。

[StationType](app/src/main/kotlin/com/lcy/spatiallearning/ui/theme/StationType.kt) 用 ROM Noto Serif／Sans CJK、等宽读数，ChartLegend 派生铭牌样式。[字号与排布](design.md#7-空间交互与舒适度)

`verify_p06.py` 支持 `--protected-exit-only`、`--layout-only`。写前保存带摘要原件或不存在清单并 fsync，验备份后逐字节恢复。缺 layer-id 时以真实根尺寸唯一匹配可见窗口，重取 XML 再操作。

### 6.6 P07投影、PCA参考与自检

`ProjectionPresenter` 将原始点、重构与二维记录按 `0.72/max(1,max‖x−μ‖)` 缩放，按数据坐标二维距离≤1e−9归组合点，保留样本ID。观察变换仅作用于三维组。残差可同时显示两个样本；当前查看样本驱动游标、图例牌与详情。`ProjectionObjects` 分批建方框、网格和连线，更新只改位姿与可见性。

`ProjectionInspection` 保存临时焦点／参考模式，不入存档。PCA预览调用 `fitPca`，保留手动平面；编辑即退预览，检查受UI与Reducer双重保护。查看参考记录帮助来源。精确、近似、重试和零方差反馈按实际指标给出。

`verify_p07.py` 可走全程或 `--smoke`。产品与测试APK配合，`P07HierarchyProbe` 用公开UiAutomation读取全部产品根，按当前唯一根和目标控件执行，再核界面与存档。

### 6.7 P08显式映射与解析边界

`MappingPresenter` 用同一组 `lift`、`classify`、`boundary` 产生目标／预测、混淆计数、解析边界及独立探针。三维坐标每单位0.13m，映射为 `(0.13x,0.13z−0.65,−0.13y)`；右板每单位0.18m，保持原(x,y)。`MappingObjects` 预建点、标记和72段圆，半径大于4时隐藏完整圆。观察仅作用于三维组。临时焦点不入存档，回顾只计4道核心题。

映射池与静态网格分批建立。`InitializationCleanup` 登记未绑定资源及早建实体，owner销毁后逐件关闭，支持重复清理。`verify_p08.py` 与P07共用测试探针、备份及恢复流程，结束／恢复启动对照本轮ANR基线。P08时6.1公开API资料、Codegen契约失败、异常清理与评审详见[原记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L195-L207)。

### 6.8 P09原生档案与可选关系匹配

`archive.json` 将两份档案关联到可选步骤、clueId、匹配行和唯一答案。`ArchiveRules` 区分不完整、错配、匹配和非法选择，集齐指定两 ID 开放结尾。`ArchiveInspection` 管当前片段、匹配、提示与重做，离开上下文清理。首次匹配写 `clues[id]=false`，直接查看或查看对应说明置 true，后续重做、重读保标记。重复收集幂等，确认落盘才发布，成绩独立。

`ArchivePanel` 复用 `learning-archive`／`single` 原生窗，收集前两列匹配，之后可阅读或重做。`verify_p09.py` 以 ROM 唯一公开节点执行一次动作，核 UI、磁盘、原图、原件恢复、Wi-Fi、普通启动及 ANR／crash。PNG 探针按最大连通底面定位标题。[配色、契约与实测](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L212-L220)

### 6.9 A00-T05 Spatial语义、可见性与动态实例

正式场景6个声明（4个附件 owner、样本池、平面），P03 原型3个。真实实体发布 label、value、可用动作，禁用槽位消失。样本槽 `learning.sample.1..8`、`prototype.sample.1..128`。`InputAdapter.offer` 确认入队，另核状态与落盘；过期上下文、保护档及关闭队列拒绝输入。

SDK 6.2.8 按宿主根 x/y 线性换算边界。正式场景用公开 scale3D(20)×0.05，保持世界坐标、内容尺寸和相机。[早期10×0.1原图、CLI 限制与修正](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L224-L232)

`tools/spatial_contract.py` 用官方 inventory、contract init 刷新并补两个计算 ID 家族。静态9项（7直接＋2契约）、0排除。`verify_a00_t05.py` 逐实例验投影8→4→8、映射8、KNN五信标和临时原型32→128→32的公开属性与动作。query 上限100，大池用有界公开 snapshot。P13 各档保留原始 ROM 树、规范化树与实查数，结束恢复正式包。头显与屏幕阅读器归 P14。

### 6.10 P12 距离与 KNN

`classifyNeighbors` 按加权欧氏距离、稳定信标ID排序，取前K项等权投票。DistanceFrame驱动左右图、点选及排序表。左图加权坐标每单位0.43m，右图原坐标每单位0.30m；等距线横、纵半轴分别为第K邻距离除以横轴尺度、该距离。跨步骤复用实体池，分批创建、随场景释放。初始和迁移预测题在检查前隐藏邻域、排名和票数，揭示后重做保留帮助记录。

### 6.11 A00-T08 选样与反馈

坐标板复用 CoordinateCursor 四个开角。实验实体按变化更新几何。亮点复用一个无碰撞体，沿当前样本残差、抬升高度或按距离排序的 K 条线段移动。切路径、开启减少动态或销毁时取消轨迹。三类声音沿用音量、生命周期和旁白优先规则。Earshot 仅供开发。

### 6.12 P14-T02 RC3 本地优化

各窗口按实验输入共享实验帧和计算结果，最多保留一份数据集 PCA 参考和一份当前 KNN 排序。选样与揭晓独立于排名，排序随数据、查询点、K 或尺度变化而重算。场景按前后快照更新实体，圆与等距线仍为 72 和 48 段。观察姿态和减少动态独立更新。

无障碍节点按内容变化更新，输入代次变化重绑动作。保存提示和退出确认单独订阅队列忙闲与错误。播放器按步骤和混音变更刷新，生命周期仍单独控制。P06 交互和 P07／P08 参数明细仅在调试包输出，A08Trace 由日志级别开启。未调整渲染帧率、照明、模型和存档策略。验证范围见[记录](history.md#p14-t02-rc3-保守优化)。

## 7. 原生能力与验证边界

模拟器已验证Stage／Full Space、原生几何和材质、透明面、暖点光、SpatialUI、Tap／Drag、精确控件及公共无障碍动作。团队已在 PICO Space Pro（B3110／swan，PICO OS 6.4.0，Android 16 API 36）初试。输入细项、坐姿佩戴、深度／暗部／字号与 GPU 帧时间仍待 P14 复核。体积光、雾散射、反射未验证。匹配6.2的知识目录见第4节，手势为 `documentation/spatial-sdk_interaction_spatial-gesture.md`，灯光为 `api-reference/com.pico.spatial.core.ecs.md`。[Welcome Space参考](https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-WelcomeSpace) · [Emulator指南](https://developer.picoxr.com/document/pico-cli/emulator-guide/)

解绑材质复用前以toGlobal持有，owner销毁后close。P07的2→1→8→1高亮曾触发closed UnlitMaterial，修复后复验。P08用InitializationCleanup清理未绑定资源，协议测试与原生内存测量分列。池与静态网格均分批构造。

上海真机初试已完成。再次调试时记录所用 APK、安装与日志权限及采样条件，单独验证改版。[初试与新版验证](history.md#p14-真机初试与视听改版) · [现场执行单](history.md#p14-真机现场执行单)

## 8. 可复现验证与交付

交班笔记版沿用存档 schema 4，旧档续学保留已有参数，重置实验或重新进入步骤采用新初值。[回归记录](history.md#p14-t03-下一班观察者)

P14 协作版 core 61 项、app 两变体各 157 项、Python 53 项。RC3 的 core 60 项、app 两变体各137项、Python 48项。P11 当时为57／133／46。Python 覆盖备份失败恢复与原型三组点池。P05 存储、P07／P08 层级探针和产品回归见[验证入口](README.md)及[历史](history.md)。

自 P09 起，开发包回归按用例备份、还原存档、Wi-Fi 与普通启动，备份失败保原件。P13 同 PID 长测58轮／1,808.39秒。P15／P16 在空白 AVD 验签名包首装、续学、升级保档与网络还原，RC3 同 PID 长测70轮／1,808.392秒。头显与屏幕阅读器归 P14。

发布留 APK 与 Commit ID，核权限、依赖、原生库及素材许可。开发 Python 仅留仓库。告知见 THIRD_PARTY_NOTICES，Git 授权见 AGENTS。

### P15 候选构建与核对

RC3 产品提交 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec`，RC2 为 `22b0fa6f74355b18a8357ec386a830cd84e13e58`，RC1 为 `d63bb1e`。以下命令用于 RC3 的干净副本。RC1、RC2 的 core 固定 JDK 21。release 默认未签名；签名库与限持有人读取的密码文件均在仓库外。同包名、同证书可覆盖升级。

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

- **版本与投稿。** 中国区 Vibe Lab 线上版本为 `0.1.1-rc3`，构建提交见上节。平台从锁定源码构建并签名，本地试用包由团队另行签名。[上架核验](history.md#12-06--rc3-上架与赛事官网确认) · [本地 RC3 验证](history.md#p16-t01-jdk-17-与-rc3) · [Y 系列 7 图](art/p16/selected/Y_station/) · [投稿文案](art/p16/submission_copy_draft.md)
- **定位与复验。** [课程数据](app/src/main/assets/content/)存步骤、样本和选项，[core](core/src/main/kotlin/com/lcy/spatiallearning/core/)管数学／判题，[app](app/src/main/kotlin/com/lcy/spatiallearning/)管窗口／渲染／输入。修订后从中枢复验对应课、截图与入选图。
- **存档。** [ProgressRepository](app/src/main/kotlin/com/lcy/spatiallearning/data/ProgressRepository.kt) 管读写，[ProgressCodec](app/src/main/kotlin/com/lcy/spatiallearning/data/ProgressCodec.kt) 管编码与 v1–v5 到 schema 6 的迁移。保原档重试、未知版退出。RC2→RC3 已验同包名同证书覆盖、题目进度、KNN 参数和最近一步。
- **交付。** 构建与单测见 [README](README.md#开发版构建与运行)，签名与验包见上节。P14 初试后待复验新音频、佩戴、阅读、输入、性能与二轮反馈。P16 锁版时核对最终包、构建提交、展示素材及两处提交记录。[计划](plan.md) · [许可](THIRD_PARTY_NOTICES.md)

**复跑签名包全流程和长测。** 在仓库根目录准备 APK、SHA-256 和空白 PICO 模拟器，替换设备 ID、AVD 名，每轮使用新报告目录。脚本核 AVD、初始无应用及所装 base.apk 摘要，经公开界面操作，结束还原网络、移除安装。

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
