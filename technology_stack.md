# 技术栈与开发工具

2026-12-16 · 中国区 Vibe Lab 已上架 1.0.0。承 P14 `2f63764`（`4b929c3` 复建一致）。旧环境、参数与来源见 `git show 48ca4f9:technology_stack.md`。

## 1. 总体路线与边界
`com.lcy.spatiallearning` 支持 PICO OS ≥6.2。CLI 编排，Gradle 构建，JVM core 计算，Kotlin／Compose 原生呈现。离线免账号，禁备份，无 INTERNET、后端、任意导入。仅内部 signature 权限 `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`。

## 2. 安装与验证入口
setup／configure 前查 CLI help，按 [AGENTS](AGENTS.md) 保全根指南。[Spatial原生路线](https://developer.picoxr.com/document/pico-cli/quickstart-spatial/)

改 [Blender 源](art/p10/)后，在根目录用 5.3.0 重导11件 GLB，核 UV、产物、原生视场。
```sh
/Applications/Blender.app/Contents/MacOS/Blender --background --factory-startup --python-exit-code 1 --python tools/export_p10_blender.py
```

## 3. 外部资源、许可及Agent工具
2026-11-10 官方澄清本项目免签 NDA。Tripo、SGS 分核额度、输入、分发权。飞书仅开发查询。[依赖、许可与出处](THIRD_PARTY_NOTICES.md)

## 4. 已验证版本与持久路径
| 环境 | 已验配置 |
| --- | --- |
| 宿主 | arm64 Apple M5，24 GiB，macOS 26.6 (25G72)。Node 26.15.0、npm 11.21.3、Git 2.56.1、PICO CLI public 0.7.0，入口 `/opt/homebrew/bin` |
| Java／Android | Homebrew OpenJDK 17.0.21.1，`~/Library/Android/sdk`，cmdtools 23.0、platform-tools 37.0.1、API 35 r2、Sources 35 r1、Build Tools 35.0.0 |
| 工程 | Stage 6.1.0、Spatial BOM 6.2.8、AGP 8.13.2、Kotlin 2.1.20、Gradle 8.13，Java／Kotlin 目标11，compile／target／min 35，arm64-v8a |
| PICO | `~/.pico/config.json` 指向 `~/Library/PICO/sdk`。6.2 下 Editor 6.2.7、Emulator 6.2.1、agent-vault 6.2.1。AVD `Dimensional_Traces_6_2` 客体 OS 6.2.0／API 36，运行前查设备 ID |
| 知识与插件 | `.pico-env.json` 选 Spatial／knowledge 6.2。pull 下载，use 固定。已验 Graphify 0.6.2、MCP 查询与恢复。用户 General 0.2.0 注册7条 hook，项目 Spatial 0.7.0 无独立注册。路径见 AGENTS |

锁定 [版本目录](gradle/libs.versions.toml)、[Wrapper](gradle/wrapper/gradle-wrapper.properties)、[release 锁](app/gradle.lockfile)。每变体含 core 97条，外部96条、95件制品。RC3 起 core 去掉 `jvmToolchain(21)`，沿用 Gradle 的 JDK，纯 JDK 17 可构建。[官方要求](https://developer-cn.picoxr.com/document/distribute/pico-vibelab-requirements/)

| versionCode | 用途 |
| --- | --- |
| 8 | `1.0.0`／`1.0.0-dev`，金底 Y 图标，schema 6 |
| 7 | 同版本名与存档格式，首次送审的黑石图标 |
| 6 | `0.1.3-dev`／未签名 `0.1.3-p14`，schema 6 |
| 5 | 配乐初版 `0.1.2-dev`／未签名 `0.1.2-p14`，schema 5 |
| 4 | `0.1.1-dev`／`0.1.1-rc3`，schema 4。Horizon20182201 早期 P14 稿同版号，按提交与包摘要区分 |
| 3／2／1 | 0.1.1-dev、0.1.1-preview（A00-T08）及 RC2／0.1.0-dev 与 RC1／A00-T07 及以前 |

### 4.1 历史实验台及工具选择
启动进中枢。保留 P03 的32／64／128点实验台与6.1 AVD。

### 4.2 CLI 0.7 的可选工具
长任务可选，Three.js 迁移需 WebGL 源，SGS 在线建模，均非运行依赖。

## 5. 当前代码结构与入口
- [core](core/src/main/kotlin/com/lcy/spatiallearning/core/) 管数学与判题。[app](app/src/main/kotlin/com/lcy/spatiallearning/) 分 platform、content、state、data、spatial、feature、ui 与 audio。
- [assets](app/src/main/assets/) 48份（JSON 课程4、许可文件6、GLB 11、M4A 27）。[media](media/)全图34、局部4，[参赛图](art/p16/README.md)38，仅 [Y 图标](app/src/main/res/mipmap-nodpi/ic_launcher.jpg)入包。
- LaunchActivity、SpatialApplication → `launch(::mainApp)` → DefaultStage → LearningAccess。Stage 四附件含主内容、双标题、结果栏。七窗为讲解、控制、设置、三课数据、档案。
- SceneArt 异步加载模型，入课隐藏黑石、底座与入口标记。LessonStageLayout 统一锚点，CoordinateCursor 连接双指针，主格0.2m、边尺0.05m。[布局](design.md#7-空间交互与舒适度)
- AudioController 跨窗共享三轨 MediaPlayer，音乐／反馈／讲解默认25%／50%／75%。按 stepId 点播，自动模式仅进新步时播放。讲解准备及播放时音乐160 ms 降至所选增益的28%，暂停或停止后550 ms 恢复。总静音、无前台 Activity、关 Stage 均释放，忽略过期回调。
- NumPy、FFmpeg 用 `python3 tools/generate_station_audio.py` 重制48 kHz 立体声《静轨》。Python 3.12、MLX Audio 0.6.10、本地 Qwen3-TTS 用 `python3 tools/generate_narration.py --model 权重目录 --out 试听目录`。核听24 kHz 单声道 AAC 后同步成品和 [口播与文件 SHA-256](tools/narration_manifest.json)。

## 6. 数学与状态约定
实验用 Double，渲染转 Float。确定性枚举，测试常用绝对／相对容差1e−9／1e−8。拒绝非有限输入、溢出及有效分量下溢。区分退化、操作容差与显示精度，结果列表只读。
### 6.1 正交投影
实验坐标中按总体均值 μ 中心化。正交基 B=[u v]，二维值 Bᵀ(x−μ)，重构 μ+BBᵀ(x−μ)，协方差 C=Σ(x−μ)(x−μ)ᵀ/N。总方差=保留方差 trace(BᵀCB)+残差 MSE，零总方差时比例为空。
### 6.2 P04-T02：三维PCA与等价解
`fitPca` 返回均值、总体协方差、降序谱、单位特征向量、主平面与退化标记。3×3 对称 Jacobi 按最大绝对项缩放，最大非对角元≤1e−14或满64轮退出，未收敛报 NO_CONVERGENCE。归一化负特征值仅在1e−12舍入范围内归零。相对谱隙≤1e−8标记轴／主平面非唯一。单样本或常量返回零谱、空主平面。溢出或有效分量下溢报 NUMERICAL_RANGE。法向夹角正弦可比较子空间，课程按目标值评分。

`tools/generate_math_reference.py` 用 NumPy 2.5.3、PCG64 种子20261110、eigh 生成36组多尺度旋转平移参考。[测试](core/src/test/)核协方差、谱、残差、正交性、子空间与目标。
### 6.3 P04-T03：特征映射、边界与判定
lift（可空列表）、classify（逐点）、boundary 共用 z=t(x²+y²)，t∈[0,1]。缩放计算高度和半径，z≥h 判正。t>0、h≥0 时等值圆半径 √(h/t)，圆上及圆外为正，h=0 退化为原点。t=h=0 全平面等值，t=0、h>0 全负，h<0 全正。

判定有正确、近似、重试、无效输入、不适用。通用投影默认相对最优损失0.02，计算余量1e−10。[各题门槛](design.md#4-专题)
### 6.4 P05内容、学习状态与存档
ContentRepository 校验 ID、引用、维度、参数、题型、数据、答案。课程和练习 schema 2，数据和档案 schema 1。LearningReducer 仅 Check 判题。Retry 清选择保成绩与帮助，ResetExperiment 还原本步，ClearAll 清记录和设置。观察不改 revision。

LearningService 用 Mutex 串行动作，写入延迟取消。ProgressRepository 按路径单仓加锁，AtomicFile 写 `filesDir/progress.json`，回读后发布 StateFlow。失败保旧状态报 saveError。拒写未知版、过期及冲突 revision。损坏或可恢复越界备份至 `progress.json.recovery`，首读留原件，正常迁移保留异常备份。超1 MiB 或 I/O 失败停写。

ProgressCodec 读 v1–6。分课存步骤、参数、浏览、作答、帮助，共享线索与设置。Continue 恢复参数与默认视角，Enter 用初值。v1 迁平铺设置，v1–2 补音量。v3 保两课，补第三课。v3–4 保三轨音量含零，环境音转音乐。v5 保 musicEnabled、音乐及反馈音量，补讲解75%。v6 新增 autoNarrate，旧档默认关。levels 顺序为音乐、反馈、讲解。
### 6.5 P06中枢、输入队列与原生工作区
InputAdapter 串行收动作。Set 按控件与上下文合并，Drag 累计，Nudge 读最新参数，检查／重置／导航保序。按课、步、generation 丢弃过期动作。观察 yaw±60°／pitch±35°，平面 yaw±180°／pitch±90°，h∈[−1,12]。HubScene 三课同屏，正文分页。SpatialNavigator 按 id 与 single 复用窗口，退出查 pending 与存档。

NativeLearningScene 单 owner，最多8点，共用网格、材质与碰撞体，分批建池。ScenePublication 就绪前保最新快照，销毁后拒绝发布。解绑材质用 toGlobal 持有，owner 销毁后 close。InitializationCleanup 清未绑定资源。
### 6.6 P07投影、PCA参考与自检
ProjectionPresenter 缩放 `0.72/max(1,max‖x−μ‖)`，按二维距离≤1e−9归组合点，保留样本 ID。查看焦点驱动游标，可并显两条残差。临时参考不入档，查看记帮助，编辑退出预览，UI 与 Reducer 双重限制手动判题。
### 6.7 P08显式映射与解析边界
MappingPresenter 同源计算预测、混淆计数、边界与独立探针。左图 `(0.13x,0.13z−0.65,−0.13y)`，右板每单位0.18m。MappingObjects 预建点、标记与72段圆，半径超过4隐藏全圆。仅三维组响应观察。
### 6.8 P09原生档案与可选关系匹配
HubPanel 开场与 ArchivePanel 的 `archive.json` 引言 `introduction` 仅文字。ArchiveRules 验两个 clueId、唯一答案。集齐开放结尾。首次匹配存 `clues[id]=false`，直读或查依据置 true，重做保留。收集幂等，落盘才发布。ArchiveInspection 随上下文清理，成绩独立。
### 6.9 A00-T05 Spatial语义、可见性与动态实例
正式6、原型3个声明，直配7、契约补2，零排除。动态另验。公开 label、value 与动作，禁用槽位消失。样本槽 `learning.sample.1..8`、`prototype.sample.1..128`。SDK 6.2.8 用宿主根 x/y 换算边界，scale3D(20)×0.05 保持恒等。query 上限100，大池用有界公开 snapshot 逐实例核对，另验可见性、动作、业务状态与落盘。
### 6.10 P12 距离与 KNN
classifyNeighbors 按加权欧氏距离、稳定 ID 排序，前 K 等权投票。DistanceFrame 联动左图（加权0.43m／单位）、右板（原坐标0.30m／单位）。第 K 距离 r 的等距线半轴 (r/尺度,r)。首题、迁移题选后提交或查依据才揭晓，重选隐藏，保帮助。可调步均能调 K、尺度。核选项与票数，投票题 (3,1) 须 B 两票，尺度题 (3,0.5) 须 A 三票。
### 6.11 A00-T08 选样与反馈
CoordinateCursor 标开角，无碰撞亮点沿残差、抬升或 K 条近邻线移动一次。换路径、减少动态或销毁时取消。切步、答对、复查共用反馈音量。
### 6.12 P14-T02 RC3 本地优化
ExperimentFrames 跨窗共享当前帧，各缓存一份 PCA 参考、KNN 排序。仅数据、查询点、K 或尺度变更重排，观察、调音、选样、揭晓复用，尺度题另算原尺度。按差更新实体、语义与混音，换代重绑，保存与退出局部订阅。P06–08 高频明细仅调试包，A08Trace 按日志级别开启。[优化与测量](history.md#p14-t02-rc3-保守优化)

## 7. 原生能力与验证边界
模拟器验 Full Space、原生几何、材质、透明面、暖点光、SpatialUI、Tap／Drag、精确控件及公开无障碍动作。体积光、雾散射、反射、屏幕阅读器未验。上海 Space Pro（B3110／swan，OS 6.4.0，Android 16 API 36）初试逻辑正常，有发热反馈。现场包未知，90 Hz 仅指显示。新版无[头显复测](history.md#p14-真机工作收尾与第二轮试用)。

## 8. 可复现验证与交付
在[构建与单测](README.md#开发版构建与运行)的 Gradle 命令追加 `:app:testReleaseUnitTest :app:assembleRelease :app:releaseNoticeInputs`。core 61、app debug／release 各157、Python 53项通过。[二轮结论与构建摘要](history.md#p14-t03-交班规矩的来历) · [原协作版 `142be30`](history.md#12-13--协作版七文档与全仓复核)

`tools/verify_后缀.py` 传 `--device 设备ID --out 新目录`。先核设备、包摘要、备份与网络恢复条件。

| 脚本后缀 | 范围与参数 |
| --- | --- |
| p05、p07、p08 | 另装 androidTest APK。p05 验中断写入和旧档迁移，p07／08 验投影与映射，可加 `--smoke` |
| p06、p09、panel_layout | 窗口与退出、档案、三课布局。p06 `--all-panels` 需 androidTest，p09 可选 `--learning-only`、`--visual-only`、`--protected-only` |
| p10、p12 | 语音与音乐（`--all-steps` 验23步）、KNN六步四题与两次翻转 |
| p13 | `--case fresh-install` 用空白 AVD，flow 验三课、soak 测30分钟。`./gradlew --offline :app:assembleDebug :app:assembleRelease` 后传 `--case package --out 新目录` 核资源和权限 |
| a00_t05、a00_t08 | 动态节点和真实操作、三课轨迹与声音。先保留契约改动。新检出先跑 `python3 tools/spatial_contract.py` 生成本地契约，再跑 `pico-cli accessibility project-audit --project . --format json`，动态另验 |

### P15 候选构建与核对
RC3 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec`，RC2 `22b0fa6f74355b18a8357ec386a830cd84e13e58`，RC1 `d63bb1e`。RC1、RC2 的 core 固定 JDK 21。下例用 1.0.0 干净源码，release 默认未签名。签名库与仅本人可读的密码文件放仓外。同包同签可升级。

```sh
export JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
./gradlew --offline --no-build-cache assembleRelease :app:releaseNoticeInputs
mkdir -p app/build/outputs/p16
BT="$ANDROID_HOME/build-tools/35.0.0"
RC=app/build/outputs/p16/Dimensional-Traces-1.0.0.apk
"$BT/apksigner" sign --ks "$DT_RC_KEYSTORE" --ks-key-alias candidate --ks-pass "file:$DT_RC_PASS_FILE" --v4-signing-enabled false --out "$RC" app/build/outputs/apk/release/app-release-unsigned.apk
"$BT/apksigner" verify --verbose --print-certs "$RC"
"$BT/zipalign" -c -P 16 4 "$RC"
python3 tools/verify_p15.py --apk "$RC"
shasum -a 256 "$RC"
```

`releaseNoticeInputs` 导出依赖路径。空白专用 AVD 跑 `python3 tools/verify_p15_device.py --device 设备ID --avd AVD名 --apk 签名APK --out 新目录 --check-instrument-feedback`。换空白 AVD 加 `--upgrade-from 上一签名APK` 核进度与 KNN 参数。RC1 省略反馈项，旧版见 `88959b8`。

### P16 维护交接
[RC3 首发](history.md#12-06--rc3-上架与赛事官网确认)后，[1.0.0](history.md#p16-t01-100-定版) 绑定 `b4f5401c3cb468ff39dea27d1e258fce065115fb` [送审](history.md#p16-t02-100-送审)。平台按源码另签，当时平台版本码2、本地7。因图标不一致被拒。[图标修正](history.md#p16-t02-金底-y-图标)后[复审通过并上架](history.md#100-复审与交接)，平台版本码 2、本地 8。平台绑定 `574860e1cdf636dbe7e35ff2aa2f8d33cf3c640d`，保留原作品与 Y 素材。仅改文档不换绑。[Y](art/p16/selected/Y_station/) · [首发稿](art/p16/submission_copy_draft.md) · [更新稿](art/p16/submission_1.0.0.md) · [计划](plan.md)

**复跑**　核空白专用 AVD 与 base.apk，断网后恢复网络、卸载，每轮换新目录。RC3 用 `88959b8` 脚本（`cecf52a` 未含），RC 改为 `app/build/outputs/p15/Dimensional-Traces-0.1.1-rc3.apk`，摘要取[RC3 记录](history.md#p16-t01-jdk-17-与-rc3)。

```sh
RC=app/build/outputs/p16/Dimensional-Traces-1.0.0.apk
RC_SHA=060ebdec8cefd4c775559e05599eb3fc7e5122d7b64f1d7bfa450a468b3c010a
pico-cli device list --format json
DEVICE_ID=模拟器设备ID
AVD_NAME=专用AVD名
for CASE in flow soak; do
  python3 tools/verify_p16_device.py --device "$DEVICE_ID" --avd "$AVD_NAME" --apk "$RC" --sha256 "$RC_SHA" --case "$CASE" --out "app/build/reports/p16-repeat/$CASE" || break
done
```

`flow` 验三课13题、退出、冷启。`soak` 同进程切课≥30分钟，每轮切步、开数据窗、记 PSS，冷启核进度。均存 `verification.json`、应用 PID 日志和 ANR 基线，长测另存 `samples.jsonl`。1.0.0 未跑长测。模拟器不能推算头显帧时间。
