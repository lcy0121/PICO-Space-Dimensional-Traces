# 开发历史

本轮七文档原稿固定在 `96012419623c97d6bffa776939f92cc10e9dc1a3`，可用 `git show 9601241:文件名` 逐字还原。上一轮 `7b782a579045c2593c12ac014d5acc8a335c5ca9`；P11 `2df1c248a2dc2de55edb86011315cb2a21c06318`；P10 `661b25f`、同期main `580073a`。设备报告路径默认相对本机 `app/build/reports/`。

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
| 三课离线 | 从映射开始，同档走完23步、12核心题及1可选题、零线索。验静音／减少动态、参数极值、停止／重置，观察不改记录；重开续映射，强停续KNN回顾。飞行模式下KNN旁白与环境声可同播。183.631秒，三课原图与报告在 `p13-flow/`。 |
| 存储与错误注入 | 探针验半写、并发、未知版本、v3迁移、KNN尺度损坏与原件保存。读取／备份失败均回中枢，六条存档路径及Wi-Fi还原。见 `p13-storage/storage.json`、`p13-preparation/fault-injection.json`。档案、模型、音频见 `p13-{archive,art-audio}/verification.json`，保护档退出见P09回执。 |
| 连续运行 | 断网1,808.39秒，58轮三课交替，PID始终5132。核其余进度、关窗、停用节点、唯一环境声实例及映射反复调参／复位。首末各三次中位数差为PSS +3,288 KiB、FD +2、线程 +7，20分钟至末段新增两条Binder线程。Views／ViewRootImpl／Activities均为51／6／2。无crash或新增产品ANR，原档、Wi-Fi、普通启动恢复。采样与内存原件见 `p13-soak/`。 |
| 空间与还原 | 正式中枢、投影8→4→8、映射8、KNN五信标。实选B2核读数，空间调横轴核落盘。P03临时原型32→128→32逐实例从三份ROM原树复核，各留规范化树，随后装回正式包。删除专用AVD，原开发机六个存档路径按原摘要／缺失状态复原，投影与映射显示继续，KNN显示开始。见 `p13-spatial/`、`p13-prototype/`、`p13-original-restored/verification.json`。 |

core／app／Python 60／136／48项通过，离线三包、lint（0错／13警／1提示）及Spatial静态（9项零错警）通过。P12、P13分别在固定分支提交。

## A00-T07 课程字号

11-27，从P13 `e2de5cd` 建 `issue/a00-t07`。用户反馈「同一个落点」正文偏小。正文23→30sp、行高34→40sp，按层级增大标题、按钮、图例和坐标。初版KNN长段整段翻页，遂把导航移到底部；逐步核实六个步骤首屏文字和铭牌格距、等距线、坐标。同模拟器／步骤／视角原图见 `a07-type-before/`、`a07-windows/` 和[新版局部](media/a07-projection-reading.png)。

debug SHA-256 `b5e2a68fffd97ab6ffc71c960e3d728a2cd1252fbfc3040e323118dd39077492`。debug／release、136项app与48项Python通过。lint 0错／13警／1提示，课程SpatialUI样式0错／6警。全源码另有P03原型11项既存硬编码颜色错误，前后清单一致。新版七窗回归169.852秒，KNN实操81.894秒，四题独立通过、强停可续。两轮均恢复原存档、Wi-Fi及普通启动。见 `a07-{windows,knn}/verification.json`。

## 11-27 · 七文档与全仓核对

以 `7b782a5` 保全原文，遍历当时230个文件。53个T项保持43已验／10待办，订正字号、控件页、KNN续学、资源数及图标归属。重跑单测60／136／48、三包、lint和Spatial静态，11个GLB重导相符。每变体45个源资源、95个外部制品、66条声明通过。随后七文档提交 `e39a01b` 成为该轮main及A00-T07分支头。[旧包摘要、范围及授权](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L59-L63)

## P14 真机现场执行单

11-27，从 `e39a01b` 建立 `phase/p14-device-validation`。本机只列出模拟器；当日[官方预约接口](https://spaceprogram-cn.picoxr.com/api/booking)返回 `open=false`。设备、许可时段、刷新率和第二轮参与者尚待落实。模拟器画面可用于预演。

**带机材料。** P14备份开发包为 `app/build/outputs/p14/Dimensional-Traces-0.1.0-dev.apk`（源码基线 `e39a01b`，SHA-256同A00-T07）。现场优先用下节签名RC1，记实际包摘要、证书指纹、源码提交、机型、OS／SDK、连接、刷新率、时段、输入与获准指标。按[安装说明](README.md)用 `pico-cli device list --format json` 确认设备。首次安装选获准的空白环境，同包名异签名无法覆盖，保留借用设备原应用及存档。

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

严格锁定129个release模块（含平台元数据）。95个唯一外部制品、66条声明／两份全文、AndroidX Graphics Path 1.0.1的ARM64库及46个源资源逐件匹配，另有两份生成的baseline profile。包内含资源表、清单及许可。Manifest仅申请内部签名级权限、禁备份、不可调试。注入额外资源或删去制品记录均被拒绝。

专用模拟器PICO OS 6.2.0（Android 16／API 36）开飞行模式、关Wi-Fi、无默认网络时首装。三课从首次入口进入：投影看共享落点和数据窗，映射t=1时8/8，KNN改K及横轴尺度实现A→B→A。强停续第4步、保留三票投A与一道已过自检，三课均可继续。首次脚本在设置首页找记录失败，改翻第二页后空白首装全程通过。四张1920×1080原图见[README](README.md)。还原网络并清理专用AVD，保留原开发模拟器。

core／app／Python 60／136／48通过，构建debug、release、androidTest；lint 0错／13警／1提示，Spatial静态0错警。两变体各46个源资源、23段旁白。见 `p15-rc1/{package.json,signature.txt,manifest.xml,device-final/verification.json}`。30分钟长测属P13，头显及二轮试用留P14，若改包须重签复验。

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

以页首提交保全原稿，遍历当前238个跟踪文件。按课程数据、源码、Gradle与产物核实三课、窗口、运行时及许可；比对53个T项及6个待办的完整步骤与验收。重跑core／app／Python 60／136／48项及三包构建，lint 0错／13警／1提示，Spatial静态9项零错警。11件Blender重导与随包GLB逐字节相符，签名RC1与P15安装回执摘要相同。设备实测沿用各版本原报告。用户授权顺序为本地提交、合入main、推送各分支。

## A00-T08 三课实验的视听反馈

11-29从整合RC1的 `4967e31` 建 `issue/a00-t08`。在P10仪器与P12近邻课上，取PixelFX的开角框和Elemental Sandbox按顺序显现路径的做法，直接用Spatial SDK几何绘制。三课均在右板标出所查坐标；左侧用残差、抬升量杆和近邻连线分别解释实验。KNN右板保留原坐标，短线标参与投票的信标。尺度题固定查询点和K，与尺度1的邻居直接对照。首次模拟器检查发现替换名单落在读数第二页，调整到票数下方后重新取证。[项目推送](https://mp.weixin.qq.com/s/laNhGy_pKe-3kGtBA6aLuA) · [素材来源及许可](THIRD_PARTY_NOTICES.md)

Earshot固定在 `7a7f7c5`，用种子7分别生成切步、答对和需复查三种声音。三段AAC分别解码检查无削波，重新生成后逐字节相同。开发版预设减少动态；打开动效时仅沿实际计算出的非零线段播放，投影重构、映射高度与KNN票数可全程静态阅读。

开发包 `0.1.1-dev`（versionCode 3）SHA-256 为 `fde6bda422ed39f7b7f5705c060cf03b0542b92a9fec3e5f250c0be56d9ecddf`，未签名的 `0.1.1-preview` 为 `be67ab8aa850809ec30c39f9039c18cbbababb5f3c699c58ad8fd27d93b73b79`。两包各含48份源资产、23步旁白，release许可复核95个外部制品、66条内嵌声明与1个原生库。core、app、Python 分别通过60、137、48项测试，lint 0错／13警／1提示，Spatial静态9项零错警。包检查见 `a08-final-package/package.json`。

在PICO OS 6.2模拟器关闭Wi-Fi复验三课。静态投影能读共享落点，启用动效后日志可见残差和抬升两条轨迹均完成。映射 t＝1 时所查样本抬升1.000、8/8符合目标。KNN同一查询点、K＝3，横轴尺度从1改为0.5后由B占2票变为A占3票，原坐标板上A2、A3替换B1、B2。初始题与迁移题提交前隐藏反馈，静音并恢复减少动态后切步及重启均保留盲测。逐进程核实三种提示音和三类轨迹，脚本临时开启并恢复轨迹日志级别。78.873秒通过，原档、Wi-Fi、普通启动恢复，未出现新增产品ANR或崩溃。见 `a08-instruments/verification.json`、`feedback.log`。[投影](media/a08-projection.png) · [映射](media/a08-mapping.png) · [KNN原尺度](media/a08-knn-unit.png) · [KNN半尺度](media/a08-knn-half.png)

同一APK另跑两套既有回归。KNN六步、四道题独立通过，覆盖排序、A→B→A两次翻转、语音、改尺度后的续学和新查询点（80.328秒）。三课同档断网共走23步，完成12道主线自检与1道可选题，重启回到KNN回顾（207.643秒）。两套均恢复原存档、Wi-Fi及普通启动，无新增ANR或崩溃。回执分别在 `a08-knn-full/verification.json`、`a08-offline-three/verification.json`。

## 下一步

先推进 P16-T01 的最终素材、版本说明和评审可读的提交。RC1 是目前已签名的试用候选；若选用含 A00-T08 的版本，按选定源码重签并复验，现场安装包与投稿素材对应同一版。上海调试时段落实后按现场执行单验佩戴、输入、可读性和帧时间。第二轮人选确定后安排三课试用。
