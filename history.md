# 开发历史

七文档可用 `git show 提交:文件名` 逐字恢复。本轮原稿 `0115a47c74c8f6761395329b8c69a7908c44bd5b`；历次为 `158d4303bcfbd375bc166540e21981d2d8577dcf`、`a00b103736ce77dc71026c3839e188604e744da8`、`7316895cccd94d28d245134011c158fde5b0a0fb`、`b703215`、`c2db537`、`9601241`、`7b782a5`、`2df1c24`、`661b25f`（同期main `580073a`）。本机回执相对 `app/build/reports/`。

| 日期 | 结果与原始证据 |
| --- | --- |
| 11-09至15 | P01–P09、A00-T01／T03–T05 验收两课、数学、存储、档案、工具许可及 Spatial 契约。[立项到原生两课及七文档原件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L3-L24) |
| 11-16至19 | 接同伴 P10 首稿，选黑金方向；17步9题、六窗双图、离线声音及九视点回归。A00-T06 修复同名按钮，KNN 排在 P11 后。[美术与行为](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L14-L39) · [main整合](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/b76ff0568c7ecb2d504b2c0f71ad353cb383886f/history.md#L37-L41) |
| 11-23 | Blender 重建站体、控制台、黑石、石座、课程仪器与入口。9件重导，游标联动。站体88,132三角形，后5件32,020。[建模、字体与原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L41-L79) |
| 11-23 | 审207文件、52项、包内资源与许可。P10及整合后 Python 分别44、46项，P09／P10模拟器回归通过。[包与原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L16-L22) · [main回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/580073a3a662565da0dbefbb9600b1d4eee941b8/history.md#L24-L28) |
| 11-26 · P10铭牌 | 光圈／双轴牌各1图元2图，2,758／2,036三角形，内边距116dp／高于板心1.18m。通过九视点、选样与六窗回归。[模型与原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L24-L30) |
| 11-26 · P10整合 | `0432673` 将七文档117,880→105,429字节，34已验／18待办。main `ebb6fbe` 保留11模型断言和按钮唯一匹配；P09／P10回归恢复存档、Wi-Fi及普通启动。[赛程、审计与合并](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/2df1c248a2dc2de55edb86011315cb2a21c06318/history.md#L18-L26) |

## P11 试用结项

11-26 用户确认投影／映射首轮完成，无新增意见。既有修订解决裁切遮挡、图例读数与场景问题。无单独的人数、设备、时长、提示次数或前后测记录。沿用 `ebb6fbe`，独立 KNN 排入 P12。[反馈、修订提交与原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L16-L24)

## 11-26 · P11七文档复核

212文件、52个T项（36已验／16待办）。当时仅两课6组数据、17步9题、两份档案，DISTANCE 占位。已核计划、探针、11模型重导、19段音频、APK及许可，单测57／133／46通过。[完整环境、包摘要与模拟器回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L28-L30)

## P12 近邻观测台

11-26至27，P12 `d73d61b`→`fd094e8`。KNN 与投影、映射并列，PCA 分类反例延期。交付六步四题、六段旁白、双图投票和独立续学，schema 4 保留前两课。保档修复 AVD、排序按钮和铭牌后，79.536秒验 A→B→A、新点 B2／A1／A3 投 A、四题独立通过与强停续学，还原存档、网络与启动。debug SHA-256 `4e032cbd8302955111af6126300359d20be43ff1cd2402121059ebce75d8d744`，回执 `p12-knn-final/verification.json`。[中枢](media/p12-three-topics.png) · [尺度翻转](media/p12-knn-scale.png) · [构建及故障详录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L34-L38)

## P13 离线与稳定性回归

P13 从 `fd094e8` 验独立 OS 6.2 AVD 断网首装并保全原开发机。debug 同 P12，未签名 release SHA-256 `3649e84eb8184680bf857c86d71a4f1cc47473d78cce304188c5ea27ed689106`。两变体各45份源资源、23段旁白，禁备份、无 INTERNET，仅内部签名权限。回执 `p13-package-final/package.json`、`p13-offline-install/fresh-install.json`。

| 用例 | 当期结果（回执目录前缀 `p13-`） |
| --- | --- |
| `flow/` | 183.631秒，先入映射，同档23步、12核心＋1可选、零线索；验静音／减少动态、参数极值、停调与复位、观察保成绩、旁白与环境并播及重启续学。 |
| `storage/`、`preparation/`、`archive/`、`art-audio/` | 半写、并发、未知版、v3迁移及损坏尺度保护通过。读／备份失败保原件，返回中枢并还原六条路径和 Wi-Fi。保护档退出另见P09。 |
| `soak/` | 同 PID 5132，1,808.39秒58轮，首末三次中位差 PSS +3,288 KiB、FD +2、线程 +7。20分钟后增两条 Binder 线程，Views／ViewRootImpl／Activities 为51／6／2。恢复正常，无崩溃或新增产品 ANR。 |
| `spatial/`、`prototype/`、`original-restored/` | 验投影8→4→8、映射8、KNN五信标，点 B2 调尺度核落盘。P03 临时入口32→128→32逐实例核 ROM 原树与规范化树。还原正式包、六个存档与续学，清理专用 AVD。 |

core／app／Python 60／136／48项、离线三包、lint（0错13警1提示）、Spatial 静态9项通过。P12、P13 各归固定分支。[原始条件与各回执文件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L26-L37)

## A00-T07 课程字号

11-27，从P13 `e2de5cd` 建 `issue/a00-t07`。用户反馈「同一个落点」正文偏小。正文23→30sp、行高34→40sp，按层级增大标题、按钮、图例和坐标。初版KNN长段整段翻页，遂把导航移到底部；逐步核实六个步骤首屏文字和铭牌格距、等距线、坐标。同模拟器／步骤／视角原图见 `a07-type-before/`、`a07-windows/` 和[新版局部](media/a07-projection-reading.png)。

debug SHA-256 `b5e2a68fffd97ab6ffc71c960e3d728a2cd1252fbfc3040e323118dd39077492`。debug／release、136项app与48项Python通过。lint 0错／13警／1提示，课程SpatialUI样式0错／6警。全源码另有P03原型11项既存硬编码颜色错误，前后清单一致。新版七窗回归169.852秒，KNN实操81.894秒，四题独立通过、强停可续。两轮均恢复原存档、Wi-Fi及普通启动。见 `a07-{windows,knn}/verification.json`。

## 11-27 · 七文档与全仓核对

原稿 `7b782a5`，审230文件、53个T项（43已验／10待办），订正字号、控件页、KNN续学、资源数与图标归属。三包、单测、lint、Spatial静态、11模型重导及依赖核对通过。main 与 A00-T07 同步至 `e39a01b`。[旧包摘要、范围及授权](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L59-L63)

## P14 真机现场执行单

11-27 从 `e39a01b` 建 P14 固定分支。当时仅有模拟器，[预约接口](https://spaceprogram-cn.picoxr.com/api/booking)返回 `open=false`。12-04 收到上海预约批准通知。以下保留出发前的执行单，实际反馈见[真机初试与视听改版](#p14-真机初试与视听改版)。

**带机材料**　现场用签名 RC3。备用开发包 `app/build/outputs/p14/Dimensional-Traces-0.1.0-dev.apk` 基于 `e39a01b`，SHA-256 同 A00-T07。用 `pico-cli device list --format json` 确认设备，记录包摘要、证书指纹、提交、机型、OS／SDK、连接、刷新率、时段、输入及获准指标。首装选获准的空白环境，异签名时保留借用设备原应用和存档。[安装](README.md#安装本地试用版-rc3)

| 现场顺序（建议用时） | 交给试用者的任务 | 观察者核对 |
| --- | --- | --- |
| 入场与读字（3分钟） | 坐姿进入中枢，打开投影「同一个落点」，读出提示，开关控制窗。 | 三课入口、黑石暗部、首屏字号、窗口深度、透明面、遮挡、实际命中与舒适度。 |
| 投影与PCA（4分钟） | 找一对共享落点的样本，换平面，再只转动观察角。 | 能否区分原样本、重构和残差；观察是否保留答案，手柄／手势与精确控件能否完成。 |
| 显式映射（4分钟） | 调抬升程度和分隔高度，使两圈分开，指认原空间的边界。 | 操作精度、二维与三维联动，停止／复位和跟踪暂失后的恢复。 |
| 距离与KNN（4分钟） | 原尺度把K由1改3，再把横轴调到0.5；先猜新点，再解释哪几票决定结果。 | 是否能独立找到近邻与票数、读清等距线；原点预测 A→B→A，新点 B2、A1、A3 投 A。 |
| 设置与恢复（3分钟） | 切换静音、减少动态，返回中枢再续学；正常退出、重开后再次续学。 | 与退出前的课、步、参数、已答题对照。保存报错先重试；未知版本保全原档，不清数据。 |
| 性能与收尾（视时段） | 在中枢、三课调参及切窗时采样，最后恢复原声音／动态与网络状态。 | 记实际刷新率、采集方式、场景、时长、帧时间和掉帧；可得时附原始采样。系统未暴露的指标留空，记录不能判断的项目。 |

第二轮用同一APK。记录匿名编号、实际包摘要、任务、是否独立完成、卡点／原话、所用帮助、操作或舒适度问题、复测结果及未测原因。先让试用者独立操作，之后再给提示；不适即停止。分别记录学习理解与视觉／操作反馈，首轮的裁切、遮挡、图例问题及新增KNN都要覆盖。发现阻断项后在对应版本修正并复测，再决定候选内容冻结。此表为待执行脚本。

## P15 本地发布候选 RC1

11-27从P14 `e52129f` 建 `phase/p15-release-candidate`。按用户决定使用独立本地候选证书。以 `git archive` 导出 `d63bb1ea09722879ffa3b82cdb31a590219c8dbf`，空目录离线、禁构建缓存，52个任务实际执行后签名。后续仅改验收脚本、说明和效果图。

| RC1 产物 | 已核对的值 |
| --- | --- |
| 文件与版本 | `app/build/outputs/p15/Dimensional-Traces-0.1.0-rc1.apk`，35,465,691 字节，`com.lcy.spatiallearning`，versionCode 2，min／target API 35，arm64-v8a。 |
| 签名 APK SHA-256 | `c1e3e02dba30e8701168e4d035f605fb9834b6700756f6186f5a23a1e770530f`。安装后由 Package Manager 定位的 base.apk 摘要相同。 |
| 签名前 APK SHA-256 | `c8a9b722c9fe4128a8f6e9cb9a5a9e74bd8a12e8a8044146993809f71caa9012`。 |
| 公共签名证书 SHA-256 | `967c4da9eb3ed08cc701ef879b0823535e2eddab810fcd1dea5763029636586a`。RSA 3072、APK Signature Scheme v3 验证通过，APK 通过 `zipalign -c -P 16 4` 检查。 |

RC1 核129个锁定模块、95个制品、66条声明／两份全文、一个 ARM64 库、46份源资产与两份 baseline profile，权限及两项注入负例通过。专用模拟器断网首装，修正设置翻页后验三课续学、KNN A→B→A 与强停保档。三包、单测、lint 及 Spatial 静态通过。四张原图、安装和签名回执归 `p15-rc1/`。[RC1完整条件、四图及回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L66-L81)

## P16 作品提交说明核对

11-27从 `b0c3fa7` 建 P16 固定分支，核11-26 20:14推送、空白确认表、规则PDF、赛程及预约接口。当时RC1仅本地签名，平台与官网回执待取得。[推送](https://mp.weixin.qq.com/s/nd1ZRdwUVR_mZbsrjt6V2A) · [官网](https://spaceprogram-cn.picoxr.com/) · [规则](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf)

11-26推送赛程图误写周五，规则与官网均为北京时间12月19日（周六）09:00截止。每队1–4人，组长报名，平台有网页与推荐的 CLI。先交 Vibe Lab，简介加赛事前缀，再到官网填四项。鼓励赛期原创，已有作品须说明空间化升级，其他赛事获奖同版本不参评。六项评分与规则相符，开源可加分，允许私有库使用只读 Deploy Key。当时备妥 RC1、操作说明与四张1920×1080原图，三地预约未开放。[现行步骤](plan.md) · [当时的表单、素材及设备条件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/a00b103736ce77dc71026c3839e188604e744da8/history.md#L83-L92)

## A00-T02 线下参赛决定

11-27 从 `21f4d3e` 建 `issue/a00-t02`。用户确认入围即赴京，差旅不限预算，开发资源仍零新增预算。P01-T03 发现的 A00-T02 已关闭并同步 P16。当时首选上海，时段及二轮人选未定。

## 11-27 · RC1 后七文档审计

原稿 `9601241`；核238文件、53个T项及6个待办的步骤与验收。三包、三课、窗口、许可、单测60／136／48、lint（0错13警1提示）、Spatial静态9项零错警、11模型重导均通过。RC1 与 P15 安装回执相符。按授权合入 main、推送各分支。[旧审计条件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/158d4303bcfbd375bc166540e21981d2d8577dcf/history.md#L91-L93)

## A00-T08 三课实验的视听反馈

11-29从RC1累计提交 `4967e31` 建 `issue/a00-t08`，产品提交 `c2db537`。三课采用原生开角定位和一次性计算轨迹，分别显示残差、抬升与按距离排序的投票。KNN首次验收发现替换名单在第二页，移到票数下方。默认减少动态，盲测提交前隐藏邻域，静音保留读数。Earshot `7a7f7c5` 以种子7生成切步、答对、复查提示音；解码无削波，复生成品逐字节一致。[项目推送](https://mp.weixin.qq.com/s/laNhGy_pKe-3kGtBA6aLuA) · [资源许可](THIRD_PARTY_NOTICES.md)

开发包 SHA-256 `fde6bda422ed39f7b7f5705c060cf03b0542b92a9fec3e5f250c0be56d9ecddf`，未签名预览 `be67ab8aa850809ec30c39f9039c18cbbababb5f3c699c58ad8fd27d93b73b79`。两包48份源资产、23段旁白，95个外部制品、66条内嵌声明、1个原生库。core／app／Python 60／137／48项通过，lint 0错／13警／1提示，Spatial静态9项零错警。见 `a08-final-package/package.json`。

6.2 模拟器断网验视听 78.873秒、KNN 六步四题 80.328秒、三课同档23步13题及重启续 KNN 207.643秒。映射 t＝1 高度1.000、8/8符合；K＝3、尺度1→0.5，A2／A3替换B1／B2，B两票变A三票。三类轨迹及声音、静音、减少动态与盲测均验，三轮还原原档、Wi-Fi、普通启动，无新增 ANR／崩溃。见 `a08-{instruments,knn-full,offline-three}/verification.json`、`a08-instruments/feedback.log`。[四张原图](README.md#开发版构建与运行) · [完整条件、过程与证据](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L104-L114)

11-29以 `c2db537` 固定原稿，核247文件、54个T项（48已验／6待办）、模拟器回执、两变体及签名。审计提交 `7733964`。

## P15 本地发布候选 RC2

11-29 按授权 `git merge --ff-only issue/a00-t08` 将 P15 从 `b0c3fa7` 快进至 `7733964`。从 `22b0fa6f74355b18a8357ec386a830cd84e13e58` 干净归档离线、禁缓存执行52项，生成含三课视听改进的 `0.1.1-rc2`（versionCode 3）。包名、API、ABI、证书同 RC1。

本地 `app/build/outputs/p15/Dimensional-Traces-0.1.1-rc2.apk` 为35,469,940字节，SHA-256 `d987f8d2446c3ad23d47ad70512e6590dd837b0b2a0a7ec0a7fcad429902031e`，签名前 `9f4a822265c0d14e6bb73ab2344ec3e49f3a6b9bffa455df5d3bcac700443d2f`。核 v3／RSA 3072、16 KiB 对齐、禁备份／调试、内部签名权限及95制品、66条声明／两全文、唯一ARM64库、48份源资产。[安装及原图](README.md) · [许可](THIRD_PARTY_NOTICES.md)

模拟器6.2.1（客体6.2.0／Android 16／API 36，arm64）两轮断网，实核 base.apk，结束还原网络。首装验共享落点、映射高度1.000及8/8、KNN 尺度0.5时 A2／A3 替换 B1／B2、强停续学，留四张1920×1080原图。独立 RC1→RC2 保三课2／2／4步、0／0／1题，KNN 第4步、K＝3、尺度0.5、票数与替换读数相符。RC1 原包保留。[全部命令、摘要与回执索引](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/0115a47c74c8f6761395329b8c69a7908c44bd5b/history.md#L105-L113)

RC2 第二轮审计从 `b703215` 核251文件、54项及6个待办全文、两套安装摘要、升级回执与四张原图；`5e700f5` 按授权合入 main 并原子推送各分支。

## P16-T01 云打包自查

12月1日按授权在 P16 执行 `git merge --ff-only main`，`21f4d3e` 快进至 `5e700f5`。赛事群答复与官方指南确认，Unity 路线提交本地导出的 Android Gradle 工程，需 Unity 6（6000.x）及以上；6000.0 至少用 6000.0.38f1。本项目适用 Android Spatial（Kotlin）。[技术栈要求](https://developer-cn.picoxr.com/document/distribute/pico-vibelab-requirements/) · [大陆发布指南](https://developer-cn.picoxr.com/document/distribute/upload-to-vibelab/)

RC2 工程仅一个 Android 应用模块 `:app`，`:core` 是 Kotlin/JVM。工程结构、公开依赖、Wrapper、启动脚本、版本及 APK 核查通过；core 固定 JDK 21 阻断云打包。本机 JDK 21.0.13.1 干净归档离线执行51项，唯一未签名包与 P15 相同。[逐项工程与构建证据](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/a00b103736ce77dc71026c3839e188604e744da8/history.md#L124-L131) · [RC2 摘要](#p15-本地发布候选-rc2)

当时 P16 基线仅有 24 张 PNG，四幅 RC2 原图为 1920×1080、各小于 5 MB，赛事图标与双海报尚缺，包名占用待平台确认。后续定稿 Y 系列并以 RC3 上架。[素材与平台规格](plan.md) · [上架记录](#12-06--rc3-上架与赛事官网确认)

## P16-T01 JDK 17 与 RC3

12月1日在 P16 固定分支用 Homebrew OpenJDK 17.0.21.1（arm64）复现 RC2 的阻断。关闭 Gradle 工具链自动检测和下载后，旧版 `:core:compileKotlin` 因找不到 JDK 21 失败。移除 core 对 21 的固定要求，沿用 app、core 的 Java／Kotlin 11 编译目标。产品提交 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec` 同时将本地候选升至 `0.1.1-rc3`（versionCode 4）。[构建配置](core/build.gradle.kts) · [安装方法](README.md#安装本地试用版-rc3)

| 验证 | 证据 |
| --- | --- |
| 干净源码 | 两份 Git 归档无 local.properties、缓存或产物。Gradle 8.13 离线、禁构建缓存、仅 JDK 17，Kotlin 同进程编译。首轮根任务 `assembleRelease` 并导出依赖，第二轮单跑该任务，执行51项。唯一未签名 APK 同为 `4c54e844908380b6a7c4ba53115f6ca79e1ee1f211b3c0e70a28734597292aed`。 |
| 测试 | core 60、app debug／release 各137、Python 48项通过。开发与测试包构建通过，lint 0错13警1提示，Spatial 静态9项零错警。app 294、core 46 个产品 class 均为 Java 11（55）。JDK 21 另验 core 60 项，并复现未签名包。 |
| 签名与内容 | RC3 35,469,940字节，SHA-256 `a7c9f1ea3140606c15daacfe9b18c9bce3de779f69a888f41a0992c06f4e6bf7`。与 RC2 同 v3 证书、16 KiB 对齐、同包名、SDK 35、禁调试／备份、仅内部签名权限。95个制品、66条声明／两份全文、一个ARM64库、48份源资产相符。524个同名 ZIP 条目仅 Manifest 与三个签名条目有异，DEX 与课程相同。 |
| 断网首装与升级 | 模拟器6.2.1、客体 OS 6.2.0／API 36、arm64。首装验中枢、投影共享落点、映射高度1.000及8/8、KNN 同 K＝3 改尺度由 B 翻 A、强停续学。独立 RC2→RC3 保留三课2／2／4步、0／0／1题，续 KNN 第4步、三票 A。两轮实核 base.apk 摘要并还原网络。 |

本地 `p16-rc3/` 留存 package.json、build-verification.json、signature.txt、manifest.xml、构建日志及 fresh/、upgrade/ 下的 verification.json。头显验证归 P14，平台云端构建与审核回执归 P16-T02。

## 12-01 · RC3 后七文档审计

`7316895` 保全原稿。核251文件、七文档引用、54个T项及6个待办。JDK 17 干净构建、两变体依赖、三代候选签名与安装、三课、11模型重导及测试通过。现场单换RC3，当日预约未开放。`7efc563` 已合入 main 并推送 origin。

### P16-T01 六套参赛美术候选

12-01 收录 A–F 的图标、双海报与一张详情，各4图，共24张 JPEG。核字节、摘要与规格，最大1,099,091字节。B／D／E／F 用 RC1 原图，D 用同版启动矢量。[当时总览](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/3263d2e5016b30b3f4ab19221d2cec2cbe466b3a/art/p16/previews/overview.png) · [成品清单](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/3263d2e5016b30b3f4ab19221d2cec2cbe466b3a/art/p16/candidates/MANIFEST.txt) · [来源摘要](art/p16/source/SOURCES.sha256)

以仓库脚本、无损图标及四张 RC1 原图在临时目录复跑，24图、清单、三张预览通过。D–F 的12张思源图逐字节复现，A–C 保留 Noto CJK 原件。美术提交 `3263d2e`，P16 合入 RC3 基线 `7efc563`，保留安装、验证、许可与截图版本。

### P16-T01 配色候选 X、Y

12-02 的 X、Y 沿用 C 海报构图、F 图标及 B 的四个主题。图标加号与最右方块中心水平对齐。X 改紫绿，Y 沿用 C 两张海报原件。两版共 14 张 JPEG，每张详情独立保留 1920×1080 RC2 原像素画面。 [并排对照](art/p16/previews/overview_XY.png)

### P16-T01 Y 系列定稿

12-02 经授权将 P16 从 `7efc563` 快进至同伴 `fd373eb`，按用户决定选 Y「黑金观测站」图标、双海报、中枢与三课详情7图，A–F、X 归档31图。38张文件名、字节、尺寸与 SHA-256 同原稿。定稿 `5ba48b5`。[入选清单](art/p16/selected/MANIFEST.txt) · [归档清单](art/p16/archive/MANIFEST.txt)

RC2 四张来源 PNG 对照签名 RC3 的 `fresh/{hub,projection,mapping,knn}.png`，中枢、映射、KNN 摘要相同；投影有 64 个像素 RGB 不同，均显示八个样本、四个落点。详情保留 RC2 标注，锁版后复核。 [RC3 验证](#p16-t01-jdk-17-与-rc3)

### P16-T01 RC3 全流程与长测

12-02 从 `5ba48b5` 在两台空白 PICO 6.2.1 AVD（客体 OS 6.2.0／Android 16／API 36，arm64）验同一签名 RC3。APK 摘要、证书、对齐、依赖及资源同[RC3 基线](#p16-t01-jdk-17-与-rc3)。两轮均核 base.apk、断网运行、还原网络、移除安装。产品日志、系统事件及 lastanr 未见崩溃、ANR 或仪器加载失败。回执在 `p16-rc3/`。

| 用例 | 实测与 SHA-256 |
| --- | --- |
| 全流程 `Pico_Emulator_6_2` | 同档23步、12核心＋1可选，留三张回顾图。K＝3、尺度0.50时三票 A。确认退出后停声、回启动器，冷启读回投影10步5题、映射7步4题、KNN 6步4题，续 KNN 第6步。`flow/verification.json` 为 `a5e2dbe5b9047c953272a4d5c601886eff1d15b858ff61701761cb53ee1fb70b`。初测只查 KNN 回顾首页而失败，按 ROM 两页改用公开分页动作，重装同包复跑；见 `flow-first-page/`。 |
| 长测 `DT_P16_RC3_Flow_Soak_1202` | **1,808.392秒、70轮**，投影／映射／KNN 各24／23／23。每轮切第1／2步、开关数据或排序窗、回中枢。PID 4874，PSS 159,545–171,465 KiB。冷启读回三课各2步0题，续投影第1步。`soak/verification.json` 为 `4b400840a4ae87f8bcc038c0907591816a208b8148f35657700ba14e364bb564`，`soak/samples.jsonl` 为 `68e5e7e5cdddb96b120b1f0351d87b9a559ad10f14f64d5e0ce4f2e3cfba5504`。 |

移除两台临时 AVD，保留原6.1、6.2开发 AVD。JDK 17 离线重跑 core 60、app debug 137项，无失败、错误或跳过，另记 SDK XML 版本及 PCA 可空类型警告。Python 48项、7＋31张美术校验通过。[复跑方法](technology_stack.md#p16-维护交接) · [原始记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/a00b103736ce77dc71026c3839e188604e744da8/history.md#L168-L182)

团队确认赛期从零原创，首次投稿前无上架、PICO 收录或其他赛事获奖记录。[投稿文案](art/p16/submission_copy_draft.md)含介绍、版本、操作、素材与 AI 说明。12-02 已核多窗口可演示，表单另列手柄、追踪等特性；模型和特性的最终填写见12-04记录。[维护交接](technology_stack.md#p16-维护交接) · [表单](https://developer-cn.picoxr.com/document/distribute/upload-to-vibelab/)

## 12-02 · Y 定稿与签名 RC3 全仓复核

原稿 `a00b103`。核314文件、两变体、11模型、三代候选签名与安装、RC3 全程及70轮样本、两份素材清单与12份来源。54项中48已验、6待办。当时预约 `open=false`，规则 PDF 与前次相同。按授权将 `f270feb` 合入 main 并推送 origin。

## 12-04 · P16-T01 源码仓库公开

用户授权执行 `gh repo edit lcy0121/PICO-Space-Dimensional-Traces --visibility public --accept-visibility-change-consequences`。[仓库](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)读回 PUBLIC，匿名取 main `f270feb` 的 LICENSE、RC3 `cecf52a` 的 app 构建配置均与 Git 对象一致。投稿选公开仓库，见 `158d430`。

## 12-04 · 全仓复核与上海预约

逐件核314个跟踪文件与七文档。JDK 17 干净离线构建执行140项任务；core 60、app 两变体各137、Python 48项通过。复验许可、三包签名与11个模型重导；核原始模拟器回执、70轮样本及入选／归档图。产品源码仍对应 RC3。

官网已开放京沪穗真机预约，团队收到上海批准通知。群内对调试顺序的答复为先提交、再预约；现有回执仅证实预约。时段与签到信息由团队保存。[赛事 FAQ](https://spaceprogram-cn.picoxr.com/#faq)

## 12-04 · P16-T02 公开历史路径清理与 RC3 投稿准备

获授权清理旧文档中的本机用户名路径。逐提交比对98个版本的非 Markdown 内容一致，RC3 构建提交改为 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec`。带租约原子更新远端25分支并逐一读回。保全本机恢复包与提交映射后，另获授权对齐25个本地分支。匿名按旧 SHA 抽查，仍可读到一份脱离分支的旧路径文档。

RC3 干净源码离线复现未签名包。首次空缓存解析 Kotlin 编译器时遇 Maven Central TLS 中断；换全新 Gradle／Maven 缓存，经代理匿名解析，JDK 17 单跑 `:app:assembleRelease`，6分17秒执行51项，仍得 `4c54e844908380b6a7c4ba53115f6ca79e1ee1f211b3c0e70a28734597292aed`。

按用户决定填写 Codex、GPT-6.2 Astra、特性 `none`，跳过视频。逐张核 Y 系列7图，CLI 用图标、宽幅海报及四张详情，方形海报留赛事。[投稿文案](art/p16/submission_copy_draft.md)

中国区参赛账号获授权登录。Release `add` 校验资料并建草稿，`state` 核作品与版本，`commit` 保存并返回预览页。账号在预览页确认协议，按用户指定补一位队友，重读草稿核署名及其余字段。北京时间12-04 15:58 按授权执行 `pico-release-cli-cn --json push`；平台受理，作品和版本 ID 与草稿一致，版本状态由1（草稿）转5（云端打包校验中）。草稿、构建摘要、预览链接、署名及送审回执见本机 `p16-vibelab-rc3/{draft,teammate,submission}-receipt.json`。

## 12-06 · RC3 上架与赛事官网确认

北京时间12-06 14:38，中国区 PICO Release CLI `state` 读回《维迹 / Dimensional Traces》作品 `data.detail.app.status=4`（Online），线上 `0.1.1-rc3` 的 `data.detail.online_version.status=4`（Approved）。作品与版本 ID 匹配12-04送审回执，构建提交 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec`。见本机 `p16-vibelab-rc3/online-receipt.json`。同日，组长确认看到赛事官网提交成功提示。

## 12-06 · 上架后全仓核对

原稿 `0115a47` 已包含所有25个本地分支。逐件核314个跟踪文件，306个文件与原稿逐字节相同，另订正参赛素材索引中的待填字段标签。JDK 17 干净归档离线执行140个任务，core 60、app 两变体各137、Python 48项通过；lint 0错13警1提示，Spatial 静态9项零错警。复现 RC3 未签名包，核三代候选签名、两变体资源与许可、11个模型重导、38份参赛图和模拟器全程及长测回执。产品仍对应 `cecf52a`，54个T项保留48已验、6待办。本轮获授权在文档提交后将所有分支整合到 main 并同步 origin。

## P14 真机初试与视听改版

12-12 团队确认真机初试完成，核心逻辑未发现问题，合成朗读机械。此前 PICO CLI 与 ADB 识别到 PICO Space Pro（B3110／swan，PICO OS 6.4.0，Android 16 API 36）。90 Hz 是系统报告的显示刷新率。试用 APK 摘要、手柄／手势分项、应用帧时间及第二轮人选尚缺。本轮新版只在模拟器验证。

经用户单次授权，在 `phase/p14-device-validation` 执行 `git merge --ff-only main`，从 `e52129f` 快进 26 个提交至 `88959b8`。开发提交 `896e330`，versionCode 5。课程 JSON 与 P16 素材保持原样，文案由同伴负责。未推送、签发新候选或更改线上 RC3。

### 声音、仪器与状态

- 没有同时确认自然度与分发许可的中文男声，移除 23 段 eSpeak 朗读和播放入口，保留文字讲解与三种短提示。[《静轨》](app/src/main/assets/audio/station.m4a)用 D、A 持续低音、缓变和声和四音呼应，64 秒立体声，无外部采样。[生成脚本](tools/generate_station_audio.py)重制结果逐字节相同。48 kHz 解码每声道 3,072,000 个样本，首尾最大跳变 0.00155，段内最大相邻差 0.00595。文件综合响度 −22.2 LUFS，响度范围 2.0 LU，真峰值 −12.6 dBFS。
- [设置](media/p14-settings.png)提供声音总开关和独立的音乐开关。新档默认开启，音乐音量 25%，反馈音量 50%。异步准备、淡入、调音平滑过渡，进入后台和退出时释放播放器，迟到回调失效。连续调音按队列中的最新状态累加。schema 5 读 v1–4，旧档继承总开关、原环境音量和反馈音量，含 0%，舍弃旧旁白档位。
- Blender 5.3.0 修改黑石星盘、控制台镜头、观察腔、坐标仪和 KNN 近邻摆件。[五份源文件](art/p10/)重导与入包 GLB 一致。首轮模拟器发现黑石材质 `texCoord=-1` 被加载器拒绝，已修复渲染 UV 层并为 11 件模型补[材质坐标检查](tools/test_p10_models.py)，最终产品进程记录 11 件全部载入。
- [中枢](media/p14-hub.png)和面板用[仪器配色](app/src/main/kotlin/com/lcy/spatiallearning/ui/theme/LearningPalette.kt)，三课都有图标、标题和进度刻度。沿用 PicoTheme、原生 Button、Switch 和悬停反馈。Stage 附件与七个关闭系统材质背景的窗口使用不透明面板。[ExperimentFrames](app/src/main/kotlin/com/lcy/spatiallearning/spatial/ExperimentFrames.kt)只保存最近一份实验计算，场景和窗口共用，调音不重算，转动视角只替换观察状态。

### 构建与原生回归

JDK 17 从暂存源码干净导出，198 个工程与工具文件逐字节核对。离线关闭构建缓存，139 个 Gradle 任务全部执行成功。core 60、app debug／release 各 141、Python 51 项通过。lint 0 错、13 警告、1 提示，Spatial 静态 9 项零错警，样式检查通过并有 8 条 `collectAsState` 提醒。保留 SDK XML 版本提示和 PCA 测试的可空类型警告。

| `896e330` 当时的工作区产物（黑石修订前） | SHA-256 |
| --- | --- |
| `app/build/outputs/p14/Dimensional-Traces-0.1.2-dev.apk`，模拟器实测 debug | `46355218ab585851e5bde5bb0cf6ae82b896eb77d59f3dc7ca40cd3a38577f8a` |
| `app/build/outputs/apk/release/app-release-unsigned.apk`，未签名 0.1.2-p14，包内 Git 指向 `896e330` | `b05b544fb9202cd9700b219298304265bd3611f6bfc22bdec6df2c7ed110afa4` |

干净目录与工作区构建的 DEX 分包、部分构建元数据有差异，以上摘要仅供核对表中产物。P13／P15 核对两变体各 25 份源码资源，4 段音频，release 仅内部签名权限、禁备份，95 件外部依赖、66 份嵌入告知、1 个原生库。开发签名与 RC3 证书不同。

PICO Emulator 6.2.1，断网验证后恢复网络，清理本轮两台临时 AVD。

1. 中间包 `493d19fb…` 通过 A00-T08 选样、预测揭示和声音回归，P13 同档走完三课 23 步、13 题，重启续到 KNN 回顾。随后发现健康旧档迁移提示挤走第三课入口，移到设置内的学习记录处。读写错误仍在原处提示。
2. 最终开发包通过 P05 存储 16 条记录、P10 音频与场景 72 条记录。核音乐关后重启、恢复 50%、调到 0%、总静音、后台停止、返回恢复、退出停音和原始存档还原。见[投影](media/p14-projection.png)、[映射](media/p14-mapping.png)。
3. 另用 `cecf52a` 干净源码构建同调试签名旧版，实际操作生成 schema 4 三课旧档，经中间版只读后在原档上复测最终包。[三课入口](media/p14-upgrade.png)均在首屏，[KNN 第 4 步](media/p14-knn.png)保留 K=3、横轴 0.50、A 类 3 票和已通过的自检。逐项比对 lessons、clues 相同，版本升至 5，音量从 [2,1,3] 迁到 [2,1]。69 秒内 8 次采样跨过循环点，同一进程始终只有同一个播放器处于播放态。实际听感仍待头显复听。

## P14 黑石修订

12-12 按用户反馈在 P14 提交 `14a227f`。用 Blender 5.3.0 从星盘改版前的黑石重做[源模型](art/p10/monolith.blend)。去掉金属星盘、边框与正面交叉反光，保留 2.26 米高度、朝向及位置。侧面窄倒角带少量冷色反光，石底内收。单一闭合网格、284 个三角形、1 个图元和 2 张内嵌贴图，GLB 从 547,836 降至 68,728 字节。独立重导逐字节相同，4 项模型测试通过。

PICO Emulator 6.2.1 断网载入 11 个模型，从[首次进入](media/p14-hub.png)和[旧档续学](media/p14-upgrade.png)检查三课并列、开关设置与 KNN 续到第 4 步。首屏原图相对上一版的像素差异仅在黑石区域。使用前轮实际生成的 schema 4 存档复测，三课记录不变。临时模拟器已清理。头显暗部可辨性待复核。

沿用 versionCode 5。新旧开发包逐项解包，仅 `assets/models/monolith.glb` 变化。已核开发签名、对齐、两变体资源、权限和许可。黑石修订后本机产物如下。

| 产物 | SHA-256 |
| --- | --- |
| `app/build/outputs/p14/Dimensional-Traces-0.1.2-dev-obsidian.apk`，模拟器实测 | `a60801c0a0b3ccffb26d1c6e840936d30ff939a9c66c8cf6c6ddeb8fb5c795db` |
| `app/build/outputs/apk/release/app-release-unsigned.apk`，未签名，包内 Git 指向 `14a227f` | `d2067cd274c426694abf75b314ddd06419ec265d4967fc49b047cad1fe6992b2` |

## P14-T02 RC3 保守优化

12-13 按用户授权执行一次 `git merge --ff-only phase/p16-submission`，P14 从 `e52129f` 快进到 `88959b8`。七项每项独立本地提交，未推送或变更线上 RC3。保持模型、光照、帧率策略、数学判定与存档确认机制。Gradle 旧缓存含搬迁前路径，改用独立项目缓存，JDK 21 离线重建基线，core 60、app 137 项通过。

1. 观察姿态与局部几何分开发布。主场景和辅助窗按实验输入记忆结果，观察只转父节点，减少动态仍独立控制轨迹。app debug 139 项通过，含 23 步各三个角度和选样、PCA 参考、KNN 揭示。
2. 沿用全部网格、72 段圆及 48 段等距线。按前后帧比较曲线、标记、样本与游标。app debug 141 项通过。临时 JVM 实体替身并跑 88959b8 与新三课对象池，528 组切步、选样、揭示、调参的可见层级和变换一致，变换设置调用 54,849→16,589。仅统计 Kotlin 调用，不等同于引擎绘制次数。
3. 按视图各保留一份 PCA 参考投影与当前 KNN 排序，尺度说明复用同参结果。手动平面、焦点、揭晓按现值展示，排序按数据、查询点、K 与尺度失效。KnnResult 按 K 和完整排名比较。core 61、app 143 项单测通过。
4. 平面和样本独立更新无障碍信息，切步、输入代次、可用性或宿主变化时重绑动作。app 146 项通过。重建本地契约后静态审计零错误／警告，PICO 6.2.1 独立模拟器上 A00-T05 的 8 个场景审计、9 组池检查及实际操作通过。原版和本次均有系统 com.pxr.scenarioprovider 崩溃，原版 A00-T08 整机检查失败。另用临时脚本调仓库用例、核 APK 摘要和 P16 应用事件，保留全量崩溃日志，未发现本应用崩溃或 ANR，已还原进度、网络与启动状态。
5. 音频设置与步骤相同就跳过刷新，仍重试缺失的环境音。仅调整变化的音量，保留原生命周期回调。app 146 项通过。桌面替身同时播放旁白与环境音，1000 次无关更新的音量设置从 2000 次降为 0，模拟播放失败后可重试。模拟器 P10 实测重播、切步、音量、静音、后台暂停、恢复、退出和 11 个模型加载通过。
6. 保存提示和退出确认局部订阅队列，只有忙闲或错误改变才刷新提示，退出前复查实时待处理数。保留原队列计数、合并与落盘确认。app 147 项通过，模拟器 P09 受保护退出使用版本 99 存档，逐字节比对未改写。
7. 调试包保留交互、投影、映射日志，P06 帧摘要只在步号或样本数变化时输出。检查未签名发布包 DEX，四类高频日志字符串均已移除，模型错误和场景创建日志仍在。A08Trace 按日志级别开启，模拟器三课轨迹和提示音通过。

**12-13 回归。** Maven Central 直连返回 403，临时 Gradle 初始化脚本限定 Lint 依赖坐标，使用 Google 托管的 Central 镜像补齐同版缓存，未改仓库源与依赖锁。干净目录离线重建开发、测试、未签名发布包。core 61、app debug／release 各 147、Python 48 项通过。联网 Lint 0 错 19 警 1 提示，含依赖更新通知。同环境离线比对原版与优化版，均 0 错 13 警 1 提示，逐项一致。空间静态审计 9 项无错警，零排除。

最终开发包 SHA-256 `be2d8aa6c93cdc2fe7d6ab4a18127359a74cb9c3d2f371d32427f74e9a207dd1`。PICO 6.2.1 模拟器复跑 A00-T05、A00-T08 及 P16 流程。首次遇启动查询超时和切窗同名节点，临时驱动对只读快照有界等待，未重放已执行动作。8 个场景审计、9 组样本池检查、三课 23 步与 13 道自检、正常退出和冷启动续学通过。投影静态、映射抬升、KNN 投票与尺度变化四张 1920×1080 原图逐张比较 RGB，均无差异。

同一应用进程循环切课、切步和开关窗口 70 轮，持续 1,809.921 秒。中枢 PSS 185.4–209.9 MiB，中位数 203.5 MiB。冷启动进度正确，测试后还原存档、网络及正常启动，关闭独立模拟器。系统服务崩溃持续出现，应用包名事件与 ANR 记录未见本应用异常。以上只验证模拟器行为，未测头显温度、功耗、GPU 帧时间或佩戴体验。

## P14-T03 下一班观察者

12-13 用户选定文案仓库 `copy/joint` 的 C 版《下一班观察者》（`2d1a255`）。原生工程在 `phase/p14-device-validation` 的 `c952efe` 上续作，应用与测试提交 `46ac5a1`。四份原始内容文件与取稿时的内容一致。按课程、步骤、题目和选项 ID 引入 3 条交班判断、23 步讲解与标题、13 题及各题两级提示、解析、正误反馈。两份附注和结尾共用原有档案窗。课程目录、回顾与无障碍描述共用步骤标题。模型、场景、窗口、数据集、判题门槛、答案 ID 和档案关系均保留。

`mapping.separate` 从 t=0、h=4 起步，`mapping.transfer` 从 t=1、h=4 起步。补测旧参数续学、显式复位保留成绩、点对及数值未达标、近邻参数不符时的反馈。首次运行有一项沿用进题即分开的假设，改为主动抬升再判题。原生视场图还显示实验控制的分段文字接近底色，改用现有浅色文字和金色选中态。档案回归曾将映射第六步定位为近邻第六步，已改按该课标题「留下一条选法」定位。

**资源与构建**　按步骤正文用 espeakng-loader 0.2.4 的普通话语音、FFmpeg 9.0 编码，23 段均完整解码且有非静音信号，合计约 422 秒。环境和反馈声未改。JDK 21、Gradle 8.13 离线构建 debug、androidTest 及未签名 release。沿用 P14-T02 的 Lint 临时初始化脚本匹配已有缓存。core 61 项，app debug／release 各 151 项，Python 48 项通过。Lint 0 错误、19 警告、1 提示。两种应用包各 48 项 assets 与源码逐字节相同，未引入网络权限。开发 APK SHA-256 为 `7f8beaf33bf987ebaa96e949f911edde11956e5018f72ba8e94485339941fb36`，未签名发布包为 `869952cc35f8a99113c6b9cfdfac118be14ca032a21789b679aebdfe53d3f62f`。

**本机环境**　PICO doctor 返回 PARTIAL，errors 为空。CLI 0.7.0 public、General 0.2.0、Spatial SDK 6.2.8、开发知识 6.2、性能工具 0.3.7、模拟器 6.2.1，Editor 未返回版本。CLI 与插件有更新提示，性能依赖、Unity CLI、项目 Agent 配置另有提示。沿用当前工具，后续升级另核配套版本。此次不依赖 Unity、Editor 或性能工具。

**原生验证**　专用 PICO 6.2.1 模拟器（emulator-5554）通过 ROM 公开控件运行调试包，逐次对照安装包摘要并备份进度，关闭 Wi-Fi。最终三课流程用时 209 秒，检查 23 个步骤标题、13 条逐题成功反馈和各课成绩，三课分别为 5／5、4／4、4／4。首步朗读、关闭讲解、正常退出时产品活动播放器数为 2、1、0。正常退出后冷启动，成绩保留并可续至近邻第六步。检查 1920×1080 空间视场原图，开发输出 `app/build/outputs/p14-copy/` 留中枢、讲解、自检及结尾截图。

档案流程复验用时 162 秒。逐行匹配、错配提示、重新配对、反序直接查看、结尾、跨课跳转和重启恢复均通过，未知版本模拟存档退出后字节不变。两轮均还原进度和网络设置。首轮调试曾见模拟器系统服务 `com.pxr.scenarioprovider` 崩溃。最终两项复验均未检测到维迹崩溃或新增 ANR。以上仅为模拟器和本机验证，未复测头显、用户试用或签名包升级。无远端写入，线上 RC3 不变。

## P14 三课离线男声讲解

**2026-12-13 · P14-T02／T03。** 在固定分支 `phase/p14-device-validation` 比较本地 `6fc1af1` 与同伴 `a623185`，共同起点 `88959b8`。用户单次授权后执行 `git merge --no-ff --no-commit a6231858d24c7675c8ded75ca241bc079afffee8`，原分支解决冲突。保留同伴 9 项提交中的《下一班观察者》四份内容文件、七项性能优化与本地四项提交的纯黑石碑、三色仪器、三课进度和《静轨》。旧引擎成品全部替换。遇到首屏档案提示挤走第三课，把提示移至档案操作旁。[新档](media/p14-voice-hub.png)与[升级档](media/p14-voice-upgrade.png)均能直接点选三课。

**制作。** [脚本](tools/generate_narration.py)从正文派生口语读法，单独处理坐标负号、XY／XZ、PCA、MSE、KNN、平方、等号和边界。开发机用 MLX Audio 与 [Qwen3-TTS Dylan](THIRD_PARTY_NOTICES.md#6-资源与候选) 预设离线合成，按步骤核对本机 Qwen3-ASR-0.6B 转写，抽听术语、坐标和停顿。舍弃重复、超长与拖音试读，映射公式、近邻尺度及交班段落分句处理。投影 10、映射 7、近邻 6，共 437.61 秒、5,041,156 字节。24 kHz 单声道 AAC，统一响度后各段 −21.41 至 −21.00 LUFS，最大真峰值 −3.05 dBTP。[摘要](tools/narration_manifest.json)绑定口播与音频，测试逐段解码及核对响度。应用无需联网、语音引擎或模型。

**存档与播放。** versionCode 6，`0.1.3-dev`／未签名 `0.1.3-p14`。schema 6 兼容 v1–v5。专用 PICO 6.2.1 模拟器安装上一轮 `0.1.2-dev` 黑石包，读回上次三课旧档后覆盖升级，首次写入为 v6。三课逐字段一致，浏览 2／2／4 步，恢复[近邻第 4 步](media/p14-voice-knn.png)、K=3、横轴 0.50、A 类三票及一道独立自检，音乐 50%、反馈音 25%，补点播 75%。冷启动曾出现系统控件树未就绪，驱动只对 TARGET_ROOT_TIMEOUT 有界重查，动作不重放。

**离线验证。** JDK 17、Gradle 8.13 构建 debug、androidTest、未签名 release。core 61、app 两变体各 157、Python 53 项通过。离线 Lint 0 错误、13 警告、1 提示，界面规则检查 0 错误、8 条状态订阅提示。空间静态审计 9 项，零排除、零错警。两种 APK 的 48 份源资源逐字节核对，包括 11 件 GLB 与 27 段免压缩音频，未引入网络权限。核对 95 件外部制品、66 份内嵌声明、1 件原生库。调试签名与对齐检查通过。开发包 SHA-256 为 `451202cfac80f077e2ca9232c39a529b30eb50cbc72e3c58d51636d559968729`，未签名发布包为 `54d2c30bd4550e7c7ece9103c0e34af17aa7d9994db3230e6ad2fe4068c7016f`。

**原生回归。** 同一开发包实装摘要相符。飞行模式验证 11 件模型、[投影点播](media/p14-voice-projection.png)、目录暂停续播、重播、停止、切步、[设置](media/p14-voice-settings.png)、总静音、后台和退出。配乐增益在讲解时由 0.25 降到 0.07，暂停后恢复。自动讲解覆盖[映射](media/p14-voice-mapping.png)及其余两课，`verify_p10.py --all-steps` 经公开按钮切换 23 步，逐次核对标题、暂停按钮、产品进程对应文件名和活动播放器数。首段自然结束回到点播，切课不重启音乐。还原进度、网络和正常启动。

KNN 单独复跑六步、四题独立作答，验证先猜后揭示、邻居变化与 A→B→A 两次翻转，强停续学恢复尺度和 K。P05 探针另验异常存档保护、中断写入、旧档迁移及清理。讲解、逐步播放、KNN、存储四份本地报告分别含 94、158、78、16 条记录。开发包保留于 `app/build/outputs/p14/Dimensional-Traces-0.1.3-dev.apk`。本轮只在 P14 本地整合，没有重签、推送或更新线上 RC3。

## 下一步

用户反馈机身发热，暂无再次上机机会，实机性能复验与二轮试用保留缺口。若采用协作版，先由团队试听，再回 P15 重签复验，按 P16 更新材料及同一作品条目。截止前核对最后有效版本的安装包、完整构建提交和展示素材，再完成交接。
