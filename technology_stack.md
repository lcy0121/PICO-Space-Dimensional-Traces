# 技术栈与开发工具

2026-11-26。维迹的 namespace 和 applicationId 均为 `com.lcy.spatiallearning`。产品、待办和验收见[设计](design.md)、[计划](plan.md)、[历史](history.md)。

## 1. 总体路线与边界

Kotlin／Compose＋PICO Spatial SDK。CLI编排、Gradle构建，目标为PICO OS 6.2及更新版本。纯JVM `core` 用Double计算数学和判定，`app` 负责内容、单一学习状态、AtomicFile存档及原生空间显示。两专题、档案、模型和旁白均可离线使用。无账号、后端、在线推理或任意数据导入。合并Manifest禁备份，无INTERNET；自定义权限为应用内部signature级 `com.lcy.spatiallearning.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`。

## 2. 安装与验证入口

工具版本与持久路径见第4节，构建命令见[README](README.md)。Spatial项目用CLI setup与configure接入工具，运行前查当前版本help并按[AGENTS](AGENTS.md)保全项目规则。官方入口见[通用初始化](https://developer.picoxr.com/document/pico-cli/quickstart-common/)、[Spatial原生路线](https://developer.picoxr.com/document/pico-cli/quickstart-spatial/)与[PDC说明](https://developer-cn.picoxr.com/document/pico-unity-quickstart/pdc-basic-info/)。

P10 的十一件随包模型均有本机 Blender 5.3.0 可编辑源文件。修改相应的 `.blend` 后，在仓库根目录执行以下命令，重新导出到应用的模型目录。

```sh
/Applications/Blender.app/Contents/MacOS/Blender --background --factory-startup --python-exit-code 1 --python tools/export_p10_blender.py
```

## 3. 外部资源、许可及Agent工具

历史安装与咨询见[历史](history.md)。2026-11-10官方针对采用的PICO工具澄清无需NDA，A00-T03关闭。Tripo与SGS分别核额度、输入及分发权。工具、原许可与候选资源见[第三方告知](THIRD_PARTY_NOTICES.md)。

飞书CLI与技能仅供开发话题查询。General 0.2.0注册7个Codex hook（UserPromptSubmit 1、PreToolUse 2、PostToolUse 2、PostToolUseFailure 2）；Spatial 0.7.0无独立注册。包版本、来源与hooks位置见告知，历史5＋1配置、安装和查询记录可从history追溯。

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

新登录shell核过JAVA_HOME、ANDROID_HOME、PICO_HOME、PATH，`~/.pico/config.json` 指向 `~/Library/PICO/sdk`。A00-T04时root doctor为PARTIAL、errors=[]，涉及perf、Unity入口及context提示；Editor doctor确认可引导，未验证6.2 GUI启动。Unity CLI 1.0.0由setup报告安装，未找到可用入口。

本机忽略文件 `.pico-env.json` 选择spatial与knowledge 6.2；pull下载、use选择，活跃MCP另验。CLI管理的技能／`.pico/` 不入Git。P03–P08当时的托管Codegen失败已归档。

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
app/src/main/assets/            content四份schema1 JSON、legal清单／许可、models十一件GLB、audio十九段M4A
art/p10/、media/                 十一份内嵌纹理的Blender源文件；六张模拟器原图、一张铭牌局部、两张Blender细节图
app/src/main/res/               原创启动图标、6个P10线性UI图标、字符串、主题
app/src/test/                   内容／状态／存储／输入／Presenter回归
app/src/androidTest/            P05StorageProbe、P07HierarchyProbe
tools/                         数学参考生成、美术／声音生成、P03／P05–P10及A00-T05／T06验证工具
```

SpatialApplication.launch(::mainApp)→Main.DefaultStage→LearningAccess→HubScene／NativeLearningScene。Main有6个WindowContainer：INFO、CONTROLS、SETTINGS、PROJECTION_DATA、MAPPING_DATA、ARCHIVE；Stage有主内容＋两标题＋结果共4个附件槽，标题／结果按专题复用。Manifest选择Full（style=3），并保留immersion及上下限配置100。KNN入口待P12实现。

`SceneArt` 逐件异步加载十一件本地GLB。站体16个图元、4张内嵌图，控制台／黑石／底座各1图元、2张图，观察腔／坐标仪各2图元，三件入口标记与两块铭牌各1图元。进入课程隐藏黑石、底座与标记，站体位于实验区后方。石体与观察衬板在对应模型就绪后切换。仪器外壳仅承担显示，数据与点选仍由原生实体驱动。双导轨坐标台的主网格0.2m、边尺0.05m；`CoordinateCursor` 分批建两条虚线和两个指针，跟随当前查看样本更新。两专题的铭牌模型与原生文字附件共用 `LessonStageLayout` 锚点。左侧光圈短牌宽480dp，右侧双轴读数条宽640dp，均高108dp。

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

映射的二维分类、抬升高度及习题共用严格 `>=`。半径及高度使用缩放计算，结果不可表示时报范围错误。`AssessmentResult` 有 Correct、AcceptedApproximation、TryAgain、InvalidInput、NotApplicable 五种结果。通用投影默认允许相对最优损失0.02，另有1e−10计算余量；课程门槛见设计第4节。公开数学结果列表不可修改。core仅依赖Kotlin标准库，JUnit用于测试。

### 6.4 P05内容、学习状态与存档

`ContentRepository.loadCatalog()`只读APK内4份schemaVersion=1 JSON（P09加入独立archive.json）；稳定LessonId为PROJECTION／MAPPING／DISTANCE。前两项有正式资源及原生专题，DISTANCE为不可用空占位。加载后一次性验证唯一ID、引用、维度、参数、题型／数据一致性与答案；任一失败返回可定位ContentException，不暴露半成品目录。数据、讲解、9题、两级提示和2条内嵌线索文案均原创，P09完整档案／匹配见6.8，映射迁移半径0.5／1.5；无随机或外部数据依赖。

`LearningReducer`消费core，`LearningState`维护每专题最近步骤／参数、浏览、答题帮助／结果、线索与设置。进入任意步骤无先修锁，只有Check判题；重叠题选择两个0起始样本索引并验证实际二维落点，接受全部4对；重试清本次选择，历史帮助／正确记录保留。独立正确、提示使用、解释后正确分别记录。ResetExperiment只复位当前参数／反馈，ClearAll清全进度；Observe／ResetObservation无持久化revision变化，不参与数学计算。

`SpatialApplication`在IO协程中加载一次目录及应用唯一LearningService／ProgressRepository。服务用Mutex串行化动作，写入确认后才发布StateFlow；失败保留旧状态并产生saveError，取消不能落在“磁盘成功、内存未发布”的间隙。正式大厅／课程窗口由LearningAccess消费同一服务及加载／恢复／保护提示；P03验证台自身角度不冒充课程存档。

存档位于Android内部filesDir/progress.json，schemaVersion=3，单份完整状态；AtomicFile＋回读确认，Repository自身加锁，必须每路径只用一个实例。只存必要步骤／参数、选择、帮助／结果、线索和设置；不存当前路由、观察和反馈。启动领域状态回中枢，Continue恢复最近参数并重置默认观察。v1迁移平铺声音／动态设置，v2保留总开关并补齐三轨默认音量；健康迁移不改异常原件副本。不虚构历史发布版本。未知版本停止写入，且每次save重新检查原文件。损坏／可恢复越界先保留一份最新progress.json.recovery，恢复有notice，首次读取不立即覆盖原件；超过1MiB或I/O失败保留原件并阻止操作。过期／冲突revision拒绝覆盖；正常更新不保留无限历史。

P05自定义Runner只操作 `filesDir/p05-storage-probe`，测试APK与 `tools/verify_p05.py` 配套，结束检查测试目录清理、Wi-Fi恢复；清理失败计入失败。其他设备入口见[README](README.md)。

### 6.5 P06中枢、输入队列与原生工作区

两专题的原生实体与Compose附件共用`LessonStageLayout`。按视线和各自的深度放置图、标题与读数。正式课程宿主scale3D(20)配合内容／附件逆比例0.05，覆盖宽布局中两侧的原生交互节点。打开辅助窗切换宽间距，切窗按公开id/tag复用中央位置，关窗恢复。观察节点的旋转只作用于实验几何。

当前控件范围：观察yaw±60°／pitch±35°，实验平面yaw±180°／pitch±90°，t∈[0,1]、h∈[−1,12]；与4.1的历史P03平面范围不同。

Application在加载LearningService后创建唯一InputAdapter；所有正式窗口只采集这份StateFlow并提交类型化InputIntent，不创建Repository或各自答案。InputAdapter是非阻塞邮箱，串行消费动作；Set值按控件和InputContext合并，Drag累计增量合并，检查／重置／导航是顺序屏障。Context含lesson／step／generation，导航、重置和停止当前调整后拒绝旧上下文输入。Nudge读取处理时的最新参数；各设置字段分别按最新设置更新，避免不同窗口覆盖彼此。保存失败不发布新领域状态，输入队列保留错误后仍可重试。

`ExperimentPresenter`为纯Kotlin，计算当前场景快照与Euler法向适配；PICO仅接收最终Float坐标。投影以均值为中心按固定原始数据尺度显示，改变平面不缩放点云；映射使用固定0.13m／实验单位及(x,y,z)→(x,z,−y)，第三特征沿世界上方向。观察是整组父变换，平面是其子变换；原样本、数学基和判定不从渲染反读。原始／抬升点和当前平面沿用公共场景，完整投影／映射对照见6.6／6.7。

`NativeLearningScene`在SpatialView.initial建立一份owner和按目录最大数据量分配的点池（当前8点），共享网格／材质／碰撞形状，更新只设enabled、位姿和材质槽。切专题复用池，离开组合销毁owner，无每次进入累积对象或伪FPS统计。ScenePublication在整池就绪前只保留最新快照，初始闭包不覆盖较新更新，释放后拒绝发布；分批让出前后检查存活，不依赖未确认的initial／update回调顺序。交互复用已验证的Tap／Drag及Collision＋Interactable，直接空间手势仍待真机；编号按钮、预置、滑块／步进与重置提供基础通路。

[StationType](app/src/main/kotlin/com/lcy/spatiallearning/ui/theme/StationType.kt)集中定义中枢字标、标题、正文、说明、按钮与读数的字体、字号和行高。字标和标题走系统serif，正文／操作走sans-serif，数值读数启用OpenType `tnum`。默认中文模拟器的系统字体表为两类分别提供Noto Serif CJK及Noto Sans CJK。

`HubScene`承载中枢和学习摘要；PanelPages在原生滚动容器内按实际测量的行高排版，仅溢出时显示翻页栏，滚动停稳后吸附至页首；控制窗口的观察／参数／自检以官方SegmentControl分组，分组仅为界面状态，切组通过同一Mode意图选择拖动对象，不复制答案／参数。讲解／控制／设置通过稳定id和tag=single打开，使用官方SpatialNavigator的id/tag定向关闭，路由变化关闭旧上下文窗口。Main保持薄入口，不更换Full Stage或SDK。P03原验证源保留但不在产品路径；正式操作不读PrototypeController。独立窗口关闭系统底材，使用单层不透明石墨表面，PicoTheme、原生Button／Slider／Switch与主题前景，未导入Material／Material3或HTML。

退出确认区分已确认保存、保存失败与受保护原档；pending归零后均可离开，Blocked不禁用无写入的退出。

`verify_p06.py` 可选 `--protected-exit-only` 或 `--layout-only`。磁盘修改前保存含摘要的原件／不存在清单并fsync，验证备份后逐字节恢复。窗口无layer-id时按真实根尺寸唯一匹配可见窗口，重取XML后再操作。

### 6.6 P07投影、PCA参考与自检

`ProjectionPresenter` 将原始点、重构与二维记录按 `0.72/max(1,max‖x−μ‖)` 缩放，按数据坐标二维距离≤1e−9归组合点，保留样本ID。观察变换仅作用于三维组。残差可同时显示两个样本；当前查看样本单独驱动游标、图例牌与详情。`ProjectionObjects` 分批建方框、网格和连线，更新只改位姿与可见性。

`ProjectionInspection` 保存临时焦点／参考模式，不入存档。PCA预览调用 `fitPca`，保留手动平面；编辑即退预览，检查受UI与Reducer双重保护。查看参考记录帮助来源。精确、近似、重试和零方差反馈按实际指标给出。

`verify_p07.py` 可走全程或 `--smoke`。产品与测试APK配合，`P07HierarchyProbe` 用公开UiAutomation读取全部产品根，按当前唯一根和目标控件执行，再核界面与存档。

### 6.7 P08显式映射与解析边界

`MappingPresenter` 用同一组 `lift`、`classify`、`boundary` 产生目标／预测、混淆计数、解析边界及独立探针。三维坐标每单位0.13m，映射为 `(0.13x,0.13z−0.65,−0.13y)`；右板每单位0.18m，保持原(x,y)。`MappingObjects` 预建点、标记和72段圆，半径大于4时隐藏完整圆。观察仅作用于三维组。临时焦点不入存档，回顾只计4道核心题。

映射池与静态网格分批建立。`InitializationCleanup` 登记未绑定资源及早建实体，owner销毁后逐件关闭，支持重复清理。`verify_p08.py` 与P07共用测试探针、备份及恢复流程，结束／恢复启动对照本轮ANR基线。P08时6.1公开API资料、Codegen契约失败、异常清理与评审详见[原记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L195-L207)。

### 6.8 P09原生档案与可选关系匹配

`archive.json` 将两份档案与各自可选课程步骤、clueId、匹配行及唯一答案关联。`ArchiveRules` 判不完整、错配、匹配或非法选择，结尾以两个指定ID齐备为条件。`ArchiveInspection` 管当前片段、匹配、提示与重做，离开上下文清理。首次匹配保存 `clues[id]=false`，直接查看保存true，重做保留已有来源；重复收集幂等，写入确认后才发布。成绩与档案独立。

`ArchivePanel` 用固定 `learning-archive`／`single` 窗口，未收集时两列匹配，收集后阅读或重做。讲解、提示、目录与关闭均使用原生控件。`verify_p09.py` 从ROM公开快照定位唯一节点，对返回的node／action执行一次并核UI、磁盘与图片。保存原件、Wi-Fi、普通启动及ANR／crash有各自断言。PNG探针以最大连通底面定位档案标题。历史P09的配色、空间契约和工具结果见[原记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L212-L220)。

### 6.9 A00-T05 Spatial语义、可见性与动态实例

正式场景6个声明（4个附件owner、样本池、平面），保留的P03场景3个。真实实体发布当前label、value和可用动作，禁用槽位消失。`learning.sample.1..8` 与 `prototype.sample.1..128` 是本组槽位。`InputAdapter.offer` 只确认入队，仍须观察业务状态与落盘。过期上下文、保护档或关闭队列拒绝输入。

SDK 6.2.8按宿主根x/y线性换算公开边界。正式场景用公开scale3D(20)与0.05逆变换，世界坐标、内容尺寸和相机保持原值。A00-T05早期10×0.1的原图对比、CLI解析器限制与修正见[原始证据](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/technology_stack.md#L224-L232)。

`tools/spatial_contract.py` 由官方inventory／contract init刷新契约，再补两个计算ID家族。静态9项（7直接＋2契约），0排除。`verify_a00_t05.py` 另核正式8→4→8、原型32→128→32实例的公开属性与实际动作；query最多100项，大池取有界公开snapshot。P03用临时原型入口，随后恢复正式包。原型全池快照分场景留存列P13-T02，头显与屏幕阅读器列P14。

## 7. 原生能力与验证边界

已使用Stage／Full Space、原生几何材质、透明面、暖点光、SpatialUI窗口及Tap／Drag入口；基础控件／公共无障碍动作仅证实模拟器路线。真实手部／控制器／指针、坐姿佩戴、立体深度／暗部／字号和GPU帧时间留P14。体积光、雾散射、反射等未验证，概念图不作能力证据。匹配6.2的手势说明为第4节知识目录下`documentation/spatial-sdk_interaction_spatial-gesture.md`，灯光公开API在`api-reference/com.pico.spatial.core.ecs.md`；[Welcome Space](https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-WelcomeSpace)仍仅阅读参考，[Emulator指南](https://developer.picoxr.com/document/pico-cli/emulator-guide/)补充CLI说明。

共享材质会解绑后再复用时，Kotlin引用不延长原生寿命；cyan／amber／selected用toGlobal持有，owner销毁后close。P07实测2→1→8→1曾复现closed UnlitMaterial后修复；P08中断初始化私有资源由InitializationCleanup覆盖，协议测试不冒称原生内存测量。实体／网格构造均须分批让出主循环，不只分批点池。

真机渠道仅历史核对（2026-11-09）：[FAQ](https://spaceprogram-cn.picoxr.com/#faq)提入围后申请调试，[booking](https://spaceprogram-cn.picoxr.com/api/booking)当时未开放。北京／上海／广州机型、OS构建、SDK、APK安装／日志权限、截止前时段、费用均未落实；普通消费体验不等于OS6开发调试。P14未验收，来源／问题清单见history。

## 8. 可复现验证与交付

构建、主机测试、lint、模拟器启停和各设备脚本见[README](README.md)。11月23日P10固定分支通过57项core、133项app、44项Python测试。11月19日main另有A00-T06的两项切窗测试，整合时一并复验。P05配存储探针，P07／P08配层级探针；P09／P10和正式Spatial检查使用产品包。

设备脚本检查原存档、Wi-Fi与普通启动，模式不同则以各自报告为准。P13-T02仍跟进P09准备失败时的收尾，以及P03大点池原始快照分场景留存。P11学习试用、P13长稳、P14头显和屏幕阅读器留在相应任务。

发布需APK＋Commit ID可追溯，复核最终权限、依赖／传递闭包及资源许可；开发Python不随APK。第三方记录见THIRD_PARTY_NOTICES，发布／上传与分支同步遵守AGENTS。
