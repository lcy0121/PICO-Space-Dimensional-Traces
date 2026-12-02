# 开发历史

七文档压缩前原稿以 `git show 提交:文件名` 逐字恢复。本轮 `7316895cccd94d28d245134011c158fde5b0a0fb`，此前依次为 `b703215`、`c2db537`、`9601241`、`7b782a5`、`2df1c24`、`661b25f`（同期main `580073a`）。设备回执默认相对 `app/build/reports/`。

| 日期 | 结果与原始证据 |
| --- | --- |
| 11-09至11-15 | P01–P09和A00-T01／T03–T05完成立项、数学、原生两课、存储、档案、工具许可及Spatial契约验收。[阶段记录及早期七文档原件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L3-L24) |
| 11-16至11-19 | 同伴交接P10，选定黑金方向。17步、9题、离线声音、六窗与两图分列完成；A00-T06修复同名按钮，KNN排在P11后。仪器与石座通过九视点及模拟器回归。[美术与行为](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L14-L39) · [main整合](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/b76ff0568c7ecb2d504b2c0f71ad353cb383886f/history.md#L37-L41) |
| 11-23 | Blender重建控制台、黑石、底座、站体及课程仪器／入口。站体88,132三角形，后五件32,020三角形；九件模型可重导出，原生游标与样本详情联动。[建模、字体与原生视场](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L41-L79) |
| 11-23 | 审计207个文件、52项任务、包内资源和许可。P10的44项Python测试、main整合后的46项及P09／P10模拟器回归通过。[当日APK、截图与审计](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L16-L22) · [main回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/580073a3a662565da0dbefbb9600b1d4eee941b8/history.md#L24-L28) |
| 11-26 · P10铭牌 | 两课共用光圈／双轴牌，分别为2,758／2,036个三角形，各1图元、2张图。光圈文字内边距116dp，坐标牌高于板心1.18m。九视点、选样读数与六窗回归通过。[模型与原生视场](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L24-L30) |
| 11-26 · P10整合 | `0432673` 将七文档从117,880压至105,429字节，当时34项已验收、18项待办。main `ebb6fbe` 同时保留十一模型断言与同名按钮唯一匹配。P09、P10模拟器回归均恢复原存档、Wi-Fi及普通启动。[赛程、审计与合并回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/2df1c248a2dc2de55edb86011315cb2a21c06318/history.md#L18-L26) |

## P11 试用结项

11-26用户确认投影／映射首轮完成，无新增意见。通过既有修订解决裁切与遮挡、图例与读数、黑金场景问题；人数、设备、时长、提示次数及前后测均无单独记录。沿用 `ebb6fbe`，独立KNN排入P12。[反馈、修订提交与原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L16-L24)

## 11-26 · P11七文档复核

当时212个文件、52个T项（36已验／16待办）、6组数据、17步9题、两份档案，DISTANCE为占位。核计划原文、探针、11份重导模型、19段音频、APK与许可；core／app／Python 57／133／46通过。[完整环境、包摘要与模拟器回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L28-L30)

## P12 近邻观测台

11-26至27，P12从 `d73d61b` 至 `fd094e8`。三课并列，PCA分类反例延期。KNN六步四题、六段旁白、双图投票和独立续学，schema 4延续旧两课存档。首次AVD故障经保档重启恢复。修正排序按钮唯一性和铭牌，在79.536秒走完A→B→A、新查询点B2／A1／A3投A、四题独立通过及强停续学；原档、网络和普通启动恢复。debug SHA-256 `4e032cbd8302955111af6126300359d20be43ff1cd2402121059ebce75d8d744`。见 `p12-knn-final/verification.json`、[三课中枢](media/p12-three-topics.png)、[尺度翻转](media/p12-knn-scale.png)。[构建、测试与首次故障详录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L34-L38)

## P13 离线与稳定性回归

P13从 `fd094e8` 起，在独立OS 6.2 AVD断网首装；保留原开发机进度。debug同P12，未签名release SHA-256 `3649e84eb8184680bf857c86d71a4f1cc47473d78cce304188c5ea27ed689106`。末次打包两变体各45个源资源、23段旁白，禁备份、无INTERNET，仅签名级内部权限。见 `p13-package-final/package.json`、`p13-offline-install/fresh-install.json`。

| 用例 | 设备结果与本机证据 |
| --- | --- |
| 三课离线 | 映射先入，同档23步、12核心＋1可选、零线索；验静音、减少动态、参数极值、停调／复位、观察不改记录、重启续映射与KNN、断网旁白并播环境声。183.631秒，见 `p13-flow/`。 |
| 存储与错误注入 | 验半写、并发、未知版、v3迁移、损坏尺度与原件；读／备份失败回中枢，还原六条路径及Wi-Fi。见 `p13-storage/storage.json`、`p13-preparation/fault-injection.json`、`p13-{archive,art-audio}/verification.json`；保护档退出见P09。 |
| 连续运行 | `p13-soak/` 断网1,808.39秒，58轮，PID 5132。首末三次中位差PSS +3,288 KiB、FD +2、线程 +7；20分钟后增两条Binder线程，Views／ViewRootImpl／Activities为51／6／2。正常还原，无crash或新增产品ANR。 |
| 空间与还原 | 投影8→4→8、映射8、KNN五信标，实选B2并调尺度核落盘；P03临时入口32→128→32逐实例核ROM原树与规范化树。恢复正式包、原开发机六个存档与续学入口，清理专用AVD。见 `p13-spatial/`、`p13-prototype/`、`p13-original-restored/verification.json`。 |

[四项测试的完整条件与记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L26-L37)

core／app／Python 60／136／48项通过，离线三包、lint（0错／13警／1提示）及Spatial静态（9项零错警）通过。P12、P13分别在固定分支提交。

## A00-T07 课程字号

11-27，从P13 `e2de5cd` 建 `issue/a00-t07`。用户反馈「同一个落点」正文偏小。正文23→30sp、行高34→40sp，按层级增大标题、按钮、图例和坐标。初版KNN长段整段翻页，遂把导航移到底部；逐步核实六个步骤首屏文字和铭牌格距、等距线、坐标。同模拟器／步骤／视角原图见 `a07-type-before/`、`a07-windows/` 和[新版局部](media/a07-projection-reading.png)。

debug SHA-256 `b5e2a68fffd97ab6ffc71c960e3d728a2cd1252fbfc3040e323118dd39077492`。debug／release、136项app与48项Python通过。lint 0错／13警／1提示，课程SpatialUI样式0错／6警。全源码另有P03原型11项既存硬编码颜色错误，前后清单一致。新版七窗回归169.852秒，KNN实操81.894秒，四题独立通过、强停可续。两轮均恢复原存档、Wi-Fi及普通启动。见 `a07-{windows,knn}/verification.json`。

## 11-27 · 七文档与全仓核对

以 `7b782a5` 保全原文，遍历当时230个文件。53个T项保持43已验／10待办，订正字号、控件页、KNN续学、资源数及图标归属。重跑单测60／136／48、三包、lint和Spatial静态，11个GLB重导相符。每变体45个源资源、95个外部制品、66条声明通过。随后七文档提交 `e39a01b` 成为该轮main及A00-T07分支头。[旧包摘要、范围及授权](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L59-L63)

## P14 真机现场执行单

11-27，从 `e39a01b` 建立 `phase/p14-device-validation`。本机只列出模拟器；当日[官方预约接口](https://spaceprogram-cn.picoxr.com/api/booking)返回 `open=false`。设备、许可时段、刷新率和第二轮参与者尚待落实。模拟器画面可用于预演。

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

RC1核129个锁定模块、95个外部制品、66条声明／两份全文、1个ARM64库和46份源资产＋两份baseline profile。Manifest禁调试／备份，仅内部签名权限；负例注入额外资源、删制品记录均被拒绝。专用OS 6.2.0、Android 16／API 36断网首装，三课可续，KNN验证A→B→A，强停保留尺度与已答题。修正设置翻页后完成，四张原图、安装／签名与工具回执归 `p15-rc1/`。三包、60／136／48项测试通过，lint 0错／13警／1提示，Spatial静态零错警。保留原开发AVD，30分钟长测归P13，头显和二轮归P14。[RC1完整条件、四图及回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L66-L81)

## P16 作品提交说明核对

11-27从 `b0c3fa7` 建 P16 固定分支，核11-26 20:14推送、空白确认表、规则PDF、赛程及预约接口。当时RC1仅本地签名，平台与官网回执待取得。[推送](https://mp.weixin.qq.com/s/nd1ZRdwUVR_mZbsrjt6V2A) · [官网](https://spaceprogram-cn.picoxr.com/) · [规则](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf)

| 核对事项 | 对本项目的影响 |
| --- | --- |
| 赛程图 | 图上12月19日标周五。以规则PDF和官网为准，截止为北京时间2026年12月19日周六09:00。 |
| 首次投稿 | 每队1–4人，组长报名、代表团队提交。推送列网页与推荐的CLI入口；先交Vibe Lab，描述以 `【PICO Space Program 参赛作品】` 开头，再填官网四项必填：报名手机号、作品名、GitHub链接、平台上传状态。 |
| 评审版本 | 截止锁版。同一作品更新平台原条目，多作品分别确认；重名或复用GitHub地址覆盖旧提交。安装包须对应Commit ID，私有仓库按指引设Deploy Key，宜限本仓只读。 |
| 当时交付 | RC1本地签名包、操作说明及四张1920×1080原图已备。图标、双海报、2560×1440详情图、版本差异和可读提交见P16-T01。 |
| 资格与自评 | 鼓励赛期原创。已有作品可说明赛期重大空间化升级；其他赛事获奖的同一版本不参评，迭代版提供前后差异。推送六项与规则权重一致，开源可加分、仓库可私有。 |
| 真机渠道 | 京沪穗工区待开放，当日接口 `open=false`。兼容设备、时段、佩戴和输入待P14。[预约接口](https://spaceprogram-cn.picoxr.com/api/booking) |

## A00-T02 线下参赛决定

11-27从 `21f4d3e` 建 `issue/a00-t02`。用户确认若入围即赴京参赛，决赛差旅不设预算上限，开发资源维持零新增预算。已同步P16并关闭P01-T03发现的A00-T02。上海工区为调试首选，时段、二轮人选待定。

## 11-27 · RC1 后七文档审计

原稿 `9601241`。遍历238个文件，按数据、源码、Gradle和成品核三课、窗口、依赖许可、53个T项及6项待办的步骤和验收。三包构建、core／app／Python 60／136／48项通过；lint 0错13警1提示，Spatial 9项零错警。11件Blender重导匹配GLB，RC1签名包匹配P15安装回执。设备结果沿用分版原报告。按授权本地提交、合入main、推送各分支。

## A00-T08 三课实验的视听反馈

11-29从RC1累计提交 `4967e31` 建 `issue/a00-t08`，产品提交 `c2db537`。三课采用原生开角定位和一次性计算轨迹，分别显示残差、抬升与按距离排序的投票。KNN首次验收发现替换名单在第二页，移到票数下方。默认减少动态，盲测提交前隐藏邻域，静音保留读数。Earshot `7a7f7c5` 以种子7生成切步、答对、复查提示音；解码无削波，复生成品逐字节一致。[项目推送](https://mp.weixin.qq.com/s/laNhGy_pKe-3kGtBA6aLuA) · [资源许可](THIRD_PARTY_NOTICES.md)

开发包 SHA-256 `fde6bda422ed39f7b7f5705c060cf03b0542b92a9fec3e5f250c0be56d9ecddf`，未签名预览 `be67ab8aa850809ec30c39f9039c18cbbababb5f3c699c58ad8fd27d93b73b79`。两包48份源资产、23段旁白，95个外部制品、66条内嵌声明、1个原生库。core／app／Python 60／137／48项通过，lint 0错／13警／1提示，Spatial静态9项零错警。见 `a08-final-package/package.json`。

6.2模拟器三套断网回归均还原原档、Wi-Fi、普通启动且无新增ANR／崩溃。视听回归78.873秒，验证映射 t＝1时高度1.000、8/8符合目标；K＝3时尺度1→0.5，A2、A3替换B1、B2，B占2票变A占3票。日志核三类轨迹与提示音，验静音、减少动态及重启盲测。KNN六步四题独立回归80.328秒；三课同档23步、12主线＋1可选题、重启续KNN回顾207.643秒。报告在 `a08-{instruments,knn-full,offline-three}/verification.json`，轨迹在 `a08-instruments/feedback.log`。[四张原图](README.md#开发版构建与运行) · [完整条件、过程与证据](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L104-L114)

11-29首轮七文档审计以 `c2db537` 保全原稿，逐件核对247个跟踪文件、54个T项（48已验／6待办）、模拟器回执、两种运行时及候选签名。首轮审计提交 `7733964`。

## P15 本地发布候选 RC2

11-29按用户授权在既有P15分支执行 `git merge --ff-only issue/a00-t08`，从 `b0c3fa7` 快进到第一轮审计 `7733964`。从产品提交 `22b0fa6f74355b18a8357ec386a830cd84e13e58` 的 Git 归档离线构建，禁构建缓存，52个任务全部执行。版本 `0.1.1-rc2`，versionCode 3，包名、API、ABI和独立候选证书同RC1。该版纳入A00-T08三课视听改进。

签名成品 `app/build/outputs/p15/Dimensional-Traces-0.1.1-rc2.apk`，35,469,940字节；SHA-256 `d987f8d2446c3ad23d47ad70512e6590dd837b0b2a0a7ec0a7fcad429902031e`，签名前 `9f4a822265c0d14e6bb73ab2344ec3e49f3a6b9bffa455df5d3bcac700443d2f`。已核v3签名及同一RSA 3072证书、16KiB对齐、禁备份、不可调试与内部签名权限。核95个运行时制品、66条声明／两份全文、唯一ARM64库及48份源资产。[安装及原图](README.md) · [许可](THIRD_PARTY_NOTICES.md)

模拟器6.2.1，客体PICO OS 6.2.0、Android 16／API 36、arm64。两次试验均开飞行模式、无默认网络，核系统 base.apk 与成品摘要，结束还原网络。首装走中枢、投影共享落点、映射高度1.000与8/8、KNN尺度0.5时A2/A3替换B1/B2、强停续学。四张1920×1080原图见README。另从空白安装RC1，三课留下2／2／4步、0／0／1题成绩，覆盖RC2后保留原进度、KNN第4步、K＝3、尺度0.5及票数，新版邻居替换文字可见。保留RC1原包。回执 `p15-rc2/{package.json,signature.txt,manifest.xml,fresh/verification.json,upgrade/verification.json}`。

RC2 第二轮审计以 `b703215` 固定原稿，核251个文件、54个任务及6个待办全文、两套安装摘要、升级回执与四张原图。审计提交 `5e700f5` 随用户授权合入 main 并原子推送各分支。

## P16-T01 云打包自查

12月1日按授权在 P16 执行 `git merge --ff-only main`，`21f4d3e` 快进至 `5e700f5`。赛事群答复与官方指南确认，Unity 路线提交本地导出的 Android Gradle 工程，需 Unity 6（6000.x）及以上；6000.0 至少用 6000.0.38f1。本项目适用 Android Spatial（Kotlin）。[技术栈要求](https://developer-cn.picoxr.com/document/distribute/pico-vibelab-requirements/) · [大陆发布指南](https://developer-cn.picoxr.com/document/distribute/upload-to-vibelab/)

| RC2 自查 | 证据与结论 |
| --- | --- |
| 工程 | 产品提交 `22b0fa6`。根目录是 Gradle 工程，唯一 Application 模块为 `:app`，`:core` 为 Kotlin/JVM 库。两个启动脚本、Wrapper JAR 与配置均受控，源码归档无 local.properties、签名库及 APK。包名 `com.lcy.spatiallearning` 的平台占用情况待提交核实。 |
| 构建条件 | Gradle 8.13、AGP 8.13.2、compile／target／min SDK 35、字节码 11 符合要求。云端 JDK 和 toolchain 上限为 17，RC2 的 core 固定为 21，RC3 修复。Google、Maven Central、Plugin Portal、PICO Volcengine 均为公开源。无本地 Maven、私有凭据、固定 Java 路径、Node／Spatial Editor 构建步骤、release 签名配置或自编 C/C++。 |
| 本地复建与验包 | 从 RC2 产品归档用 OpenJDK 21.0.13.1、缓存依赖执行 `./gradlew --offline --no-build-cache assembleRelease`。51个任务执行，仅生成一个 release APK，与 P15 签名前原件逐字节一致。复核签名包 SHA-256、v3 签名、16 KiB 对齐、Manifest、依赖许可、源资产和首装／升级回执，摘要及数量见[RC2 版本记录](#p15-本地发布候选-rc2)。平台拉取仓库地址及完整40位 Commit ID 对应的源码并统一签名，不直接收试用 APK。 |
| 素材 | 平台通用指南列图标选填、宽幅海报必填、详情截图1–7张。赛事另要求图标和方形海报。仓库24张 PNG 均非2560×1440，无已跟踪的 JPG/JPEG 图标或海报；RC2 中枢、投影、映射、KNN 原图均为1920×1080、每张小于5 MB。[赛事规则](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf) · [P16-T01 清单](plan.md) |

## P16-T01 JDK 17 与 RC3

12月1日在 P16 固定分支用 Homebrew OpenJDK 17.0.21.1（arm64）复现 RC2 的阻断。关闭 Gradle 工具链自动检测和下载后，旧版 `:core:compileKotlin` 因找不到 JDK 21 失败。移除 core 对 21 的固定要求，沿用 app、core 的 Java／Kotlin 11 编译目标。产品提交 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec` 同时将本地候选升至 `0.1.1-rc3`（versionCode 4）。[构建配置](core/build.gradle.kts) · [安装方法](README.md#安装本地试用版-rc3)

| 验证 | 证据 |
| --- | --- |
| 干净源码 | 两份 Git 归档均无 local.properties、工程缓存或产物。Gradle 8.13 离线读锁定依赖，禁构建缓存，仅见 JDK 17，Kotlin 同进程编译。首次根构建 `assembleRelease` 并导出依赖清单；第二次单跑该任务，51项全部执行。唯一未签名 release APK 的 SHA-256 均为 `4c54e844908380b6a7c4ba53115f6ca79e1ee1f211b3c0e70a28734597292aed`。 |
| 测试 | core 60 项，app 的 debug、release 各 137 项，Python 48 项均通过。开发包和测试包构建成功。Android lint 为 0 错误、13 警告、1 提示，Spatial 静态核查 9 项零错警。实读 app 294 个和 core 46 个产品 class 文件，版本均为 55（Java 11）。另以原有 JDK 21 独立复验 core 60 项，release APK 签名前摘要与 JDK 17 一致。 |
| 签名与内容 | RC3 35,469,940 字节，SHA-256 `a7c9f1ea3140606c15daacfe9b18c9bce3de779f69a888f41a0992c06f4e6bf7`。同 RC2 的 v3 证书、16 KiB ZIP 对齐、包名、SDK 35、禁调试／备份及内部签名权限均已核实。95个依赖制品、66条声明、两份许可全文、一个 ARM64 库、48份源资产逐件相符。与 RC2 同名的524个 ZIP 条目中，仅 Manifest 及三个签名条目内容有异，全部 DEX、课程资源相同。 |
| 断网首装与升级 | PICO 模拟器 6.2.1、客体 OS 6.2.0／API 36、arm64。RC3 首装走通中枢、投影共享落点、映射高度 1.000 与 8/8、KNN 在 K＝3 时缩放横轴由 B 翻为 A，强停后可续学。独立从 RC2 建档再覆盖 RC3，三课保留 2／2／4 步和 0／0／1 道已通过自检，KNN 续在第 4 步，仍为 A 类 3 票。两轮均核对已安装 base.apk 的 SHA-256，结束后还原网络。 |

本地 `p16-rc3/` 留存 package.json、build-verification.json、signature.txt、manifest.xml、构建日志及 fresh/、upgrade/ 下的 verification.json。头显验证归 P14，平台云端构建与审核回执归 P16-T02。

## 12-01 · RC3 后七文档审计

以 `7316895` 保全原稿，逐件核对251个跟踪文件及七文档引用，保留54个T项及6个待办的步骤和验收。JDK 17 干净构建、两变体依赖、RC1–RC3 签名与安装回执、三课数据、11件模型重导及测试结果已复核。现场执行单改用 RC3。12月1日预约接口仍为 `open=false`。本轮获授权在本地提交后合并到 main，再向私有 origin 推送各分支。

### P16-T01 六套参赛美术候选

2026-12-01，按用户要求将 A–F 六套候选纳入本地 `phase/p16-submission` 分支。每套含图标、两种海报和一张详情图。入库时逐张解码，与原候选比对字节、SHA-256、JPEG 格式、尺寸和体积，24/24 通过，最大 1,099,091 字节。B、D、E、F 使用 RC1 模拟器截图，D 使用与 RC1 启动矢量一致的图标。原始截图复用 `media/` 文件；P16-T01 的最终选稿与投稿仍待办理。[当时六套总览](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/3263d2e5016b30b3f4ab19221d2cec2cbe466b3a/art/p16/previews/overview.png) · [当时成品清单](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/3263d2e5016b30b3f4ab19221d2cec2cbe466b3a/art/p16/candidates/MANIFEST.txt) · [素材来源](art/p16/source/SOURCES.sha256)

在临时目录从仓库内的脚本、无损图标与四张 RC1 原图重跑六套生成器，24 张输出通过规格校验，清单和三张预览均可生成。本机用思源字体，D–F 的 12 张与入库原件逐字节相同。A–C 保留使用 Noto CJK 排版的原件。

素材提交为 `3263d2e`。用户在 P16 分支合并远端 RC3 提交 `7efc563`，合并时保留 RC3 安装、验证与许可记录，并注明美术候选截图来源于 RC1。

### P16-T01 配色候选 X、Y

2026-12-02，两版沿用 C 的三课海报构图、F 的三近邻图标及 B 的四个主题。两张图标导出后均已核对，加号与最右方块的中心水平对齐。X 改用紫绿配色，Y 的两张海报沿用 C 的原文件。每个主题独立成图，使用同一组 RC2 模拟器截图，完整画面以 1920×1080 原像素展示。两版共 14 张 JPEG，正式选稿待核对参赛版本。[并排对照](art/p16/previews/overview_XY.png)

### P16-T01 Y 系列定稿

2026-12-02 用户选定 Y「黑金观测站」。经本次授权，本地 P16 从 `7efc563` 快进到同伴提交 `fd373eb`。Y 的图标、两张海报及中枢、投影、映射、KNN 四张详情图移入 [selected/Y_station](art/p16/selected/Y_station/)，A–F 与 X 移入 [archive](art/p16/archive/)。分别核对 7、31 张 JPEG 的文件名、字节、尺寸与 SHA-256，38 张与同伴原稿逐一相同。[入选清单](art/p16/selected/MANIFEST.txt) · [归档清单](art/p16/archive/MANIFEST.txt)

对照来源清单里的四张 RC2 PNG 与已验签名 RC3 的 `fresh/{hub,projection,mapping,knn}.png`。中枢、映射、KNN 的文件摘要均相同。投影图的 1920×1080 原生画面中，64 个像素的 RGB 值有差异，两版均为八个样本、四个落点。详情图保留原始 RC2 模拟器标注。正式投稿前复核锁定版本及平台字段。[RC3 验证](#p16-t01-jdk-17-与-rc3)

### P16-T01 RC3 全流程与长测

12月2日从 `5ba48b5` 核对 RC3。两台独立的空白 PICO 6.2.1 模拟器使用本地签名包，客体为 PICO OS 6.2.0、Android 16 / API 36、arm64。APK 的 SHA-256 为 `a7c9f1ea3140606c15daacfe9b18c9bce3de779f69a888f41a0992c06f4e6bf7`，v3 证书指纹与 12 月 1 日记录相同，16 KiB 对齐通过。按构建依赖清单复核 95 个外部制品、66 条内嵌声明、一个原生库及 48 份源资产。

全流程首次执行时，三课累计成绩在冷启动后读回正确，脚本在 KNN 回顾第一页查找成绩时失败。原始 ROM 树显示正文有两页。脚本改为按当前窗口的公开分页按钮翻页，重新安装同一 RC3 复验。首次证据保存在 `p16-rc3/flow-first-page/`。

复跑在空白 AVD `Pico_Emulator_6_2` 完成。使用同一存档依序走完 23 步与 12 道核心题、1 道可选题，保留三张原生回顾图。K＝3、横轴尺度 0.50 时三票投 A。通过中枢退出确认后观察到产品声音停止、启动器恢复前台，再冷启动，设置页读回投影 10 步／5 题、映射 7 步／4 题、KNN 6 步／4 题，并续到 KNN 第 6 步。已恢复网络、移除测试安装。`p16-rc3/flow/verification.json` 的 SHA-256 为 `a5e2dbe5b9047c953272a4d5c601886eff1d15b858ff61701761cb53ee1fb70b`。

独立 AVD `DT_P16_RC3_Flow_Soak_1202` 断网运行 **1,808.392 秒、70 轮**。投影 24 轮、映射 23 轮、KNN 23 轮，每轮从中枢进入、在第 1／2 步间切换、打开对应数据或距离排序窗、关闭并返回。70 次采样的产品 PID 始终为 4874，PSS 为 159,545–171,465 KiB。冷启动后，三课均读回已浏览 2 步、通过 0 题，最近位置恢复到投影第 1 步。两项用例安装的 base.apk 与候选摘要相同，运行前后均无默认网络，结束后网络设置已还原、测试安装已移除。核对 Android 的崩溃／ANR 事件、lastanr 和冷启动前后两段产品进程日志，未发现产品崩溃、ANR 或仪器资源加载失败。

原始回执在本机 `app/build/reports/p16-rc3/`。`soak/verification.json` 的 SHA-256 为 `4b400840a4ae87f8bcc038c0907591816a208b8148f35657700ba14e364bb564`，逐轮 `soak/samples.jsonl` 为 `68e5e7e5cdddb96b120b1f0351d87b9a559ad10f14f64d5e0ce4f2e3cfba5504`。本轮两台临时 AVD 均已关闭并移除，原有 6.1、6.2 开发 AVD 保留。[复跑方法](technology_stack.md#p16-维护交接)

同一产品源码在 JDK 17 下用 `--offline --rerun-tasks :core:test :app:testDebugUnitTest` 重跑，JUnit XML 统计 core 60 项、app 137 项，零失败、错误、跳过。构建提示 SDK XML 版本差异及已有的 PCA 测试可空类型警告。Python 48 项全过。Y 入选 7 张与归档 31 张均通过素材校验。

团队确认本作在赛期内从零原创，过往无上架、PICO 收录或其他赛事获奖记录。已补齐作品介绍、RC3 版本与操作说明、入选素材和 AI 使用说明。主要模型由组长填写。12 月 2 日复核发布表单，多窗口属于本作可演示的能力，官方必选特性标签另列手柄、追踪等选项。[投稿文案](art/p16/submission_copy_draft.md) · [维护交接](technology_stack.md#p16-维护交接) · [发布表单](https://developer-cn.picoxr.com/document/distribute/upload-to-vibelab/)

## 下一步

上海调试时段落实后带 RC3 验佩戴、输入、可读性及帧时间，第二轮三课试用人选待定。Y 系列和投稿文案已备。组长还需核实主要模型及特性标签、锁定参赛源码与版本，办理 Vibe Lab 云打包及官网确认。若真机修订影响产品，按新源码重签复验并同步候选版本记录。
