# 开发历史

更新：2026-11-18。此文件只记录有日期的过程／方法／结果；现状归technology_stack、状态归plan。原始命令、失败轮次、来源、审查裁定与旧措辞全部按下列不可变Git索引保全。构建日志、截图和设备原件为忽略的本机证据，不保证克隆可取得；历史“未实现／仅本地”等不作现状。

## 无损归档与逐字恢复

本轮整理前七文档固定在提交 **312d68a2c990b45235f7ecd6785ce6a4fe812221**（原A00-T05累计成果），全部是后续整合的祖先。下表SHA-256可校验逐字原件，不依赖临时备份或可变main；正文仅压缩重复叙述／完成步骤索引，不改历史事实、编号或未完成要求。

```sh
git show 312d68a2c990b45235f7ecd6785ce6a4fe812221:history.md
git archive 312d68a2c990b45235f7ecd6785ce6a4fe812221 AGENTS.md design.md technology_stack.md plan.md history.md README.md THIRD_PARTY_NOTICES.md
```

替换文件名可读其他原文；plan完成项链接直达该提交的原始行号。前次2026-11-12归档基准`d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4`及更早细索引仍完整保留在本轮基准history.md L137–186，形成可递归追溯的原文链，未删除Git对象。

| 基准原文 | 字节／SHA-256 |
| --- | --- |
| [AGENTS.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/AGENTS.md) | 12168 / 29ac8d3240e080c9a2a08142ac0879a87ccd0b5193d9617526bb6281f5fa2494 |
| [design.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/design.md) | 24564 / 267ed616b48c6cef23809bda19ff1af65b0054803e8a070ac1967025ca340f9d |
| [technology_stack.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/technology_stack.md) | 54900 / 5faae36e4ffaf0c2a443fad09a9925554dd197ba630017271b1b09fb202d1e82 |
| [plan.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/plan.md) | 55808 / 2b3949910c1fca2f67c20e6b2bfe6ab9309cc3c1945e1df4fb161f4452113bc5 |
| [history.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md) | 69506 / d8fe0cffaa2255ad4d7caebd49495ad07300dd94b40684328b955b28575f0b0c |
| [README.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/README.md) | 8562 / 29330259f0945e9953579cc57dd80e8eafbbf48620284c9657880638c90a7705 |
| [THIRD_PARTY_NOTICES.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/THIRD_PARTY_NOTICES.md) | 12910 / 1109fd20877377cceba54787fa6f6c12f66572b478b79d43e834b772d1a52c9d |

以下覆盖归档history每个二级事件；全部子标题、命令、逐轮日志说明和外部来源均在对应原文范围：

| 归档事件 | 原文行号 |
| --- | --- |
| 2026-11-09：立项、原型与七文档 | [L5–8](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L5-L8) |
| 2026-11-09：P01、首次远端同步与A00-T01 | [L9–14](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L9-L14) |
| 2026-11-09：P01-T03赛程、真机候选与A00-T02 | [L15–22](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L15-L22) |
| 2026-11-09：P02预检、安装与许可中断 | [L23–30](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L23-L30) |
| 2026-11-09：钩子、分支规则与独立准备 | [L31–38](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L31-L38) |
| 2026-11-10：飞书工具、官方澄清与A00-T03关闭 | [L39–44](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L39-L44) |
| 2026-11-10：P02恢复、构建与整库同步 | [L45–54](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L45-L54) |
| 2026-11-10：P03原生能力验证 | [L55–60](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L55-L60) |
| 2026-11-10：P04数学与判定 | [L61–66](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L61-L66) |
| 2026-11-11：P05内容、状态与存档 | [L67–78](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L67-L78) |
| 2026-11-11：P06中枢与统一输入 | [L79–90](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L79-L90) |
| 2026-11-11至12：P07投影／PCA主专题 | [L91–98](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L91-L98) |
| 2026-11-12：P08映射／原空间解析边界 | [L99–108](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L99-L108) |
| 已验收APK与证据索引 | [L109–122](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L109-L122) |
| 2026-11-12：远端补齐、七文档全仓审计及整合授权 | [L123–136](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L123-L136) |
| 无损压缩与逐字原文索引 | [L137–186](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L137-L186) |
| 2026-11-14至15：A00-T04 CLI0.7与SDK6.2迁移、功能影响调研 | [L187–222](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L187-L222) |
| 2026-11-15：P09叙事、档案与可选线索 | [L223–260](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L223-L260) |
| 2026-11-15：A00-T05 Spatial契约、可见性与公开动作 | [L261–287](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/312d68a2c990b45235f7ecd6785ce6a4fe812221/history.md#L261-L287) |

## 2026-11-09至12：P01–P08关键过程

| 项目／日期 | 方法、结果与边界（逐字细节见归档索引） |
| --- | --- |
| 立项／11-09 | 从“看见分类／维度之外”收敛为维迹／Dimensional Traces，副标题机器学习的几何之旅；一人AI辅助、每周约8h人工、零新增资源预算、私有／离线无账号。选稳定黑石中枢＋数据表示与空间变换；投影／映射优先，KNN／PCA反例可选，视觉与理解同等重要；讨论稿／参考图按用户要求清理。 |
| P01／A00-T01／11-09 | 保留MIT根f8ee0acfc09d3bd44f7582d181d9d61636c05f1a与LICENSE。首次授权push TCP超时，未自动重试；新授权单条GitHub API原子更新main并核树一致／私有性，再由API恢复Git对象，不强推。当时API成功不证明HTTPS恢复；后续代理fetch／push另有成功证据。旧重复分支仅获授权、确认完整历史后收拢／删除；现每P一固定分支、每A-T一固定分支。 |
| 赛事／A00-T02／11-09 | 当次timeline／FAQ／PDF及公开submit／booking核对：11/25开放作品提交，12/19 09:00北京时间报名／作品截止，12/19–23评审、12/24 09:00入围、12/26北京大钟寺F3线下决赛；当时预约／提交open=false，不称本轮最新网站状态。内部目标12/17候选／12/18备齐。交通住宿餐食自理，远程替代／减免无明确承诺；资源零预算既不授权差旅，也不等于用户禁止全部出行。免费OS6开发调试渠道、权限／时段／复测／费用责任未落实，P14未完成，不阻断本地开发；没有创建提醒或代联系。 |
| P02／11-09至10 | 复用M5／macOS26.6、Node／npm／Git；识别Java占位与pico编辑器。审包后持久安装CLI0.6.1、JDK21、Android SDK；实际Stage模板改用AGP8.13.2／Kotlin2.1.20／Gradle8.13／min35，未混早期WelcomeSpace参考。新登录shell与真实路径验证。setup隐下载并自动传接受许可时遇旧NDA前置，暂停草稿不计交付；仅获授权发一次咨询，不代签。 |
| A00-T03／11-10 | 授权安装lark-cli1.0.99及固定MIT技能，新shell核arm64；生命周期脚本仅审阅后执行该包。用户自行授权后只读指定问题＋3回复。官方原话题中付龙15:20确认CLI／Spatial SDK／工具链正式外发无需NDA，娄帅15:22确认遗留文字未移除；关闭具体阻碍，原文不改，不扩展为其他资源豁免／代发消息权限。回复ID／来源链接在归档。 |
| P02恢复／11-10 | 许可澄清后装Editor6.1.9／Emulator6.1.0／Graphify0.6.2；精确stdio MCP调用及P03真实Host另验，不以setup成功代Host加载。Editor headless与GUI仅工具空工程；Codegen契约失败未称通过。doctor PARTIAL／errors=[]，保留perf/context警告，不增第八指南。原模板入口、原创XML图标与许可入库，移除模板模型／图片；stop→launch解决更新后无PID，详见原文。 |
| P03／11-10 | 程序化PBR黑石、Unlit点／透明面、暖光、共享128点池、精确控件与独立窗口；观察／平面分离。ModelEntity同步构造曾致Focus ANR，分批每4点／16ms让出修复，旧模态经普通模拟器重启解除，不wipe；5 JVM＋16原生检查通过。32／64／128是enabled前缀比较，sceneTick是回调间隔，均非真机FPS／GPU测量。Tap／Drag已接入不等于手势／手柄通过。 |
| P04／11-10 | 用户单独授权旧固定分支安全快进后实现core：稳定投影／总体协方差／真实残差MSE、3×3 Jacobi PCA／子空间等价／谱退化、lift／严格>=／解析边界与判定、防御复制。41 core＋原5 app及36组NumPy2.5.3参考通过，种子20261110；独立参考不随APK。仅构建包不冒称安装验收。 |
| P05／11-11 | 用户单独授权安全快进后完成严格JSON、唯一Reducer／Service、Mutex事务、AtomicFile schema2。先写确认再发布，损坏备份／未知schema99拒写／20并发／半写中断恢复；有意义逻辑RED→GREEN，41core＋42app通过。6种存储探针只用自身目录，最后聚合报告必须含清理／Wi-Fi合取；独立审查重要报告缺陷修复并故障注入，不做二次审查。 |
| P06／11-11 | 中枢／目录／续学、固定id/tag多窗口、观察／参数／精确控件与输入合并。顶部系统标题拦截关闭→下移按钮；反馈固定、正文滚动、SegmentControl分组、浅前景；按当前真实窗口命中，不猜FOV。105 JVM＋7工具通过；初包全流程与最后浅色标签补验分包记录，原件／无线／普通启动恢复，真机未测。 |
| P07／11-11至12 | 投影原始／重构／二维板／残差、真实PCA往返、4核心题与零方差／迁移／帮助来源；材质最后引用归零后复用曾崩溃，toGlobal持有并在owner销毁close，覆盖2→1→8→1。关闭动作仅接受不算已关，补屏障RED→GREEN并等淡出，完整原生流程通过；独立审查Important修复，无延期Minor。 |
| P08／11-12 | 连续显式映射、原空间严格>=边界／72段圆／退化说明、8样本目标／预测和独立探针、4题回顾。静态网格也分批让出以免启动ANR；中断初始化私有资源由InitializationCleanup幂等清理，不以协议测试冒称原生内存实测。159 JVM＋15工具与最终完整原生课程／恢复通过，自动化498.742秒非学习时长。 |
| 整理／11-12 | 遍历122追踪文件，补齐检查无远端独有文件，LICENSE blob一致；用既有127.0.0.1:7897代理fetch，不改永久配置。归档d5188bc，七文档313792→171716字节，49个T项／步骤／验收完整核对；审计提交31c51d4，授权单次ff-only汇入main，再收据bbab125，单次atomic push同步全部11本地分支，核远端SHA／私有main。重建ec22ef…只属主机验证，未冒记模拟器。 |

赛事历史来源：[timeline](https://spaceprogram-cn.picoxr.com/#timeline)、[FAQ](https://spaceprogram-cn.picoxr.com/#faq)、[规则PDF](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf)、[booking](https://spaceprogram-cn.picoxr.com/api/booking)。官方许可澄清：[原话题](https://applink.feishu.cn/client/thread/open?open_chat_id=oc_5e41befe5c910b51230a7fe336532d25&open_thread_id=omt_1997217e728e1ba2)。精确读取日期／原文摘要／咨询授权／回复ID按归档，不将旧读取称本轮复查。

## 2026-11-14至15：A00-T04工具／SDK迁移

用户指定CLI0.7升级及影响调研，随后明确同时迁SDK6.2.8；issue/a00-t04从bbab125首次建，无merge。更新器直连超时曾删除CLI入口；读取失败状态后用已校验的同版本官方包恢复持久安装，代理只逐命令设置，新shell验真实入口。setup准备General0.2.0／Spatial0.7.0及CN APS0.1.7／Auth0.1.21／Release0.1.10／SGS0.1.13，4入口可用但未登录／生成／交易／上传；Unity入口未找到如实保留。configure前后保全AGENTS、移除额外根指南、合入SDK入口和官方机器文件忽略规则。

知识6.2 pull／use与MCP健康→显式激活→查询→恢复分别成功；SDK6.2.8与OS6.2匹配。保留AGP／Kotlin／Wrapper，原源码兼容；debug／release各95物理artifact中11项PICO升级，84项坐标／SHA不变，POM／内嵌许可全文复核。Editor6.2.7仅安装／doctor可用，未启动证据不沿用旧GUI。root doctor久候根因为插件git fetch直连，逐命令代理后PARTIAL／errors=[]；不为全绿改项目范围。

新AVD Dimensional_Traces_6_2、Emulator包6.2.1、guest6.2.0／API36、ro.boot.qemu=1。首轮投影末尾logcat环覆盖了早期几何标志，报告false且恢复true；按当前产品PID关键点及时存主机，3项工具RED→GREEN，18 Python通过，保留完整几何断言。随后同一9fb1ab…包投影299.203秒／映射314.804秒完整流程、四个检查／恢复标志true，crash空／无新增ANR，移除测试APK；独立审查无Critical／Important／Minor。f07a14b本地提交；当时未merge／push。

裁定：长任务托管须明确选择，默认直接开发；Three.js迁移不适用于已原生工程；在线SGS只是P10素材候选，额度／输入／分发权须另核。未启动托管Run／重写工程／引入生成资源或运行时联网；P09→P10→P11顺序不变。

## 2026-11-15：P09档案与自由学习

从f07a14b首次建phase/p09-narrative，用户审看稿后要求“增加一点科幻悬念”；原创archive.json成为第4内容JSON，保留原clueId与schema2。ArchiveRules、严格内容校验、临时路由／匹配、存储幂等／失败回滚等有RED→GREEN；非法／过期动作不改数学反馈，延迟直接查看必须匹配当前片段，独立审查Important修复；1项准备失败普通启动／失败报告Minor留P13-T02，无二次审查。

原生脚本使用ROM公共query／act，不加辅助服务／猜坐标。文本同时匹配按钮与其他状态导致TARGET_AMBIGUOUS→按当次实际角色／名称取node/actionId；不可见目录项→按公开ScrollView有界滚动；SegmentControl不套Button角色。performed后即使观察失败／CLI非零也不重放，补4项动作保护。全部失败报告保留、每次原件／Wi-Fi／启动恢复，不把动作发出当通过。首个完整业务包c320f9…早于后续紧凑阅读／提示修订，归档保留全部包／轮次，不借成绩。

内联预览似缺背景／标题曾误判为Compose缺绘并试验重绘；独立ImageIO读原PNG证实完整像素，已向用户纠正并致歉，无依据的invalidate／离屏合成全部撤回。保留紧凑阅读、重做、循环提示和切页滚动复位。按模拟器用--spatial 1920×1080，新只读PNG保护核同色面／标题保留，4项故障测试通过；阈值只发现明显损坏，不证明全部视觉质量。

最终57core＋124app＝181 JVM、26 Python与构建／lint通过；05e0d0…同包完整收集、schema99保护、零线索两专题浏览和空间视觉三报告通过，原件字节／不存在清单、Wi-Fi／普通启动恢复，crash空／无新增ANR。22841e7本地提交；当时未merge／push。CLI0.7全仓旧3D契约缺口登记A00-T05，未用P09二维控件成功冒称3D通过。

## 2026-11-15：A00-T05契约与真实可达性

从22841e7首次建issue/a00-t05。临时只读暴露CLI自定义解析器错误节点，定位合法Kotlin写法支持限制；用等价语法保留seed／ready／dispose与分批让出，不改安装CLI、删除源码或伪造排除。匹配6.2官方指南／样例／API与6.2.8实际AAR确认主线程、AccessibilityComponent.value及setAccessibilityActions全替换；知识查询激活／恢复成功，图关系不作API保证。

为正式点／平面／4附件及旧P03点／平面／控件owner补描述、当前值、稳定槽位ID和实际动作。样本复用ToggleSample，平面复用Nudge／Act；InputAdapter.offer只同步确认共享队列受理，执行再次拒过期context，true不保证落盘，原生状态／磁盘另核。3项输入测试RED→GREEN；一次fixture误在锁定mapping.entry期待调参，修为可调separate，不改正确的锁定逻辑。数学／评分／schema／预算未变。

静态与runtime-audit首次找到6个正式声明却普通query缺点；公开ROM树证明点1[261,-3143,412,-2992]、平面[-294,-6104,3854,-1956]超出宿主2560×1440，visibleToUser=false。错误extra-data key先被ROM拒绝，后用公开SPATIAL_NODE_DATA_V1，未把错误JSON当树。SDK以root相对x/y线性换算而非FOV透视；附件1px中心fallback不证明模型可达。getOrigin为RestrictTo，未调用、强设visible、用空几何代理或include-hidden过验收。

公开Modifier.scale3D(10)与真实内容根／附件位置尺寸逆变换0.1保持世界积恒等、数学／观察／镜头不变。最终同场1920×1080原PNG比较2073600像素中2073552完全一致（99.99769%），其余通道差≤10，平均绝对通道差0.000013；只读ImageIO，不改图。普通点／平面可见、真实动作和8→4→8复用通过；其他密度／新布局／头显须重验，不称SDK通用修复。

官方Contract的9候选7项直接推导，2条计算ID家族按真实SDK声明／anchor／digest完成，保留unresolved、0排除，project-audit0error／0warning。CLI每声明只有1个标量代表，另逐实例核唯一ID／值／标签／click、禁用消失、hidden／截断拒绝；query最多100项，128点用有界公开ROM snapshot，不读私有ECS。切步后重复关自动关闭窗口的工具失败已修；数字化动作key“5”触发CLI e.trim错误，改用新快照node/actionId，不猜key／重放。

P03临时入口只在构建时将Main的DefaultStage换为SceneHost(remember { PrototypeController() })，finally逐字恢复，不提交测试入口或装伴随服务。fe8b336a…包只验旧owner／32→128→32、样本32／128及平面动作（40.873秒），非正式课程／旧独立窗口全功能验收；随后重建／重装正式入口。正式6声明与P03 3声明按场景并集覆盖，不称单次capture全仓绿灯。

e9e2d49e…最终产品spatial76.683秒（含PCA后generation／动作刷新、参数回手动、观察不改数学）、learning71.377秒、visual56.0秒均passed及四个检查／恢复true，crash空／无新增ANR；原件字节／不存在清单、Wi-Fi／普通正式入口恢复。184 JVM、40 Python、构建／lint0error／21warning／1hint，无实验opt-in／新依赖／联网资源。契约补全4项、运行节点／动作／公开树／恢复10项工具回归均有RED→GREEN；额外强化“无线恢复false必须失败退出”，避免JSON false却打印成功，40项复验通过。

一次独立整分支审查无Critical／Important，1 Minor：P03原始及规范化点池快照被恢复启动查询覆盖；全池断言确实执行通过，现存摘要不能重读全部128项原始属性。留P13-T02补分场景快照／检查数，不把摘要当原树，无第二次审查。TalkBack／Switch Access／Voice Access、头显命中／佩戴留P14；未测密度／布局和旧验证台其他窗口不外推，P09准备失败Minor未改，私有原件仅由实际严格恢复器逐字核对，不向审查者暴露。312d68a本地提交，A00-T05关闭，A00仍因T02未完成；当时未merge／push。

## 确切APK与本机证据索引

每行SHA只对应当时确切产物／范围，不保证重建字节相同。报告位于忽略的app/build/reports/，不是随Git分发；主机测试、模拟器、真机和学习效果不互相替代。

| P项／证据（均app/build/reports/下） | APK SHA-256 | 实测范围 |
| --- | --- | --- |
| P03 p03-final/ | 6de0bcd6efc2d69b2c1a858cf91046be3195480da6cdbae30f2d04c95d5d8b80 | 原生验证台、状态／滑块／窗口／点数开销 |
| P04 core测试／构建 | 69a8343fac063cd979b72ddcda12654f03cb9339851f2e1a84692e8b50e5f16e | 仅构建，未安装该APK |
| P05 p05-final/storage.json | 15f10145ef9804bc40629ab01d3a721fa5e1ac323df3731bef83126f13d3b2f9 | 6存储模式，checks／cleanup／wifi true |
| P06 p06-final/verification.json | 2eb11a19659c6473ea63d64822503574ad92b5df24f5424c1fc3942fe2563491 | 全流程四标志true |
| P06 p06-layout-final/verification.json | bd2a5cec3e6981b791b5ef9c5540794da9fd6d35ad978f965beccc4c64dc7a78 | 最后浅色标签修正，仅布局补验／既有protected-exit |
| P07 p07-accepted-course/verification.json、p07-final-layout/ | c2f7ab5edf8843bbdd4cd532af2e8d24666e3fbe5294184e344adc8a4dcc7a3e | 完整主线／恢复＋最终布局 |
| P08 p08-final-course/verification.json | cad0a9cca142c5c68c633aaaba86e141ee9d10e0707b4c59f1e7f4c5b9cb1aeb | 最终完整映射课程／四标志true／无新增ANR |
| A00-T04 a00-t04-sdk628-p07-checkpoints／a00-t04-sdk628-p08 | 9fb1ab114063ec5694158637c2215bab732250903fb05fed6b9237e68e62a657 | SDK6.2.8两专题完整迁移回归，非旧6.1包 |
| P09 p09-verified-{visual,full,learning} | 05e0d00b232d594460be5552044931a313d969de3fb5c82cbddda9a1304eee74 | 同包空间视觉、完整收集／保护原件与自由学习 |
| A00-T05 a00-t05-legacy-public | fe8b336a87b60d8010bcfe09a5972c90a6cb3abc77681518ae1689af7266785c | 仅临时P03入口owner／点池，原文快照留存Minor不隐去 |
| A00-T05 a00-t05-{spatial,learning,visual}-accepted | e9e2d49e28cbaf349c11c030df4ccddb6332ff9b65b9dc0737e5b52d52c6b43e | 最终正式产品三回归；目录逐项为a00-t05-{spatial,learning,visual}-accepted |

## 2026-11-15：本轮七文档审计、无损压缩与整合范围

用户依序授权：七文档全仓核对／无损压缩并本地提交→所有分支merge到main→整库push。起始312d68a／issue/a00-t05干净；原文及SHA已固定于上方基准。142追踪文件逐一读取／摘要，125文本源建立声明／标记清单，全部Python／JSON解析；核Kotlin领域／存档／输入／场景／工具、4内容JSON（6数据集、3专题条目仅2可用、9题、2档案／clueId）、Manifest、Gradle、资源／许可及refs。源码／内容／LICENSE不改，临时审计清单在$TMPDIR/dt-doc-audit-20261115，不依赖它恢复原文。

完成任务转精确Git行号索引，51个T项编号／标题／状态不变；未完成任务全部步骤／验收逐字保留，完成项步骤可从基准对应区间完整取回、验收句保留正文。去除跨文档重复长过程／逐字故事稿，当前archive.json仍保留实际文字；修正设计中未实现拖放与旧反馈、技术中历史26工具测试误称当前、遗漏A00-T05工具目录、history旧更新时间等。AGENTS权限／范围规则不变；旧NDA、失败与缺口不删改，P13两Minor与P14未验收保留。

本轮强制重跑`./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug :app:docAuditRuntime --offline --rerun-tasks --init-script <临时只读依赖审计脚本>`成功，29秒／85任务执行；57core＋127app＝184 JVM、40 Python通过，lint0error／21warning／1hint。两运行变体各97解析项（含自有core及重复），95唯一外部artifact坐标／SHA逐项匹配dependencies.json；66内嵌notice原文字节及APK内4内容JSON／legal匹配，无INTERNET、allowBackup=false。新debug APK为a14db5f57c7cac63dc0631b5ef2e1488f1b687c9e6b7b4b3665c05f357bd0ac0，仅重建未安装／重跑模拟器，不冒记e9e2d49e…的原生通过。

GitHub只读核仓库私有、默认main；经本机既有127.0.0.1:7897代理fetch origin，无新远端差异，未改永久配置。全部14本地分支及已取回远端引用均为当前累计HEAD祖先，无tags；因此预定在文档提交后由main执行一次`git merge --ff-only issue/a00-t05`，覆盖所有分支历史，不删分支／强移引用／rebase／cherry-pick。随后预定单次`git -c http.proxy=http://127.0.0.1:7897 push --atomic --set-upstream origin --all`同步同一私有origin的全部14分支，不force／删远端／公开或发布。每条单独完整执行，成功或失败均耗尽该条授权，不自动重试；实际合并／推送收据后续以Git与本轮回执核对，不预记成功。

审计提交前七文档共178414字节（原238418字节，减少25.17%）；所有51任务编号／标题／状态及验收句核对，21个未完成任务正文逐字保留，30个完成项的原步骤区间／摘要逐项校验。全部原文可从312d68a精确恢复，非七文档文件SHA均不变；本地链接／归档行号／XML及Git对象完整性检查通过。

**本轮本地提交／整合收据：**第1项审计提交d006ce9fa3852c7d8e15a3205d19a854a48652a6仅改七文档；随后在干净main单独执行一次获授权`git merge --ff-only issue/a00-t05`，bbab125→d006ce9快进成功，该次merge授权已耗尽。全部14本地分支及已取回远端tip均是main祖先，两个--no-merged与`git log --all --not main`均空，main与审计分支树相同；Git对象无缺失／损坏，不清理未引用blob。无分支删除／强移引用／强推。

本main收据提交只同步plan当前分支和实际整合结果，源码与已验证树一致。本收据先于第3项push，不预记远端成功；单次同步命令为`git -c http.proxy=http://127.0.0.1:7897 push --atomic --set-upstream origin --all`，目标14个本地分支、同一私有origin，无tags／删除／可见性改变。执行结果由本轮终端回执、远端逐ref SHA与GitHub私有／默认main核验闭合；失败不自动重试，不为在提交中记录其自身上传再追加push。

## 2026-11-17：P10-T01美术素材接入（未构建）

用户提供本地素材包`Dimensional-Traces-P10-Art`（与仓库同级，未入库），先审内容是否够用，再按用户三项选择接入：入口标记只做装饰、UI图标转换并用于对应按钮、先尝试在Agent沙盒编译。分支`phase/p10-art-audio`自干净main f3b4c45首次建立；沙盒git切换分支时残留空`.git/index.lock`，经用户授权删除，工作树无其他改动。

**接入内容：**GLB原样复制到`app/src/main/assets/models/`，SHA-256：monolith 5f756d3c142aae11479a73c8f844345965e161bfb9ef3be8aa7992944f2d5abd；plinth 950b7f592d696a7c7328018b9ea422afdc45c87d838ec1383e5c0dd417b2a927；megastructure 364c73ed73e2ac326dad778e010716f71d02bbd16da2517999d227ea00803df5；marker_projection a023acdf35e9b53f0c9fd8d5951c73539b56810410f1e4a7e2640b6e6fe76dd3；marker_mapping 2b6192adbac83d44d54582424da0f0eccac4b66e79923c13664cb34059680371；marker_archive f9d2fff537e4780d1ea6a48c7c83b1078b12c856fc63ab198c5267e1e03c258d。合计约6.0MB；三个标记各自内嵌同一套stone贴图（与monolith／plinth共4份重复），后续开销优化可先去重或改ASTC/ETC2。三角面：黑石54、底座94、巨构602、标记各80。启动图标原样替换；6个UI SVG手工转VectorDrawable，ic_projection虚线按dasharray 1.5／2展开。

**方法与取舍：**模型在课程对象与无障碍发布之后另起协程加载，避免模型I/O拖住initial／update；任一模型失败只记`P10 art-load-failed`并保留程序化替身，因此不会因资源问题丢失黑石或学习对象。标记位于Hub面板下方(±0.30,0.95,−2.45)，比面板平面退后0.1m，防止0.2m深的标记穿到面板前；面板实际米制尺寸未知，是否与面板重叠须模拟器确认。未引入P10Palette.kt：除黑石底色外色值与现有一致，无消费者时不新增重复主题对象；黑石替身底色同步提亮。

**API核对：**PICO 6.2.8在线文档（Entity.loadSuspend支持asset://、.glb；Button.leadingIcon；Icon(Painter)）及Volcengine仓库下载的core6.2.8、design6.2.8、ui-android2.1.2 AAR字节码（javap）确认实际签名与painterResource存在；未调用私有API。

**验证：**仓库40项Python测试在沙盒副本通过。沙盒aapt2（Linux x86_64，经qemu-user运行）`compile`整套res成功；6个图标转换前后经cairosvg栅格比较，平均alpha差≤0.061%。沙盒Gradle因代理对repo.maven.apache.org返回403无法解析依赖，未用镜像绕过，故**Kotlin未编译、JVM单测／lint未跑、未上模拟器**，Spatial契约（含NativeLearningScene源码哈希）须本机`python3 tools/spatial_contract.py`刷新后重审。P10-T01保持未勾选。

## 2026-11-17：P10-T01本机构建与模拟器验收（视觉方向待用户核对）

接上节4555770，分支`phase/p10-art-audio`开工时干净。本节只记模拟器emulator-5554（Emulator6.2.1、AVD Dimensional_Traces_6_2）与本机主机结果，不代表真机。

**构建与网络：**首次完整命令编译、184 JVM（57core＋127app）与debug／androidTest打包均通过，仅`lintAnalyzeDebug`解析lint-gradle31.13.2依赖（groovy3.0.22、kotlin-stdlib2.2.0等，缓存中没有）失败。原因已证实：会话与macOS系统代理127.0.0.1:7890出口IP被Maven Central以403拒绝，响应正文为Sonatype“IP因过量／自动化消费被封”说明，并写明换IP、改UA或绕代理会升级处理。因此不再尝试任何绕过、不改镜像或永久配置，**lint本轮未跑**，待用户换用正常网络后执行原命令。其余任务用`--offline`完成。Desktop在iCloud同步，构建目录反复出现“名称 2.ext”冲突副本，AGP在parseDebugLocalResources拒绝`ic_launcher 2.xml`；只删除app/build、core/build下这类副本后重建，源码树与APK条目均无带空格文件名。

**最小修正与新增日志：**Kotlin首次编译即通过，无API修正。`dress()`按SystemClock.elapsedRealtime记录每个模型`ms=`及`art-dress-done ms=`，失败日志也带耗时。Hub首测（4555770位置y=0.95）截图`app/build/reports/p10-t01/hub-markers-y095.png`显示0.26m高标记上半部被面板下沿挡住；按投影反算面板下沿约y≈1.10m，三标记只改SceneArt的y：0.95→0.75（x、z不变），复测顶部低于面板下沿约25px，不重叠、不遮挡。其余布局、替身回退、协程加载、装饰属性均未改。

**静态契约：**`python3 tools/spatial_contract.py`＋`pico-cli accessibility project-audit --project . --format json`：0error／0warning／0info，passed=true，候选9＝直接7＋动态家族2，排除0，与A00-T05一致（加耗时日志后再次刷新同结果）。

**最终包e1f3f1b3ef0553e387f5851fd8b0f43b8675a67b946ce54e36379e02c5998f4a**（`--offline --rerun-tasks`重建，184 JVM、40 Python通过）上：`verify_a00_t05.py`（62.652秒）、`verify_p09.py --learning-only`（71.017秒）、`--visual-only`（50.77秒）均passed，四个检查／原件／Wi-Fi／普通启动标志true，报告在`app/build/reports/p10-t01-{a00t05-spatial,p09-learning,p09-visual}`。`verify_p09.py`完整收集在中间包8dca05cf…上连续两次、在main f3b4c45的APK（71c2976d…，同脚本）上一次，均在第141行进入投影后点“讲解与目录”报TARGET_AMBIGUOUS（未执行动作，三次恢复标志均true）；只读探针证实进入专题后约0.6秒公共快照有两个同名Button，约1.0秒后只剩一个。问题早于P10，登记A00-T06，不在P10改脚本或产品。注意main对照报告的apkSha256字段读的是仓库路径APK，不是实际安装的main包。

**模型与画面（emulator）：**6个GLB全部`art-loaded`，无失败。场景局部bounds：monolith中心(−1.35,1.35,−3.2855)半宽(0.29,0.875,0.1645)；plinth(−1.35,0.435,−3.30)／(0.39,0.04,0.30)；megastructure(−0.0375,2.755,−3.875)／(5.7125,3.755,0.095)；三标记中心(±0.30或0,0.88,−2.45)／(0.1016,0.13,0.1016)。Hub只见模型版黑石／底座，无新旧双份；缺monolith时替身出现，证明加载成功后替身确已停用。巨构只在画面两侧呈比背景更暗的轮廓（RGB≈2,2,2对背景4,6,10），可见但很弱，不挡Hub面板、记录板、学习平面、标题或读数。投影／映射中标记隐藏。专题走查脚本（/tmp，复用仓库ArchiveDriver与ProgressBackup，原件／Wi-Fi／启动恢复true）完成投影1／3／6步、实验控制、参数“平面偏航 +”（frame yaw=5、mse=4.0）、重置实验与映射1／3步；点选与平面公开动作由上面A00-T05报告覆盖。拖动手势在模拟器不可直接验证。

**黑石明显偏暗（待用户决定，未改素材或颜色）：**模型版黑石正面RGB≈(4,6,9)，与背景(4,6,10)几乎相同，只剩光缝和底座边框可辨；旧替身为(50,65,87)。原因在素材：stone_basecolor均值sRGB(36,45,60)，约线性0.017–0.045，旧替身底色0.14–0.235；emissiveFactor仅0.0027–0.0079。ORM通道均值R242／G180／B32，对应遮蔽≈0.95、粗糙≈0.71、金属≈0.12，与设计值一致，未见ORM错位。不符合AGENTS“暗色仍须看清黑石轮廓”。

**unlit观察：**光缝沿1.4m高度69个采样完全一致(201,155,80)，底座边框、标记环同样均匀，说明KHR_materials_unlit未受点光照影响；但颜色比glTF因子按sRGB换算的值暗且灰（光缝(255,168,74)→(201,155,80)，nodeLine(76,210,242)→(108,182,199)，边框(97,145,184)→(83,123,158)），旧替身光缝为(243,172,92)；色差原因未查明，是否调亮由用户决定。

**图标：**6个VectorDrawable显示为与按钮文字一致的白色，按钮高度、Hub与面板布局与main截图一致；首次启动Hub面板最下一行按钮被滚动区截断，main截图同样如此，非P10引入。

**开销（emulator）：**debug APK main 33,916,824字节→P10 40,085,249字节（+6,168,425，+18.2%）；6个GLB原始6,243,364字节、APK内压缩后6,146,904字节（PNG几乎不可再压）。三角面合计990（黑石54、底座94、巨构602、标记各80）。贴图共22张全为512×512 PNG，去重后10张；同一套stone贴图（basecolor185,850＋ORM312,908＋normal611,505＝1,110,263字节）嵌在黑石、底座和三个标记共5个GLB里，重复4份约4.44MB。冷启动各5次（ActivityTaskManager START→P06 scene-created）：main均值1644.8ms（1626–1665），P10均值1714.6ms（1695–1746），约+70ms；P10到全部美术就绪均值1906.2ms，dress总耗时179–210ms；单模型18–53ms。安装后第一次启动monolith为128ms、dress 368ms。日志在`app/build/reports/p10-t01/timing/`。未测内存与GPU帧时间。

**截图基线（原件，未加工）：**`app/build/reports/p10-t01/baseline/`下hub、hub-return、projection-step1／3／6、projection-controls、mapping-step1／3（最终包、--spatial 1920×1080）；对照图main-f3b4c45-hub.png、hub-markers-y095.png、fallback-no-monolith.png。

**失败回退：**本地临时把monolith.glb移到/tmp后构建0cbd92ad…，日志`art-load-failed id=monolith ms=3 ResourceLoadingException NO_ENTRY`，替身黑石与光缝显示，其余5个模型照常加载，同一走查passed且恢复true。随后原样移回，SHA-256仍为5f756d3c…，工作树无残留，回退包不提交。

P10-T01保持未勾选，等待用户核对视觉方向。

## 2026-11-18 · P10 环轨观测站与离线声音

用户此前交由同伴负责P10，11月18日审看首稿后授权AI在固定分支继续开发，要求扩大原生科幻场景，并在首轮观测站预览后指定低调黑金。取回远端首稿`2f136c5`并跟踪`origin/phase/p10-art-audio`；此次开发、构建与提交均在该分支本地，未执行merge或push。

- 新模型用确定性Python生成全周星空、条带风暴行星／环、118座塔、多层甲板、舷窗、桁架、刻度双轨和黑石星盘。首次引入带纹理大网格时，模拟器在Assimp顶点色导入中触发SIGSEGV；独立图元、局部16位索引、独立Float RGBA访问器解决。黑金版GLB为5,066,564 B、106,286个三角形、130,164个局部顶点、7个图元、2个材质；单独再生与提交字节一致。首稿远景为602个三角形。两版同机debug APK从40,085,249 B增至42,941,137 B（增2,855,888 B／7.1%）；新版六个模型的ZIP压缩条目共7,271,459 B，19个音频条目共981,000 B。黑金版一次模拟器启动观测站1226 ms，全部六模型1602 ms；这是导入时间，真机帧时间与显存留P14。
- 17段普通话逐步讲解覆盖投影10步／映射7步，另有环境循环与短反馈。全部19段经FFmpeg实际解码，旁白4.57–13.43秒，共128.63秒。三轨分档、静音、重播、切步、前后台与退出由唯一音频控制器管理。schema3从v1／v2继承原总开关与课程记录。回归先复现健康迁移覆盖旧异常备份，修订后仅损坏／可恢复异常触发异常原件副本。
- 主机离线构建debug与androidTest，57 core＋130 app JVM、40 Python通过；lint 0 error／13 warning／1 hint。Spatial静态审计0 error／0 warning／0排除。最终debug APK SHA-256为`5aa1b4dabdf20c95ce0fbcfff1b72be41b73697d90c21da09a897ad66898ae30`。
- 本机报告位于`app/build/reports/p10-observatory/`。同机首稿FOV在`app/build/reports/p10-preview-2f136c5/hub.png`。选入仓库的黑金版`media/p10-observatory.png`是1920×1080模拟器原生视场原件（SHA-256 `5fcb023a8cf8da91b76a3502a3bcb01c90f8474108f50c5ea8b7414135ac3f06`）；所有其他原图与设备进度备份保留在忽略目录。模拟器设备为emulator-5554；人工听感、佩戴舒适度、头显暗部及立体透明面未作实测。
- 黑金版P10脚本在飞行模式验证六个GLB在本次PID加载，17步中的投影讲解可播／重播且只有一个旁白；切步释放、音量零及总静音、静音读字幕、映射参数t=1及h=−1／4、退出无活跃播放器均通过。系统Home键在本ROM先弹“返回主界面”，通过已发布的“确定”动作后再查静音，返回前台恢复环境声。最终检查、原进度、无线状态和普通启动恢复全部为true；无新增产品ANR／crash。
- 用户核对黑金版截图后明确“采用这版黑金方向”。P10美术收口，P11实际学习试用另行开展。
- 同一黑金APK复验A00-T05正式产品七个场景、十次公开空间动作，投影点池8→4→8、PCA参考／手动切换、映射高度步进和点8均通过。P09视觉回归完成档案目录、匹配、两级提示、片段与结尾五张原图及固定标题／表面像素保护；两套回归的进度、Wi-Fi与普通启动恢复均通过，模拟器留在中枢。

## 2026-11-18 · P10-T03 中枢底部按钮

用户在已有学习记录的中枢观察到两个按钮仅露出顶部。模拟器原图复现：续学入口单占一行，设置与退出超出700×600dp面板的滚动视口。回到P10固定分支修订Panel，新增固定底部区域，中枢把档案／续学并排放在第一行、设置／退出放在第二行；仅正文随内容滚动，按钮最小高度仍为54dp。没有新增存储字段。

本机以保留数据方式更新至debug APK `b53ed3c048f336a8dc6cce90de6de7eca11e9f460b2516a61bf19a4e7cf16d5c`。在emulator-5554原学习记录上对照1920×1080视场，四个按钮完整出现；不滚动直接打开设置、退出确认（取消）和档案并正常返回，点验前后progress.json摘要一致。对照原件见`app/build/reports/p10-hub-footer/{before,after}.png`。README所用首页原图更新为修订后无进度视场；上一版原件可从`31f84ff:media/p10-observatory.png`取得。

离线构建、130项app JVM测试及lint（0 error／13 warning／1 hint）通过。P10模拟器回归已加入有进度首页截图、免滚动的设置与退出动作；本轮完整回归通过，原始进度、无线状态和中枢启动恢复均为true。

## 2026-11-18 · P10-T03 课程与辅助窗口内容裁切

按用户反馈复查中枢以外的界面。原课程摘要把导航放在长文末端，实验结果面的数据入口随指标下移，讲解目录及逐点列表采用连续滚动时，静止视口有时只露出按钮上缘。将课程导航、数据入口、控制页签、清空确认与匹配操作放在对应面板固定区。正文按实测行高分配整页，保留原生滚动／无障碍动作，并提供正文前后翻页；切步、切控制标签及切换样本清单复位正文。讲解使用双列目录。已有学习数据格式和空间面板的默认尺寸沿用。

emulator-5554保留数据安装debug APK（42,941,137字节），设备base.apk与构建件SHA-256均为`372c8c216a227b75f9d667ea48e6d93caf16277664fecadf44a65f00a562ccc9`。新回归`tools/verify_panel_layout.py`从中枢逐一点开六个辅助窗口，验证设置清空确认可取消、档案两级提示后可直接查看、两个数据窗各自的样本8／全部8条／正文前后翻页、两个目录末项可点选并回到第二步、自检解释及尝试次数确已保存。初版脚本误点已选中的自检页签，该状态没有公开点击动作；改验实际解释和检查行为后通过。报告及12张1920×1080原图见`app/build/reports/p10-panel-pages/final-windows/`。窗口点验后原进度、Wi-Fi与普通启动均恢复。

离线assembleDebug、130项app JVM测试、40项主机工具测试通过，lint为0 error／13 warning／1 hint。Spatial静态契约含9项、零排除，project-audit为0 error／0 warning。头显的佩戴与操作验收仍在P14。

同一APK亦通过P10美术与声音回归（报告位于`app/build/reports/p10-panel-pages/final-course/`），覆盖课程切步、播放与静音、映射参数、设置和退出；原进度、Wi-Fi与普通启动再次恢复，无新增产品ANR或崩溃。

## 2026-11-18 · P10-T03 程序文案与讲解

逐页检查两门课程的17个步骤、9道自检、两份虚构附注，以及中枢、辅助窗口、空间读数和无障碍说明、存档与退出提示和保留的实验台。删除摘要与回顾中重复的认证说明，反馈直接写观察结果、公式或下一步。平面重构用具体点解释，方差比例写明分子与分母，映射围绕样本高度和阈值展开。保留答题选项、独立／提示／参考后的记录和清空确认。

10个步骤改了讲解，已按新文字用原离线CMN音色重新生成10段旁白。核对课程／练习ID、答案、阈值、数据及其顺序；逐字节比对APK中的4份内容JSON与19个音频，并逐个解码。最终安装包SHA-256为`f345b3c22f11b7703b574df1754b6a3296b1260d448f52f70867af8aae68bed1`。离线构建、57项core／130项app JVM测试、40项主机工具测试通过；lint为0 error／13 warning／1 hint，Spatial静态审计为0 error／0 warning。

模拟器逐窗回归在文案首包`17fa5aa1…`通过。对照原生可点选对象后，把投影入口说明改为“点一个原始样本”，并同步入口旁白。最终包在emulator-5554复验两专题正文、统计、回顾、字幕与声音，以及未知版本存档提示、退出和原件字节。报告在`app/build/reports/p10-direct-copy/{windows,release-wording,release-course}/`；三轮均恢复原进度、Wi-Fi和普通启动。README首页图同步为最终包的模拟器视场。

## 2026-11-18 · P10-T03 三维实验与图板间距

原视场里投影平面压到二维板左缘，课程摘要也盖住原始模型。此前修订的是面板内部的滚动区。这次合并两专题的空间定位：左右两图、各自标题、下排摘要和结果都按眼点视线与实际深度放置。三维实验预留旋转平面和分隔高度的活动范围；讲解、控制、设置、档案与两个数据窗共用中间位置。打开辅助窗时两列展开，直接切窗会关闭前一个，关窗后恢复。中枢的黑石和底座留在中枢，课程里的近景刻度环随背景移到仪器之后。坐标、阈值、样本实体和交互入口沿用。

新增视场几何回归，用包住平面四角的球体计算透视范围，含映射平面在h=12时的偏移；核对两图、标题、摘要、结果与最大辅助窗的间距。测试默认眼点及左右／上下各10cm、前后各25cm组合的八个端点。离线debug与androidTest构建、57项core和132项app JVM测试、40项主机工具测试均通过。lint为0 error／13 warning／1 hint，Spatial静态契约9项、project-audit为0 error／0 warning。

布局验收包SHA-256为`43df84ff66aa529ef601abb74733ae1e088c907ecac389db87a6fccedd1b2a9e`。原反馈对应投影第10步，原生原图在`app/build/reports/p10-stage-spacing/final-sightlines/projection-annotation.png`。同一报告还覆盖斜向平面和观察角(+60°, +35°)、映射高度12及−1与观察角(−60°, −35°)、从控制窗直接打开数据窗，以及实验中打开档案。首轮设备脚本的“观察”模糊选择同时命中了选项“移动观察位置改变类别”，改用实际标签页角色后走完全程。头显佩戴与自由拖窗留在P14。

布局验收包的六个辅助窗完成点验，报告 `final-windows/` 含12张原图。补查窗口展开时的公开节点，投影图有4个外侧样本落在SDK宿主的语义边界之外。将正式课程宿主框架从10改为20，实体和所有附件乘以对应的逆比例0.05，空间变换积仍为1。P03独立实验台使用原有框架。正式包SHA-256为`e3caef73b100707cb9833dad36f25bfd8ad11ee4df1124f070a998379e62bb27`。

正式包在emulator-5554重跑截图、样本与空间语义三组回归。控制窗展开时，两专题各8个原生样本逐个点击并读回选中值；转动观察与参数步进也生效。七个场景的公开节点审计通过。六张1920×1080视场原图对照坐标框架调整前的同场景，每张至少99.96%像素完全一致。正式包原图及交互记录见`app/build/reports/p10-stage-spacing/{release-sightlines,release-actions,release-spatial}/`。三轮都恢复了原存档、Wi-Fi与普通启动。

同一正式包逐窗复查讲解、实验控制、设置、档案、投影数据和映射数据。两专题均验证目录末项、正文翻页、样本清单、练习反馈，以及从控制直接切到设置并关窗。保存12张模拟器视场原图，见`release-windows/`，测试后恢复原存档、Wi-Fi与普通启动。
