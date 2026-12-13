# 技术栈与开发工具

2026-12-14 · `main` 为 P14，产品代码与 `142be30` 一致。完整环境、旧版参数与来源见 `git show 48ca4f9:technology_stack.md`。

## 1. 总体路线与边界
`com.lcy.spatiallearning` 面向 PICO OS 6.2 起。CLI 编排、Gradle 构建，JVM core 计算，Kotlin／Compose 原生呈现。离线免账号，禁备份，无 INTERNET、后端或任意导入。仅申请同包名下内部 signature 权限 `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`。

## 2. 安装与验证入口
CLI setup／configure 前查 help，按 [AGENTS](AGENTS.md) 保全根指南。[Spatial原生路线](https://developer.picoxr.com/document/pico-cli/quickstart-spatial/)

修改 [Blender 源](art/p10/)后在根目录用 5.3.0 重导11件 GLB，核纹理坐标、产物及原生视场。
```sh
/Applications/Blender.app/Contents/MacOS/Blender --background --factory-startup --python-exit-code 1 --python tools/export_p10_blender.py
```

## 3. 外部资源、许可及Agent工具
2026-11-10 官方澄清本项目工具无需另签 NDA。Tripo、SGS 各核额度、输入及分发权。飞书工具仅作开发查询。[依赖、许可与出处](THIRD_PARTY_NOTICES.md)

## 4. 已验证版本与持久路径
| 环境 | 已验配置 |
| --- | --- |
| 宿主 | arm64 Apple M5，24 GiB，macOS 26.6 (25G72)。Node 26.15.0、npm 11.21.3、Git 2.56.1、PICO CLI public 0.7.0，入口 `/opt/homebrew/bin` |
| Java／Android | Homebrew OpenJDK 17.0.21.1，`~/Library/Android/sdk`，cmdtools 23.0、platform-tools 37.0.1、API 35 r2、Sources 35 r1、Build Tools 35.0.0 |
| 工程 | Stage 6.1.0、Spatial BOM 6.2.8、AGP 8.13.2、Kotlin 2.1.20、Gradle 8.13，Java／Kotlin 目标11，compile／target／min 35，arm64-v8a |
| PICO | `~/.pico/config.json` 指向 `~/Library/PICO/sdk`。6.2 下 Editor 6.2.7、Emulator 6.2.1、agent-vault 6.2.1。AVD `Dimensional_Traces_6_2` 客体 OS 6.2.0／API 36，运行前查设备 ID |
| 知识与插件 | 项目 `.pico-env.json` 选择 Spatial／knowledge 6.2，pull 下载、use 固定。Graphify 0.6.2 与 MCP 查询恢复已验。用户 General 0.2.0 注册7条 hook，项目 Spatial 0.7.0 无独立注册。路径见 AGENTS |

版本与校验锁在 [版本目录](gradle/libs.versions.toml)、[Wrapper](gradle/wrapper/gradle-wrapper.properties) 和 [release 锁](app/gradle.lockfile)。每变体含 core 97条，外部96条、95个唯一制品。RC3 移除 core 的 `jvmToolchain(21)`，沿用启动 Gradle 的 JDK，即可在纯 JDK 17 环境构建。[官方要求](https://developer-cn.picoxr.com/document/distribute/pico-vibelab-requirements/)

| versionCode | 用途 |
| --- | --- |
| 6 | 当前 `0.1.3-dev`／未签名 `0.1.3-p14`，schema 6 |
| 5 | 配乐初版 `0.1.2-dev`／未签名 `0.1.2-p14`，schema 5 |
| 4 | `0.1.1-dev`／`0.1.1-rc3`，schema 4。Horizon20182201 的 P14 稿沿用版本字段，须按提交和包摘要辨别 |
| 3／2／1 | A00-T08、0.1.1-preview 与 RC2／0.1.0-dev 与 RC1／A00-T07 及以前 |

### 4.1 历史实验台及工具选择
产品启动进中枢。保留 P03 的32／64／128点实验台和6.1 AVD。

### 4.2 CLI 0.7 的可选工具
长任务可选。Three.js 迁移需已有 WebGL 源，SGS 在线制模。运行时均不依赖。

## 5. 当前代码结构与入口
- [core](core/src/main/kotlin/com/lcy/spatiallearning/core/) 管数学与判题。[app](app/src/main/kotlin/com/lcy/spatiallearning/) 分 platform、content、state、data、spatial、feature、ui 与 audio。
- [assets](app/src/main/assets/) 共48份源资源，含4份课程 JSON、6份许可、11件 GLB 和27段 M4A。36幅 [media](media/) 和38幅[参赛图](art/p16/README.md)均不入包。
- LaunchActivity、SpatialApplication → `launch(::mainApp)` → DefaultStage → LearningAccess。Stage 主内容、两标题与结果栏共4个附件。七窗为讲解、控制、设置、三课数据和档案。
- SceneArt 异步加载模型，入课隐藏黑石、底座与入口标记。LessonStageLayout 统一锚点，CoordinateCursor 连接双指针，主格0.2m、边尺0.05m。[布局](design.md#7-空间交互与舒适度)
- AudioController 跨窗共享三轨 MediaPlayer。音乐／反馈／讲解默认25%／50%／75%，讲解按步 ID 点播，自动模式仅进入步骤时触发。准备与播放时音乐160 ms 降至所选增益的28%，暂停或停止后550 ms 恢复。总静音、无前台 Activity 或关闭 Stage 时释放，忽略过期回调。
- NumPy、FFmpeg 运行 `python3 tools/generate_station_audio.py` 重制48 kHz 立体声《静轨》。Python 3.12、MLX Audio 0.6.10 和本地 Qwen3-TTS 运行 `python3 tools/generate_narration.py --model 权重目录 --out 试听目录`。核听24 kHz 单声道 AAC 后同步成品和 [口播与文件 SHA-256](tools/narration_manifest.json)。

## 6. 数学与状态约定
实验坐标用 Double，渲染时转 Float。样本确定性枚举，测试常用绝对／相对容差1e−9／1e−8。拒绝非有限输入、溢出及有效分量下溢。退化、操作门槛与显示精度分开，结果列表不可修改。
### 6.1 正交投影
实验坐标中按总体均值 μ 中心化。正交基 B=[u v]，二维值 Bᵀ(x−μ)，重构 μ+BBᵀ(x−μ)，协方差 C=Σ(x−μ)(x−μ)ᵀ/N。总方差=保留方差 trace(BᵀCB)+残差 MSE，零总方差时比例为空。
### 6.2 P04-T02：三维PCA与等价解
`fitPca` 返回均值、总体协方差、降序谱、单位特征向量、主平面与退化标记。3×3 对称 Jacobi 按最大绝对项缩放，最大非对角元≤1e−14或满64轮退出，未收敛报 NO_CONVERGENCE。仅将1e−12舍入范围内的归一化负特征值归零；相对谱隙≤1e−8标记轴／主平面非唯一。单样本或常量返回零谱、空主平面。溢出或有效分量下溢报 NUMERICAL_RANGE。法向夹角正弦可比较子空间，课程按目标值评分。

`tools/generate_math_reference.py` 用 NumPy 2.5.3、PCG64 种子20261110和 eigh 生成36组多尺度旋转平移参考。[测试](core/src/test/)核协方差、谱、残差、正交性、子空间与目标。
### 6.3 P04-T03：特征映射、边界与判定
lift、classify、boundary 共用 z=t(x²+y²)，t∈[0,1]。lift 允许空列表，classify 逐点判定。缩放计算高度和半径，z≥h 判正。t>0 且 h≥0 时等值集为半径 √(h/t) 的圆，圆上及圆外为正，h=0 时圆退化为原点。t=h=0 全平面等值，t=0 且 h>0 全负，h<0 全正。

判定分正确、近似、重试、输入无效和不适用。通用投影默认相对最优损失0.02，计算余量1e−10。[各题门槛](design.md#4-专题)
### 6.4 P05内容、学习状态与存档
ContentRepository 校验 ID、引用、维度、参数、题型、数据与答案。课程和练习 schema 2，数据与档案 schema 1。LearningReducer 仅 Check 判题。Retry 清选择保成绩和帮助，ResetExperiment 还原本步，ClearAll 清进度。观察不改 revision。

LearningService 以 Mutex 串行动作，写入延迟取消。ProgressRepository 每路径单仓加锁，用 AtomicFile 保存 `filesDir/progress.json`，回读后发布 StateFlow。失败保旧状态并报 saveError。写前拒绝未知版、过期及冲突 revision。损坏／可恢复越界备份为 `progress.json.recovery`，首次读保原件，健康迁移保异常备份。超1 MiB 或 I/O 失败停写。

ProgressCodec 读 v1–5 和当前 v6。按课存步骤、参数、浏览、作答与帮助，全局存线索和设置。Continue 恢复参数与默认视角，Enter 用步骤初值。v1 迁平铺设置，v1–2 补音量，v3 保两课并初始化第三课，v3–4 保三轨音量含零，环境音量转音乐。v5 保 musicEnabled、音乐与反馈音量，补讲解75%。v6 加 autoNarrate，旧档默认关，levels 顺序为音乐、反馈、讲解。
### 6.5 P06中枢、输入队列与原生工作区
InputAdapter 串行收动作，Set 按控件与上下文合并，Drag 累计，Nudge 读最新参数，检查／重置／导航保序。按课、步和 generation 淘汰过期动作。观察 yaw±60°／pitch±35°，实验平面 yaw±180°／pitch±90°，h∈[−1,12]。HubScene 同屏列三课，课内长正文分页，SpatialNavigator 用 id 与 single 复用窗口。退出时查 pending 和保存状态。

NativeLearningScene 单 owner，最多8点，共用网格、材质与碰撞体，分批建池。ScenePublication 就绪前保最新快照，销毁后拒绝发布。解绑材质用 toGlobal 持有，owner 销毁后 close。InitializationCleanup 清未绑定资源。
### 6.6 P07投影、PCA参考与自检
ProjectionPresenter 缩放 `0.72/max(1,max‖x−μ‖)`，按二维距离≤1e−9归组合点，保留样本 ID。查看焦点驱动游标，可并显两条残差。临时参考不入档，查看记帮助，编辑退出预览，UI 与 Reducer 双重限制手动判题。
### 6.7 P08显式映射与解析边界
MappingPresenter 同源计算预测、混淆计数、边界与独立探针。左图 `(0.13x,0.13z−0.65,−0.13y)`，右板每单位0.18m。MappingObjects 预建点、标记与72段圆，半径超过4隐藏全圆。仅三维组响应观察。
### 6.8 P09原生档案与可选关系匹配
ArchiveRules 校验两条 clueId 和唯一答案，集齐开放结尾。首次匹配写 `clues[id]=false`，直读或查看依据置 true，重做保留标记。收集幂等，落盘才发布。ArchiveInspection 随上下文清理，成绩独立。
### 6.9 A00-T05 Spatial语义、可见性与动态实例
正式6个声明、原型3个，静态核查7个直接匹配、2个由契约补全，零排除。动态实例须另验。公开 label、value 与动作，禁用槽位消失。样本槽 `learning.sample.1..8`、`prototype.sample.1..128`。SDK 6.2.8 用宿主根 x/y 换算边界，scale3D(20)×0.05 保持恒等。query 上限100，大池用有界公开 snapshot 逐实例核对，另验可见性、动作、业务状态与落盘。
### 6.10 P12 距离与 KNN
classifyNeighbors 按加权欧氏距离、稳定 ID 排序，前 K 等权投票。DistanceFrame 同步图与排序表，左图加权0.43m／单位，右图原坐标0.30m／单位。等距线半轴为第 K 距离除以横轴尺度、该距离。首题和迁移题在提交选择或查看依据后揭示。重选隐藏结果，保留帮助记录。可调步骤提供 K 和尺度两项控件。票数题须 (3,1)，尺度题须 (3,0.5)，均另核选项及票数。
### 6.11 A00-T08 选样与反馈
CoordinateCursor 标开角，无碰撞亮点沿残差、抬升或 K 条近邻线移动一次。换路径、减少动态或销毁时取消。切步、答对、复查共用反馈音量。
### 6.12 P14-T02 RC3 本地优化
ExperimentFrames 跨窗共享当前帧，只缓存一份 PCA 参考与一份 KNN 排序。数据、查询点、K、尺度变化才重排，转视角、调音、选样与揭晓均复用排序。按差更新实体、语义与混音，换代重绑动作，保存和退出局部订阅。P06–08 高频明细限调试包，A08Trace 按日志级别开启。[七项优化与测量范围](history.md#p14-t02-rc3-保守优化)

## 7. 原生能力与验证边界
模拟器已验 Full Space、原生几何和材质、透明面、暖点光、SpatialUI、Tap／Drag、精确控件及公开无障碍动作。体积光、雾散射、反射和屏幕阅读器体验未验证。上海 PICO Space Pro（B3110／swan，OS 6.4.0，Android 16 API 36）初试核心逻辑正常，有发热反馈。现场包未确认，90 Hz 仅为显示刷新率。新版无头显复测，[第二轮试用中](history.md#p14-真机工作收尾与第二轮试用)。

## 8. 可复现验证与交付
[构建与单测](README.md#开发版构建与运行)在项目根目录执行。P14 通过 core 61、app debug／release 各157、Python 53项。[干净源码构建摘要](history.md#12-13--协作版七文档与全仓复核)与模拟器实测包分列。完整复验在 README 命令中加 `:app:testReleaseUnitTest :app:assembleRelease :app:releaseNoticeInputs`。

下表脚本名为 `tools/verify_后缀.py`。模拟器用例传 `--device 设备ID --out 独立报告目录`，先核目标、备份与网络恢复条件。

| 脚本后缀 | 范围与参数 |
| --- | --- |
| p05、p07、p08 | 另装 androidTest APK。p05 验中断写入和旧档迁移，p07／08 验投影与映射，可加 `--smoke` |
| p06、p09、panel_layout | 窗口与退出、档案、三课布局。p09 另支持 `--learning-only`、`--visual-only`、`--protected-only` |
| p10、p12 | 语音与音乐（`--all-steps` 验23步）、KNN六步四题与两次翻转 |
| p13 | `--case fresh-install` 用空白 AVD，flow 验三课、soak 测30分钟。`./gradlew --offline :app:assembleDebug :app:assembleRelease` 后传 `--case package --out 新目录` 核资源和权限 |
| a00_t05、a00_t08 | 动态节点和真实操作、三课轨迹与声音。`python3 tools/spatial_contract.py` 会重建本地契约，先保留已有修改，静态检查用 `pico-cli accessibility project-audit --project . --format json` |

### P15 候选构建与核对
RC3 产品提交 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec`，RC2 为 `22b0fa6f74355b18a8357ec386a830cd84e13e58`，RC1 为 `d63bb1e`。以下构建和验包命令在 RC3 产品提交的干净副本运行。RC1、RC2 的 core 固定 JDK 21。release 默认未签名，签名库与限持有人读取的密码文件均在仓库外。同包名、同证书可覆盖升级。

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

`releaseNoticeInputs` 输出锁定路径。核 RC3 用 `88959b8` 的脚本，在空白 AVD 运行 `python3 tools/verify_p15_device.py --device 设备ID --avd 专用AVD名 --apk 候选APK --out 新目录`。RC2 起加 `--check-instrument-feedback` 核读数，另用空白 AVD 加 `--upgrade-from 上一候选APK` 验保档及 KNN 参数。两轮均断网并还原。

### P16 维护交接
12 月 6 日核实中国区 Vibe Lab [上架 RC3](history.md#12-06--rc3-上架与赛事官网确认)，平台按送审源码构建签名，本地候选另签。文档更新不改变 RC3 的构建提交。若采用 P14，按 P15 重签并复验相应流程，锁版核包、构建提交、画面与两处回执。[Y 系列](art/p16/selected/Y_station/) · [投稿记录](art/p16/submission_copy_draft.md) · [计划](plan.md)

**复跑签名 RC3。** 在 `88959b8` 的完整源码副本中运行以下命令。该版脚本匹配「开始探索」，P14 已改为「接班核对」，RC3 产品提交尚无此脚本。准备同摘要 APK 和空白专用模拟器，替换路径、设备 ID 和 AVD 名，每轮用新报告目录。脚本核 AVD、未安装状态与 base.apk 摘要，经公开界面操作，结束恢复网络并卸载。

```sh
RC=app/build/outputs/p15/Dimensional-Traces-0.1.1-rc3.apk
RC_SHA=a7c9f1ea3140606c15daacfe9b18c9bce3de779f69a888f41a0992c06f4e6bf7
pico-cli device list --format json
DEVICE_ID=模拟器设备ID
AVD_NAME=专用AVD名
python3 tools/verify_p16_device.py --device "$DEVICE_ID" --avd "$AVD_NAME" --apk "$RC" --sha256 "$RC_SHA" --case flow --out app/build/reports/p16-repeat/flow
python3 tools/verify_p16_device.py --device "$DEVICE_ID" --avd "$AVD_NAME" --apk "$RC" --sha256 "$RC_SHA" --case soak --out app/build/reports/p16-repeat/soak
```

`flow` 核三课、13题、正常退出与冷启恢复。`soak` 同进程往返三课至少30分钟，每轮切步、开数据窗、记 PSS，最后冷启核进度。各留 `verification.json`、产品 PID 日志与 ANR 基线，长测另留 `samples.jsonl`。这些模拟器数据不能用于推算头显帧时间。
