# 技术栈与开发工具

更新：2026-11-12。产品内容见 [design.md](design.md)，任务见 [plan.md](plan.md)。本文区分“选型”“已安装”“已验证”，不把计划当作现状。

项目暂定名为“维迹 / Dimensional Traces”，副标题“机器学习的几何之旅”；用户已创建私有仓库 [PICO-Space-Dimensional-Traces](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)，项目采用 [MIT License](LICENSE)。展示名称与仓库名称不要求和代码包名一致，当前规划的 namespace／applicationId 维持下文约定。

## 1. 总体路线

原生 Kotlin／Compose／PICO Spatial SDK 应用，由 AI 辅助编写，通过 PICO CLI 和 Gradle 构建、运行与调试。正式交付 APK，主要运行目标为兼容 PICO OS 6 的设备。

应用本身完全离线，无账号、无自建后端、无在线推理服务。开发时下载依赖和访问文档需网络，与产品运行时联网是两回事。HTML／CSS／JavaScript 只用于用户需的临时讨论原型，不作为正式产品实现。

## 2. 全流程技术选择

| 流程 | 选择 | 用途与边界 |
| --- | --- | --- |
| 产品和内容维护 | 根目录 Markdown、结构化内容资源 | 设计、技术、计划、历史分别维护；教材内容重新编写 |
| 开发辅助 | 当前 AI Agent＋PICO 插件／知识库 | 查询真实 API、编辑、执行和验证；接入尚需实际检查 |
| 开发编排 | PICO CLI、Node.js／npm、Git | 创建工程、管理工具链、安装、日志、截图和性能采集 |
| 应用语言 | Kotlin | 数学、状态、练习、叙事、存储；不嵌入 Python／PyTorch |
| 界面 | Jetpack Compose＋PICO SpatialUI | 讲解、导航、精确控件、反馈和空间窗口 |
| 三维世界 | PICO Spatial SDK、Stage／Full Space | 实体、数据对象、材质、灯光和输入 |
| 状态 | Kotlin 不可变状态＋协程／Flow | 单一实验状态驱动图形和解释；计算不阻塞界面 |
| 数学 | 独立 Kotlin/JVM 模块 | 小规模向量、投影、PCA、特征映射、距离与判定 |
| 内容 | APK 内 JSON 与确定性枚举数据 | 精选案例、题目、提示、线索；无外部数据源 |
| 存档 | 平台 AtomicFile＋带版本 JSON 状态 | 设置、进度、线索和最近参数；避免跨多个文件双写不一致 |
| 场景资源 | PICO Spatial Editor、适用的模型／材质格式 | 真正三维资源的编排和打包；需要建模时再评估免费工具 |
| 音频 | 本地资源与平台适用播放接口 | 环境音、反馈音、可关闭旁白，不依赖在线 TTS |
| 构建 | JDK、Android SDK、Gradle Wrapper／AGP | 与官方原生模板版本配套；不靠全局 Gradle 碰版本 |
| 验证 | JVM 数学测试、Android 测试、Emulator、真机 | 各自只证明可覆盖的层次 |
| 版本交付 | Git、私有 GitHub、APK＋Commit ID | commit 自主；远端写入、push、merge 按 AGENTS.md 授权 |

分支：每P项一个、每A项-T项各一个，修订复用；映射见plan，同步／merge依AGENTS授权。

[官方原生快速开始](https://developer.picoxr.com/document/pico-cli/quickstart-spatial/)给出 Kotlin／Compose、Gradle 构建、模拟器安装运行的工作流。P05已采用平台[AtomicFile](https://developer.android.com/reference/android/util/AtomicFile)与应用内Mutex实现单文件事务；DataStore为未引入的早期候选。

## 3. 哪些需安装

| 组件 | 本地要求 | 准备方式 |
| --- | --- | --- |
| PICO CLI | 本路线必需 | npm 安装后执行 setup、doctor；命令先核对当前版本 help |
| Node.js／npm、Git | 必需 | 复用兼容的已安装版本，不重复安装 |
| PICO Spatial SDK | 构建必需 | 通过实际工程依赖／官方工具链获取，不是每日打开的软件 |
| Kotlin、Compose、协程、JSON序列化库 | 工程依赖 | 由构建配置解析与锁定，不逐个安装桌面应用 |
| JDK、Android SDK、ADB | 构建／运行必需 | P02 按官方模板和 doctor 结果准备 |
| PICO Emulator | 无真机时必需 | 可由 CLI 下载和管理，不要求手工重复安装 |
| PICO Spatial Editor | 三维资源阶段使用 | 按 CLI／官方兼容路线下载、打包 |
| Android Studio | 可选 | CLI 路线不强制安装；需要插件集成时选官方支持版本 |
| PICO Spatial Plugin | Studio 路线按需 | 不是 CLI 路线手动安装的前置要求 |
| PICO Developer Center（PDC） | 按需 | 独立桌面工具，需要设备管理／预览时再评估 |
| 开发者网页平台／GitHub 网页 | 无需本地安装 | 账号、仓库、提交和发布操作使用；不替代 SDK |
| 免费建模／音频工具 | 按需 | 确有资源制作任务时引入，并记录版本与授权 |

CLI setup 配置 Agent 插件、知识库及相关工具，**不表示 Spatial SDK、Editor 和 Emulator 全部已安装**。桌面 AI 的插件／MCP 注册也需单独确认。[初始化说明](https://developer.picoxr.com/document/pico-cli/quickstart-common/)

setup前保存AGENTS、选合适作用域，执行后核对差异并合入SDK入口，不覆盖用户规则（详见AGENTS）。

PDC 是本地桌面软件，不是开发者网页；CLI 原生快速开始未把它列为默认前置，因此项目不预先安装。[PDC 说明](https://developer-cn.picoxr.com/document/pico-unity-quickstart/pdc-basic-info/)

### 3.1 赛事群公告中的资源入口与使用状态

来源为用户2026-11-09转录的群公告，非Agent直接读取。推荐 `npm install -g @picoxr/pico-cli`、`pico-cli setup`，覆盖初始化／创建／运行／调试／打包；项目仍用固定Kotlin／Spatial路线，不据此重复安装、升级或换引擎。

| 用途 | 公告提供的入口 | 本项目定位 |
| --- | --- | --- |
| CLI安装与初始化 | [Quick Start](https://developer.picoxr.com/document/pico-cli/quickstart-common/) | 主要开发入口；执行仍按兼容版本与实际包条款核对；A00-T03已澄清 |
| Spatial项目 | [Spatial项目指南](https://developer.picoxr.com/document/pico-cli/quickstart-spatial/) | 当前选定路线 |
| Unity空间应用 | [Unity项目指南](https://developer.picoxr.com/document/pico-cli/quickstart-unity/)、[Unity文档](https://developer.picoxr.com/document/?platform=unity) | 其他赛道参考；公告提到Full Space／Shared Space及OpenXR，不纳入当前工具安装清单 |
| OpenXR相关路线 | [SDK路线说明](https://developer.picoxr.com/document/discover/pico-sdks/)、[Unreal资源](https://developer.picoxr.com/resources/?platform=unreal) | 公告中分别作为Unity OpenXR／Unreal入口，不改变当前路线 |
| 赛事及交流 | [赛事主页](https://spaceprogram-cn.picoxr.com/) | 用户已加入比赛交流群，可自行向官方人员询问开发问题；不代表AI获准代发消息 |
| Tripo活动积分 | [积分发放教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink) | 公告称每队5000积分、足够生成200个3D模型；数量按公告口径记录，本项目尚无额度到账／使用记录 |

Tripo仅为P10-T01零现金素材候选、非运行时服务。教程浏览不可读，公开HTTP重定向循环；领取条件、到账／有效期、实际数量、模型使用／随APK分发许可均未核实。采用时按用户指令注册／领额／调用，下载整理并核对资源后本地打包；核心仍离线，不以资源取得替代几何／性能验证，第三方状态见notices。

2026-11-10已直接读取官方针对具体包版本的[原话题](https://applink.feishu.cn/client/thread/open?open_chat_id=oc_5e41befe5c910b51230a7fe336532d25&open_thread_id=omt_1997217e728e1ba2)。付龙15:20明确“PICO CLI, Spatial SDK及其工具链都已正式外发, 不需要签署NDA”；娄帅15:22确认遗留内容未移除。A00-T03关闭，继续使用已选官方CLI路线；不修改本地许可文本，不等待另一封邮件或臆测0.7.0已修复。一般SDK及各资源条款仍分别适用。

### 3.2 飞书比赛群上下文工具：已安装并验证目标话题读取

2026-11-10获授权安装官方 `@larksuite/cli@1.0.99` 到用户Mac，复用 `/opt/homebrew/bin/node` v26.13.0／npm11.20.0。全局前缀 `/opt/homebrew`，`/opt/homebrew/bin/lark-cli`→全局包 `scripts/run.js`；二进制 `/opt/homebrew/lib/node_modules/@larksuite/cli/bin/lark-cli` 为Mach-O arm64。新 `/bin/zsh -lc` 已找到入口并返回1.0.99，不依赖Agent或临时目录。

仅装 `lark-shared`1.1.0／`lark-im`1.0.0到 `~/.codex/skills/` 同名目录，CLI仍在本机。来源固定为[官方v1.0.99提交](https://github.com/larksuite/cli/tree/8d8357d39dd15ac5e9aa815d4ab2639d56bd3239/skills)，用Codex技能安装器复制完整参考及MIT LICENSE；未运行交互向导、注册额外hook。技能后续对话加载，必要时重启Codex。

用户自行配置／授权后，显式user身份读到指定外部群13:20问题及全部3条回复（complete=true）。账号scope含写权限，但本任务仅只读，不授权代发。沙箱读钥匙串失败后，本机授权执行成功，未降级密钥存储。

## 4. 版本与安装状态

2026-11-10完成P02-T02／T03：工具安装在用户本机持久目录，原生Stage调试APK已构建、安装、启动、停止和重启。P02验收时为工程验证入口；P03现状见第4.1节，课程与最终视觉未交付，真机未测。

| 项 | 实际版本与位置 | 已验证范围 |
| --- | --- | --- |
| 宿主 | macOS26.6（25G72）、arm64、Apple M5、24 GiB RAM | 单个模拟器实际启动；不推定真机性能 |
| Node／npm／Git | v26.13.0／11.20.0／2.56.0，`/opt/homebrew/bin` | 复用已有安装 |
| PICO CLI | public0.6.1，`/opt/homebrew/bin/pico-cli` | 当前固定0.6.1；已收到0.7.0可用提示，未升级 |
| Spatial SDK | `com.pico.spatial:bom:6.1.9`，工程 `gradle/libs.versions.toml` | app实际编译并运行；SDK由Gradle解析，缓存位于用户 `~/.gradle` |
| PICO知识库 | agent-vault6.1.2，`~/Library/PICO/sdk/6.1/agent-vault/spatial` | knowledge doctor通过；真实MCP initialize／tools/list／graph_stats／query_graph成功，返回DefaultStage等6.1本地文档 |
| 知识查询运行时 | Graphify0.6.2，`~/.local/bin/graphify`；uv工具环境 `~/.local/share/uv/tools/graphify-vault` | 非Agent临时环境；运行时doctor及MCP服务探测通过 |
| Agent插件 | spatial0.6.1、general0.1.1，用户 `~/.codex/plugins/cache/pico-xr/` | 官方plugin install修复成功；限定pico-xr列表确认installed／enabled。P02通过直接stdio协议探测；本轮P03会话已加载知识MCP并实际query_graph成功 |
| Spatial Editor | 6.1.9，`~/Library/PICO/sdk/6.1/editor/Spatial Editor.app` | editor doctor通过；托管headless实例ready，backendConnected／mcpConnected／backendToolCallable均true。临时验证项目不导入产品；首轮结束后status确认无运行实例。用户反馈窗口不可见后，已另用GUI模式打开ToolchainReadiness，MCP确认gui／headless=false，原生UI读取确认窗口及编辑控件可见 |
| Emulator | 6.1.0，`~/Library/PICO/sdk/6.1/emulator` | 唯一AVD `Dimensional_Traces_6_1` 位于 `~/.pico/avd`；ADB为emulator-5554，bootCompleted=true；实际Android16／API36镜像，应用仍按API35编译及target |
| JDK | Homebrew OpenJDK21.0.13.0.3，已注册用户JVM目录 | 新登录shell与Gradle实际构建通过 |
| Android SDK／ADB | `~/Library/Android/sdk`；命令行工具23.0（Android CLI1.1.16717390）、platform-tools37.0.1、API35 r2、Sources35 r1、Build Tools35.0.0 | 构建、ADB、签名核验、APK元数据读取通过 |
| 模板／构建 | Stage templates6.1.0；AGP8.13.2、Kotlin2.1.20、Gradle Wrapper8.13 | 使用实际模板配套，替代T01参考示例的AGP8.8／Gradle8.10；compile／target／minSdk35、arm64-v8a、JVM目标11。Wrapper由本机Gradle生成，配置官方分发SHA-256 |
| Android Studio／PDC | 未安装 | 本次CLI闭环不需要 |

本机路径由新 `/bin/zsh -lc` 验证：JAVA_HOME、ANDROID_HOME、PICO_HOME与PATH均持久有效；`~/.pico/config.json` 的picoHome为 `~/Library/PICO/sdk`。PICO Editor／Emulator来自CLI中国区官方 `sdk_config`，不是从隔离环境复制的工具。

**诊断边界：**完整doctor为PARTIAL，未报告阻断error；警告为未安装的性能分析依赖，以及项目未保留CLI要求的额外根目录指南。前者留P13性能工作按需准备；后者按用户七文档约束，将SDK入口整合在现有AGENTS中，移除生成指南，不伪造context doctor通过。知识、Editor、Java／Android及插件实际检查均通过。P02记录的知识工具Host加载边界已在P03实际query_graph调用中解除；Editor托管Workflow的契约问题另见第4.1节，不将后端ready混称为托管构建通过。

首次setup遇到Git网络超时及Codex全市场列表久候，未完整提交Host状态；限定 `pico-xr` 的列表成功，后续官方plugin install已成功完成修复。Git仅在该修复命令使用本机既有代理，不修改全局代理配置。setup刷新原有插件hook配置，不替用户审批hook，不能以注册成功推定其已获批准；原general5条、spatial1条来源见history。

**原生工程入口：**`app/src/main/kotlin/com/lcy/spatiallearning/platform/SpatialApplication.kt`调用`launch(::mainApp)`，`Main.kt`声明`DefaultStage`及三个原生WindowContainer，P06由`LearningAccess`进入`HubScene`／`NativeLearningScene`。原`HomeStage`／`SceneHost`留作P03验证代码，已不接入启动路径。P02最初采用Mixed启动标记；P03的Manifest设置Full Stage，最终模拟器画面为暗色原生场景。P04现已建立独立core模块，P03状态测试与数学测试分开；具体接口见第6节。

**本批验证：**`./gradlew :app:assembleDebug :app:lintDebug`成功，lint零error，保留兼容版本／系统启动主题的警告；实际APK路径 `app/build/outputs/apk/debug/app-debug.apk`，包名 `com.lcy.spatiallearning`，versionCode1／versionName0.1.0-dev，debug签名核验通过。模拟器安装、前台Activity、画面、停止后PID消失、重启及crash缓冲区均已检查。最终APK重装后立即launch曾未生成进程；退出记录仅为PACKAGE UPDATED、无crash，显式stop再launch恢复，README已采用这一实测顺序。`--spatial`截图参数在此镜像不支持，使用标准截图实际看到启动面板；图像见本机 `app/build/reports/bootstrap-emulator.png`（构建产物不提交）。Vulkan/MoltenVK启动警告仍保留，不据画面可见推定所有GPU路径通过。

实际解析的debug及release运行时各95个物理依赖组件（P05增加JSON运行时），坐标／哈希／包内许可映射保存在 `app/src/main/assets/legal/dependencies.json`，原始license／notice文本随资源保存；分发告知见THIRD_PARTY_NOTICES。当前不是发布候选，发布前仍按实际release APK复核完整许可和资源。

来源：[官方CLI0.6.1](https://www.npmjs.com/package/@picoxr/pico-cli/v/0.6.1)、[官方Stage模板包](https://lf-devtools.picoxr.com/obj/spatial-toolbox/online/templates/6.1/templates-6.1.0.zip)、[CLI原生路线](https://developer.picoxr.com/document/pico-cli/quickstart-spatial/)、[AGP8.13兼容要求](https://developer.android.com/build/releases/agp-8-13-0-release-notes)、[Gradle8.13分发校验和](https://services.gradle.org/distributions/gradle-8.13-bin.zip.sha256)。详细命令、失败与恢复证据归入history。

### 4.1 P03原生场景与输入基线

SDK与工具版本维持第4节。`spatial/SceneHost.kt`承载Stage，`SceneObjects.kt`创建原生Entity／ModelEntity、球体网格、PBR黑石、Unlit点／平面及PointLightComponent；`PrototypeState.kt`只管理P03角度与点数，不实现投影数学。`PrototypeController.kt`在应用DSL中创建，供Stage及两个带固定tag复用的WindowContainer共享。原模板启动入口仍保留；HomeStage已由启动标记改为实验台。

- Stage为非有界场景；原生坐标单位米，+Y向上、+Z朝向用户。观察组位于(0.35,2.05,−3.1)，平面方向是该组的子变换；观察只旋转整组显示，不修改平面参数或样本。
- 固定8×4×4格点按`cell=(i×37)%128`排列，32／64／128前缀均分布于三维。共享一个半径0.023m的球网格及点材质，一次分批建立128实体；切点数仅改enabled，不重建资源。主线程每4点让出一次事件循环，离开组合取消订阅并销毁根实体。
- 透明平面1.45×1.1m，opacity0.20、双面、深度测试开／深度写入关；边框在侧视时提供方向参照。数据Unlit材质禁用tone mapping稳定颜色；黑石使用PBR、粗糙度0.72、金属度0.12及低亮度emissive保底轮廓；单暖色点光源，未实现体积光。外观仍需P10／P14复核。
- 控件使用原生PICO Slider／Button。角度Double，边界：平面偏航±90°、俯仰±75°，观察偏航±60°、俯仰±35°；独立重置。Spatial Tap／Drag需CollisionComponent和InteractableComponent，拖动像素只映射为明确的角度控制，不当作米。基础面板通路已做模拟器集成验证，空间手柄／手势增强没有据此标为真机通过。
- `tools/verify_p03.py`读取当时uiautomator节点的局部bounds与layer-id，使用此镜像明确支持的`input tap/swipe ... --layerid ID`；不能删去layer模式后用FOV坐标代替。Android Accessibility ACTION_CLICK曾返回成功却未改变状态，未采信；失败测试探针未留在产品。标准截图有效，镜像拒绝`--spatial`，不伪称原生FOV截图API通过。
- `SceneEvents.Update.deltaTime`只称场景回调间隔，静止／后台／模态提示会降频，不转换为渲染FPS。点数开销以本批实际进程PSS、构建／状态应用耗时和回调条件记录于history；GPU／真机帧时间未测。

原生构建与5项状态测试使用`./gradlew :app:testDebugUnitTest :app:assembleDebug :app:lintDebug`；图像／集成JSON位于忽略的`app/build/reports/p03-final/`。使用匹配6.1知识MCP后阅读本地mesh／material／model、dynamic-lighting、spatial-gesture、WindowContainer官方文档；Gesture签名存在文档差异时只核对安装AAR公开签名。托管Codegen Workflow入口拒绝文档契约，本批采用实际SDK与本机Wrapper完成构建，未虚构托管成功。

## 5. 代码结构与边界

以下含目标布局；当前已存在app入口、P03验证代码、P04 core、P05 content／state／data、P06 hub／输入与窗口及原创assets；完整专题对照、档案与音频仍待对应P项。SDK入口以第4节实际模板为准。

```text
根目录七份文档
gradle/libs.versions.toml            版本与依赖坐标
core/                              纯 Kotlin/JVM，不依赖 Android／PICO
  src/main/kotlin/com/lcy/spatiallearning/core/
    math/                          数值算法与类型
    lesson/                        题目判定与进度规则
  src/test/...                     数学／规则测试
app/
  src/main/kotlin/com/lcy/spatiallearning/
    content/                       内容加载与校验
    state/                         学习状态与动作
    data/                          本地存档
    spatial/                       SDK 适配、实体和输入
    feature/hub/                   中枢
    feature/projection/            投影专题
    feature/mapping/               特征映射专题
    feature/distance/              较短 KNN 体验
    feature/archive/               档案与线索
    ui/                            共享界面与主题
    audio/                         离线声音
  src/main/assets/content/         原创讲解、数据、练习、档案
  src/main/res/                    图片、音频及模板资源
  src/test/                       状态、内容和存储转换测试
  src/androidTest/                设备／模拟器集成测试
tools/                             需要时增加小型验证／清单工具
```

默认 namespace／本地 applicationId 为 `com.lcy.spatiallearning`；商店登记前确认是否需调整。具体文件和接口在 plan.md 对应任务中定义，不为空目录预建大量抽象。

数学模块以 Double 计算，渲染适配最后转换到 SDK 所需类型；数据坐标与世界位姿分开。练习判定直接使用领域数据，不能从截图反推答案。

## 6. 数学与状态约定

- 固定种子、有限数值和有界精选数据；拒绝 NaN／Infinity，不将退化情形静默算成成功。
- PCA 使用中心化总体协方差 `C = Σ(x-μ)(x-μ)ᵀ / N`，参考结果采用同一约定。主方向按特征值降序，比较子空间而非向量符号。
- 基础数值测试默认绝对／相对容差 `1e-9 / 1e-8`；退化阈值和题目通过阈值独立配置，不能把机器误差当作操作精度。
- 手动投影使用经过数据均值的正交平面，只调整方向；保留方差为 `trace(BᵀCB)`，重构误差来自实际残差。全零方差时比例显示“不适用”，不除以零。移动世界中的显示对象不改变数学平面的定义。
- 映射 `φₜ(x₁,x₂)=(x₁,x₂,t(x₁²+x₂²))`，`t∈[0,1]`；完全映射时平面 `z=h` 对应 `x₁²+x₂²=h`，中间状态不称为训练进度。
- 一个学习状态驱动三维与二维结果；观察不修改数学参数；重置实验不清除线索或其他专题进度。映射公式的第三坐标在 SDK 中怎样对应世界竖直轴，由渲染适配层统一转换并保证标签一致。
- 设置和进度采用带版本的存储，优先单次事务；提供损坏、迁移和无效参数恢复。检查合并 Manifest，禁用不必要的联网及云备份能力，实际验收离线启动。

上述是工程选择，不是已实测的 SDK 能力。变更时同步相关测试、计划和历史。

### 6.1 P04-T01准备：正交投影规格与解析参考

状态：2026-11-09建立规格，2026-11-10已在纯Kotlin/JVM的core模块完成实现与测试。以下保留投影规格和自行推导的解析参考；PCA与特征映射的正式接口见6.2／6.3。没有据此交付课程脚本或原生专题界面，过程证据见history。

#### 坐标、中心化与结果含义

- 实验数据为等权样本 `xᵢ∈R³`，`N≥1`；重复样本仍各占一个权重。计算用Double，实验坐标各轴采用一致的数据单位，不在投影函数内自动标准化或重缩放特征。
- `μ=(1/N)Σxᵢ`，中心化数据 `qᵢ=xᵢ−μ`。所有手动平面都经过μ，只改变方向；实验平面不是经过世界原点的固定平面。
- 正交单位基 `B=[u v]` 为3×2矩阵，`BᵀB=I₂`；法向 `n=u×v`。平面为 `μ+span(u,v)`，法向正负表示同一个平面。
- 二维表示 `yᵢ=Bᵀqᵢ`；重构点 `x̂ᵢ=μ+B yᵢ`，残差 `rᵢ=xᵢ−x̂ᵢ=n(nᵀqᵢ)`。重构只给出该表示对应的平面上点，不能唯一恢复原始样本。
- 成功结果至少明确mean、实际使用的正交单位基、按输入顺序的二维点、总方差、保留方差、重构MSE、可空的保留比例及零方差状态；三维重构点可由mean、基和二维点导出，验证时逐点核对。二维坐标不能被当成世界坐标使用。
- 渲染可将实验点映为 `W=T+σR(x−μ)`（R为旋转，σ为正的统一显示缩放），重构点用同一变换；相机观察另行作用。T、R、σ和相机变化都不回写数据、投影基或指标，显示单位与数据单位分别标示。P03仅验证原生显示坐标及观察通路；数学坐标到实际课程渲染的映射留P07／P08接入，不冒称数学结果已在实验台联动。

#### 指标与数值约定

```text
C           = (1/N) Σ qᵢ qᵢᵀ             # 总体协方差，除以N，不是N−1
V_total     = trace(C) = (1/N) Σ ||qᵢ||²
V_keep      = trace(Bᵀ C B) = (1/N) Σ ||yᵢ||²
MSE         = (1/N) Σ ||xᵢ−x̂ᵢ||²
ratio       = V_keep / V_total            # 仅V_total>0时有定义
V_total     = V_keep + MSE                 # 正交投影恒等式，用于交叉核对
```

MSE是每个样本的三维平方欧氏误差的平均，不再除以3，不开平方；方差与MSE均为数据单位的平方，ratio无单位。实现时MSE由实际残差累计，不用两项方差相减代替，以免小残差因消减丢失；恒等式作为独立一致性检查。

`B′=BQ`（Q为任意2×2正交矩阵）时，二维坐标变为 `y′=Qᵀy`，重构点、残差、V_keep、MSE与ratio不变。因此翻转基向量、交换轴、平面内旋转均为等价表示；二维坐标不应逐元素强求相同。改变平面本身则可改变指标。

普通数值比对沿用 `|actual−expected|≤1e−9+1e−8·|expected|`。另设无量纲的基正交检查阈值 `basisDotTol=1e−8`，与方差退化、练习可操作容差分开；不使用1e−9把小而非零的总方差判成零。样本完全相同时输出零方差状态，V_total=V_keep=MSE=0、ratio=null；UI解释为“不适用”，不能因此自动记为答题成功。单个样本同此处理。非恒定的小尺度数据仍保留其比例；若浮点范围使非退化数据坍缩为零或结果非有限，返回数值范围错误，不伪装成零方差成功。

#### 输入处理与验证契约

| 输入／操作 | 约定与预期 |
| --- | --- |
| 空样本集 | 拒绝，返回可区分的空输入错误，不除以0、不伪造均值 |
| 点或基含NaN／±Infinity | 拒绝非有限输入；不先删掉坏点再计算 |
| 任一基向量为零、两向量平行或明显非正交 | 拒绝非法基；不把任意斜基悄悄改成“正确答案” |
| 基仅长度不同 | 对有限非零向量使用稳定范数归一化；例如 `(2,0,0)`、`(0,−3,0)` 接受，实际基为e₁、−e₂ |
| 基归一化后有微小正交漂移 | 若 `|uᵀv|≤basisDotTol`，先用u固定第一轴，再将v减去其沿u分量并归一化；返回实际使用的基。超过阈值则拒绝，例如e₁与(1,1,0) |
| 全相同点／单样本 | 合法退化输入；mean为该点，所有y为0，所有重构点等于输入点，三个指标为0，ratio=null |
| 平移全部数据 | mean与重构点随之平移；中心化点、二维点、残差和全部指标不变（在可表示精度内） |
| 等价基／法向翻转 | 二维点按基变换；重构和标量指标不变 |
| 全部中心化数据乘α（α>0） | 二维点与残差乘α，方差与MSE乘α²，ratio不变；α=1e−6时仍不得显示“不适用” |
| 仅平移／旋转／缩放显示，或转动观察方向 | 领域结果完全不变；该行为的原生验证留后续任务 |
| 有限输入运算后上溢、下溢致非退化变零，或无法形成有限有效结果 | 返回可区分的数值范围错误，不输出NaN、无穷指标或成功评分 |

上表契约已由core入口实现并通过对应测试。合法基先校正再代入统一公式，ProjectionResult返回实际基、均值、投影点、重构点、残差、总体协方差及指标；非法输入抛带MathError的MathInputException，不产出可供评分的结果。

#### 解析案例A：有偏移的平面内数据

使用 `μ=(2,−1,3)`、`u=e₁=(1,0,0)`、`v=e₂=(0,1,0)`，投影平面为z=3。

| 原始样本x | 中心化q | 二维表示y | 三维重构x̂ | 平方误差 |
| --- | --- | --- | --- | --- |
| (4,−1,3) | (2,0,0) | (2,0) | (4,−1,3) | 0 |
| (0,−1,3) | (−2,0,0) | (−2,0) | (0,−1,3) | 0 |
| (2,0,3) | (0,1,0) | (0,1) | (2,0,3) | 0 |
| (2,−2,3) | (0,−1,0) | (0,−1) | (2,−2,3) | 0 |

`C=diag(2,1/2,0)`，`V_total=5/2`、`V_keep=5/2`、`MSE=0`、`ratio=1`。非零均值用于检验中心化和加回mean；若错误投到z=0，则会多出每点9的误差。

#### 解析案例B：含法向分量、可重叠的八点

`μ=(2,−1,3)`。令s、t、r分别独立取−1与+1，每个组合一次，共8点：`x=(2+3s,−1+2t,3+r)`，即 `q=(3s,2t,r)`。均值为μ，`C=diag(9,4,1)`，`V_total=14`；各点顺序固定为s、t、r按−1再+1的嵌套枚举。

| 基／平面 | 每个样本的二维表示y | 三维重构x̂ | V_keep | MSE | ratio |
| --- | --- | --- | --- | --- | --- |
| e₁、e₂；z=3 | (3s,2t) | μ+(3s,2t,0) | 13 | 1 | 13/14 |
| e₁、e₃；y=−1 | (3s,r) | μ+(3s,0,r) | 10 | 4 | 5/7 |
| e₂、e₃；x=2 | (2t,r) | μ+(0,2t,r) | 5 | 9 | 5/14 |

第一行每点残差为(0,0,r)，平方误差恒为1；相同s、t而r不同的两个点投到同一二维位置，8点形成4对重叠。第二、三行残差分别为(0,2t,0)、(3s,0,0)。这些是固定平面的解析结果，不代表本轮已实现PCA或其自动寻优。

同一z=3平面的等价基预期：e₁、−e₂给出 `(3s,−2t)`；e₂、e₁给出 `(2t,3s)`；`u=(3/5,4/5,0)`、`v=(−4/5,3/5,0)` 给出 `((9s+8t)/5,(−12s+6t)/5)`。三者的重构点与第一行相同，指标均为13、1、13/14。

#### 解析案例C：同一八点的斜向投影

仍用案例B的8点，取 `u=e₁`、`v=(0,4/5,−3/5)`，故 `n=(0,3/5,4/5)`。这是改变平面，不是只旋转平面内坐标轴。

```text
y       = (3s, (8t−3r)/5)
x̂      = μ + (3s, (32t−12r)/25, (−24t+9r)/25)
nᵀq     = (6t+4r)/5
MSE     = (36+16)/25 = 52/25
V_keep  = 9+(64+9)/25 = 298/25
ratio   = (298/25)/14 = 149/175
```

逐点平方误差为 `((6t+4r)/5)²`，4点为4、4点为4/25，平均52/25；相加验证 `298/25+52/25=14`。例如s=t=r=1时，x=(5,1,4)、y=(3,1)、x̂=(5,−1/5,12/5)，残差(0,6/5,8/5)，平方误差4。该例可检验实现是否只处理轴对齐平面。

#### 解析案例D：退化与缩放对照

- 四个样本均为(2,−1,3)，使用任意合法基：mean=(2,−1,3)，y均为(0,0)，重构均为原样本，V_total=V_keep=MSE=0，ratio=null。只保留其中一个样本时结论相同。
- 案例B中心化偏移改为 `10⁻⁶·(3s,2t,r)`，mean仍为μ，使用e₁、e₂：`V_total=14×10⁻¹²`、`V_keep=13×10⁻¹²`、`MSE=10⁻¹²`、ratio=13/14。规格上的精确预期按有理数计算；未来Double测试允许中心化舍入误差，但须检查指标为正，并以相对误差检验这些小量，不能让普通1e−9绝对容差掩盖输出全0。

### 6.2 P04-T02：三维PCA与等价解

正式实现：`core/math/Pca.kt`。`fitPca(points)`复用投影的中心化总体协方差，返回mean、covariance、降序eigenvalues、对应单位eigenvectors、principalPlane及zeroVariance／nonUniqueAxes／nonUniquePrincipalPlane。不依赖Android／Spatial SDK，app仅增加对自有core模块的编译依赖，P03界面没有接入计算。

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

`core/lesson/Assessment.kt`提供Correct／TryAgain／InvalidInput／NotApplicable。`assessProjection`默认允许相对最优保留方差损失0.02，另有1e−10相对计算容差；二者与1e−8基正交校验独立。最佳子空间的符号／退化等价不误判，零方差为NotApplicable；非法输入或数值范围错误为InvalidInput，不发“正确”。`assessMapping`调用同一classify，无第二套答案公式。提示枚举不写死课程文案，后续P05／P07负责说明及交互。

数学工厂输出列表使用防御复制和不可修改视图，避免Java List.set或Kotlin强转破坏已计算结果；输入点本身为值对象。core固定Kotlin2.1.20、JDK21工具链、JVM11字节码，唯一直接生产依赖为原有Kotlin标准库；测试复用JUnit4.13.2。验证命令：`./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:lintDebug`；报告位于`core/build/reports/tests/test/`。本批不运行模拟器或宣称新的原生交互验收。

### 6.4 P05内容、学习状态与存档

`ContentRepository.loadCatalog()`只读APK内3份schemaVersion=1 JSON；稳定LessonId为PROJECTION／MAPPING／DISTANCE。前两项有正式资源，DISTANCE为不可用空占位；没有以可加载资源宣称专题界面已交付。加载后一次性验证唯一ID、引用、维度、参数、题型／数据一致性与答案；任一失败返回可定位ContentException，不暴露半成品目录。数据、讲解、9题、两级提示和2条档案均原创，映射迁移半径0.5／1.5；无随机或外部数据依赖。

`LearningReducer`消费core，`LearningState`维护每专题最近步骤／参数、浏览、答题帮助／结果、线索与设置。进入任意步骤无先修锁，只有Check判题；重叠题选择两个0起始样本索引并验证实际二维落点，接受全部4对；重试清本次选择，历史帮助／正确记录保留。独立正确、提示使用、解释后正确分别记录。ResetExperiment只复位当前参数／反馈，ClearAll清全进度；Observe／ResetObservation无持久化revision变化，不参与数学计算。

`SpatialApplication`在IO协程中加载一次目录及应用唯一LearningService／ProgressRepository。服务用Mutex串行化动作，写入确认后才发布StateFlow；失败保留旧状态并产生saveError，取消不能落在“磁盘成功、内存未发布”的间隙。P03控制面板显示加载、恢复／阻止写入提示；大厅和课程控件由P06–P08消费同一服务。P03验证台自身角度不冒充已保存的课程实验。

存档位于Android内部filesDir/progress.json，schemaVersion=2，单份完整状态；AtomicFile＋回读确认，Repository自身加锁，必须每路径只用一个实例。只存必要步骤／参数、选择、帮助／结果、线索和设置；不存当前路由、观察和反馈。启动领域状态回中枢，Continue恢复最近参数并重置默认观察。v1是明确规定的未发布旧格式，迁移平铺声音／动态设置；不虚构历史发布版本。未知版本停止写入，且每次save重新检查原文件。损坏／可恢复越界先保留一份最新progress.json.recovery，恢复有notice，首次读取不立即覆盖原件；超过1MiB或I/O失败保留原件并阻止操作。过期／冲突revision拒绝覆盖；正常更新不保留无限历史。

验证入口：`./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug`。报告脚本故障测试为`python3 -m unittest discover -s tools -p test_verify_p05.py`，清理／无线恢复失败时总结果必须为失败。Android原生P05StorageProbe只用filesDir/p05-storage-probe；安装测试APK后运行`python3 tools/verify_p05.py --device emulator-5554 --out app/build/reports/p05`，Wi-Fi临时关闭并在finally恢复，测试目录清理，证据留构建目录。不声称头显真机、课程教学效果或最终视觉已通过；过程与实际成绩见history。

### 6.5 P06中枢、输入队列与原生工作区

Application在加载LearningService后创建唯一InputAdapter；所有正式窗口只采集这份StateFlow并提交类型化InputIntent，不创建Repository或各自答案。InputAdapter是非阻塞邮箱，串行消费动作；Set值按控件和InputContext合并，Drag累计增量合并，检查／重置／导航是顺序屏障。Context含lesson／step／generation，导航、重置和停止当前调整后拒绝旧上下文输入。Nudge读取处理时的最新参数；两个设置字段分别按最新设置更新，避免不同窗口覆盖彼此。保存失败不发布新领域状态，输入队列保留错误后仍可重试。

`ExperimentPresenter`为纯Kotlin，计算当前场景快照与Euler法向适配；PICO仅接收最终Float坐标。投影以均值为中心按固定原始数据尺度显示，改变平面不缩放点云；映射使用固定0.13m／实验单位及(x,y,z)→(x,z,−y)，第三特征沿世界上方向。观察是整组父变换，平面是其子变换；原样本、数学基和判定不从渲染反读。P06显示原始／抬升点和当前平面；二维落点、残差、PCA及边界对照留P07／P08。

`NativeLearningScene`在SpatialView.initial建立一份owner和按目录最大数据量分配的点池（当前8点），共享网格／材质／碰撞形状，更新只设enabled、位姿和材质槽。切专题复用池，离开组合销毁owner，无每次进入累积对象或伪FPS统计。ScenePublication在整池就绪前只保留最新快照，初始闭包不覆盖较新更新，释放后拒绝发布；分批让出前后检查存活，不依赖未确认的initial／update回调顺序。交互复用已验证的Tap／Drag及Collision＋Interactable，直接空间手势仍待真机；编号按钮、预置、滑块／步进与重置提供基础通路。

`HubScene`承载中枢和学习摘要；控制窗口的观察／参数／自检以官方SegmentControl分组，分组仅为界面状态，切组通过同一Mode意图选择拖动对象，不复制答案／参数。讲解／控制／设置通过稳定id和tag=single打开，使用官方SpatialNavigator的id/tag定向关闭，路由变化关闭旧上下文窗口。Main保持薄入口，不更换Full Stage或SDK。P03原验证源保留但不在产品路径；正式操作不读PrototypeController。独立窗口采用明确关闭系统底材的单层暗蓝表面，PicoTheme、原生Button／Slider／Switch与主题前景，未导入Material／Material3或HTML。

退出确认区分已确认保存、保存失败与受保护原档；pending归零后均可离开，Blocked不禁用无写入的退出。

设备验证入口`python3 tools/verify_p06.py --device emulator-5554 --out app/build/reports/p06`仅允许开发模拟器；可选`--protected-exit-only`仅检查未知版本退出，`--layout-only`仅切换三组控件并截图，两者互斥。删除设备测试文件前先将原始字节及SHA-256／不存在清单fsync落入输出目录original-progress-*；finally验证整套备份后逐字节还原原progress及异常备份、还原Wi-Fi。备份验证失败则不清设备，传输失败保留完整副本；成功后副本也保留为本机验收证据，不进入APK。UI节点缺layer-id时仅按真实局部根尺寸匹配dumpsys可见应用窗口layerId，歧义即失败；每次删除旧XML防止读取过期节点，不使用FOV坐标猜输入。真实头显操作、佩戴和性能不由此通过。结果与运行问题见history。

### 6.6 P07投影、PCA参考与自检

`feature/projection/ProjectionPresenter.kt`以实际P04数学结果生成原始／重构／二维板和残差快照，按原数据范围使用固定尺度；零方差及PCA非唯一标志保留。`ProjectionObjects.kt`在既有owner下分批创建有界原生方框／连线与记录板，材质／单位网格复用，更新仅改位姿和enabled。观察父变换只作用于空间模型，二维记录保持独立的(u,v)表示；没有重新拟合投影范围或从渲染反算答案。

`ProjectionInspection`是唯一学习状态中的临时样本焦点／参考模式，SavedProgress明确排除。PCA参考使用真实fitPca，保留手动Parameters，预览检查在控件和Reducer两处保护；编辑手动平面即退出参考，切上下文拒绝旧输入。查看有意义的算法参考时复用既有explanationViewed确认保存，防止误记独立正确；存档字段和schema保持兼容，不另建答案状态。`core/lesson/ProjectionAssessment.kt`按课程目标区分Correct／AcceptedApproximation／TryAgain／NotApplicable；精确等价基与容差通过均用实际指标判定，成功来源继续沿P05记录。

Main仍为Full Stage薄入口，增加固定id/tag的原生投影数据WindowContainer；切步／专题清理旧窗口。Stage原生附件展示标签和紧凑结果，数据窗口承载详细公式／逐点列表，PCA和手动值的来源明确。映射仍使用P06基础工作区，不借本项冒称P08表现已交付。

设备入口为`python3 tools/verify_p07.py --device emulator-5554 --out app/build/reports/p07`，可加`--smoke`核对入口、样本切换、数据窗和PCA窗口关闭。先构建并安装当前debug与androidTest APK；测试APK包含独立target自身的P07HierarchyProbe（Android／Java公共UiAutomation，读取／操作原生控件，不调用产品服务），与原P05StorageProbe共存。脚本复用P06完整磁盘备份和恢复／总结果合取。

镜像只读节点可能只含最后附件；探针读取全部产品根，根尺寸与实际WMS／input记录对应。Accessibility窗口ID每次连接变化，动作在本次连接中以已观察的唯一根尺寸＋文本／描述定位可点击祖先；重复静态标题不能猜作输入目标。动作返回仍须实际回调、界面及保存验证。镜像--layerid事件未证实跨附件命中，不据此称空间指针或手柄通过。开发自动化耗时包含CLI／探针，不代表学习时长；详细失败和恢复记录见history。

## 7. 场景与输入的证据边界

官方提供 Stage／Full Space、拖动、旋转、缩放及手部／控制器输入入口。[Welcome Space](https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-WelcomeSpace)、[手势 API](https://developer.picoxr.com/spatial-api/6.1.9/spatialui/foundation/com.pico.spatial.ui.foundation.gesture/index.html)

暗环境与聚光灯有 API 支持；体积光、雾散射、反射和暗部层次未验证。先验证简单几何、材质与照明，不用概念图冒充可交互世界。[SpotLightComponent](https://developer.picoxr.com/spatial-api/6.1.9/spatialpack/core/com.pico.spatial.core.ecs/-spot-light-component/index.html)

模拟器有有限交互模拟，但不能证明真实输入、佩戴体验和真机性能。真机记录设备、OS、刷新率及条件，再据其帧预算确定优化目标。[Emulator 指南](https://developer.picoxr.com/document/pico-cli/emulator-guide/)

2026-11-09 真机渠道核对：[赛事 FAQ](https://spaceprogram-cn.picoxr.com/#faq)允许先用模拟器开发，提到入围后可申请真机调试；北京／上海／广州工区预约[当前公开状态](https://spaceprogram-cn.picoxr.com/api/booking)为未开放。具体机型、OS 构建、SDK 配套、可安装 APK 的权限与费用均待实际渠道确认，不把普通 PICO 设备或消费体验机会等同于兼容 OS 6 的开发调试条件。P14 保持未验收；详细渠道和下一步集中在 history。

## 8. 验证与交付

先过原生能力验证，再完成数学、状态与存档、两个专题、叙事及美术；APK 经过离线、稳定性、试用和真机验证。网页截图不能替代原生或真机证据。

数学用解析案例和独立参考验证，发布包不携带开发期 Python。交付时检查实际解析的依赖和传递依赖、权限、资源授权及对应 Commit ID。

第三方软件、工具链、示例和资源分开登记到 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)。参考不等于引入，开发工具不等于随 APK 分发。

共享点材质在高亮／类别切换时可能临时没有绑定实体；Kotlin字段不延长SDK原生引用计数寿命。按本机6.1公开Resource管理文档，在cyan／amber／selected创建后调用`toGlobal()`，owner销毁后显式`close()`；其他静态绑定材质仍由实体生命周期管理。真实模拟器查看2→1→8→1回归先复现closed UnlitMaterial，再修复通过，不能用仅持有字段替代原生资源持有。

P07验收（2026-11-12）：47项core＋91项app共138项JVM和14项工具测试通过；debug／androidTest构建通过，lint为0error、21warning、1hint。真实模拟器整段课程`p07-accepted-course/verification.json`四项检查／恢复标志均true，受保护schema99原字节不变、crash缓冲为空。新增窗口关闭屏障先RED后GREEN，要求产品仍可见且目标根消失；截图另等待已观察到的关闭淡出结束，不把ACTION_CLICK接受视作最终画面。运行时debug／release各95个实际物理依赖坐标／文件／哈希与许可清单一致；无新增或升级依赖。真机输入／性能和实际学习时长仍未验收。

### 6.7 P08显式映射与解析边界

MappingPresenter直接消费lift／classify／boundary；Double数学坐标与固定实验→世界变换分离，输出稳定编号、目标与预测、混淆计数、解析边界和独立探针。MappingObjects在既有owner下分批创建有界原空间点／标记、72条边界线和映射预测标记，全部材质静态绑定，不在分类变化时解绑再复用。观察仅作用于映射组父变换，原空间始终固定。P07对象池、全局点材质持有／释放与ScenePublication继续复用。

Stage沿用既有三个标题／结果附件槽位，按当前专题显示投影或映射内容；映射模型移到与已验收投影相同布局区域。增加固定id/tag的mapping-data WindowContainer（840×760dp），切步／专题关闭旧上下文。MappingInspection仅保存到唯一实时状态，SavedProgress排除，reset／Enter／Continue／ReturnHub清空；无schema迁移。core MappingAssessment按逐点实际classify检查，不用分类容差改变>=；MappingCompletion只汇总4道非可选核心题。

本机公开6.1 mesh／Resource资料与既有Transform API为依据；托管Codegen入口实际返回Unsupported Editor Workflow input contract，没有托管通过声明。现有提供的design.md／plan与已运行架构作为增量设计依据，不另建JSON／HTML设计包或改成新ViewModel层。未增加／升级依赖、下载素材或重新setup工具。

验证入口：先构建／安装当前debug与androidTest APK，再运行`python3 tools/verify_p08.py --device emulator-5554 --out app/build/reports/p08`；可加--smoke缩短为入口／中间表示检查。复用P06完整磁盘备份、Wi-Fi恢复、受保护版本退出与总结果合取，以及P07多根公共无障碍读取／动作／关闭屏障。仅模拟器，无真机指针／手柄／佩戴／性能结论。

新增原生ANR保护将最新系统ANR的时间／Reason与本轮基线比较，检查结束及普通启动恢复均不得出现新的产品ANR；历史ANR与旧系统对话框单独保留。创建映射池和静态网格也在已让出主循环的suspend初始化序列内，不能只分批点池而保留同步网格构造。当前实际debug／release95个物理依赖哈希与许可清单一致，无新增依赖。

中断初始化清理：所有私有Resource在创建时注册InitializationCleanup，轻量实体在首次挂起前归入owner，owner销毁后对仍valid资源主动close。覆盖尚未绑定资源，避免只依赖正常ModelComponent引用计数；清理幂等，某个释放失败仍处理其他项。协议4项先RED后GREEN，实际SDK的valid／close语义依据匹配公开资料，不以协议测试冒称实测原生内存。当前完整159项JVM＋15项工具测试通过。

P08最终验收（2026-11-12）：52core＋107app共159项JVM和15项工具测试通过；debug／androidTest构建、lint通过（0error、21warning、1hint）。`p08-final-course/verification.json`四项检查／恢复标志均true；当前产品APK SHA-256为cad0a9cca142c5c68c633aaaba86e141ee9d10e0707b4c59f1e7f4c5b9cb1aeb，crash为空，前后及恢复后的最新产品ANR记录未变。原进度全部还原，测试APK验收后卸载。原生完整流程含直接先学映射、四题、自检来源、P07来回与续学，不把模拟器无障碍动作当成真机手势／指针或性能通过。
