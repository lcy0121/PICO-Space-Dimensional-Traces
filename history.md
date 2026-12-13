# 开发历史

本轮七文档原稿 [142be30](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/tree/142be30b439849f85461736f4c3bd3f5facfbbba)，可用 `git show 142be30:文件名` 逐字恢复。下文按当时版本记实，本机回执相对 `app/build/reports/`。[历次原稿索引](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/142be30b439849f85461736f4c3bd3f5facfbbba/history.md#L3)。

| 日期 | 结果与原始证据 |
| --- | --- |
| 11-09至15 | P01–P09、A00-T01／T03–T05 验收两课、数学、存储、档案、工具许可及 Spatial 契约。[立项到原生两课及七文档原件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L3-L24) |
| 11-16至19 | 接同伴 P10 首稿，选黑金方向；17步9题、六窗双图、离线声音及九视点回归。A00-T06 修复同名按钮，KNN 排在 P11 后。[美术与行为](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L14-L39) · [main整合](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/b76ff0568c7ecb2d504b2c0f71ad353cb383886f/history.md#L37-L41) |
| 11-23 | Blender 重建站体、控制台、黑石、石座、课程仪器与入口。9件重导，游标联动。站体88,132三角形，后5件32,020。[建模、字体与原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L41-L79) |
| 11-23 | 审207文件、52项、包内资源与许可。P10及整合后 Python 分别44、46项，P09／P10模拟器回归通过。[包与原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L16-L22) · [main回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/580073a3a662565da0dbefbb9600b1d4eee941b8/history.md#L24-L28) |
| 11-26 · P10铭牌 | 光圈／双轴牌各1图元2图，2,758／2,036三角形，内边距116dp／高于板心1.18m。通过九视点、选样与六窗回归。[模型与原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L24-L30) |
| 11-26 · P10整合 | `0432673` 将七文档117,880→105,429字节，34已验／18待办。main `ebb6fbe` 保留11模型断言和按钮唯一匹配；P09／P10回归恢复存档、Wi-Fi及普通启动。[赛程、审计与合并](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/2df1c248a2dc2de55edb86011315cb2a21c06318/history.md#L18-L26) |

## P11 试用结项

11-26 用户确认投影／映射首轮完成，无新增意见，沿用 `ebb6fbe`。此前已修裁切遮挡、图例读数与场景。人数、设备、时长、提示次数及前后测无分项记录。KNN 独立排入 P12。[反馈、修订提交与原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L16-L24)

## 11-26 · P11七文档复核

核212文件、52项（36已验）。两课6组数据17步9题、双档案，DISTANCE 占位。计划、探针、11模型重导、19段音频、APK、许可和单测57／133／46通过。[完整环境、包摘要与模拟器回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L28-L30)

## P12 近邻观测台

11-26至27 `d73d61b`→`fd094e8`。KNN 并列第三课，六步四题六段旁白、双图投票与独立续学，schema 4 保留两课旧档。PCA 分类反例延期。保档修复 AVD、排序按钮和铭牌后，79.536秒验 A→B→A、新点 B2／A1／A3 投 A、独立答题与强停续学，还原存档、网络与启动。`p12-knn-final/verification.json`。[中枢](media/p12-three-topics.png) · [尺度翻转](media/p12-knn-scale.png) · [构建及故障详录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L34-L38)

## P13 离线与稳定性回归

`fd094e8` 在独立 OS 6.2 AVD 断网首装，保留原开发机。debug 同 P12，两变体各45份源资源、23段旁白，禁备份、无 INTERNET，仅内部签名权限。`p13-package-final/package.json`、`p13-offline-install/fresh-install.json`。[两包摘要](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/142be30b439849f85461736f4c3bd3f5facfbbba/history.md#L24-L28)

| 用例 | 当期结果（回执目录前缀 `p13-`） |
| --- | --- |
| `flow/` | 183.631秒，先入映射，同档23步、12核心＋1可选、零线索；验静音／减少动态、参数极值、停调与复位、观察保成绩、旁白与环境并播及重启续学。 |
| `storage/`、`preparation/`、`archive/`、`art-audio/` | 半写、并发、未知版、v3迁移及损坏尺度保护通过。读／备份失败保原件，返回中枢并还原六条路径和 Wi-Fi。保护档退出另见P09。 |
| `soak/` | 同 PID 5132，1,808.39秒58轮，首末三次中位差 PSS +3,288 KiB、FD +2、线程 +7。20分钟后增两条 Binder 线程，Views／ViewRootImpl／Activities 为51／6／2。恢复正常，无崩溃或新增产品 ANR。 |
| `spatial/`、`prototype/`、`original-restored/` | 验投影8→4→8、映射8、KNN五信标，点 B2 调尺度核落盘。P03 临时入口32→128→32逐实例核 ROM 原树与规范化树。还原正式包、六个存档与续学，清理专用 AVD。 |

core／app／Python 60／136／48项、离线三包、lint（0错13警1提示）、Spatial 静态9项通过。P12、P13 各归固定分支。[原始条件与各回执文件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L26-L37)

## A00-T07 课程字号

11-27 从 `e2de5cd` 建 `issue/a00-t07`。按「同一个落点」反馈将正文23→30sp、行高34→40sp，同步放大标题、按钮、图例和坐标。KNN 长文改底部导航，核六步首屏与铭牌。七窗169.852秒、KNN 81.894秒，四题独立通过、强停可续，恢复存档、网络与启动。两包、app 136、Python 48通过，lint 0错13警1提示，课程样式0错6警，P03原型11项既存硬编码颜色错误不变。[新版局部](media/a07-projection-reading.png) [明细](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/142be30b439849f85461736f4c3bd3f5facfbbba/history.md#L41-L43)

## 11-27 · 七文档与全仓核对

`7b782a5` 审230文件、53项（43已验），订正字号、控件页、KNN续学、资源数与图标归属。三包、单测、lint、空间静态、11模型重导与依赖通过。main 与 A00-T07 同步至 `e39a01b`。[旧包摘要、范围及授权](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L59-L63)

## P14 真机现场执行单

11-27 从 `e39a01b` 建 P14 固定分支。当时仅有模拟器，[预约接口](https://spaceprogram-cn.picoxr.com/api/booking)返回 `open=false`。12-04 收到上海预约批准通知。原预约安排为京沪穗 12 月 4–18 日逢周五至周日开放，每天3个两小时时段、每段最多3组。群内答复先提交再预约，现场带 Vibe Lab 投稿回执。[官方 FAQ](https://spaceprogram-cn.picoxr.com/#faq)

以下保留出发前的执行单。实际反馈见[真机初试与视听改版](#p14-真机初试与视听改版)，当前范围见[真机工作收尾与第二轮试用](#p14-真机工作收尾与第二轮试用)。

**带机材料**　原定使用签名 RC3，实测包待核。备用开发包 `app/build/outputs/p14/Dimensional-Traces-0.1.0-dev.apk` 基于 `e39a01b`，SHA-256 同 A00-T07。用 `pico-cli device list --format json` 确认设备，记录包摘要、证书指纹、提交、机型、OS／SDK、连接、刷新率、时段、输入及获准指标。首装选获准的空白环境，异签名时保留借用设备原应用和存档。[安装](README.md#安装本地试用版-rc3)

| 现场顺序（建议用时） | 交给试用者的任务 | 观察者核对 |
| --- | --- | --- |
| 入场与读字（3分钟） | 坐姿进入中枢，打开投影「同一个落点」，读出提示，开关控制窗。 | 三课入口、黑石暗部、首屏字号、窗口深度、透明面、遮挡、实际命中与舒适度。 |
| 投影与PCA（4分钟） | 找一对共享落点的样本，换平面，再只转动观察角。 | 能否区分原样本、重构和残差；观察是否保留答案，手柄／手势与精确控件能否完成。 |
| 显式映射（4分钟） | 调抬升程度和分隔高度，使两圈分开，指认原空间的边界。 | 操作精度、二维与三维联动，停止／复位和跟踪暂失后的恢复。 |
| 距离与KNN（4分钟） | 原尺度把K由1改3，再把横轴调到0.5；先猜新点，再解释哪几票决定结果。 | 是否能独立找到近邻与票数、读清等距线；原点预测 A→B→A，新点 B2、A1、A3 投 A。 |
| 设置与恢复（3分钟） | 切换静音、减少动态，返回中枢再续学；正常退出、重开后再次续学。 | 与退出前的课、步、参数、已答题对照。保存报错先重试；未知版本保全原档，不清数据。 |
| 性能与收尾（视时段） | 在中枢、三课调参及切窗时采样，最后恢复原声音／动态与网络状态。 | 记实际刷新率、采集方式、场景、时长、帧时间和掉帧；可得时附原始采样。系统未暴露的指标留空，记录不能判断的项目。 |

第二轮用同一APK。记录匿名编号、实际包摘要、任务、是否独立完成、卡点／原话、所用帮助、操作或舒适度问题、复测结果及未测原因。先让试用者独立操作，之后再给提示；不适即停止。分别记录学习理解与视觉／操作反馈，首轮的裁切、遮挡、图例问题及新增KNN都要覆盖。发现阻断项后在对应版本修正并复测，再决定候选内容冻结。以上为原试用方案，未按此表推定实测结果。

## P15 本地发布候选 RC1

11-27从P14 `e52129f` 建 `phase/p15-release-candidate`。按用户决定使用独立本地候选证书。以 `git archive` 导出 `d63bb1ea09722879ffa3b82cdb31a590219c8dbf`，空目录离线、禁构建缓存，52个任务实际执行后签名。后续仅改验收脚本、说明和效果图。

| RC1 产物 | 已核对的值 |
| --- | --- |
| 文件与版本 | `app/build/outputs/p15/Dimensional-Traces-0.1.0-rc1.apk`，35,465,691 字节，`com.lcy.spatiallearning`，versionCode 2，min／target API 35，arm64-v8a。 |
| 签名 APK SHA-256 | `c1e3e02dba30e8701168e4d035f605fb9834b6700756f6186f5a23a1e770530f`。安装后由 Package Manager 定位的 base.apk 摘要相同。 |
| 签名前 APK SHA-256 | `c8a9b722c9fe4128a8f6e9cb9a5a9e74bd8a12e8a8044146993809f71caa9012`。 |
| 公共签名证书 SHA-256 | `967c4da9eb3ed08cc701ef879b0823535e2eddab810fcd1dea5763029636586a`。RSA 3072、APK Signature Scheme v3 验证通过，APK 通过 `zipalign -c -P 16 4` 检查。 |

RC1 核129锁定模块、95制品、66条声明／两份全文、1个 ARM64 库、46份源资产、2份 baseline profile、权限和两项注入负例。断网首装，修设置翻页后验三课续学、KNN 两次翻转与强停保档。三包、单测、lint 及空间静态通过。四图、安装和签名回执见 `p15-rc1/`。[RC1完整条件、四图及回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L66-L81)

## P16 作品提交说明核对

11-27从 `b0c3fa7` 建 P16 固定分支，核11-26 20:14推送、空白确认表、规则PDF、赛程及预约接口。当时RC1仅本地签名，平台与官网回执待取得。[推送](https://mp.weixin.qq.com/s/nd1ZRdwUVR_mZbsrjt6V2A) · [官网](https://spaceprogram-cn.picoxr.com/) · [规则](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf)

推送图误写周五，规则和官网为北京时间12月19日（周六）09:00截止。每队1–4人，组长报名。先经网页或推荐的 CLI 交 Vibe Lab，简介加赛事前缀，再填官网四项。鼓励赛期原创，旧作说明空间升级，其他赛事获奖同版不参评。六项评分与规则一致，开源可加分，受限仓库可用只读 Deploy Key。当时已备 RC1、说明与4张原图，三地预约未开。[现行步骤](plan.md) · [当时的表单、素材及设备条件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/a00b103736ce77dc71026c3839e188604e744da8/history.md#L83-L92)

## A00-T02 线下参赛决定

11-27 从 `21f4d3e` 建 `issue/a00-t02`。用户确认入围即赴京，差旅不限预算，开发资源仍零新增预算。P01-T03 发现的 A00-T02 已关闭并同步 P16。当时首选上海，时段及二轮人选未定。

## 11-27 · RC1 后七文档审计

`9601241` 核238文件、53项含6项待办全文，三包、三课、窗口、许可、60／136／48、lint 0错13警1提示、空间静态9项零错警、11模型重导通过。RC1 与 P15 安装回执相符，授权合入 main 并推送各分支。[旧审计条件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/158d4303bcfbd375bc166540e21981d2d8577dcf/history.md#L91-L93)

## A00-T08 三课实验的视听反馈

11-29从RC1累计提交 `4967e31` 建 `issue/a00-t08`，产品提交 `c2db537`。三课采用原生开角定位和一次性计算轨迹，分别显示残差、抬升与按距离排序的投票。KNN首次验收发现替换名单在第二页，移到票数下方。默认减少动态，盲测提交前隐藏邻域，静音保留读数。Earshot `7a7f7c5` 以种子7生成切步、答对、复查提示音；解码无削波，复生成品逐字节一致。[项目推送](https://mp.weixin.qq.com/s/laNhGy_pKe-3kGtBA6aLuA) · [资源许可](THIRD_PARTY_NOTICES.md)

两包48份源资产、23段旁白、95制品、66声明、1原生库。60／137／48项通过，lint 0错13警1提示，空间静态9项零错警。`a08-final-package/package.json`。[两包摘要与回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/142be30b439849f85461736f4c3bd3f5facfbbba/history.md#L97-L99)

6.2 模拟器断网验视听78.873秒、KNN六步四题80.328秒、同档23步13题重启续 KNN 207.643秒。映射 t＝1 高度1.000、8/8符合，K＝3 横轴1→0.5，A2／A3 替换 B1／B2，B两票变A三票。轨迹、声音、静音、减少动态与盲测通过，三轮均恢复进度、网络及普通启动，无新增 ANR／崩溃。[四张原图](README.md#开发版构建与运行) · [完整条件、过程与证据](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L104-L114)

11-29以 `c2db537` 固定原稿，核247文件、54个T项（48已验／6待办）、模拟器回执、两变体及签名。审计提交 `7733964`。

## P15 本地发布候选 RC2

11-29 按授权 `git merge --ff-only issue/a00-t08` 将 P15 从 `b0c3fa7` 快进至 `7733964`。从 `22b0fa6f74355b18a8357ec386a830cd84e13e58` 干净归档离线、禁缓存执行52项，生成含三课视听改进的 `0.1.1-rc2`（versionCode 3）。包名、API、ABI、证书同 RC1。

本地 `app/build/outputs/p15/Dimensional-Traces-0.1.1-rc2.apk` 为35,469,940字节，SHA-256 `d987f8d2446c3ad23d47ad70512e6590dd837b0b2a0a7ec0a7fcad429902031e`，签名前 `9f4a822265c0d14e6bb73ab2344ec3e49f3a6b9bffa455df5d3bcac700443d2f`。核 v3／RSA 3072、16 KiB 对齐、禁备份／调试、内部签名权限及95制品、66条声明／两全文、唯一ARM64库、48份源资产。[安装](README.md#安装本地试用版-rc3) · [RC2 原图](art/p16/source/SOURCES.sha256) · [许可](THIRD_PARTY_NOTICES.md)

模拟器6.2.1（客体6.2.0／Android 16 API 36，arm64）两轮核 base.apk、断网与网络还原。首装验共享落点、映射高度1.000和8/8、KNN 0.5替换及强停续学，留4张1920×1080原图。RC1→RC2 保2／2／4步、0／0／1题，KNN 第4步 K＝3、尺度0.5、票数和替换读数相符。RC1 原包保留。[全部命令、摘要与回执索引](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/0115a47c74c8f6761395329b8c69a7908c44bd5b/history.md#L105-L113)

RC2 第二轮审计从 `b703215` 核251文件、54项及6个待办全文、两套安装摘要、升级回执与四张原图；`5e700f5` 按授权合入 main 并原子推送各分支。

## P16-T01 云打包自查

12-01 获授权在 P16 执行 `git merge --ff-only main`，`21f4d3e`→`5e700f5`。群答复及指南确认本作走 Android Spatial（Kotlin）。Unity 路线须本地导出 Android Gradle 工程，Unity 6 起，6000.0 至少 6000.0.38f1。[技术栈要求](https://developer-cn.picoxr.com/document/distribute/pico-vibelab-requirements/) · [大陆发布指南](https://developer-cn.picoxr.com/document/distribute/upload-to-vibelab/)

RC2 仅 `:app` 为 Android 应用，`:core` 为 Kotlin/JVM。结构、公开依赖、Wrapper、启动、版本与 APK 通过。JDK 21.0.13.1 干净归档离线51项复现 P15 唯一未签名包，但 core 固定21阻断云打包。[逐项工程与构建证据](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/a00b103736ce77dc71026c3839e188604e744da8/history.md#L124-L131) · [RC2 摘要](#p15-本地发布候选-rc2)

当时24张 PNG，RC2 四图1920×1080各小于5 MB，缺图标及双海报，包名待核。后以 Y 系列随 RC3 上架。[素材与平台规格](plan.md) · [上架记录](#12-06--rc3-上架与赛事官网确认)

## P16-T01 JDK 17 与 RC3

12-01 P16 用 Homebrew OpenJDK 17.0.21.1（arm64），禁工具链自动检测与下载，复现 `:core:compileKotlin` 缺 JDK 21。移除固定21，保留两模块 Java／Kotlin 目标11。`cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec` 升 `0.1.1-rc3`（versionCode 4）。[构建配置](core/build.gradle.kts) · [安装方法](README.md#安装本地试用版-rc3)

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

12-01 A–F 各4张 JPEG（图标、双海报、详情），24图核字节、摘要及规格，最大1,099,091字节。B／D／E／F 用 RC1 原图，D 用同版启动矢量。[当时总览](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/3263d2e5016b30b3f4ab19221d2cec2cbe466b3a/art/p16/previews/overview.png) · [成品清单](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/3263d2e5016b30b3f4ab19221d2cec2cbe466b3a/art/p16/candidates/MANIFEST.txt) · [来源摘要](art/p16/source/SOURCES.sha256)

脚本、无损图标和4张 RC1 原图复跑，24图、清单、3预览通过。D–F 思源12图逐字节复现，A–C 留 Noto CJK 原件。美术 `3263d2e`，P16 合入 RC3 基线 `7efc563`，保留安装、验证、许可与截图版本。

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

删两台临时 AVD，保留6.1／6.2开发机。JDK 17 离线60／137无失败、错误、跳过，另记 SDK XML 与 PCA 可空类型警告。Python 48、7＋31图通过。[复跑方法](technology_stack.md#p16-维护交接) · [原始记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/a00b103736ce77dc71026c3839e188604e744da8/history.md#L168-L182)

团队确认赛期从零原创，首投前无上架、PICO 收录或其他赛事获奖史。12-02 验多窗口演示，表单另列手柄、追踪等，模型与特性以12-04实填为准。[投稿文案](art/p16/submission_copy_draft.md) · [维护交接](technology_stack.md#p16-维护交接) · [表单](https://developer-cn.picoxr.com/document/distribute/upload-to-vibelab/)

## 12-02 · Y 定稿与签名 RC3 全仓复核

原稿 `a00b103`。核314文件、两变体、11模型、三代候选签名与安装、RC3 全程及70轮样本、两份素材清单与12份来源。54项中48已验、6待办。当时预约 `open=false`，规则 PDF 与前次相同。按授权将 `f270feb` 合入 main 并推送 origin。

## 12-04 · P16-T01 源码仓库公开

用户授权执行 `gh repo edit lcy0121/PICO-Space-Dimensional-Traces --visibility public --accept-visibility-change-consequences`。[仓库](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)读回 PUBLIC，匿名取 main `f270feb` 的 LICENSE、RC3 `cecf52a` 的 app 构建配置均与 Git 对象一致。投稿选公开仓库，见 `158d430`。

## 12-04 · 全仓复核与上海预约

314文件、七文档、许可、三包签名、11模型重导、模拟器回执、70轮样本与美术均核。RC3 干净源码 JDK 17 离线140项，60／137（每变体）／48通过。

官网开放京沪穗预约，团队获上海批准，时段及签到信息另存。群内答复先投稿再预约，当日回执仅证明预约。[赛事 FAQ](https://spaceprogram-cn.picoxr.com/#faq)

## 12-04 · P16-T02 公开历史路径清理与 RC3 投稿准备

获授权清理旧文档中的本机用户名路径。逐提交比对98个版本的非 Markdown 内容一致，RC3 构建提交改为 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec`。带租约原子更新远端25分支并逐一读回。保全本机恢复包与提交映射后，另获授权对齐25个本地分支。匿名按旧 SHA 抽查，仍可读到一份脱离分支的旧路径文档。

RC3 干净源码离线复现未签名包。首次空缓存解析 Kotlin 编译器时遇 Maven Central TLS 中断；换全新 Gradle／Maven 缓存，经代理匿名解析，JDK 17 单跑 `:app:assembleRelease`，6分17秒执行51项，仍得 `4c54e844908380b6a7c4ba53115f6ca79e1ee1f211b3c0e70a28734597292aed`。

按用户决定填写 Codex、GPT-6.2 Astra、特性 `none`，跳过视频。逐张核 Y 系列7图，CLI 用图标、宽幅海报及四张详情，方形海报留赛事。[投稿文案](art/p16/submission_copy_draft.md)

中国区参赛账号获授权登录。Release `add` 校验资料并建草稿，`state` 核作品与版本，`commit` 保存并返回预览页。账号在预览页确认协议，按用户指定补一位队友，重读草稿核署名及其余字段。北京时间12-04 15:58 按授权执行 `pico-release-cli-cn --json push`；平台受理，作品和版本 ID 与草稿一致，版本状态由1（草稿）转5（云端打包校验中）。草稿、构建摘要、预览链接、署名及送审回执见本机 `p16-vibelab-rc3/{draft,teammate,submission}-receipt.json`。

## 12-06 · RC3 上架与赛事官网确认

北京时间12-06 14:38，中国区 PICO Release CLI `state` 读回《维迹 / Dimensional Traces》作品状态4（Online），线上 `0.1.1-rc3` 版本状态4（Approved）。作品和版本 ID 与12-04送审回执相符，构建提交据送审记录为 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec`。本机 `p16-vibelab-rc3/{submission,online}-receipt.json`。组长同日确认赛事官网提交成功。

## 12-06 · 上架后全仓核对

`0115a47` 已含25分支。核314文件，306份不变，订正素材索引，54项保留48已验。JDK 17 干净归档离线140项，60／137（每变体）／48通过，lint 0错13警1提示，空间静态9项零错警。复现 RC3 未签名包，核三代签名、两变体资源与许可、11模型重导、38图和全程／长测。授权整合推送后的 main 与 P16 基线为 `88959b8`，产品仍为 `cecf52a`。

## P14 真机初试与视听改版

12-12 团队确认 PICO Space Pro 初试完成，核心逻辑未见异常，朗读机械、机身发热。CLI 与 ADB 识别 B3110／swan，PICO OS 6.4.0，Android 16 API 36。90 Hz 仅为显示刷新率。当时未记录试用包摘要、手柄／手势分项或应用帧时间，二轮人选尚未确定。以下新版只在模拟器验证。

本地开发经授权在 `phase/p14-device-validation` 执行 `git merge --ff-only main`，`e52129f` 快进26个提交至 `88959b8`。`896e330` 用 versionCode 5，未改课程 JSON 和 P16 素材，文案交同伴。本阶段未推送、重签或更新 RC3。

### 声音、仪器与状态

- 初版未找到自然度与许可均合适的男声，撤23段 eSpeak 与入口，保留文字和三种提示。[《静轨》](app/src/main/assets/audio/station.m4a)用 D、A 低音、缓变和声与四音呼应，无外部采样。[脚本](tools/generate_station_audio.py)重制字节相同。64秒、48 kHz 立体声，每声道3,072,000样本，首尾最大跳变0.00155，段内最大相邻差0.00595，−22.2 LUFS、2.0 LU、真峰值−12.6 dBFS。
- [设置](media/p14-settings.png)新档总声、音乐均开，音乐25%、反馈50%。异步准备、淡入与调音平滑，后台与退出释放，忽略迟到回调。连续调音按最新排队状态累加。v5 读 v1–4，继承总开关、环境音与反馈音量（含零），移除旁白档。
- Blender 5.3.0 更新黑石星盘（随后移除）、控制台镜头、观察腔、坐标仪和 KNN 摆件。[五件源](art/p10/)重导与包内一致。初测黑石 `texCoord=-1` 被拒，修渲染 UV 层并补[材质坐标检查](tools/test_p10_models.py)，产品日志确认11件均载入。
- [中枢](media/p14-hub.png)和面板用[仪器配色](app/src/main/kotlin/com/lcy/spatiallearning/ui/theme/LearningPalette.kt)，三课图标、标题、进度并列。保留 PicoTheme、Button、Switch 与悬停。Stage 附件及七窗用不透明面板，七窗关闭系统材质底。[ExperimentFrames](app/src/main/kotlin/com/lcy/spatiallearning/spatial/ExperimentFrames.kt)共享最近计算，调音不重算，旋转只改观察。

### 构建与原生回归

`896e330` 初版。JDK 17 暂存导出核198文件，离线禁缓存执行139项，core／app各变体／Python 60／141／51。lint 0错13警1提示，空间静态9项零错警，样式8条订阅提醒，另有 SDK XML 和 PCA 可空类型警告。两变体各25份源资源、4段音频，release 禁备份、仅内部签名权限，95制品、66声明、1原生库。开发签名异于 RC3。干净与工作区的 DEX 分包、元数据不同。

模拟器6.2.1断网。中间包 `493d19fb…` 验 A00-T08、P13 同档23步13题及重启，健康迁移提示挤掉第三课后移至设置，错误提示保留。最终包验 P05 存储16条、P10 音频与场景72条，含开关、音量、静音、后台、退出与还原。`cecf52a` 同调试签名生成的 v4 迁至 v5，三课 lessons、clues 不变，音量 [2,1,3]→[2,1]。KNN 第4步保留 K=3、横轴0.50、A三票及成绩。69秒8次采样跨循环点仅同一播放器，恢复网络并清两台 AVD。[投影](media/p14-projection.png) · [映射](media/p14-mapping.png) · [三课入口](media/p14-upgrade.png) · [KNN 第 4 步](media/p14-knn.png) [明细](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/142be30b439849f85461736f4c3bd3f5facfbbba/history.md#L214-L227)

## P14 黑石修订

12-12 `14a227f` 按反馈用 Blender 5.3.0 从星盘前的[黑石](art/p10/monolith.blend)重做，去星盘、边框、交叉反光，保留2.26米高度、朝向与位置，窄倒角微冷光、石底内收。闭合网格284三角形、1图元2贴图，547,836→68,728字节。重导一致，4项测试通过。versionCode 5 开发包仅 `monolith.glb` 变化，复核签名、对齐、两变体资源、权限及许可。

6.2.1 模拟器断网载入11件，核三课、设置和 KNN 第4步。首屏仅黑石区域像素变化，真实 v4 旧档三课记录不变。临时 AVD 已清，未在头显验证暗部。[首次进入](media/p14-hub.png) · [旧档续学](media/p14-upgrade.png) [明细](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/142be30b439849f85461736f4c3bd3f5facfbbba/history.md#L231-L240)

## P14-T02 RC3 保守优化

12-13 同伴记录经授权 `git merge --ff-only phase/p16-submission`，P14 从 `e52129f` 至 `88959b8`，分七次提交 `608f383` 至 `c952efe`。沿用 RC3 版本字段，未更改在架包。

1. 观察只转父节点，多窗复用实验结果。23步各三角度，另核选样、PCA、KNN，app 139项通过。
2. 保留网格、72段圆和48段等距线，曲线、样本、游标按差更新。app 141项通过。JVM 替身528组可见层级及变换与 `88959b8` 一致，Kotlin 变换调用54,849→16,589，不能据此推断绘制次数。
3. 各缓存一份 PCA 参考与 KNN 排序，按数据、查询点、K、尺度失效，揭晓与焦点独立。KnnResult 比 K 与完整排名。core 61、app 143通过。
4. 分节点更新无障碍信息，按步、代次、可用性及宿主重绑。app 146项、A00-T05 八场景九组池通过。前后均见系统 `com.pxr.scenarioprovider` 崩溃，原版 A00-T08 整机检查失败，另核 APK 与应用事件并留全量日志。
5. 跳过重复调音，缺轨可重试。替身1000次无关更新调音2000→0，app 146、P10 播放与11模型通过。
6. 保存与退出局部订阅，离开前复核队列。app 147、P09 保护退出通过，版本99档字节未变。
7. 调试保留交互与实验明细，P06 帧摘要按步号或样本数输出。release DEX 去四类高频日志，保留模型与场景诊断，A08Trace 分级启用。

Central 403 后临时限定 Lint 坐标，经 Google 镜像补缓存，未改源和锁。干净离线三包通过，61／147（两变体各）／48。lint 联网0错19警1提示，离线与原版均0错13警1提示，空间静态9项零排除、零错警。

6.2.1 模拟器只读等待处理超时与同名节点，不重放动作。A00-T05、T08 及 P16 通过，23步13题、正常退出续学，四张1920×1080原图 RGB 一致。同进程70轮1,809.921秒，中枢 PSS 185.4–209.9 MiB，中位203.5。冷启进度正确，恢复存档、网络与启动并关独立 AVD。应用未见崩溃或 ANR，头显温度、功耗、GPU帧时间与佩戴未测。 [明细](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/142be30b439849f85461736f4c3bd3f5facfbbba/history.md#L244-L258)

## P14-T03 下一班观察者

同伴稿。12-13 用户选文案仓库 `copy/joint` C 版 `2d1a255`，原生工程 `c952efe`→`46ac5a1`→`a623185`。按 ID 接入3条交班判断、23步标题与讲解、13题两级提示和逐题解析反馈、双附注与结尾。目录、回顾、无障碍共用标题，保留模型、场景、窗口、数据、判题门槛、答案 ID 与档案关系。映射分隔、迁移起点改为 (0,4)、(1,4)，复验续学与复位。修首步需主动抬升、分段控件对比度和同名第六步定位。

该稿仍为 versionCode 4、schema 4，旧引擎 espeakng-loader 0.2.4、FFmpeg 9.0 制23段约422秒，均解码有声，环境和反馈声未改。协作时已换男声。JDK 21、Gradle 8.13 离线三包与61／151（各变体）／48通过，lint 0错19警1提示。两包各48份源资源相同，无网络权限。doctor PARTIAL，errors 为空，环境提示见原始记录。

模拟器6.2.1核包、备档、断网。209秒通过23步与逐题反馈，成绩5／5、4／4、4／4。首播、关讲解、退出时活动播放器2→1→0，冷启续 KNN 第6步。档案162秒验匹配、查错、反序直读、结尾、跨课、恢复与未知档保护。两轮均恢复进度和网络。首轮调试见系统服务崩溃，最终两轮未见本应用崩溃或新增 ANR。未验头显、试用或签名升级。 [明细](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/142be30b439849f85461736f4c3bd3f5facfbbba/history.md#L262-L272)

## P14 三课离线男声讲解

**2026-12-13 · P14-T02／T03。** 在固定分支 `phase/p14-device-validation` 比较本地 `6fc1af1` 与同伴 `a623185`，共同起点 `88959b8`。用户单次授权后执行 `git merge --no-ff --no-commit a6231858d24c7675c8ded75ca241bc079afffee8`，原分支解决冲突，提交 `142be30`。保留同伴 9 项提交中的《下一班观察者》四份内容文件、七项性能优化与本地四项提交的纯黑石碑、三色仪器、三课进度和《静轨》。旧引擎成品全部替换。遇到首屏档案提示挤走第三课，把提示移至档案操作旁。[新档](media/p14-voice-hub.png)与[升级档](media/p14-voice-upgrade.png)均能直接点选三课。

**制作。** [脚本](tools/generate_narration.py)从正文派生口语读法，单独处理坐标负号、XY／XZ、PCA、MSE、KNN、平方、等号和边界。开发机用 MLX Audio 与 [Qwen3-TTS Dylan](THIRD_PARTY_NOTICES.md#6-资源与候选) 预设离线合成，按步骤核对本机 Qwen3-ASR-0.6B 转写，抽听术语、坐标和停顿。舍弃重复、超长与拖音试读，映射公式、近邻尺度及交班段落分句处理。投影 10、映射 7、近邻 6，共 437.61 秒、5,041,156 字节。24 kHz 单声道 AAC，统一响度后各段 −21.41 至 −21.00 LUFS，最大真峰值 −3.05 dBTP。[摘要](tools/narration_manifest.json)绑定口播与音频，测试逐段解码及核对响度。应用无需联网、语音引擎或模型。

**存档与播放。** versionCode 6，`0.1.3-dev`／未签名 `0.1.3-p14`。schema 6 兼容 v1–v5。专用 PICO 6.2.1 模拟器安装上一轮 `0.1.2-dev` 黑石包，读回上次三课旧档后覆盖升级，首次写入为 v6。三课逐字段一致，浏览 2／2／4 步，恢复[近邻第 4 步](media/p14-voice-knn.png)、K=3、横轴 0.50、A 类三票及一道独立自检，音乐 50%、反馈音 25%，补点播 75%。冷启动曾出现系统控件树未就绪，驱动只对 TARGET_ROOT_TIMEOUT 有界重查，动作不重放。

**合并提交前的工作区构建。** JDK 17、Gradle 8.13 构建 debug、androidTest、未签名 release。core 61、app 两变体各 157、Python 53 项通过。离线 Lint 0 错误、13 警告、1 提示，界面规则检查 0 错误、8 条状态订阅提示。空间静态审计 9 项，零排除、零错警。两种 APK 的 48 份源资源逐字节核对，包括 11 件 GLB 与 27 段免压缩音频，未引入网络权限。核对 95 件外部制品、66 份内嵌声明、1 件原生库。调试签名与对齐检查通过。开发包 SHA-256 为 `451202cfac80f077e2ca9232c39a529b30eb50cbc72e3c58d51636d559968729`，未签名发布包为 `54d2c30bd4550e7c7ece9103c0e34af17aa7d9994db3230e6ad2fe4068c7016f`。

**原生回归。** 同一开发包实装摘要相符。飞行模式验证 11 件模型、[投影点播](media/p14-voice-projection.png)、目录暂停续播、重播、停止、切步、[设置](media/p14-voice-settings.png)、总静音、后台和退出。配乐增益在讲解时由 0.25 降到 0.07，暂停后恢复。自动讲解覆盖[映射](media/p14-voice-mapping.png)及其余两课，`verify_p10.py --all-steps` 经公开按钮切换 23 步，逐次核对标题、暂停按钮、产品进程对应文件名和活动播放器数。首段自然结束回到点播，切课不重启音乐。还原进度、网络和正常启动。

KNN 单独复跑六步、四题独立作答，验证先猜后揭示、邻居变化与 A→B→A 两次翻转，强停续学恢复尺度和 K。P05 探针另验异常存档保护、中断写入、旧档迁移及清理。讲解、逐步播放、KNN、存储四份本地报告分别含 94、158、78、16 条记录。开发包保留于 `app/build/outputs/p14/Dimensional-Traces-0.1.3-dev.apk`。截至 `142be30` 仅本地整合，未重签、推送或更新 RC3。

## 12-13 · 协作版七文档与全仓复核

以 `142be30` 为基线逐件核337个跟踪文件。除根目录七文档外330份与原稿一致，四份课程 JSON 与同伴 `a623185` 相同。核23个步骤与讲解、13题、7组数据及双档案。Blender 5.3.0 重导11件 GLB 逐字节一致，核36幅 media、Y 入选7图和归档31图、三代本地候选包签名与12月6日上架回执。本次审计时54项中48已验、6待办。模拟器旧回执与头显初试分记。

两份独立 Git 归档以 JDK 17、Gradle 8.13 离线构建。首份执行144个 Gradle 任务，含 androidTest 构建。core 61项、app 两变体各157项、另跑 Python 53项均通过。lint 0错13警1提示，PCA 测试仍有可空类型警告，空间静态9项零错警。P13／P15 验两变体源资源、发布权限与许可，调试签名和对齐通过。第二份禁构建缓存执行91项，复现两包 SHA-256。

| 干净源码产物 | SHA-256 |
| --- | --- |
| `0.1.3-dev` | `1269acaa23757303487f4a1b99e1f1052fbc581513d1dc469c91038feb3531af` |
| 未签名 `0.1.3-p14` | `6723b5646bfa2c3c572b622b2def1c39ef58ddc547db4b651dd96538c64f5676` |

与合并前工作区包相比，48份源资源相同，调试包有两份 DEX 不同，未签名包的 DEX、基线配置和版本元数据也有差异。协作版模拟器实测对应 `451202cf…`，见[使用说明](README.md)。本次不重签或改动线上作品。

文档提交 `a4df0fd`。依用户授权，在 `main` 执行 `git merge --ff-only phase/p14-device-validation`，由 `88959b8` 快进至该提交。GitHub 直连查询超时，经本机代理执行 `git -c http.proxy=http://127.0.0.1:7897 push --atomic origin --all`，更新 main 和 P14。推送后读回25个分支，均与本地一致。

## P14 真机工作收尾与第二轮试用

2026-12-13，用户指定自 `a4df0fd` 起在 `main` 续作。原分支保留用于追溯，后续合并、推送与投稿仍单独授权。

- **T01 已完成。** 上海 PICO Space Pro 初试已结束。用户反馈核心逻辑正常、旧朗读机械、机身发热。现场连接方式、实际 APK 和提交未能确认，不能据试前准备认定使用了 RC3。
- **T02 按调整后的范围结项。** 用户确认本轮没有再次上机机会，认可[协作版](#p14-三课离线男声讲解)在模拟器中的《下一班观察者》文案、离线男声和背景音乐《静轨》。保留现有实现。原计划对新版声音、输入、显示、佩戴与性能的头显复测取消，详见[原检查项](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/a4df0fded2b54fccda77630c510fed5a910c8487/plan.md#L293-L316)。未测项目归入已知限制，发热情况无复测数据。
- **T03 进行中。** 用户正在组织他人试用，尚未汇总反馈。文案和音频的用户确认与第二轮参与者意见分开记录。调整后共54项，50项结项，P14-T03 及 P16-T01–T03 未结。

## 下一步

等第二轮反馈收齐后，按实际版本和环境归纳三课理解、操作、视听体验与未覆盖项，处理可能的阻断问题。若决定采用协作版，按 P15 流程重签复验，按 P16 更新材料及同一作品条目。锁版前核对有效安装包、构建提交、展示素材和两处回执。
