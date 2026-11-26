# 开发历史

P11结项七文档原稿固定于 `2df1c248a2dc2de55edb86011315cb2a21c06318`，用 `git show 2df1c24:文件名` 逐字恢复。此前P10原稿 `661b25f`，同期main为 `580073a`。下表链接保留各次验收细节、旧稿和官方答复。

| 日期 | 结果与原始证据 |
| --- | --- |
| 11-09至11-15 | P01–P09和A00-T01／T03–T05完成立项、数学、原生两课、存储、档案、工具许可及Spatial契约验收。[阶段记录及早期七文档原件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L3-L24) |
| 11-16至11-19 | 同伴交接P10，选定黑金方向。17步、9题、离线声音、六窗与两图分列完成；A00-T06修复同名按钮，KNN排在P11后。仪器与石座通过九视点及模拟器回归。[美术与行为](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L14-L39) · [main整合](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/b76ff0568c7ecb2d504b2c0f71ad353cb383886f/history.md#L37-L41) |
| 11-23 | Blender重建控制台、黑石、底座、站体及课程仪器／入口。站体88,132三角形，后五件32,020三角形；九件模型可重导出，原生游标与样本详情联动。[建模、字体与原生视场](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L41-L79) |
| 11-23 | 审计207个文件、52项任务、包内资源和许可。P10的44项Python测试、main整合后的46项及P09／P10模拟器回归通过。[当日APK、截图与审计](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L16-L22) · [main回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/580073a3a662565da0dbefbb9600b1d4eee941b8/history.md#L24-L28) |
| 11-26 · P10铭牌 | 两课共用光圈／双轴牌，分别为2,758／2,036个三角形，各1图元、2张图。光圈文字内边距116dp，坐标牌高于板心1.18m。九视点、选样读数与六窗回归通过。[模型与原生视场](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L24-L30) |
| 11-26 · P10整合 | `0432673` 将七文档从117,880压至105,429字节，当时34项已验收、18项待办。main `ebb6fbe` 同时保留十一模型断言与同名按钮唯一匹配。P09、P10模拟器回归均恢复原存档、Wi-Fi及普通启动。[赛程、审计与合并回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/2df1c248a2dc2de55edb86011315cb2a21c06318/history.md#L18-L26) |

## P11 试用结项

2026-11-26，用户确认首轮试用完成，无新增意见，P11-T01据此记录定性反馈。人数、个人构建与设备、用时、提示次数及前后测成绩未单独记录。

P11-T02将开发期间的反馈逐项对照已交付的修订。

| 用户反馈 | 已交付的修订 |
| --- | --- |
| 底部按钮被裁切，开窗后板块重叠 | 中枢保留底部操作区，辅助窗正文可分页；开窗时两图向两侧让位。（`fe77547`、`8313b73`、`5b93144`） |
| 说明绕，图表和小标题难读 | 学习文案直接写操作与结果；图例区分原样本、重构、中心与残差，两轴分别显示读数。（`b38fe0c`、`e0ba7fb`、`661b25f`） |
| 背景、黑石及仪器需要更精致的黑金造型 | 用Blender重做站体、黑石、控制台及课程仪器，原生画面见[投影](media/p10-projection-instrument.png)和[映射](media/p10-mapping-instrument.png)。（`2dc3786`、`4a25dce`、`e0ba7fb`） |

P11-T02沿用 `ebb6fbe` 的已验证修订，本轮无新增修复。用户提出的独立KNN已排入P12-T02。

## 11-26 · P11七文档复核

遍历212个跟踪文件。52个T项中36项已验收、16项待办；逐项比对编号、状态、已验收项的原始步骤链接及待办全文。复核6组数据、17步、9题、两份档案，以及DISTANCE占位。按源码订正边界探针的固定位置、查看档案对应说明的存档标记、测试包根路径。

本轮离线构建与lint通过（0错误、13警告、1提示）。57项core、133项app、46项Python单测通过；Spatial静态审计9项，0错误、0警告。十一份Blender源模型重导出的GLB、十九段音频及包内资源逐字节核对。debug／release各95个外部制品的坐标和SHA-256与许可清单相符，66条内嵌声明归为两份全文。

debug APK SHA-256 为 `8b453dc719c1ba60a8bdb20046b0bfe5c9400c161356ad01212ce94b372f0b96`。P11沿用 `ebb6fbe` 的程序和验证脚本，核对同包在emulator-5554上的五份已有报告，位于 `app/build/reports/p10-nameplates/{art,windows,spatial}/verification.json` 及 `app/build/reports/dt-20261126-main/{p09,p10}/verification.json`。用户授权本次七文档单独提交、整合至main及全分支推送；整合前仅P11在main之外。

## P12 近邻观测台

11-26 至 11-27，从 `d73d61b` 在固定分支 `phase/p12-extensions` 开发。用户确定 KNN 与另两课并列，P12-T03 的可选 PCA 分类反例延期。新增六步、四题、六段与字幕同稿的普通话旁白，三课共23步、13题。中枢三键同级，沿用黑金仪器，在左仪器看加权坐标、邻居射线，右板看原坐标、第 K 近邻的等距线和查看样本的游标。近邻数、尺度和作答可续学；存档升为 v4，旧两课进度继续有效。领域测试覆盖排序、同距、零方差、范围、预测揭示、帮助记录与迁移。

最终 debug APK SHA-256 为 `4e032cbd8302955111af6126300359d20be43ff1cd2402121059ebce75d8d744`。60 项 core、136 项 app、46 项 Python 单测通过，离线 debug／未签名 release、测试 APK、lint（0 错误，13 警告，1 提示）及静态 Spatial 审计（9 项，0 错误／警告）通过。两变体内课程、11 个 GLB、25 段音频等全部源 assets 字节逐项相符。未增加第三方运行时依赖。

原 AVD 第一次运行出现系统 Launcher 持续被容器服务终止；报告保留了原存档和 Wi-Fi，重启既有 AVD 后产品能正常启动。修正“距离排序”的多义选择器，让动作定位到当次可见的唯一按钮；核图后缩短铭牌并显示具名信标。最终 `app/build/reports/p12-knn-final/verification.json`（emulator-5554，79.536 秒）四项检查／恢复全部通过。原尺度 K=1 为 A，K=3 为 B，横轴 ×0.5 后三个近邻都属 A。新点 B2、A1、A3 以 2:1 投 A；四题均在界面独立通过。原存档逐字恢复，普通启动正常，crash 缓冲为空，未新增产品 ANR。[三课中枢](media/p12-three-topics.png) · [尺度翻转原图](media/p12-knn-scale.png)

## P13 离线与稳定性回归

在固定分支 `phase/p13-hardening` 上从 P12 提交 `fd094e8` 开始。使用独立的 PICO OS 6.2 AVD，测试保留既有开发模拟器的用户进度。两个变体内 45 个源资源逐一与工作树比对，23 步均有对应旁白。发布变体最终清单与 APK 内清单一致，仅使用应用签名级内部权限，无 INTERNET，关闭系统备份。debug SHA-256 同 P12；P13 最后一次构建的未签名 release 为 `3649e84eb8184680bf857c86d71a4f1cc47473d78cce304188c5ea27ed689106`。首次包审计早于最后一次 release 打包，已对工作区最终 APK 重做清单和逐资源校验，见 `app/build/reports/p13-package-final/package.json`。断网首次安装前核实包不存在、飞行模式开启、Wi-Fi 关闭及无默认网络，首次启动可选三课，尚无学习存档。

完整离线实操从映射开始，在同一份存档走完三课 23 步和 13 道题（每课 4 道核心题，另有投影零方差题），全程零线索。检查声音关闭、减少动态开关、极端参数、停止调整与重置；改变观察角后学习记录不变。重新打开应用能继续映射；完成 KNN 后再次强停，恢复至其回顾页。KNN 旁白和环境音在飞行模式下同时播放。报告和三课回顾原图见 `app/build/reports/p13-flow/`，共 183.631 秒。

存储设备探针在独立目录验证实际 AtomicFile 写入中断、并发设置、未来版本保护、v3 两课存档迁移和 KNN 尺度损坏。恢复出的参数与其余课程逐项比较；保留可核对的损坏原件。见 `app/build/reports/p13-storage/storage.json`。另在专用模拟器用真实 KNN 进度分别注入原件读取和备份写入错误，两次均能返回中枢，未改变六个存档路径的字节／缺失状态及 Wi-Fi；各自报告保留预期失败和恢复结果。完整收集档案、保护未知版本、原生模型与声音回归通过。见 `app/build/reports/p13-preparation/fault-injection.json`、`p13-archive/verification.json` 与 `p13-art-audio/verification.json`（均在本地 reports 目录）。

连续断网运行 1,808.39 秒，58 次进课、切步和返回中枢始终为 PID 5132。逐轮核对其余专题存档、关闭的窗口、停用的样本节点和唯一环境音播放实例，期间反复调整／复位映射参数。预热三次与末段三次的中位数相比，PSS 增加 3,288 KiB，文件描述符增加 2 个，线程增加 7 个。20 分钟到末段增加的两个线程均为 Binder 工作线程。预热和末段的 Views／ViewRootImpl／Activities 均为 51／6／2。crash 缓冲为空，未新增产品 ANR，结束后原件、Wi-Fi、普通启动均恢复。逐次采样、系统内存原件和结果见 `app/build/reports/p13-soak/`。

正式包空间审计覆盖中枢、投影 8→4→8、映射 8，以及 KNN 的 5 个具名信标。实选 B2 后读数随之改变，通过空间动作调整横轴尺度后核对存档。P03 临时原型另测 32→128→32 点，三次均保存原始 ROM 树及规范化树；重新从每份原件解析，逐实例数量分别为 32、128、32。结束时重新安装正式开发包并验证。删除本轮专用 AVD，恢复原开发模拟器；六个原存档路径按原始摘要／缺失状态逐项相符。投影和映射显示「继续探索」，KNN 显示「开始探索」，详见 `app/build/reports/p13-original-restored/verification.json`。见 `app/build/reports/p13-spatial/` 与 `app/build/reports/p13-prototype/`。

60 项核心数学、136 项应用、48 项 Python 测试均通过。离线构建 debug、未签名 release、测试 APK 及 lint 成功（0 错误、13 警告、1 提示），Spatial 静态审计 9 项，0 错误／警告。P12 与 P13 均按对应固定分支本地提交。

## A00-T07 课程字号

11-27，用户在 P13 后提供「投影与PCA／同一个落点」的截图，指出各级文字偏小，尤其是正文。在 `e2de5cd` 上建立 `issue/a00-t07`。同一模拟器、同一步骤、同一视角分别截取改前、改后原生画面。正文从 23sp 调到 30sp，行高从 34sp 调到 40sp；标题、按钮、图例和坐标读数也按其用途增大。初版 KNN 的长段落被整段移到第二页，于是把摘要导航集中到底部，给阅读区多留一行操作栏的高度。最后逐步核对 KNN 六个题干，首屏均可读，铭牌保留格距、等距线及两轴坐标。[原生视场局部（原像素裁切）](media/a07-projection-reading.png)

离线 debug／release 构建、136 项应用测试、48 项 Python 测试通过，lint 0 错误、13 警告、1 提示。正式课程界面的 SpatialUI 样式检查 0 错误、6 警告；全源码另有 P03 开发原型既存的 11 项硬编码颜色错误，前后清单一致。本机 `app/build/reports/a07-type-before/` 保留旧图，`app/build/reports/a07-windows/` 保存新版七个窗口的翻页、数据列表和各课实操图。末次安装的 debug APK SHA-256 为 `b5e2a68fffd97ab6ffc71c960e3d728a2cd1252fbfc3040e323118dd39077492`。窗口回归耗时 169.852 秒。KNN 完整回归另用 81.894 秒，四题均独立通过，强停后可续学，见 `app/build/reports/a07-knn/verification.json`。两轮均恢复原存档、Wi-Fi 及普通启动。

## 下一步

P14 待免费兼容头显，验证佩戴、手势／手柄、实机可读性和帧时间，再进行第二轮试用。A00-T02 待线下参赛与费用决定。
