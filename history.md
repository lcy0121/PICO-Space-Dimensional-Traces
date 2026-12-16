# 开发历史

**2026-12-16 · P16**　[复审通过](#100-复审与交接) ·　[金底 Y 图标](#p16-t02-金底-y-图标) ·　[1.0.0 送审](#p16-t02-100-送审) · [定版](#p16-t01-100-定版) · [二轮](#p14-t03-交班规矩的来历) · [交付](plan.md#x-2-下一批待办) · [RC3 上架](#12-06--rc3-上架与赛事官网确认)

七文档原稿 `git show 3badbd0:文件名`（前版 `6515932`、`4b929c3`、`2f63764`）。L 指 `48ca4f96c08a6662de3d24272eb5c6257ab3025c` 的 history.md。11-10 许可澄清见 [A00-T03](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L57-L58)。[此前整合稿](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/a4df0fded2b54fccda77630c510fed5a910c8487/history.md)。回执相对 `app/build/reports/`。摘要用 SHA-256，测试按 core／app 每变体／Python，lint 按错／警／提示。

| 2026年 | 立项至 P10（原稿 L5–12） |
| --- | --- |
| 11-09至15 | P01–P09、A00-T01／T03–T05 验两课、数学、存储、档案、工具许可与 Spatial 契约。[立项到原生两课及七文档原件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L3-L24) |
| 11-16至19 | Horizon20182201 交美术初稿，定黑金。验17步9题、六窗双图、离线音频和九视点。A00-T06 修复同名按钮，KNN 排在 P11 后。 |
| 11-23 | Blender 重建站体与仪器，9件重导、游标联动。站体88,132三角形，后5件32,020。审207文件52项，P09／10模拟器回归通过。 |
| 11-26 | 补光圈和双轴牌，各1图元2贴图。九视点、选样及六窗通过。`0432673` 压缩七文档，`ebb6fbe` 保留11模型断言与按钮唯一匹配，回归后还原存档、网络和启动。 |

## P11 试用结项
11-26 用户确认投影与映射首轮结项。沿用 `ebb6fbe`，裁切遮挡、图例和场景修后无新意见。未单列人数、设备、时长、提示次数及前后测。[反馈与原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/96012419623c97d6bffa776939f92cc10e9dc1a3/history.md#L16-L24)
## 11-26 · P11七文档复核
212文件，52项中36已验。两课6组数据、17步9题、双档案，DISTANCE 占位。核计划、探针、11模型重导、19音频、包与许可。57／133／46通过。回执见 L20。
## P12 近邻观测台
11-26至27 `d73d61b`→`fd094e8`。KNN 并列，六步四题六段旁白、双图投票、独立续学。schema 4 保两课旧档，PCA 分类反例延期。保档修 AVD、排序键和铭牌。79.536秒验 A→B→A、新点 B2／A1／A3 投 A、四题独立通过及强停续学。`p12-knn-final/verification.json`。[中枢](media/p12-three-topics.png) · [尺度翻转](media/p12-knn-scale.png)
## P13 离线与稳定性回归
`fd094e8` 独立 OS 6.2 AVD 断网首装。debug 同 P12，双变体各45资源、23旁白，禁备份、无 INTERNET，仅内部签名权限。[两包摘要](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/142be30b439849f85461736f4c3bd3f5facfbbba/history.md#L24-L28)

| 用例 | 当期结果（回执目录前缀 `p13-`） |
| --- | --- |
| flow | 183.631秒，先入映射，同档23步13题、零线索。核静音、减少动态、极值、复位、观察保成绩、双轨及重启。 |
| storage／preparation／archive／art-audio | 半写、并发、未知版、v3迁移、损坏尺度保护通过。读或备份失败保原件，还原六条路径与 Wi-Fi。 |
| soak | PID 5132，1,808.39秒58轮。首末三次中位差 PSS +3,288 KiB、FD +2、线程 +7。恢复正常，无崩溃或新增应用 ANR。 |
| spatial／prototype／original-restored | 逐实例验投影8→4→8、映射8、KNN五信标及 B2 调尺度落盘、P03 原型32→128→32。还原正式包、存档及续学，清临时 AVD。 |

60／136／48、离线三包、lint 0/13/1、空间静态9项通过。[条件与回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/c2db5378fa300858783625bde0ccb262cee501bf/history.md#L26-L37)
## A00-T07 课程字号
11-27 `e2de5cd` 建 `issue/a00-t07`。正文23→30sp、行高34→40sp。放大标题、按钮、图例与坐标，导航下移。七窗169.852秒，KNN 81.894秒，四题独立过、强停可续。app 136、Python 48、lint 0/13/1。课程样式6警，原型硬编码颜色旧错11。[新版局部](media/a07-projection-reading.png) · 见 L41。
## 11-27 · 七文档与全仓核对
`7b782a5` 核230文件、43／53已验。订正字号、控件页、KNN 续学和资源、图标归属。三包、单测、lint、空间静态、11模型重导、依赖通过。main、A00-T07→`e39a01b`。
## P14 真机现场执行单
11-27 `e39a01b` 建 P14，预约未开。京沪穗原排12月4–18日周五至周日，每天3场，每场2小时≤3组。群答复先投稿再预约，带回执。12-04 上海获批。[赛事 FAQ](https://spaceprogram-cn.picoxr.com/#faq)

原方案 L47–64，分时与字段见 `git show 6515932:history.md` 第38–42行。限获准空白环境，备[RC3](#p16-t01-jdk-17-与-rc3)和 `e39a01b`。`pico-cli device list --format json` 核设备，保异签应用与存档。读字、三课、设置恢复、性能、匿名试用。二轮先独立后提示，不适即停。[初试](#p14-真机初试与视听改版) · [调整](#p14-真机工作收尾与第二轮试用)
## P15 本地发布候选 RC1
11-27 P14 `e52129f`→P15，用户选独立试用证书。`git archive` 导出 `d63bb1ea09722879ffa3b82cdb31a590219c8dbf`，空目录离线禁缓存52项后签名。其后仅改脚本、文档及图。

| RC1 | 实测 |
| --- | --- |
| 文件与版本 | `app/build/outputs/p15/Dimensional-Traces-0.1.0-rc1.apk`，35,465,691字节，`com.lcy.spatiallearning`，码2，min／target 35，arm64-v8a。 |
| 签名包 | `c1e3e02dba30e8701168e4d035f605fb9834b6700756f6186f5a23a1e770530f`。实装 base.apk 相同。 |
| 未签名包 | `c8a9b722c9fe4128a8f6e9cb9a5a9e74bd8a12e8a8044146993809f71caa9012`。 |
| 证书 | `967c4da9eb3ed08cc701ef879b0823535e2eddab810fcd1dea5763029636586a`。RSA 3072、APK v3、`zipalign -c -P 16 4` 通过。 |

核129锁定模块、95制品、66声明／两全文、1个 ARM64 库、46资源、2份 baseline profile、2负例。首装断网，修设置翻页，验三课续学、KNN 翻转、强停保档。三包、单测、lint、空间静态通过。四图与签名见 `p15-rc1/`。
## P16 作品提交说明核对
11-27 `b0c3fa7` 建 P16，核前日推送、空表、规则、赛程和预约接口。RC1 仅本地签名。[推送](https://mp.weixin.qq.com/s/nd1ZRdwUVR_mZbsrjt6V2A) · [官网](https://spaceprogram-cn.picoxr.com/) · [规则](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf)

推送图星期误。规则、官网均定北京时间12月19日（周六）09:00截止。每队1–4人，组长报名。先交 Vibe Lab（简介加赛事前缀）再填官网四项。鼓励赛期原创，旧作说明空间升级，其他赛事获奖同版不参评。开源可加分。表单与素材见 L79–83。
## A00-T02 线下参赛决定
11-27 `21f4d3e` 建 `issue/a00-t02`。用户定入围赴京、差旅不限、开发零新增预算。关闭 P01-T03 提的 A00-T02，同步 P16。上海优先，时段与二轮人选未定。
## 11-27 · RC1 后七文档审计
`9601241` 核238文件、53项中6待办。三包、三课、窗口、许可、60／136／48、lint、空间静态、模型与安装回执通过，授权合入 main 并推送。
## A00-T08 三课实验的视听反馈
11-29 `4967e31`→`c2db537`。三课加原生开角和单次轨迹，KNN 名单移至票数下。默认减少动态，盲测隐藏邻域，静音保读数。Earshot `7a7f7c5` 种子7制三音，无削波，复现一致。[项目推送](https://mp.weixin.qq.com/s/laNhGy_pKe-3kGtBA6aLuA) · [资源许可](THIRD_PARTY_NOTICES.md)

两包48份源资源、23段旁白，95制品、66声明、1原生库。60／137／48、lint 0/13/1、空间静态9项零错警。[两包摘要与回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/142be30b439849f85461736f4c3bd3f5facfbbba/history.md#L97-L99)

断网视听78.873秒、KNN 80.328秒、同档23步13题及续学207.643秒。映射 t＝1 高1.000、8/8。K＝3 横轴1→0.5，A2／A3 替 B1／B2，B两票→A三票。三轮还原进度、网络及启动，无新增 ANR 或崩溃。[原图](media/)

11-29 `c2db537` 核247文件、48／54已验、模拟器回执、双变体和签名。审计 `7733964`。
## P15 本地发布候选 RC2
11-29 授权 P15 `git merge --ff-only issue/a00-t08`，`b0c3fa7`→`7733964`。`22b0fa6f74355b18a8357ec386a830cd84e13e58` 干净归档离线禁缓存52项，三课视听版 `0.1.1-rc2`（versionCode 3）。包名、API、ABI、证书同 RC1。

`Dimensional-Traces-0.1.1-rc2.apk` 35,469,940字节，签名后 `d987f8d2446c3ad23d47ad70512e6590dd837b0b2a0a7ec0a7fcad429902031e`，签名前 `9f4a822265c0d14e6bb73ab2344ec3e49f3a6b9bffa455df5d3bcac700443d2f`。核 v3、16 KiB 对齐、禁备份与调试、权限、95制品、66声明／两全文、1个 ARM64 库、48源资源。[RC2 原图](art/p16/source/SOURCES.sha256)

6.2.1 两轮核 base.apk、断网与还原。首装验落点、映射高1.000和8/8、KNN 替换、强停续学。RC1→RC2 保三课2／2／4步、0／0／1题，KNN 第4步 K＝3、尺度0.5。[全部命令、摘要与回执索引](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/0115a47c74c8f6761395329b8c69a7908c44bd5b/history.md#L105-L113)

`b703215` 核251文件、54项含6待办全文、两套安装摘要、升级和4图。授权 `5e700f5` 入 main，原子推全分支。
## P16-T01 云打包自查
12-01 授权 P16 `git merge --ff-only main`，`21f4d3e`→`5e700f5`。Android Spatial（Kotlin）不受 Unity 6 要求限制。[技术栈要求](https://developer-cn.picoxr.com/document/distribute/pico-vibelab-requirements/) · [大陆发布指南](https://developer-cn.picoxr.com/document/distribute/upload-to-vibelab/)

RC2 仅 `:app` 为 Android 应用，`:core` 为 Kotlin/JVM。核结构、依赖、Wrapper、启动和版本。JDK 21.0.13.1 干净离线51项复现唯一未签名包。core 锁21阻断云打包。自查与缺图见 L113–119。
## P16-T01 JDK 17 与 RC3
12-01 JDK 17.0.21.1 禁自动检测、下载，复现 `:core:compileKotlin` 缺 JDK 21。去固定21，双模块仍目标11。`cecf52a9dc4ed25af7d5e9437f8ae5c4c984ebec` 升 `0.1.1-rc3`（码4）。[构建](core/build.gradle.kts) · [同签安装](README.md#安装本地签名版)

| 验证 | 证据 |
| --- | --- |
| 干净源码 | 双归档无 local.properties、缓存、产物。Gradle 8.13 离线禁缓存，纯 JDK 17、Kotlin 同进程。`assembleRelease` 首加依赖导出，次单跑51项，均得唯一未签名包 `4c54e844908380b6a7c4ba53115f6ca79e1ee1f211b3c0e70a28734597292aed`。 |
| 测试 | 60／137／48、开发与测试包通过，lint 0/13/1，空间静态9项零错警。app 294、core 46 个产品 class 均为 Java 11（55）。JDK 21 验 core 60项、复现未签名包。 |
| 签名与内容 | RC3 35,469,940字节，摘要 `a7c9f1ea3140606c15daacfe9b18c9bce3de779f69a888f41a0992c06f4e6bf7`。包名、v3 证书、对齐、调试／备份限制、制品与声明、原生库、资源同 RC2。SDK 35，仅内部签名权限。524个同名 ZIP 条目仅 Manifest 与3项签名有异，DEX 与课程相同。 |
| 断网首装与升级 | 6.2.1 模拟器 OS 6.2.0／API 36，arm64。验中枢、共享落点、映射高度1.000及8/8、KNN 固定 K＝3 改尺度 B→A、强停续学。RC2→RC3 保三课2／2／4步、0／0／1题，续 KNN 第4步、A三票。均核 base.apk，恢复网络。 |

`p16-rc3/` 留包、构建、签名、Manifest、首装和升级回执。PICO 云端另行签名，见 P16-T02。
## 12-01 · RC3 后七文档审计
`7316895` 核251文件、七文档引用、54项（6待办）。JDK 17 干净构建、双变体依赖、三代签名与安装、三课、11模型重导及测试通过。现场单换 RC3，预约未开。`7efc563` 入 main 并推至 origin。

### P16-T01 六套参赛美术候选
12-01 A–F 各4图（JPEG 图标、双海报、详情），最大1,099,091字节。B／D／E／F 用 RC1 原图，D 加同版启动矢量。脚本复核24图、清单与3预览，D–F 12图字节复现，A–C 留 Noto CJK 原件。美术 `3263d2e`，整合 `7efc563`。[来源摘要](art/p16/source/SOURCES.sha256)

### P16-T01 配色候选 X、Y
12-02 X／Y 用 C 构图、F 图标、B 四主题。X 紫绿，Y 同 C 海报。14张 JPEG，详情保 RC2 原像素。[并排对照](art/p16/previews/overview_XY.png)

### P16-T01 Y 系列定稿
12-02 授权 P16 `7efc563` 快进至 Horizon20182201 的 `fd373eb`。`5ba48b5` 按用户选择定 Y「黑金观测站」7图，归档 A–F、X 31图。38图名、字节、尺寸、摘要不变。[现行清单](art/p16/selected/MANIFEST.txt) · [归档清单](art/p16/archive/MANIFEST.txt)

RC2 四张 PNG 对照签名 RC3 `fresh/{hub,projection,mapping,knn}.png`，仅投影64像素 RGB 有异，均为8样本4落点。首发详情标 RC2。 [RC3 验证](#p16-t01-jdk-17-与-rc3)

### P16-T01 RC3 全流程与长测
12-02 `5ba48b5` 两台空白模拟器，配置、包、证书、对齐、依赖、资源同[RC3 基线](#p16-t01-jdk-17-与-rc3)。核实装 base.apk、断网、恢复、卸载。应用日志、系统事件与 lastanr 无崩溃、ANR、仪器加载失败。见 `p16-rc3/`。

| 用例 | 实测与摘要 |
| --- | --- |
| 全流程 `Pico_Emulator_6_2` | 同档23步、12核心＋1可选，留3张回顾图。K＝3 尺度0.5 三票 A。退出停声回启动器，冷启保三课10／7／6步、5／4／4题，续 KNN 第6步。`flow/verification.json` 为 `a5e2dbe5b9047c953272a4d5c601886eff1d15b858ff61701761cb53ee1fb70b`。初测漏 KNN 回顾次页，改 ROM 公开分页重装同包复跑。见 `flow-first-page/`。 |
| 长测 `DT_P16_RC3_Flow_Soak_1202` | **1,808.392秒、70轮**，投影／映射／KNN 各24／23／23。每轮切第1／2步、开关数据或排序窗、回中枢。PID 4874，PSS 159,545–171,465 KiB。冷启读回三课各2步0题，续投影第1步。`soak/verification.json` 为 `4b400840a4ae87f8bcc038c0907591816a208b8148f35657700ba14e364bb564`，`soak/samples.jsonl` 为 `68e5e7e5cdddb96b120b1f0351d87b9a559ad10f14f64d5e0ce4f2e3cfba5504`。 |

清两台临时 AVD，留开发机。JDK 17 离线60／137／48、7＋31图通过，SDK XML、PCA 可空警告。[复跑方法](technology_stack.md#p16-维护交接)

团队确认赛期从零原创，首投前无上架、收录或其他赛事获奖史。12-02 验多窗口，模型与特性见12-04实填。[投稿文案](art/p16/submission_copy_draft.md)
## 12-02 · Y 定稿与签名 RC3 全仓复核
`a00b103` 核314文件、48／54已验，含两变体、11模型、三代签名与安装、RC3 全程及70轮、双清单与12来源。预约 `open=false`，规则 PDF 未变。授权 `f270feb` 入 main，推 origin。
## 12-04 · P16-T01 源码仓库公开
授权 `gh repo edit lcy0121/PICO-Space-Dimensional-Traces --visibility public --accept-visibility-change-consequences`。[仓库](https://github.com/lcy0121/PICO-Space-Dimensional-Traces)读回 PUBLIC。匿名取 `f270feb` 的 LICENSE 与 RC3 `cecf52a` 的 app 构建配置，均同 Git 对象。选公开仓库投稿，见 `158d430`。
## 12-04 · 全仓复核与上海预约
核314文件、七文档、许可、三包签名、11模型重导、模拟器回执、70轮样本与美术。RC3 干净 JDK 17 离线140项，60／137／48通过。

京沪穗开放预约，上海获批，时段和签到信息另存。群答复先投稿再预约，回执仅证预约。[赛事 FAQ](https://spaceprogram-cn.picoxr.com/#faq)
## 12-04 · P16-T02 公开历史路径清理与 RC3 投稿准备
授权清理文档用户名路径，逐提交核98版非 Markdown 不变。RC3 改绑 `cecf52a`。带租约原子更新、读回25分支。留恢复包和映射，另授权对齐本地25支。匿名抽查旧 SHA 仍读到一份脱离分支的旧路径文档。

RC3 归档离线复现。空缓存遇 Central TLS 中断。换空 Gradle／Maven 缓存走代理匿名解析，JDK 17 单跑 `:app:assembleRelease`，6分17秒51项，摘要同首建。

用户选 Codex、GPT-6.2 Astra、特性 `none`，无视频。核 Y 七图，方海报留赛事，CLI 用图标、宽海报及4详情。[投稿文案](art/p16/submission_copy_draft.md)

中国区授权登录。`add` 验资料建稿，`state` 核作品和版本，`commit` 存稿返预览。用户确认协议，补录 Horizon20182201，回读全字段。12-04 15:58 授权 `pico-release-cli-cn --json push`，两 ID 同草稿，版本1（草稿）→5（打包校验）。草稿、构建、预览、署名和送审见 `p16-vibelab-rc3/{draft,teammate,submission}-receipt.json`。
## 12-06 · RC3 上架与赛事官网确认
12-06 14:38 北京时间，中国区 `state` 回读《维迹 / Dimensional Traces》4（Online），`0.1.1-rc3` 4（Approved）。两 ID 同送审，提交据送审记录为 `cecf52a`。见 `p16-vibelab-rc3/{submission,online}-receipt.json`。组长确认官网提交成功。
## 12-06 · 上架后全仓核对
`0115a47` 含25支。核314文件，订正素材索引。JDK 17 离线140项，60／137／48、lint、空间静态、三代签名、11模型、38图及全程长测回执通过。授权整合推送后 main、P16 同为 `88959b8`，线上仍为 `cecf52a`。
## P14 真机初试与视听改版
12-12 团队确认上海 PICO Space Pro 初试逻辑正常，朗读机械、发热。CLI／ADB 识别 B3110／swan，OS 6.4.0、Android 16 API 36。90 Hz 仅为显示刷新率。

P14 授权 `git merge --ff-only main`，`e52129f`→`88959b8`（26提交）。`896e330` 升版本码5，课程和投稿素材未改。后续改版仅在模拟器验证。

### 声音、仪器与状态
- `896e330` 暂撤23段 eSpeak，保留文字与三音。原创[《静轨》](app/src/main/assets/audio/station.m4a)64秒、48 kHz 立体声，D／A 低音，无外部采样，重制字节一致。首尾跳变0.00155，−22.2 LUFS，真峰值−12.6 dBFS。
- 新档音乐25%、反馈50%。v5 继承原总开关、环境和反馈音量含零，移除旧旁白档。异步准备，后台与退出释放。
- Blender 更新黑石、控制台、观察腔、坐标仪和 KNN 摆件。`texCoord=-1` 致黑石被拒。修渲染 UV 层、补坐标测试后11件均载入。
- [中枢](media/p14-hub.png)三色图标、标题和进度并列。七窗不透明，ExperimentFrames 共享当前实验计算。原图、参数与测试见 L205–216。

### 构建与原生回归
- JDK 17 离线139项，60／141／51，lint 0/13/1，空间静态9项零错警，样式8条提醒。两包各25份源资源、4段音频。开发签名异于 RC3。
- 6.2.1 断网。中间包 `493d19fb…` 验23步13题、重启。迁移提示挡第三课，移至设置。终包 P05／P10 验16／72条。`cecf52a` 同调试签名 v4→v5 保三课、档案，KNN 第4步 K=3、尺度0.5、三票 A。跨循环69秒8次采样同一播放器。恢复网络，清临时 AVD。
## P14 黑石修订
- 12-12 `14a227f` 按反馈用 Blender 去星盘、边框、交叉反光。保2.26米高度与位置，窄倒角、内收石底。284三角形、1图元2贴图，547,836→68,728字节。重导一致，4项通过。
- 版本码5 仅黑石 GLB 变化。复核签名、对齐、资源与许可。6.2.1 断网载入11件，首屏仅黑石区域变化，v4 三课进度保留。[首次进入](media/p14-hub.png) · [旧档续学](media/p14-upgrade.png) · 摘要见 L218–222。
## P14-T02 RC3 保守优化
- 12-13 Horizon20182201 获授权在 P14 `git merge --ff-only phase/p16-submission`，`e52129f`→`88959b8`。`608f383` 至 `c952efe` 七次优化沿用 RC3 版本字段，在架包未变。
- 观察转父节点，按差更新几何与节点语义，复用 PCA、KNN，去重复调音和四类高频日志，退出局部订阅。JVM 替身528组层级、变换一致。Kotlin 变换调用54,849→16,589，1000次无关更新调音2000→0。仅计调用，未测头显渲染。
- Central 403 后限定 Lint 坐标，经 Google 镜像补缓存，源与锁未改。离线三包、61／147／48通过。联网 lint 0/19/1，离线与原版均0/13/1。空间静态9项零排除、零错警。
- 6.2.1 验 A00-T05／08、P16、23步13题，4张1920×1080原图 RGB 一致。同进程70轮1,809.921秒，中枢 PSS 185.4–209.9 MiB，中位203.5。冷启正常，已还原。系统服务崩溃，未见应用崩溃或 ANR。处置与回执见 L224–238。
## P14-T03 下一班观察者
- 12-13 选外部文案库 `copy/joint` C 稿 `2d1a255`。`c952efe`→`46ac5a1`→`a623185` 原生加3句判断、23步13题、双附注与结尾。映射分隔、迁移起点改为 (0,4)、(1,4)，修分段对比度及同名步骤定位。
- 版本码4、schema 4。espeakng-loader 0.2.4 与 FFmpeg 9.0 制23段约422秒，协作版已替换。JDK 21 离线三包、61／151／48通过，lint 0/19/1。两包48份源资源一致，无网络权限。
- 6.2.1 断网209秒验23步、5＋4＋4题全过、冷启续 KNN 第6步。档案162秒验匹配、查错、反序直读、结尾、跨课及未知档保护。还原进度与网络，无新增应用崩溃或 ANR。见 L240–246。
## P14 三课离线男声讲解
12-13 基线 `88959b8`，授权 P14 `6fc1af1` 执行 `git merge --no-ff --no-commit a6231858d24c7675c8ded75ca241bc079afffee8`，解冲突得 `142be30`。合入 Horizon20182201 的 `a623185` 等9提交（4份课程 JSON、7项优化），保本地4提交（纯黑石碑、三色仪器、进度、配乐）。档案提示移位，[新档](media/p14-voice-hub.png)、[升级档](media/p14-voice-upgrade.png)均露出三课。

- **制作**　[脚本](tools/generate_narration.py)处理负号、坐标、术语、公式与边界。MLX Audio 离线合成 Qwen3-TTS Dylan，Qwen3-ASR-0.6B 转写、抽听，重做重复拖音段。投影10、映射7、KNN 6，共437.61秒、5,041,156字节。24 kHz 单声道 AAC，−21.41至−21.00 LUFS，最大真峰值−3.05 dBTP。[口播与音频摘要](tools/narration_manifest.json)逐段核对，模型不入包。
- **升级**　码6，schema 6 读 v1–5。专用6.2.1模拟器从 `0.1.2-dev` 升，首写 v6 保三课2／2／4步。[KNN 第4步](media/p14-voice-knn.png)保留 K=3、尺度0.50、A三票和独立答题记录。原音乐50%、反馈25%，补点播75%。冷启遇 TARGET_ROOT_TIMEOUT 只重查，不重放动作。
- **提交前工作区**　模拟器 `0.1.3-dev` 为 `451202cfac80f077e2ca9232c39a529b30eb50cbc72e3c58d51636d559968729`，未签名 `0.1.3-p14` 为 `54d2c30bd4550e7c7ece9103c0e34af17aa7d9994db3230e6ad2fe4068c7016f`。开发包见 `app/build/outputs/p14/Dimensional-Traces-0.1.3-dev.apk`。
- **验播**　点播、暂停续播、重播、停止、切步、分轨、静音、后台、退出。讲解时音乐增益0.25→0.07，暂停恢复。`verify_p10.py --all-steps` 逐步核标题、暂停键、音频名及活动播放器，首段结束回点播，切课不断乐。[投影点播](media/p14-voice-projection.png) · [设置](media/p14-voice-settings.png) · [映射](media/p14-voice-mapping.png)
- **专项**　KNN 六步四题独立作答、先猜后验、A→B→A、强停恢复 K 与尺度。P05 验异常保护、中断写入、迁移、清理。讲解／逐步播放／KNN／存储94／158／78／16条。还原进度、网络与启动。见 L248–260。
## 12-13 · 协作版七文档与全仓复核
`142be30`→`a4df0fd`（337文件）仅改七文档。课程 JSON 同 Horizon20182201 原稿，含23步、13题、7组数据、双档案。核23段讲解、36图、Y 7图、归档31图、三代签名与上架回执。Blender 5.3.0 重导11件一致。

JDK 17、Gradle 8.13 双归档离线。首份含 androidTest 144项，61／157／53，lint 0/13/1，PCA 可空警告，空间静态9项零错警。核48源资产、权限、许可、调试签名、对齐。次份禁缓存91项复现两包。

| 干净源码产物 | SHA-256 |
| --- | --- |
| `0.1.3-dev` | `1269acaa23757303487f4a1b99e1f1052fbc581513d1dc469c91038feb3531af` |
| 未签名 `0.1.3-p14` | `6723b5646bfa2c3c572b622b2def1c39ef58ddc547db4b651dd96538c64f5676` |

工作区实测包48份源资源相同。debug 两份 DEX 有异，未签名包 DEX、基线配置与版本元数据有异。未重签或改线上作品。

授权 main 从 `88959b8` 执行 `git merge --ff-only phase/p14-device-validation`。直连查询超时，用本机代理 `git -c http.proxy=http://127.0.0.1:7897 push --atomic origin --all` 更新 main 与 P14，回读25分支一致。
## P14 真机工作收尾与第二轮试用
12-13 用户指定 `a4df0fd` 转 main，旧分支留查。`48ca4f9` 改六份根文档与 P16 交接稿。合并、推送、投稿另授权。

- **T01** 上海初试结束，连接方式、APK 与提交未确认，不能认定为 RC3。
- **T02** 按调整范围结项。用户认可文案、离线男声与《静轨》。无再次上机机会，取消头显听感、输入、显示、佩戴、屏幕阅读器、性能和发热复测。[原检查项](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/a4df0fded2b54fccda77630c510fed5a910c8487/plan.md#L293-L316)
- **T03** 用户组织二轮试用。当时50／54已结，余 T03 与 P16 三项。[12-14 试用结论](#p14-t03-交班规矩的来历)

## 12-14 · 全仓复核
`4120a6f` 压缩七文档，`8930416` 统一 Horizon20182201 署名。遍历337文件，核54项98步、三课、许可、38张参赛图及12份来源。Blender 重导11件一致。
- `8930416` 干净归档 JDK 17 离线144项，61／157／53通过。两包同[前次](#12-13--协作版七文档与全仓复核)。lint 0/13/1，PCA 类型警告，空间静态9项零错警。
- 核三代 v3 签名、RC3 上架与长测、P14 验播回执。未重测或改投稿。main 已含各分支，仅 main 领先。`1f6b56a` 授权原子推送后25分支一致。

## P14-T03 交班规矩的来历
12-14 用户确认二轮结束，仅建议补世界观。Horizon20182201 在[中枢](media/p14-handover-hub.png)点明接班与三条判断，[档案目录](media/p14-handover-archive.png)讲早晚班同图异判，因漏记横轴尺度无法复算。两处纯文字，保留 C 稿双附注、结尾和23段讲解。

- Horizon20182201 离线验61／157／51，缺 FFmpeg、ffprobe 跳过2项。模拟器 `0.1.3-dev` 与其 debug 同摘要 `5fb7885502e0f93cb74b2d2c4f70d29cb9e5289fca697b8422738c72f267cd53`。
- 6.2.1 系统界面反复退出，重启实例后用公开控件进档案、读映射附注、返回关闭。三课同屏，目录免翻页。纯色连通检查漏识渐变底板，另核1920×1080原图、底板与可点击项，两张目录图字节相同。
- 按用户要求在 main 执行 `git merge --ff-only 2f63764fc6e485568ce6d8a61f7b58304ab0e968`。复核两张原图、界面与档案，脚本、课文、27段音频未变。未重测设备。
- `2f63764`、`4b929c3` 干净归档分别离线跑144／145项（后者加双变体依赖导出），均复现下表。JDK 17、61／157／53、空间静态9项通过，lint 0/13/1，PCA 类型警告。
- `4b929c3` 核339文件、54项99步、三课算例、两包各48资源、双变体各95制品及66声明、11模型重导、38参赛图、12来源、三代签名与验播、长测、上架回执。

| 本地 P14 包 | SHA-256 |
| --- | --- |
| `0.1.3-dev` | `5a64db169a2a90b95a75db0d56b02b033edfaa5b2855e45d11ce2ae2be5f3004` |
| 未签名 `0.1.3-p14` | `a39ab1299c7d8c06805a4043f54309c9a41b019f48c0d5f122136bbe7bff99ad` |

## P16-T01 1.0.0 定版
12-14 `6515932` 推送后25支一致。用户授权 P16 从 `88959b8` 执行 `git merge --ff-only 65159322ac8c302f0e6460222e326f6cf615db42`（22提交）。仅改版本名和版本码7，沿用 GPT-6.2 Astra。

- `git archive` 导出暂存树，JDK 17 离线145项，61／157／53通过，lint 0/13/1，PCA 可空警告。空间静态9项零错警。空缓存联网53项复现未签名包。核339文件、两变体各95制品、66声明、48源资源、11模型重导。
- 本地包40,110,709字节，RC3 同签，v3、对齐通过。6.2.1 模拟器 `p16-100/fresh` 断网三课、强停续学，`upgrade` 从 RC3 保三课2／2／4步、0／0／1题及 KNN 尺度0.5、A三票。`flow` 过23步13题、退出冷启续 KNN，末检 Wi-Fi 失败，`flow-single` 单机复跑通过。均核 base.apk 并恢复网络。

| 1.0.0 包 | SHA-256 |
| --- | --- |
| `1.0.0-dev` | `7a56583c6d8d35375c9899da8e8c1ffae81c2060ce82168f8f02bb3dde27a8ae` |
| 未签名 | `127d648f7eaad4679cafc48b7e729b441ec1bc280ca684620171e45c39add903` |
| 本地签名 | `965cae4a76754cf8aa2657c6577e3810c0017570d870b2f4062dd11763a6091d` |

`b4f5401` 复建未签名包一致。`3badbd0` 更新 Y 图文，留图标、改双海报、四详情取 `fresh` 实景。核38图、16源件。

## P16-T02 1.0.0 送审
12-14 授权推 P16、快进 main、原子推全分支。两支同为 `3badbd0`，25支回读一致。CLI 存稿，用户网页送审。北京时间19:05:43 提交打包，19:20:12 转审核（`SUBMIT_REVIEW`）。`state` 核 `b4f5401`、短介、版本说明，RC3 仍在架。见 `p16-100/vibelab-receipt.json`。

`3badbd0` 核344文件。JDK 17 离线144项，61／157／53通过，lint 0/13/1，PCA 可空警告。核空间静态9项、两包摘要、四代签名、依赖、素材、11模型重导及实测回执。

## P16-T02 金底 Y 图标
12-15 13:25，1.0.0 更新被拒，RC3 在架。中国区 CLI 仅列一项。审核截图中头显显示黑石，后台是金底「三近邻信标」。两版后台图标资源标识相同，RC3 与 1.0.0 版本码7本地包也沿用同一黑石矢量。12-14 核对素材时漏比安装图标。用户确定统一用 Y。

- `574860e` 保留 1.0.0、包名、签名与存档，源码版本码升8。仅换应用图标的实验包在新模拟器正常，旧实例覆盖后仍见黑石。最终应用和启动页均显式声明普通、圆形图标，共用 [Y 原图](art/p16/selected/Y_station/icon_1024.jpg)。[素材检查](art/p16/README.md#重新生成)加验清单引用、资源唯一性及字节。
- JDK 17 离线干净构建116项，core 61、调试与发布各157测试通过。lint 0错14警1提示，新增方图兼作圆图的形状警告。核两变体与本地签名包的四处图标引用，六种密度输出均指同一 JPEG，与 Y 原件逐字节一致。签名 v3、同证书、16 KB 对齐、95制品、66声明、48源资源通过。提交归档独立复建未签名 release 一致。
- 6.2.1 专用模拟器从本地版本码7直接覆盖安装，核 base.apk、离线与网络恢复，三课2／2／4步、0／0／1题及 KNN 尺度0.5、A 三票保留。覆盖和重装后桌面、退出弹窗均显示 Y。见 `app/build/reports/p16-icon-v8/` 中 `verified.json`、`direct/verification.json`、`direct-launcher.png`、`direct-dialog.png`、`final-reinstall.png`、`final-dialog.png`。未复测头显。

| 1.0.0 版本码8 | SHA-256 |
| --- | --- |
| 调试 | `c5209ccc786431795c28a9f4e6f44f1447665fa04bb32a94f3ff61fb38ec0b32` |
| 未签名 | `43a11b74d81e93e299acf7ad55db633b152c511c874ccb4aec807e62672226a6` |
| 本地签名（40,176,245字节） | `060ebdec8cefd4c775559e05599eb3fc7e5122d7b64f1d7bfa450a468b3c010a` |

## 1.0.0 复审与交接

- 12-15 按授权将 P16 快进合入 main，`c3da8f7` → `4ce3fe5`，原子推送并核对 25 支。中国区 CLI 在原作更新被拒的 1.0.0，保留 Y 图标、宽海报与四张详情图，更新版本说明及源码 `574860e1cdf636dbe7e35ff2aa2f8d33cf3c640d`。
- 用户网页保存并送审。北京时间 14:49:34 提交构建，14:57:42 进入复审，21:54:06 通过。12-16 用 `state` 核对同一版本 ID 和源码，活动为 `REVIEW_APPROVED`，1.0.0 平台版本码 2 在架，RC3 已替换，无待审或编辑版本。送审回执见本机 `app/build/reports/p16-icon-v8/vibelab-receipt.json`。官网沿用[组长确认记录](#12-06--rc3-上架与赛事官网确认)，登记信息未变，未重复提交。
- 12-16 在 P16 遍历 344 个跟踪文件，核对 25 支与远端一致。对照构建归档、测试报告及本地三种 APK，复核上节摘要、两变体各 95 制品、48 份源资源、三课 10／7／6 步与 13 题。重跑工具测试 53 项通过。平台独立签名，未下载平台包。此次仅改文档，按授权在提交后快进 main 并推送全分支，结果以 Git 记录为准。[交接](plan.md#x-2-下一批待办)
