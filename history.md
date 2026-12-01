# 开发历史

七文档原稿按提交固定，本轮 `b703215c2883632cc820b64b531792afc0fc2fed`，上一轮 `c2db537`，用 `git show 提交:文件名` 逐字还原。此前依次为 `9601241`、`7b782a5`、`2df1c24`、`661b25f`（同期main `580073a`）。设备报告默认相对 `app/build/reports/`。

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

**带机材料。** P14备份开发包为 `app/build/outputs/p14/Dimensional-Traces-0.1.0-dev.apk`（源码基线 `e39a01b`，SHA-256同A00-T07）。现场优先用已签名的RC2，记实际包摘要、证书指纹、源码提交、机型、OS／SDK、连接、刷新率、时段、输入与获准指标。按[安装说明](README.md)用 `pico-cli device list --format json` 确认设备。首次安装选获准的空白环境，同包名异签名无法覆盖，保留借用设备原应用及存档。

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

11-27从 `b0c3fa7` 建 `phase/p16-submission`。核对11-26 20:14推送、空白确认表、规则PDF、赛程和预约接口。RC1仅本地签名，平台及官网回执待取得。[推送](https://mp.weixin.qq.com/s/nd1ZRdwUVR_mZbsrjt6V2A) · [官网](https://spaceprogram-cn.picoxr.com/) · [规则](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf)

| 核对事项 | 对本项目的影响 |
| --- | --- |
| 赛程图 | 推送赛程图的个别英文星期与 2026 年日历不符，例如图中把 12 月 19 日标为周五。规则 PDF 和官网均写明 2026 年 12 月 19 日 09:00，北京时间，对应周六。计划按此时间排期。 |
| 首次投稿 | 每队 1–4 人，组长报名并代表团队提交。先在 Vibe Lab 用网页或官方推荐的 CLI 上传，作品描述以 `【PICO Space Program 参赛作品】` 开头。官网确认表四项均为必填，即报名手机号、作品名、GitHub 链接及 Vibe Lab 上传状态。 |
| 判定评审版本 | 12 月 19 日 09:00（北京时间）锁定。已确认的同一作品可直接在 Vibe Lab 原条目更新，多作品分开确认。重名或 GitHub 地址重复会覆盖旧提交。正式规则要求安装包对应 Commit ID，私有仓库按官方指引配置 Deploy Key，建议限定到该仓库并只读。 |
| 交付缺口 | RC1 已有本地签名包、操作说明及中枢和三课原图。四张原图实测为 1920×1080，平台详情图规定 2560×1440。最终图标、宽幅与方形海报、详情图、版本差异与可读取的参赛提交由 P16-T01 核对。 |
| 资格与交稿自评 | 赛事鼓励赛期原创。已有作品可说明赛期内重大空间化升级；曾在其他赛事获奖的同一版本不予评选，迭代版本按正式规则提供前后差异供审核。推送列六个评分维度，与规则表的六行权重一致，开源是加分因素，正式规则允许私有仓库。 |
| 真机渠道 | 线下调试涉及北京、上海、广州，开放时间待公告。当日预约接口仍返回 `open=false`。P14 的兼容设备、可用时段、佩戴及输入验收继续待办。[预约接口](https://spaceprogram-cn.picoxr.com/api/booking) |

## A00-T02 线下参赛决定

11-27从 `21f4d3e` 建 `issue/a00-t02`。用户确认若入围即赴京参赛，决赛差旅不设预算上限，开发资源维持零新增预算。已同步P16并关闭P01-T03发现的A00-T02。上海工区为调试首选，时段、二轮人选待定。

## 11-27 · RC1 后七文档审计

以 `9601241` 保全原稿，遍历当时238个跟踪文件。按课程数据、源码、Gradle与产物核实三课、窗口、运行时及许可；比对53个T项及6个待办的完整步骤与验收。重跑core／app／Python 60／136／48项及三包构建，lint 0错／13警／1提示，Spatial静态9项零错警。11件Blender重导与随包GLB逐字节相符，签名RC1与P15安装回执摘要相同。设备实测沿用各版本原报告。用户授权顺序为本地提交、合入main、推送各分支。

## A00-T08 三课实验的视听反馈

11-29从RC1累计提交 `4967e31` 建 `issue/a00-t08`，产品提交 `c2db537`。三课采用原生开角定位和一次性计算轨迹，分别显示残差、抬升与按距离排序的投票。KNN首次验收发现替换名单在第二页，移到票数下方。默认减少动态，盲测提交前隐藏邻域，静音保留读数。Earshot `7a7f7c5` 以种子7生成切步、答对、复查提示音；解码无削波，复生成品逐字节一致。[项目推送](https://mp.weixin.qq.com/s/laNhGy_pKe-3kGtBA6aLuA) · [资源许可](THIRD_PARTY_NOTICES.md)

开发包 SHA-256 `fde6bda422ed39f7b7f5705c060cf03b0542b92a9fec3e5f250c0be56d9ecddf`，未签名预览 `be67ab8aa850809ec30c39f9039c18cbbababb5f3c699c58ad8fd27d93b73b79`。两包48份源资产、23段旁白，95个外部制品、66条内嵌声明、1个原生库。core／app／Python 60／137／48项通过，lint 0错／13警／1提示，Spatial静态9项零错警。见 `a08-final-package/package.json`。

6.2模拟器三套断网回归均还原原档、Wi-Fi、普通启动且无新增ANR／崩溃。视听回归78.873秒，验证映射 t＝1时高度1.000、8/8符合目标；K＝3时尺度1→0.5，A2、A3替换B1、B2，B占2票变A占3票。日志核三类轨迹与提示音，验静音、减少动态及重启盲测。KNN六步四题独立回归80.328秒；三课同档23步、12主线＋1可选题、重启续KNN回顾207.643秒。报告在 `a08-{instruments,knn-full,offline-three}/verification.json`，轨迹在 `a08-instruments/feedback.log`。[四张原图](README.md#开发版构建与运行) · [完整条件、过程与证据](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L104-L114)

11-29首轮七文档审计以 `c2db537` 保全原稿，逐件核对247个跟踪文件、54个T项（48已验／6待办）、模拟器回执、两种运行时及候选签名。首轮审计提交 `7733964`。

## P15 本地发布候选 RC2

11-29按用户授权在既有P15分支执行 `git merge --ff-only issue/a00-t08`，从 `b0c3fa7` 快进到第一轮审计 `7733964`。从产品提交 `22b0fa6f74355b18a8357ec386a830cd84e13e58` 的 Git 归档离线构建，禁构建缓存，52个任务全部执行。版本 `0.1.1-rc2`，versionCode 3，包名、API、ABI和独立候选证书同RC1。该版纳入A00-T08三课视听改进。

签名成品 `app/build/outputs/p15/Dimensional-Traces-0.1.1-rc2.apk`，35,469,940字节；SHA-256 `d987f8d2446c3ad23d47ad70512e6590dd837b0b2a0a7ec0a7fcad429902031e`，签名前 `9f4a822265c0d14e6bb73ab2344ec3e49f3a6b9bffa455df5d3bcac700443d2f`。已核v3签名及同一RSA 3072证书、16KiB对齐、禁备份、不可调试与内部签名权限。核95个运行时制品、66条声明／两份全文、唯一ARM64库及48份源资产。[安装及原图](README.md) · [许可](THIRD_PARTY_NOTICES.md)

PICO OS 6.2.0（模拟器6.2.1、Android 16／API 36、arm64）飞行模式、无默认网络下跑两套独立试验。空白首装以系统 base.apk 摘要核同一签名成品，依次检查中枢、投影共享落点、映射高度1.000与8/8、KNN在尺度0.5时A2、A3替换B1、B2及强停续学；四张1920×1080原图随README。另从空白安装已验RC1，三课各留下2／2／4步和0／0／1题成绩，直接覆盖为RC2。更新后保留KNN第4步、K＝3与尺度0.5、原票数和三课进度，新版邻居替换文字可见。两次均还原网络，安装包摘要与本机一致。回执见 `p15-rc2/{package.json,signature.txt,manifest.xml,fresh/verification.json,upgrade/verification.json}`。RC1原包保留。

第二轮七文档审计固定以上验收版原文，遍历251个跟踪文件，逐项核对54个任务、6个待办全文、两套APK的安装摘要、升级回执与四张RC2原图。用户授权本地提交后将所有分支合入main、原子推送全部分支至origin。

## P16-T01 云打包自查

12月1日按用户授权在 `phase/p16-submission` 执行一次 `git merge --ff-only main`，从 `21f4d3e` 快进到 `5e700f5`。用户提供的赛事群答复确认了 Unity 的编辑器要求。两份官方指南区分 Android Spatial 和 Unity 两条云打包路线。Unity 要提交本地导出的 Android Gradle 工程，编辑器要求 Unity 6（6000.x）及以上，使用 6000.0 时至少为 6000.0.38f1。本项目按 Android Spatial（Kotlin）核对。[技术栈要求](https://developer-cn.picoxr.com/document/distribute/pico-vibelab-requirements/) · [大陆发布指南](https://developer-cn.picoxr.com/document/distribute/upload-to-vibelab/)

| 核对项 | RC2 的实测结果或待办 |
| --- | --- |
| 提交源码 | 核验产品提交 `22b0fa6f74355b18a8357ec386a830cd84e13e58`。Gradle 工程在仓库根，唯一 Application 模块为 `:app`，`:core` 为 Kotlin/JVM 库。两个启动脚本、Wrapper JAR 和配置均已入 Git，源码归档无 `local.properties`、签名库或 APK。包名为 `com.lcy.spatiallearning`，平台占用情况待实际提交核实。 |
| RC2 工具链阻断 | Gradle 8.13、AGP 8.13.2、compile／target／min SDK 35 及 Java／Kotlin 字节码目标 11 符合要求。云端 JDK 为 17，工程 toolchain 上限亦为 17。RC2 的 `core/build.gradle.kts` 第 4 行固定为 21，后续在 RC3 完成 JDK 17 本机复验。 |
| 依赖与签名 | Gradle 配置使用 Google、Maven Central、Plugin Portal 与 PICO 公开 Volcengine 仓库。构建脚本无本机 Maven、私有凭据、固定 Java 安装路径、Node 或 Spatial Editor 构建步骤，无 release 签名配置。无自编 C/C++，成品仅含一个预编译 ARM64 库。 |
| 干净复建 | 从该产品提交导出独立源码，使用本机 OpenJDK 21.0.13.1 和已缓存依赖，从根执行 `./gradlew --offline --no-build-cache assembleRelease`。51 个任务执行成功，只生成一个未签名 release APK，逐字节比对与 P15 干净归档的签名前原件一致（SHA-256 `9f4a822265c0d14e6bb73ab2344ec3e49f3a6b9bffa455df5d3bcac700443d2f`）。 |
| 本地试用包 | 复核已签名 RC2 的 SHA-256、v3 签名、16 KiB ZIP 对齐、Manifest、95 个外部制品、66 条声明及 48 份源资产。既有模拟器首装和 RC1 升级回执的已安装 APK 摘要均与成品一致。Vibe Lab 根据仓库地址和完整 40 位 Commit ID 拉源码并统一签名，不接受直接上传此 APK。[成品与回执](#p15-本地发布候选-rc2) |
| 素材差异 | 平台通用指南列图标选填、宽幅海报必填、详情截图 1–7 张。赛事规则另列图标和方形海报，参赛按两者备齐。检查当前仓库的 24 张 PNG，无 2560×1440 详情图，也无已跟踪的 JPG/JPEG 图标或海报。RC2 中枢、投影、映射、KNN 四张原图均为 1920×1080，每张小于 5 MB。[赛事规则](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf) · [P16-T01 素材清单](plan.md) |

## P16-T01 JDK 17 与 RC3

12月1日在 P16 固定分支用 Homebrew OpenJDK 17.0.21.1（arm64）复现 RC2 的阻断。关闭 Gradle 工具链自动检测和下载后，旧版 `:core:compileKotlin` 因找不到 JDK 21 失败。移除 core 对 21 的固定要求，沿用 app、core 的 Java／Kotlin 11 编译目标。产品提交 `cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec` 同时将本地候选升至 `0.1.1-rc3`（versionCode 4）。[构建配置](core/build.gradle.kts) · [安装方法](README.md#安装本地试用版-rc3)

| 验证 | 证据 |
| --- | --- |
| 干净源码 | 从同一 Git 提交独立导出两份工程，均无 `local.properties`、工程缓存及构建产物。Gradle 8.13 离线使用已缓存的锁定依赖，禁用构建缓存，工具链清单仅见 JDK 17，Kotlin 在同一进程编译。首次从根运行 `assembleRelease` 并导出依赖清单；第二份单跑 `assembleRelease`，51 个任务全部执行。两份未签名 release APK 的 SHA-256 均为 `4c54e844908380b6a7c4ba53115f6ca79e1ee1f211b3c0e70a28734597292aed`。 |
| 测试 | core 60 项，app 的 debug、release 各 137 项，Python 48 项均通过。开发包和测试包构建成功。Android lint 为 0 错误、13 警告、1 提示，Spatial 静态核查 9 项零错警。实读 app 294 个和 core 46 个产品 class 文件，版本均为 55（Java 11）。另以原有 JDK 21 独立复验 core 60 项，release APK 签名前摘要与 JDK 17 一致。 |
| 签名与包内容 | 签名 RC3 为 35,469,940 字节，SHA-256 `a7c9f1ea3140606c15daacfe9b18c9bce3de779f69a888f41a0992c06f4e6bf7`。v3 签名与 RC2 同证书，ZIP 通过 16 KiB 对齐检查。复核包名、SDK 35、禁调试／备份和内部签名权限，逐件核验 95 个依赖制品、66 条声明、两份许可全文、一个 ARM64 库及 48 份源资产。与 RC2 比较，524 个 ZIP 条目名称一致，内容差异限于 Manifest 和三个签名条目，全部 DEX 和课程资源字节相同。 |
| 断网首装与升级 | PICO 模拟器 6.2.1、客体 OS 6.2.0／API 36、arm64。RC3 首装走通中枢、投影共享落点、映射高度 1.000 与 8/8、KNN 在 K＝3 时缩放横轴由 B 翻为 A，强停后可续学。独立从 RC2 建档再覆盖 RC3，三课保留 2／2／4 步和 0／0／1 道已通过自检，KNN 续在第 4 步，仍为 A 类 3 票。两轮均核对已安装 base.apk 的 SHA-256，结束后还原网络。 |

本地明细在 `p16-rc3/` 下的 `package.json`、`build-verification.json`、`signature.txt`、`manifest.xml`、构建日志和 `fresh/verification.json`、`upgrade/verification.json`。P14 使用签名 RC3 进行头显验证，平台云端构建及审核回执归 P16-T02。

## 下一步

上海调试时段落实后带 RC3 验佩戴、输入、可读性及帧时间，再按已确认人选安排第二轮三课试用。提交素材由同伴准备。若真机修订影响产品，须按新源码重签复验并同步候选版本记录。
