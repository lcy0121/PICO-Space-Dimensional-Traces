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

## 下一步

P14待免费兼容头显，验佩戴、手势／手柄、可读性和帧时间，再做第二轮试用。等待期间可准备P15-T01。A00-T02待线下参赛与费用决定。
