# 开发历史

七文档原稿已固定在 `7b782a579045c2593c12ac014d5acc8a335c5ca9`，用 `git show 7b782a5:文件名` 逐字恢复。P11原稿 `2df1c248a2dc2de55edb86011315cb2a21c06318`，P10原稿 `661b25f`、同期main `580073a`。下文报告目录均相对于本机 `app/build/reports/`。

| 日期 | 结果与原始证据 |
| --- | --- |
| 11-09至11-15 | P01–P09和A00-T01／T03–T05完成立项、数学、原生两课、存储、档案、工具许可及Spatial契约验收。[阶段记录及早期七文档原件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L3-L24) |
| 11-16至11-19 | 同伴交接P10，选定黑金方向。17步、9题、离线声音、六窗与两图分列完成；A00-T06修复同名按钮，KNN排在P11后。仪器与石座通过九视点及模拟器回归。[美术与行为](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L14-L39) · [main整合](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/b76ff0568c7ecb2d504b2c0f71ad353cb383886f/history.md#L37-L41) |
| 11-23 | Blender重建控制台、黑石、底座、站体及课程仪器／入口。站体88,132三角形，后五件32,020三角形；九件模型可重导出，原生游标与样本详情联动。[建模、字体与原生视场](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L41-L79) |
| 11-23 | 审计207个文件、52项任务、包内资源和许可。P10的44项Python测试、main整合后的46项及P09／P10模拟器回归通过。[当日APK、截图与审计](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L16-L22) · [main回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/580073a3a662565da0dbefbb9600b1d4eee941b8/history.md#L24-L28) |
| 11-26 · P10铭牌 | 两课共用光圈／双轴牌，分别为2,758／2,036个三角形，各1图元、2张图。光圈文字内边距116dp，坐标牌高于板心1.18m。九视点、选样读数与六窗回归通过。[模型与原生视场](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L24-L30) |
| 11-26 · P10整合 | `0432673` 将七文档从117,880压至105,429字节，当时34项已验收、18项待办。main `ebb6fbe` 同时保留十一模型断言与同名按钮唯一匹配。P09、P10模拟器回归均恢复原存档、Wi-Fi及普通启动。[赛程、审计与合并回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/2df1c248a2dc2de55edb86011315cb2a21c06318/history.md#L18-L26) |

## P11 试用结项

11-26用户确认投影、映射首轮试用完成，无新增意见。P11-T01仅记定性反馈，未单独记录人数、构建／设备、用时、提示次数及前后测。P11-T02对照下列既有修订。

| 用户反馈 | 已交付的修订 |
| --- | --- |
| 底部按钮被裁切，开窗后板块重叠 | 中枢保留底部操作区，辅助窗正文可分页；开窗时两图向两侧让位。（`fe77547`、`8313b73`、`5b93144`） |
| 说明绕，图表和小标题难读 | 学习文案直接写操作与结果；图例区分原样本、重构、中心与残差，两轴分别显示读数。（`b38fe0c`、`e0ba7fb`、`661b25f`） |
| 背景、黑石及仪器需要更精致的黑金造型 | 用Blender重做站体、黑石、控制台及课程仪器，原生画面见[投影](media/p10-projection-instrument.png)和[映射](media/p10-mapping-instrument.png)。（`2dc3786`、`4a25dce`、`e0ba7fb`） |

沿用 `ebb6fbe` 的已验修订，无新增修复。独立KNN排入P12。

## 11-26 · P11七文档复核

当时212个跟踪文件、52个T项（36已验／16待办）、6组数据、17步、9题、2档案，DISTANCE仍为占位。核对所有任务、旧步骤和待办全文，订正固定探针、直接查看标记与测试包路径。离线构建成功，core／app／Python 57／133／46项通过，lint 0错／13警／1提示；Spatial静态9项零错警。11份模型重导出、19段音频及包内资源比对通过。每变体95个外部制品，66条内嵌声明对应两份全文。

沿用 `ebb6fbe` 程序与脚本，debug SHA-256 `8b453dc719c1ba60a8bdb20046b0bfe5c9400c161356ad01212ce94b372f0b96`。emulator-5554同包回执在 `p10-nameplates/{art,windows,spatial}/verification.json`、`dt-20261126-main/{p09,p10}/verification.json`。当轮获授权单独提交、整合main与全分支推送，整合前仅P11在main外。

## P12 近邻观测台

11-26至27，`phase/p12-extensions` 从 `d73d61b` 开发至 `fd094e8`。用户确定KNN与投影、映射并列，可选PCA分类反例延期。中枢三键同级，新增六步四题及六段同稿普通话旁白，合计23步13题。左右仪器分别显示加权坐标／邻居射线和原坐标／第K邻等距线。schema 4保留旧两课历史，新增KNN续学。测试覆盖排序、同距、零方差、范围、预测揭示、帮助和迁移。

debug SHA-256 `4e032cbd8302955111af6126300359d20be43ff1cd2402121059ebce75d8d744`。core／app／Python 60／136／46项通过。debug、未签名release、测试APK、lint（0错／13警／1提示）、Spatial静态（9项零错警）通过。两变体对齐源assets（11模型、25音频等），运行时依赖未增加。

首次AVD的Launcher被容器服务反复终止，保留存档和Wi-Fi，重启原AVD恢复。将「距离排序」限定为唯一可见按钮，缩短铭牌并显示信标名。emulator-5554最终回归79.536秒：K=1判A，K=3判B，横轴×0.5后三票归A；新点B2、A1、A3以2:1投A。四题独立通过，逐字还原存档，普通启动正常，crash缓冲为空，无新增产品ANR。见 `p12-knn-final/verification.json`、[三课中枢](media/p12-three-topics.png)与[尺度翻转](media/p12-knn-scale.png)。

## P13 离线与稳定性回归

从 `fd094e8` 在 `phase/p13-hardening` 用独立OS 6.2 AVD回归，保留原开发机进度。debug同P12，最终未签名release SHA-256 `3649e84eb8184680bf857c86d71a4f1cc47473d78cce304188c5ea27ed689106`。末次打包后重核两个变体45个源资源、23段旁白及发布Manifest；无INTERNET、禁备份，仅签名级内部权限。飞行模式、Wi-Fi关、无默认网络时首次安装，三课可选、无旧档。见 `p13-package-final/package.json`、`p13-offline-install/fresh-install.json`。

| 用例 | 设备结果与本机证据 |
| --- | --- |
| 三课离线 | 从映射开始，同档走完23步、12核心题及1可选题、零线索。验静音／减少动态、参数极值、停止／重置，观察不改记录；重开续映射，强停续KNN回顾。飞行模式下KNN旁白与环境声可同播。183.631秒，三课原图与报告在 `p13-flow/`。 |
| 存储与错误注入 | 独立探针验AtomicFile半写、并发设置、未知版本、v3迁移及KNN尺度损坏，比较其余课程并保留损坏原件。真实进度分别注入原件读取／备份写入错误，两次均回中枢，六个存档路径的字节或缺失状态及Wi-Fi均恢复。见 `p13-storage/storage.json`、`p13-preparation/fault-injection.json`。收齐档案、保护档退出、模型与音频见 `p13-{archive,art-audio}/verification.json`。 |
| 连续运行 | 断网1,808.39秒，58轮三课交替，PID始终5132。核其余进度、关窗、停用节点、唯一环境声实例及映射反复调参／复位。首末各三次中位数差为PSS +3,288 KiB、FD +2、线程 +7，20分钟至末段新增两条Binder线程。Views／ViewRootImpl／Activities均为51／6／2。无crash或新增产品ANR，原档、Wi-Fi、普通启动恢复。采样与内存原件见 `p13-soak/`。 |
| 空间与还原 | 正式中枢、投影8→4→8、映射8、KNN五信标。实选B2核读数，空间调横轴核落盘。P03临时原型32→128→32逐实例从三份ROM原树复核，各留规范化树，随后装回正式包。删除专用AVD，原开发机六个存档路径按原摘要／缺失状态复原，投影与映射显示继续，KNN显示开始。见 `p13-spatial/`、`p13-prototype/`、`p13-original-restored/verification.json`。 |

core／app／Python 60／136／48项通过，离线三包、lint（0错／13警／1提示）及Spatial静态（9项零错警）通过。P12、P13分别在固定分支提交。

## A00-T07 课程字号

11-27，从P13 `e2de5cd` 建 `issue/a00-t07`。用户反馈「同一个落点」正文偏小。正文23→30sp、行高34→40sp，按层级增大标题、按钮、图例和坐标。初版KNN长段整段翻页，遂把导航移到底部；逐步核实六个步骤首屏文字和铭牌格距、等距线、坐标。同模拟器／步骤／视角原图见 `a07-type-before/`、`a07-windows/` 和[新版局部](media/a07-projection-reading.png)。

debug SHA-256 `b5e2a68fffd97ab6ffc71c960e3d728a2cd1252fbfc3040e323118dd39077492`。debug／release、136项app与48项Python通过。lint 0错／13警／1提示，课程SpatialUI样式0错／6警。全源码另有P03原型11项既存硬编码颜色错误，前后清单一致。新版七窗回归169.852秒，KNN实操81.894秒，四题独立通过、强停可续。两轮均恢复原存档、Wi-Fi及普通启动。见 `a07-{windows,knn}/verification.json`。

## 11-27 · 七文档与全仓核对

以页首原稿提交为基线，逐个读取230个跟踪文件，核对源码、课程引用、媒体、构建配置、许可、历史回执及原计划。53个T项保留编号、状态及验收出处；43项已验、10项待办，待办步骤与验收全文逐项比对。订正旧字号、第四个控制页、KNN续学参数、资源数量及图标来源。用户授权依次提交七文档、合入main、同步全部分支。

离线构建debug／未签名release／测试APK，重跑core 60、app 136、Python 48项单测。lint 0错／13警／1提示，Spatial静态9项零错警。11份Blender源重导出与随包GLB逐字节相符。两变体各45个源资源与仓库一致，每变体95个外部制品的坐标及SHA-256和66条内嵌声明与包内告知相符。本次包审计debug摘要同A00-T07，未签名release SHA-256 `0bd9e27f74c69c73dcdeef7e65f55fcbacc61c0a4fab205eacb4c7715470ac84`。设备结果沿用各自同包报告，长测对应P13。

## P14 真机现场执行单

11-27，从 `e39a01b` 建立 `phase/p14-device-validation`。本机只列出模拟器；当日[官方预约接口](https://spaceprogram-cn.picoxr.com/api/booking)返回 `open=false`。设备、许可时段、刷新率和第二轮参与者尚待落实。模拟器画面可用于预演。

**带机材料。** 已校验并保存 P14 离线开发包 `app/build/outputs/p14/Dimensional-Traces-0.1.0-dev.apk`，源码基线 `e39a01b`，SHA-256 见上文 A00-T07。已有候选包时优先带同一版候选，并另记实际摘要、证书指纹和源码提交。记录设备型号、OS 构建、SDK、连接方式、刷新率、可用时段、输入设备与获准采集的指标。主机运行 `pico-cli device list --format json`，按真实设备 ID 安装并启动，命令见 README。首次安装选获准的空白测试设备／用户空间；同包名不同签名无法覆盖安装。在借用设备上保留原应用与数据。

| 现场顺序（建议用时） | 交给试用者的任务 | 观察者核对 |
| --- | --- | --- |
| 入场与读字（3分钟） | 坐姿进入中枢，打开投影「同一个落点」，读出提示，开关控制窗。 | 三课入口、黑石暗部、首屏字号、窗口深度、透明面、遮挡、实际命中与舒适度。 |
| 投影与PCA（4分钟） | 找到一对共享落点的样本，换平面，再只转动观察角。 | 能否区分原点、重构和残差；观察是否保留答案，手柄／手势与精确控件能否完成。 |
| 显式映射（4分钟） | 调抬升程度和分隔高度，使两圈分开，指认原空间的边界。 | 操作精度、二维与三维联动，停止／复位和跟踪暂失后的恢复。 |
| 距离与KNN（4分钟） | 原尺度把K由1改3，再把横轴调到0.5；先猜新点，再解释哪几票决定结果。 | 是否能独立找到近邻与票数、读清等距线；原点预测 A→B→A，新点 B2、A1、A3 投 A。 |
| 设置与恢复（3分钟） | 切换静音、减少动态，返回中枢再续学；正常退出、重开后再次续学。 | 与退出前的课、步、参数、已答题对照。保存报错先重试；未知版本保全原档，不清数据。 |
| 性能与收尾（视时段） | 在中枢、三课调参及切窗时采样，最后恢复原声音／动态与网络状态。 | 记实际刷新率、采集方式、场景、时长、帧时间和掉帧；可得时附原始采样。系统未暴露的指标留空，记录不能判断的项目。 |

第二轮用同一APK。记录匿名编号、实际包摘要、任务、是否独立完成、卡点／原话、所用帮助、操作或舒适度问题、复测结果及未测原因。先让试用者独立操作，之后再给提示；不适即停止。分别记录学习理解与视觉／操作反馈，首轮的裁切、遮挡、图例问题及新增KNN都要覆盖。发现阻断项后在对应版本修正并复测，再决定候选内容冻结。此表为待执行脚本。

## P15 本地发布候选 RC1

11-27。P14 准备提交为 `e52129f`。从此提交建立 `phase/p15-release-candidate`。用户选用独立本地候选签名。以 `git archive` 导出产品源码提交 `d63bb1ea09722879ffa3b82cdb31a590219c8dbf`，在空目录用离线 Gradle 禁用构建缓存，52 个任务实际执行，随后签名此次构建。后续修改限验收脚本、说明及效果图。

| RC1 产物 | 已核对的值 |
| --- | --- |
| 文件与版本 | `app/build/outputs/p15/Dimensional-Traces-0.1.0-rc1.apk`，35,465,691 字节，`com.lcy.spatiallearning`，versionCode 2，min／target API 35，arm64-v8a。 |
| 签名 APK SHA-256 | `c1e3e02dba30e8701168e4d035f605fb9834b6700756f6186f5a23a1e770530f`。安装后由 Package Manager 定位的 base.apk 摘要相同。 |
| 签名前 APK SHA-256 | `c8a9b722c9fe4128a8f6e9cb9a5a9e74bd8a12e8a8044146993809f71caa9012`。 |
| 公共签名证书 SHA-256 | `967c4da9eb3ed08cc701ef879b0823535e2eddab810fcd1dea5763029636586a`。RSA 3072、APK Signature Scheme v3 验证通过，APK 通过 `zipalign -c -P 16 4` 检查。 |

releaseRuntimeClasspath 严格锁定 129 个模块版本（含平台元数据）。重新解析的 95 个唯一外部制品与包内清单逐一比 SHA-256，66 条原始声明对应两份全文。唯一 ARM64 原生库与 AndroidX Graphics Path 1.0.1 的 AAR 成员逐字节相同。46 个源资源与签名包逐件相同，另有两份构建器生成的 baseline profile。包内提供原创资源表、第三方清单和许可。发布 Manifest 只申请应用内部签名级权限，禁用备份，应用不可调试。验证器能拒绝额外资产和缺失制品。

专用 PICO OS 6.2 模拟器（系统构建 6.2.0、Android 16／API 36）飞行模式、Wi-Fi 关闭且无默认网络时首装。三课均从「开始探索」进入。投影查看「同一个落点」和数据窗，映射调 t=1 后符合目标 8/8，KNN 从 K=1 改到 3，再把横轴尺度改到 0.50，预测 A→B→A。强停重开后续到第 4 步，保留三票投 A 与已通过的一道自检，三门课程卡均显示「继续探索」。第一次验收在设置第一页查找学习记录失败；按实际窗口翻至第二页，在空白安装上完整复跑通过。四张 1920×1080 原生视场见 [README](README.md)。测试恢复飞行模式与 Wi-Fi 后，关闭并清理此次专用 AVD；原开发模拟器继续运行。

core／app／Python 测试 60／136／48 项通过。debug、release、androidTest 构建通过，lint 为 0 错／13 警／1 提示，Spatial 静态核查为 0 错／0 警。两变体资源回归覆盖 46 个源资源、23 段旁白。包、签名、Manifest 和断网复跑回执在 `app/build/reports/p15-rc1/{package.json,signature.txt,manifest.xml,device-final/verification.json}`。此前 30 分钟长测属于 P13。P14 的头显操作、性能与第二轮试用待实测，若导致改包，按新版本重签并复验。

## P16 作品提交说明核对

2026-11-27，从 P15 的 `b0c3fa7` 建立 `phase/p16-submission`。阅读 PICO 开发者 11 月 26 日 20:14 发布的提交说明，打开官网「提交作品」空白表单，并交叉核对正式规则 PDF、赛程及预约接口。此次仅核对文档，RC1 的状态仍是本地签名候选，平台作品与官网回执待取得。[微信原文](https://mp.weixin.qq.com/s/nd1ZRdwUVR_mZbsrjt6V2A) · [赛事官网](https://spaceprogram-cn.picoxr.com/) · [规则 PDF](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf)

| 核对事项 | 对本项目的影响 |
| --- | --- |
| 赛程图 | 推送赛程图的个别英文星期与 2026 年日历不符，例如图中把 12 月 19 日标为周五。规则 PDF 和官网均写明 2026 年 12 月 19 日 09:00，北京时间，对应周六。计划按此时间排期。 |
| 首次投稿 | 每队 1–4 人，组长报名并代表团队提交。先在 Vibe Lab 用网页或官方推荐的 CLI 上传，作品描述以 `【PICO Space Program 参赛作品】` 开头。官网确认表四项均为必填，即报名手机号、作品名、GitHub 链接及 Vibe Lab 上传状态。 |
| 判定评审版本 | 12 月 19 日 09:00（北京时间）锁定。已确认的同一作品可直接在 Vibe Lab 原条目更新，多作品分开确认。重名或 GitHub 地址重复会覆盖旧提交。正式规则要求安装包对应 Commit ID，私有仓库按官方指引配置 Deploy Key，建议限定到该仓库并只读。 |
| 交付缺口 | RC1 已有本地签名包、操作说明及中枢和三课原图。四张原图实测为 1920×1080，平台详情图规定 2560×1440。最终图标、宽幅与方形海报、详情图、版本差异与可读取的参赛提交由 P16-T01 核对。 |
| 资格与交稿自评 | 赛事鼓励赛期原创。已有作品可说明赛期内重大空间化升级；曾在其他赛事获奖的同一版本不予评选，迭代版本按正式规则提供前后差异供审核。推送列六个评分维度，与规则表的六行权重一致，开源是加分因素，正式规则允许私有仓库。 |
| 真机渠道 | 线下调试涉及北京、上海、广州，开放时间待公告。当日预约接口仍返回 `open=false`。P14 的兼容设备、可用时段、佩戴及输入验收继续待办。[预约接口](https://spaceprogram-cn.picoxr.com/api/booking) |

### P16-T01 六套参赛美术候选

2026-12-01，按用户要求将 A–F 六套候选纳入本地 `phase/p16-submission` 分支。每套含图标、两种海报和一张详情图。入库时逐张解码，与原候选比对字节、SHA-256、JPEG 格式、尺寸和体积，24/24 通过，最大 1,099,091 字节。B、D、E、F 使用 RC1 模拟器截图，D 使用与 RC1 启动矢量一致的图标。原始截图复用 `media/` 文件；P16-T01 的最终选稿与投稿仍待办理。[六套总览](art/p16/previews/overview.png) · [成品清单](art/p16/candidates/MANIFEST.txt) · [素材来源](art/p16/source/SOURCES.sha256)

在临时目录从仓库内的脚本、无损图标与四张 RC1 原图重跑六套生成器，24 张输出通过规格校验，清单和三张预览均可生成。本机用思源字体，D–F 的 12 张与入库原件逐字节相同。A–C 保留使用 Noto CJK 排版的原件。

## 下一步

P14 待免费兼容头显与可用时段，带同一 RC1 按现场执行单验佩戴、输入、可读性和帧时间，再做第二轮试用。等待期间推进 P16-T01 的最终素材、版本说明和评审可读的提交。A00-T02 待线下参赛与费用决定。
