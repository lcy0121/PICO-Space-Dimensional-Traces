# 开发历史

更新：2026-11-12。此文件记**有日期的历史事实**，不把旧状态当现状；当前功能／待办以technology_stack／plan为准。原始命令、逐轮失败、审核裁定与措辞按下方不可变索引保全，正文合并重复说明，不删除事实或改编号。临时日志／图像／设备原件仅在本机构建／系统临时目录，不冒称已随Git保存。

## 2026-11-09：立项、原型与七文档

产品从“看见分类／维度之外”收敛为暂定维迹／Dimensional Traces，副标题机器学习的几何之旅；报名名后定维迹空间团队，仍一人开发、AI辅助，每周约8h人工。选择数据表示／空间变换、黑石中枢＋关键空间变化；比较但未选分类器大目录／优化训练／多个独立世界。投影与映射优先，KNN短入门、PCA分类反例可选，零新增资源预算、核心离线无账号、仓库先私有；视觉与理解同等重要，暗部须看清黑石。不复制课件／电影美术、不许HTML或生成图冒充原生。讨论稿与生成参考图按用户指令清理；建立七文档职责与复选框计划，后新增A00处理跨项问题，不靠额外根目录稿或人员分工。

## 2026-11-09：P01、首次远端同步与A00-T01

保留远端MIT初始提交f8ee0acfc09d3bd44f7582d181d9d61636c05f1a及LICENSE，首内容提交9270701；修订fe5c4bf，后main汇总b09c5a5。首次获授权git push TCP75秒失败，不自动重试；gh认证／API可达。新授权单条`gh api graphql --input $TMPDIR/dimensional-traces-gh-upload.json`用createCommitOnBranch及expectedHeadOid原子更新main，远端c7f01b855d2c0462291108b0aa3bd37ac6715533为MIT子提交，树fef7c1ab5bac5fe6ba2d3e002888cbacfd08b1ab与待上传本地完全一致；由API元数据重建含签名Git对象并核对，保留本地历史、私有性、不强推。A00-T01关闭；该API成功当时不证明Git HTTPS恢复。

旧修订分支是在固定规则前产生；经用户确认完整保留历史，收拢P01／P02固定分支，A00改为issue/a00-t01／t03；仅普通-d删除已合并本地重复分支，远端重名清理由另一次逐命令授权完成，无强删。P02旧提交733e0f2／e38b0cb／599db96／677d40e与收拢375425c均可追溯。

## 2026-11-09：P01-T03赛程、真机候选与A00-T02

约02:05北京时间核对官网timeline／FAQ、正式PDF及公开GET /api/submit、/api/booking：当时提交／预约均open=false，**不是2026-11-12重新确认的网站状态**。11/25开放作品提交（无具体时刻）；12/19 09:00北京时间UTC+8（01:00UTC）报名／作品同时截止，12/19–23评审、12/24 09:00入围、12/26北京大钟寺F3报告厅线下决赛（无确切开始时刻）。内部目标12/17候选、12/18备齐；11/25、12/7、12/14及P16提交前再查，未创建提醒自动化。

北京／上海／广州官方调试是未开放候选，入围后的设备机会不能证明截止前P14可用。预约前端要求邮箱／凭证／城市／日期时段／姓名／电话，可填需求，未保存个人值。兼容型号、OS构建／SDK、APK安装与日志权限、时段／复测／试用人数、费用／押金／运费／损坏责任五类问题待确认；官方支持、校园／朋友免费借用未落实。A00-T02：规则写参赛者自付交通住宿餐食，未查到远程路演／减免承诺；资源零预算既不授权差旅，也不等于用户已禁止全部出行。等用户条件／必要官方例外，不预订支付或代联系，不阻断P02–P13。P14保持未验收。

来源：[timeline](https://spaceprogram-cn.picoxr.com/#timeline)、[FAQ](https://spaceprogram-cn.picoxr.com/#faq)、[规则PDF](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf)、[submit](https://spaceprogram-cn.picoxr.com/api/submit)、[booking](https://spaceprogram-cn.picoxr.com/api/booking)、[官方支持](https://picodevsupport.freshdesk.com/)／pico_devsupport@bytedance.com。当次HTML SHA-256=6523382d8be211ddbf5e280c2e8a8dd199e0794496d8c8fef4ef0a9abab450f8，PDF=9622b8bd281606d40fee951ad7ab6aeefb53868db155b8968e5a6bdebf82eb9a。

## 2026-11-09：P02预检、安装与许可中断

宿主当时M5／macOS26.6(25G72)／24GiB／磁盘817GiB，Node26.13／npm11.20／Git2.56复用；/usr/bin/java为占位、/usr/bin/pico为编辑器。CLI Primer需Java21，AGP最低17不能替代CLI要求。初参考WelcomeSpace提交28e389f5…的AGP8.8／Kotlin2.0／Gradle8.10.2／min26，后实际Stage模板替换为AGP8.13.2／Kotlin2.1.20／Gradle8.13／min35，未混用旧值。

审阅CLI0.6.1 npm包／安装流程并核SHA512 integrity后全局安装；brew OpenJDK21持久安装，用户JVM目录注册。Android cmdtools下载SHA1=112cf9618794a997ff273537d55bee02c22abffe，实际23.0内含Android CLI1.1.16717390，SDK在~/Library/Android/sdk；.zprofile保留原内容、检查语法，新登录shell核JAVA_HOME／ANDROID_HOME／PICO_HOME与真实路径／版本。工具不是Agent临时环境安装。

setup会隐式下载agent-vault6.1.2／templates6.1.0并传--accept-license；package.xml出现NDA前置，随后Editor／Emulator同类文本，不能据自动接受推定已签。停止setup／Gradle（exit130），草稿移$TMPDIR/dt-p02-stage-pending-license，不计正式工程。用户授权一次Gmail向官方咨询，主题PICO SpaceProgram2026 Editor/Emulator NDA咨询，SENT线程1a1bfb95ca0c1b45；未追加消息／签协议／放个人文件入库。A00-T03登记，独立文档准备仍可推进。

## 2026-11-09：钩子、分支规则与独立准备

用户将规则简化为每P项一个固定分支、每A项-T项一个固定分支，修订复用；commit自主，push／merge等逐条明确授权。核general0.1.1的5条Codex注册（UserPromptSubmit、PreToolUse Bash、PreToolUse PICO MCP、PostToolUse／PostToolUseFailure PICO MCP）均经ingest.mjs→pico-cli telemetry ingest-hook，默认npx缓存后台；spatial0.6.1另1条PreToolUse capture-context.mjs。合计6注册，非本仓库Git hooks，不等于6个独立脚本／获批／全行为隐私审计；不声称全本地或擅自批准卸载。

P04-T01准备仅投影规格／解析A–D，独立Fraction／浮点246断言，非正式Kotlin／SDK验收。P05-T01准备仅投影8步主线、4核心自检＋零方差／附注、稳定ID，53独立断言；45/90/90/90/120/120/120/45秒合720秒为作者估计，非空间操作／教学效果证明。此后正式实现已覆盖它们；旧准备措辞不作当前状态。

11/09历次获授权汇总main／原子同步分支均保留提交与命令原文，见本文件末索引；无自动重试／强推。用户群公告提供CLI／Unity／OpenXR／Unreal／Tripo入口，路线未变。Tripo每队5000积分／约200模型为用户转录，教程不可读／重定向循环，无到账／调用／下载／模型权利，未绕登录或使用额度。

## 2026-11-10：飞书工具、官方澄清与A00-T03关闭

授权安装@larksuite/cli1.0.99到/opt/homebrew：入口scripts/run.js，native Mach-O arm64 SHA-256=a8f652c2a62577a152467a983ec60548570fb0a08715e95fa3f579438c81885b。npm allowScripts跳过生命周期，仅审阅并执行该包scripts/install.js，不全局放开。lark-shared1.1.0／lark-im1.0.0固定提交8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，两技能目录分别8／62个文件（各含同提交MIT），无额外hooks／交互向导。新登录shell版本1.0.99；初auth未配置exit3，后用户自行授权，显式user只读指定外部群问题＋3回复complete=true；沙箱钥匙串限制用本机授权读取，不降级存储，写scope不授权发言。

[官方原话题](https://applink.feishu.cn/client/thread/open?open_chat_id=oc_5e41befe5c910b51230a7fe336532d25&open_thread_id=omt_1997217e728e1ba2)：用户问题om_x100b601ed5b8c4b0c0e2532bf78dfa0列实际包；付龙15:20回复om_x100b601813ebbca8cefcd871fe72616确认“PICO CLI, Spatial SDK及其工具链都已正式外发, 不需要签署NDA”，15:21续答om_x100b601810096c80b0eaec21ae585e8；娄帅15:22 om_x100b60182ccd6cb8b3252faf5842941说明遗留文字未移除。A00-T03关闭，按具体公开版本恢复，无需再等咨询邮件，原始许可不改，未扩大为其他素材或所有SDK条款豁免。

## 2026-11-10：P02恢复、构建与整库同步

复用CLI0.6.1／JDK21，持久安装Editor6.1.9（约805MB）、Emulator6.1.0中国区，Graphify0.6.2 uv环境Python3.11.13。setup曾Git超时、codex全市场列表3分钟久候，不当成功；限定pico-xr列表enabled，官方plugin install仅该命令用现有代理修复，restartRequired，不改全局代理。直接stdio MCP initialize／tools/list／graph_stats（7549节点／128201边）／query_graph返回6.1公开路径；P03真实Host调用才解除Host加载边界。

Editor headless ready三个连接／调用flag均true，停止临时实例；用户需要可见窗口后GUI打开临时ToolchainReadiness，实见Hierarchy／ProjectBrowser，不当作产品场景。托管Codegen仍Unsupported input contract，不虚构成功。doctor PARTIAL／errors=[]，性能依赖与七文档context警告如实保留；不为PASS新增第八指南或升级工具。

实际Stage模板工程、原创XML图标入库，不保留box.usdz／模板图片／占位测试；最初Mixed启动标记后P03改Full。首次构建9m55s／47tasks，复验28s，debug APK31320809字节，SHA-256=c8e486f1b4ea4cd4c02ab7f687a63be87641fcf1555506482bff31af7adde902，v2签名；当时94运行时artifact。镜像实际Android16/API36、应用API35；标准bootstrap-emulator.png有效，--spatial不支持，Vulkan/MoltenVK警告不抹除。重装立即launch曾无PID仅PACKAGE UPDATED无Fatal，stop→launch成功（PID10886／6388），README据此说明。上游CRLF／许可尾空格保留，不承诺全历史零whitespace。

七文档首次压缩223680→213174字节，plan下一批3015→928，提交6453d85；一次授权main从21d697c fast-forward至6453d85，已覆盖全部当时分支；收据43e8bbb；一次单条atomic push通过现有代理同步7分支并核私有性／远端SHA。此后P03–P08收据中“仅本地”是当时状态，最新整合另记。

## 2026-11-10：P03原生能力验证

phase/p03-native-proof自最新累计创建；实现70a421b、收据1774387。程序化PBR黑石／Unlit点与透明平面、点光、共享128点池（每4点／16ms分批）、原生精确控件与两个窗口；观察组／平面子变换分开。5项JVM＋16原生状态检查通过，实际Slider29°；view15°而plane5°及各自重置有日志／画面对照。3D Tap／Drag已接SDK，未把面板验证当手势／手柄通过。原生API用匹配6.1资料／AAR公开签名。

ANR21:34:22 Focus5001ms定位ModelEntity同步构造，分批后修复；旧模态仍挡输入，普通重启模拟器（不wipe）后无新ANR。P03脚本读取当时局部bounds／layer-id，镜像input --layerid明确支持；Accessibility返回成功却未改变状态不采信，失败探针未进产品。32／64／128全部预分配128，只比较enabled前缀，不是独立分配benchmark；同PID6056 PSS=129445／127274／127306KB，populate2225.681ms含让出，enable64／128=3.252／5.831ms，典型pose0.2–1.5ms；sceneTick区间16.351–17.779／16.648–18.870／16.123–25.015ms是回调间隔，非渲染FPS／GPU／真机帧时间。透明面边框、低emissive保轮廓，无体积光承诺。审查与具体裁定原文见索引。

## 2026-11-10：P04数学与判定

旧phase/p04-math准备稿128f2d0缺工程；审祖先与差异后用户单独授权一次`git merge --ff-only phase/p03-native-proof`到1774387，成功耗尽；实现4f98fac、收据f540f0e。独立core：投影／总体协方差／实际残差MSE、Jacobi3×3 PCA／子空间等价／谱退化、显式lift／>=classify／boundary、判定与防御复制。41core＋原5app及36组NumPy2.5.3/LAPACK参考通过；参考种子PCG64 20261110、大小13+i%7、尺度1／1e−6／1e6、旋转平移，TSV SHA-256=96becaa0b5b90528b3c88dc85c70f94eafc1baa49a4b227fb96c9f6d512055ee。

审查复现两处下溢：四(±1e−160,±1e150,0)归一化抹去1e−320协方差；basis((1,0,5e−164),Y)残差平均抹去Double.MIN_VALUE。3回归RED→GREEN，缩放／平均／平方各检查，不能把不可表示算零误差；输出集合另2测试RED→GREEN，不可修改视图／防御复制。构建／lint0error15warning，94运行时仍一致；该包仅构建未安装。公式／阈值／解析A–D见技术第6节，正式课程在后续接入。

## 2026-11-11：P05内容、状态与存档

旧phase/p05-learning-state=01d3003，用户单独授权一次`git merge --ff-only phase/p04-math`到f540f0e。实现3705135、报告修复8cab86f、收据6bdd1f2，均当时仅本地。三份内容schema1、投影10步／映射7步、6数据、9题、2内嵌线索，DISTANCE不可用。严格加载／引用／题型／答案检查；保存稳定ID。E1从固定点对修为SelectSamples检查全部4对，重试清选择；映射迁移半径0.5／1.5确保旧h4失败／新h1成功，真实新增RED→GREEN。

唯一LearningService＋Mutex，观察不改revision，Check才答题；独立／提示／解释来源保留，重置实验不清其他进度。AtomicFile替早期DataStore候选：完整schema2单文件，写完回读才发布StateFlow，NonCancellable覆盖提交到发布，失败保旧状态并saveError。v1明确未发布旧格式迁移，不虚构发布史；未来版本每次写前保护，损坏／可恢复异常先留最新.recovery原件、load不立即改写，>1MiB／I/O失败阻止操作，拒陈旧／冲突revision。仅必要持久字段、无路由／观察／反馈和无限历史。

测试原T01 8、T02 9、Codec5、Repository6、Service3及新增内容／点对／迁移边界均有真实RED→GREEN；最终41core＋42app=83，debug／androidTest构建和lint0error19warning。真实Android AtomicFile探针只用filesDir/p05-storage-probe：Wi-Fi关、seed→强停→正常重启verify，半写入prepare-interruption→强停→verify-interruption，abnormal损坏先备份／schema99字节不变／20并发一致，cleanup全部6模式PASS；15设备命令。镜像无phone服务，svc data失败不冒称蜂窝关闭。测试APK移除、Wi-Fi原1恢复、crash空。

新增JSON-jvm1.7.3，协程复用1.9.0，物理运行时94→95；新增artifact SHA-256=b1e9138499ed8d20375edda3f2b1c95f3103a258eff6af9edc5ea07100f2b29c，Apache-2.0、JAR无额外notice，其余坐标／哈希不变。AndroidX core重复条目按物理去重。

一次独立全分支审查未发现Critical／Important产品缺陷，报告聚合先写passed=true而finally可能失败，按重要证据缺陷修；2故障注入RED→GREEN，总结果为checks／cleanup／wifi合取，无第二次审查。建议未来补取消／非轴平面测试非既有缺陷；后P06已有相关边界。最终修复脚本重跑6模式PASS。P05 doctor本次卡全市场列表而终止，不冒称本次完整通过，复用此前PARTIAL但构建／ADB／启停本次实测。课程原生／真机／学习效果未用本项代验。

## 2026-11-11：P06中枢与统一输入

从6bdd1f2首次建phase/p06-hub-input，无merge；实现69cb4a7、修复9c1ba68、收据c272b52。正式启动改LearningAccess→HubScene／NativeLearningScene，当时3窗口（此后P07／P08已增至5）；旧Prototype不读入产品。唯一InputAdapter非阻塞串行邮箱合并Set／Drag，离散屏障不越序；lesson／step／generation拒旧输入，Nudge与设置分字段读最新状态。Presenter Double→Float，观察父变换不改数学；8点有界池／资源复用、ScenePublication防初始化覆盖较新快照／释放后发布，独立退出状态无写入保护。

RED→GREEN：最初10 Presenter／Input契约，加样本／拖动、双设置、高频合并／模式等真实边界。原生修正：系统标题拦关闭动作→移按钮；反馈滚出→固定反馈、正文滚动；Switch内部覆盖语义→外层clearAndSetSemantics，保留原生指针／hover／触觉。控制长列表惯性命中不稳保留失败→SegmentControl观察／参数／自检，切组不复制领域状态。默认分段黑字暗底→同PicoTheme浅前景；布局补验曾因包含实时值标签被全等匹配失败，改expect包含匹配，不重试答案／隐藏产品错误。

一次独立审查2 Important修复：Blocked连退出禁用，ExitPrompt4回归RED→GREEN；脚本原件仅内存／恢复过早删副本，ProgressBackup3回归RED→GREEN，先fsync全字节／SHA／不存在清单，整套验证后恢复、失败完整保留副本。审查最后汇总因工具额度中断，不称完整审查通过，不要求用户购买。另初始化顺序疑点未有公开证据／实际崩溃，ScenePublication3回归消除依赖，不伪报复现SDK缺陷。先前备份读取失败／畸形base64两测试已防“存在误当不存在”。

镜像UI导出可能仅当前根／缺layer，按实际可见WMS根尺寸唯一匹配，歧义失败，每次删除旧XML；SurfaceFlinger拒绝后不提权，screencap无spatial／layer选项。一次重启失败为Full Space租约拒绝而非产品crash，报告false并恢复；仅明确同一系统日志＋crash空允许有界启动等待。不得把tap返回成功当结果，未证明跨附件指针。

p06-final全流程四检查／恢复标志true，schema99不变、crash空；最后浅色修正版仅p06-layout-final补验三组截图＋protected-exit，不能将前包全流程记给后包。最终105JVM(41＋64)＋7Python、构建／lint0error21warning1hint，无依赖变化。正常回中枢，六种原件存在／字节全部还原；原件仍在忽略的本机报告目录。两次不同APK见下表。

## 2026-11-11至12：P07投影／PCA主专题

从c272b52首次建phase/p07-projection；实现dd9ac2d、修复daa1c2d、收据429afd3。原始实心点／空心重构／二维板／当前样本残差同实际数学，明确重合计数与尺度；真实PCA预览保手动basis，预览Check UI＋Reducer双保护，查看参考记explanationViewed非独立；精确／AcceptedApproximation区分，4核心题＋迁移／零方差。共138JVM(47＋91)＋14工具，debug／androidTest／lint通过。

真实模拟器样本2→1复现closed UnlitMaterial：最后一个实体解绑后Kotlin引用不能保SDK资源；cyan／amber／selected toGlobal持有、owner后close，2→1→8→1先RED后GREEN。窗口较多原单根看不到控件，Java独立self-target P07HierarchyProbe用Android公共UiAutomation读全部根（初Kotlin缺运行时失败）；WMS layer与input display／Accessibility窗口ID不等且每连接变化，按当次唯一根尺寸／文本定位祖先，不跨连接复用ID、不猜FOV。动作接受仍查实际界面／磁盘。

一次独立审查Important：关闭只查ACTION_CLICK会把旧附件当成功；补关闭屏障2测试RED→GREEN，确认产品仍可见且目标根消失，截图再等实际3秒淡出，修复后完整流程通过，无延期Minor／第二次审查。p07-accepted-course四标志true，506.018秒为自动化含CLI／探针，不是学习时长；最终p07-final-layout实看布局。覆盖四题独立／提示／解释后／近似来源、新案例与零方差、声音关闭不解谜、往返／续学、未知原件保护，crash空／原件恢复。学习效果／头显手势性能未验收。

## 2026-11-12：P08映射／原空间解析边界

从429afd3首次建phase/p08-feature-mapping；实现dff1939、审查修复1a321bb、收据d5188bc。MappingPresenter消费真实lift／classify／boundary，唯一临时MappingInspection不入存档，不迁移schema；固定0.13／0.18米尺度、稳定编号／目标／预测／混淆计数、72段完整圆／半径>4显式超范围、0／全平面／无边界正确。探针独立不入样本计数。4核心题＋迁移＋P07往返／直接先学映射，查看焦点不作答。

初启动缺UI根不是仅探针问题：13:48:54 Focus5000ms ANR定位MappingObjects构造器静态网格同步addChild。把池创建与几何移到suspend分批序列，首yield前只挂轻量实体；旧系统ANR模态跨重装强停仍在，按真实UI根／layer6577／bounds一次Close app清除，核旧时间戳不变，未猜FOV或wipe。新增ANR基线保护1工具测试RED→GREEN，检查结束及恢复普通启动均无新产品ANR，crash另查。

一次独立审查Important：初始化取消时尚未绑定Resource无法仅靠ModelComponent引用计数释放；非实测内存增长，依据匹配公开valid／close语义加InitializationCleanup，4回归RED→GREEN，LIFO／幂等／晚注册即时清理／单项异常仍继续。实体尽早入owner，销毁后close仍valid私有资源。图例原“方块负／球正”错误泛指映射空间，经裁定从Minor升Important（误教类别）；改仅原空间并说明映射探针亮球，可逆文案不写镜像测试；无延期Minor，无二次审查。

最终159JVM(52＋107)＋15工具、debug／androidTest／lint0error21warning1hint；早先525.446秒anr-guarded包早于清理修复，不冒记最终；最终p08-final-course四标志true，498.742秒自动化。原六种进度均恢复为原先不存在、Wi-Fi=1、crash0、ANR最新记录前后及恢复不变，测试APK移除、产品普通中枢。95运行时哈希一致，无新增依赖／素材／工具安装。此时仍仅本地、main=43e8bbb；本轮后续整合另记。

## 已验收APK与证据索引

以下SHA-256对应**当时确切产物／范围**，不是宣称当前重新构建可字节复现；报告和图片为忽略的本机构建证据，不保证克隆即可取得。

| P项／证据（均app/build/reports/下） | APK SHA-256 | 实测范围 |
| --- | --- | --- |
| P03 p03-final/ | 6de0bcd6efc2d69b2c1a858cf91046be3195480da6cdbae30f2d04c95d5d8b80 | 原生验证台、状态／滑块／窗口／点数开销 |
| P04 core测试／构建 | 69a8343fac063cd979b72ddcda12654f03cb9339851f2e1a84692e8b50e5f16e | 仅构建，未安装该APK |
| P05 p05-final/storage.json | 15f10145ef9804bc40629ab01d3a721fa5e1ac323df3731bef83126f13d3b2f9 | 6存储模式，checks／cleanup／wifi true |
| P06 p06-final/verification.json | 2eb11a19659c6473ea63d64822503574ad92b5df24f5424c1fc3942fe2563491 | 全流程四标志true |
| P06 p06-layout-final/verification.json | bd2a5cec3e6981b791b5ef9c5540794da9fd6d35ad978f965beccc4c64dc7a78 | 最后浅色标签修正，仅布局补验／既有protected-exit |
| P07 p07-accepted-course/verification.json、p07-final-layout/ | c2f7ab5edf8843bbdd4cd532af2e8d24666e3fbe5294184e344adc8a4dcc7a3e | 完整主线／恢复＋最终布局 |
| P08 p08-final-course/verification.json | cad0a9cca142c5c68c633aaaba86e141ee9d10e0707b4c59f1e7f4c5b9cb1aeb | 最终完整映射课程／四标志true／无新增ANR |

## 2026-11-12：远端补齐、七文档全仓审计及整合授权

用户明确要求依序：补远端独有文件→七文档无损压缩／全仓一致性核对／本地提交→全部分支汇入main→整库push。此次范围授权具体本地合并和全分支远端同步，不含改公开性、发布、付费、额外产品实现。每条merge／push独立完整命令，结果核对，不自动重试。

**远端读取已完成：**GitHub API核私有、默认main、MIT；7远端分支逐个递归树与本地122追踪路径比较，无远端独有文件，main34个blob均已本地存在。LICENSE本地／远端blob同为6378124a245f5157736e0e47c1c2e172a10a29bc，无需重复添加。直接fetch HTTP2失败，改HTTP1直连仍超时；读取系统既有HTTP／HTTPS／SOCKS代理127.0.0.1:7897后，单条`git -c http.proxy=http://127.0.0.1:7897 fetch origin`成功，无新远端提交，不改永久代理。原7远端引用与本地跟踪一致；全部11本地分支及7远端分支均为d5188bc祖先，无tags。首次Git网络故障当时的描述保留，但不把它当代理fetch当前仍不可用。

**审计方法与修正：**遍历122追踪文件并留路径／字节／SHA-256清单在$TMPDIR/dt-doc-audit-20261112/inventory.json；核构建配置、Manifest、入口／窗口、领域数学／状态／存储、内容JSON、测试与工具、资源／许可映射及分支祖先。只改七文档，源代码／内容／LICENSE未改；固定版本／实际95物理组件与无依赖锁文件分清。纠正3→5窗口、94→95当前依赖、虚构当前目录、已完成仍写待接入、P03／P04／P05当时排除误读为当前排除、自定义Runner不能直接用通用connected任务、内嵌线索不等完整档案、6.7位置，以及目标时长／美术音频／真机边界。plan保留全部49个T项及勾选／验收步骤，旧长收据集中到本文件。相对链接／锚点与表格列数复核，修复基正交表格中未转义竖线。实际依赖包含自有core时97条，剔除core及1重复后95个外部物理组件，两变体均逐坐标／SHA匹配；不是数值95的猜测。

**本次实际主机验证：**`./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug --offline --rerun-tasks`成功（10秒、84任务执行）；JUnit XML共52core＋107app、0失败／错误／跳过；15项Python保护测试通过；lint XML为21Warning＋1Hint、0Error。重建debug APK SHA-256=ec22efdb8eab6618c0a8dcaee9a206ed216a3e02ae623dc757a3f2385ca58b6e；仅重建未跑新的模拟器验收，不混同上表cad0a9…原生包。日志及临时核验脚本不进Git。

**本地提交／合并收据：**文档审计压缩提交31c51d48decfb13115f3e3194ad4e1a5fa43bff9，七文档313792→171716字节（正文约减45.3%，原文在基准Git对象逐字保全）。49个T项（26完成／23未完成）的编号、标题、勾选、全部行动及验收句逐项一致；仅七文档改变。工作区干净后切main，用户本次授权的单条`git merge --ff-only phase/p08-feature-mapping`成功，main由43e8bbb快进到31c51d4，授权耗尽。全部11本地／7远端分支tip均已被main包含，`git branch --no-merged main`、远端同检、`git log --all --not main --oneline`全空；main与P08树一致，git fsck --full通过。不删分支、无强移引用／rebase／cherry-pick。本main收据提交只更新plan／history，不改变已验证源代码。

**本次整库远端同步命令：**`git -c http.proxy=http://127.0.0.1:7897 push --atomic --set-upstream origin --all`，目标同一私有origin、全部11本地分支（新远端P03／P06／P07／P08），无tags／force／删除／公开发布。该命令按用户本次第4项授权单独执行一次；实际结果以执行后的远端引用核验及本对话回执为准，本提交不预记成功，也不授权失败自动重试。

## 无损压缩与逐字原文索引

2026-11-12整理前完整七文档固定于提交 **d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4**（下称基准）；是本次提交的祖先，整合／push保留其全部Git对象。正文保留当前契约、唯一关键事件、数字和来源；冗余过程、历史措辞、原命令／逐轮日志说明按本索引读取，绝不把摘要当替换原始证据。原始历史中当时“实施中／未实现／仅本地”等只适用于当时。

恢复任一原文：`git show d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4:history.md`（替换文件名可读其他六份）；整组可`git archive d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4 AGENTS.md design.md technology_stack.md plan.md history.md README.md THIRD_PARTY_NOTICES.md`。不依赖临时备份或可变main，私有GitHub链接仅有仓库权限者可见。

| 基准原文 | 字节／SHA-256 |
| --- | --- |
| [history.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md) | 136780 / 6ec4062660c5e6426d9e26ac110d8b7335c03fe054e947a82d47a439f3c2d81a |
| [THIRD_PARTY_NOTICES.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/THIRD_PARTY_NOTICES.md) | 14175 / d249c14919a6cd2fe4ccf9edab72f4af687d0cb3a62e446650e60d1cca8e8fcb |
| [README.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/README.md) | 8216 / 79d3cd519fe231b1f067e7597c0daf0a1fd8b4abdc4b0e5bf3e6f4a1bac5e822 |
| [plan.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/plan.md) | 53739 / 1e88723aa5666e57aac1d6fd8f0330f3d4cbbfa96c16adf692e7ce2abbff5b81 |
| [design.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/design.md) | 40178 / 56da3616e09d22690d0986e7bcd8c68739af0c40ea0f856c3b22fb512206ebd5 |
| [technology_stack.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/technology_stack.md) | 50797 / b85d4107583ed85e84f713a852b4df96da001aad20e4daf407e49f1f37a899a7 |
| [AGENTS.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/AGENTS.md) | 9907 / 518abb7c0d6a5c970f01beeb76ed6ffc5650b657a09c3d4602e2a6aff1826ffa |

以下覆盖原history的每一个二级事件，链接定位**原始行号**；全部逐字正文、子标题、命令、细节及来源在链接范围中保留：

| 原始事件 | 原文范围 |
| --- | --- |
| 2026-11-09：产品讨论与文档基线 | [L5–40](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L5-L40) |
| 2026-11-09：增加 A00 辅助阶段 | [L41–46](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L41-L46) |
| 2026-11-09：暂定产品名与拟用仓库名 | [L47–50](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L47-L50) |
| 2026-11-09：P01 本地版本基线与首次内容提交 | [L51–66](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L51-L66) |
| 2026-11-09：A00-T01 改用 gh CLI 同步 | [L67–78](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L67-L78) |
| 2026-11-09：P01-T03 时间、调试与免费真机条件核对 | [L79–137](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L79-L137) |
| 2026-11-09：全部阶段分支同步与 main 本地汇总 | [L138–147](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L138-L147) |
| 2026-11-09：P02-T01 宿主预检与兼容版本选择 | [L148–180](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L148-L180) |
| 2026-11-09：A00-T03 进一步核对与本机工具安装启动 | [L181–192](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L181-L192) |
| 2026-11-09：P02-T02／T03 本机准备、官方咨询与中断边界 | [L193–228](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L193-L228) |
| 2026-11-09：分支规则简化及新增钩子来源核对 | [L229–252](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L229-L252) |
| 2026-11-09：调整可推进待办并收拢本地重复分支 | [L253–270](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L253-L270) |
| 2026-11-09：P04-T01准备——投影规格、解析案例与独立核对 | [L271–297](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L271-L297) |
| 2026-11-09：P05-T01准备——投影学习脚本、练习与反馈 | [L298–321](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L298-L321) |
| 2026-11-09：全部分支汇入main及整库分支同步 | [L322–331](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L322-L331) |
| 2026-11-09：赛事群公告、报名名称与NDA群内咨询准备 | [L332–347](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L332-L347) |
| 2026-11-10：飞书CLI与消息技能安装到本机 | [L348–363](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L348-L363) |
| 后续记录方式 | [L364–368](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L364-L368) |
| 2026-11-10：A00-T03官方澄清、关闭与恢复工具链 | [L369–379](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L369-L379) |
| 2026-11-10：P02-T02／T03本机工具链恢复与原生闭环 | [L380–433](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L380-L433) |
| 2026-11-10：七文档精简与本轮整合授权 | [L434–446](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L434-L446) |
| 2026-11-10：P03-T01／T02／T03原生能力验证 | [L447–495](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L447-L495) |
| 2026-11-10：P04-T01／T02／T03数学与练习判定基础 | [L496–533](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L496-L533) |
| 2026-11-11：P05内容、学习状态与本地存档 | [L534–579](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L534-L579) |
| 2026-11-11：P06中枢、公共输入与原生窗口 | [L580–635](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L580-L635) |
| 2026-11-11：P07投影与PCA主专题（实施中） | [L636–697](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L636-L697) |
| 2026-11-12：P08显式特征映射主专题（实施中） | [L698–734](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d5188bc159fbdc27bcd2b4dd29c1a71a36a51ba4/history.md#L698-L734) |

新记录继续按日期追加实际动作／结果，范围与状态同步plan，版本／接口同步technology_stack、资源同步notices；不复制长日志或另建根目录报告。

## 2026-11-14至15：A00-T04 CLI0.7与SDK6.2迁移、功能影响调研

**授权／起点：**用户要求升级CLI及相关工具包、调研三项新功能并更新七文档；发现Maven新增6.2.8后，用户明确选择“同时迁移SDK到6.2.8并完成回归”。工作区起始干净、main=bbab125（上轮11分支push已成功核验），首次创建固定`issue/a00-t04`，不merge／push。A00-T02仍待线下条件，P14设备未落实，不以登记或工具升级替代真机验收。临时下载／日志／审计脚本在$TMPDIR/dt-a00-t04-20261114，设备证据在忽略的app/build/reports/a00-t04-*。

**发布证据与版本选择：**用户给[微信更新文章](https://mp.weixin.qq.com/s/Y34Rb5THnHbgHg2Sg8O9dw)及官方群转录。浏览器检索无法打开、公开HTTP返回“环境异常／去验证”，未绕过或声称读到正文。改核[官方CLI文档](https://developer.picoxr.com/document/pico-cli/)、[0.7.0 npm发行](https://www.npmjs.com/package/@picoxr/pico-cli/v/0.7.0)、实际发布包与[官方插件仓库](https://github.com/Pico-Developer/PICO-Intelligent-Plugins)。npm tarball SHA-256=59b8f57a4f1d4c8e1b4d79d224351d9ac873c2e019b288dd8b94117c4db5add4，SHA512与registry integrity逐字匹配。调研用官方源快照2b60e4c362779a3ed97cde563c1d259662b07ec6，实际安装另按CLI返回版本核验，临时源码不当本机安装。

工程真实[Volcengine BOM目录](https://artifact.bytedance.com/repository/Volcengine/com/pico/spatial/bom/maven-metadata.xml)列0.12.2、0.13.3、6.0.0、6.1.9、6.2.8；用户明确选择存在的6.2.8，而非因CLI数字推定SDK需同版本。CLI实际官方CN settings目录映射OS6.2→SDK6.2.8，给Apple Silicon Editor6.2.7与Emulator6.2.1，分别校验下载安装；SDK／Editor／ROM按major.minor配套，补丁号无需一致。6.2 Editor／Emulator／Agent Vault的pico-spatial-tools-license原文与旧6.1逐项同SHA-256=18543e029ade3532b71452deb047f1d601e3c3cf4cd57deea782ffd54398117a，未引入新NDA文本或修改上游条款。

**CLI安装故障与修复：**起始public0.6.1，/opt/homebrew/bin/pico-cli，新shell为Node26.13.1／npm11.20.0／Git2.56.1／JDK21.0.13.0.3（Node／Git已有更新，非本任务升级它们）。官方`pico-cli update --check --format json`明确0.7.0可用。先执行`pico-cli update --yes --plugins skip --format json`，其npm阶段下载多平台Codex适配器依赖持续推进，但更新器600000ms超时，返回UPDATE_FAILED，入口暂时消失；保留失败而非称已升级。使用已校验的同一官方tarball，通过本机既有127.0.0.1:7897代理执行目标npm全局安装，15秒成功；无永久代理改动或全局脚本放行。新`/bin/zsh -lc`实际找到/opt/homebrew/bin/pico-cli并返回public0.7.0，随后update --check确认当前公开版本。新增npm Agent协议／适配器依赖仅开发使用，不进入APK，也未更换当前Codex桌面应用。

**插件／知识／共享工具：**0.7命令已改变，先查实际help。按既有唯一Codex Host执行官方`setup --agent-tool codex --region cn --yes --format json`，由旧全局Spatial迁移为用户General0.2.0；无Unity平台切换。setup SUCCESS，安装CN托管APS0.1.7、Auth0.1.21、Release0.1.10、SGS0.1.13，新PATH写入~/.zshenv；新登录shell能定位4入口、tool list为4/4 ready。setup另报告Unity CLI1.0.0安装，但新shell／doctor未找到入口，作为非本项目所需的残留记录，不伪称可用或继续修Unity。Graphify0.6.2／uv0.13.8复用；服务账户未登录，未查询余额、生成、上传或发布。

`knowledge pull 6.2 --projectRoot <本工程> --source cn`成功，agent-vault实际package.xml为6.2.1，含spatial／unity两份资料。原BOM单键改6.2.8，`project detect`确认既有Kotlin Spatial工程，官方`project configure --platform spatial --project <本工程> --agent-tool codex --knowledge-version 6.2 --yes`成功安装项目Spatial0.7.0；再`knowledge use 6.2 --project <本工程>`固定选择，project detect显示项目级6.2、graphExists=true。pull只下载／use才选择，未手写Host清单。AGENTS预先临时备份；configure只追加了托管context，审差异后恢复项目规则并合入0.7入口，额外PICO-SPATIAL-AGENTIC-TOOLS.AGENTS.md读完临时保全后移除，维持七文档。项目`.agents/skills`、`.pico-env.json`／`.pico`等生成资源按官方gitignore排除；不把本机绝对路径账本当可移植源码。

General0.2.0当前Codex hooks共7注册：UserPromptSubmit1、PreToolUse2、PostToolUse2、PostToolUseFailure2；Spatial0.7不另注册。来源仍为host-assets/codex/hooks/hooks.json，新增／迁移包括Bash结果与上下文采集入口。安装／enabled不推定独立Hook审批或完整隐私行为审查；CLI基础遥测、Workflow事件是否上传与本机状态分别核对，不据某一路径默认关闭就承诺全部本地。

**诊断边界：**升级前后不带代理的Codex root doctor久候无输出（第一次有界50秒；另一次超过3分钟终止本次进程树）。最终实际定位其子进程为插件缓存仓库`git fetch --all --tags --progress`直连GitHub，不是SDK无法编译。仅对诊断命令传现有HTTP／Git代理后完整返回PARTIAL／errors=[]：CLI0.7.0、General0.2.0、项目Spatial0.7.0、SDK6.2.8、知识6.2、Editor6.2.7。该快照在Emulator安装完成前启动，overview仍是6.1.0；6.2.1安装／启动结果另核，不追改原输出。剩余为perf依赖、无关Unity CLI入口、七文档约束的context警告；不运行全局fix或重复configure来伪造全绿。Editor doctor SUCCESS、usableForBootstrap=true、liveStartupVerified=false，0运行实例；本轮未启动GUI／headless Editor，不把旧6.1连接证明算给6.2。

**匹配知识与代码兼容：**依General knowledge-query规定委派一次只读查询，health→显式激活~/Library/PICO/sdk/6.2/agent-vault/spatial→BFS depth3聚焦查询→恢复同一6.2均成功。5750节点／105121边／191 communities；图关系含推断，进一步读6.2本地官方正文确认，不把stats当workspace路径或语义保证。依据：documentation/spatial-sdk_upgrade-the-sdk.md、spatial-sdk_release-notes.md、spatial-sdk_resource-management_overview.md、spatial-sdk_content-layout-and-presentation_add-3d-content-in-spatialmodelview-and-spatialview.md、spatial-sdk_quickstart_create-and-run-a-spatial-project.md及api-reference/com.pico.spatial.core.ecs.md。明确破坏性变化涉及backgroundMaterial签名、DatePicker参数、fixedSpacedBy包名、粒子字段；当前源码未用这些调用。DefaultStage／WindowContainer、SpatialView initial/update、materials数组、toGlobal／valid／close、Tap／Drag仍有公开文档，保留现有资源持有／初始化清理及输入隔离；无需凭旧记忆重构。无新实验API／Manifest opt-in。官方兼容表明确SDK6.2.8在OS6.1不兼容、OS6.2兼容，故P14与README更新最低PICO OS6.2，Android compile/target/min仍35。

**构建与依赖：**AGP8.13.2／Kotlin2.1.20／Gradle8.13／JVM11／arm64-v8a保留；原Stage模板来源仍6.1.0，不声称已复制新模板。6.2.8原源码首次编译／52core＋107app JVM／debug＋androidTest／lint全部通过；修订legal快照后最终构建15秒成功，lint仍0error、21warning、1hint，15项Python保护测试通过。实际debug／release外部各95个物理artifact：7个PICO运行时6.2.8、4个Compose衍生组件2.1.2替换旧11项，其余84坐标／SHA不变；完整重扫AAR／JAR及嵌套classes.jar／lint.jar、POM与全文notice，内容去重仍原2份、原字节不变。dependencies.json已更新日期／BOM／坐标／摘要／来源，无外部素材新增。产品包SHA-256=9fb1ab114063ec5694158637c2215bab732250903fb05fed6b9237e68e62a657，后续原生验收只归属此包，不混旧P08包。

**原生迁移验收：**原6.1 AVD保留，正常停止其emulator-5554实例后创建／启动独立Dimensional_Traces_6_2；CLI返回bundleVersion6.2.1、bootCompleted=true，实际客体ro.build.display.id=6.2.0、ro.boot.qemu=1。产品与test APK均成功安装／启动。完整迁移回归最终通过，具体结果及首轮证据修复见下文；仅在原生结果完成后勾A00-T04验收，不以主机测试替代它。原生工具读取公共无障碍／实际窗口、图片及存档，保留完整原件／Wi-Fi／普通启动恢复协议；只有模拟器范围，无真机手势／佩戴／性能或学习效果结论。

**三项功能的调研裁定：**实际`workflow list`列6项，dev describe契约为4.0.0；包内README旧“public catalog empty”不作当前依据。本轮不启动托管Run，默认保持直接开发；长任务模式可按明确选择使用，规划／设计／构建／评审及独立资源角色有Token、运行时间和完整工具权限成本，不能替代项目任务／Git授权或保证更优质量。Three.js技能只接原生three/three-addons重建新Kotlin SpatialUI工程，有Shader／渲染能力准入限制，R3F等不支持；当前原生项目无可迁移输入，不重写。SGS支持在线文本／图像到3D，工具安装不证明已登录、额度或分发许可；仅列P10背景／装饰候选，精确数学几何继续代码驱动，未来生成前核预算／输入权利，下载后审拓扑／材质／坐标／开销再离线打包。未把Tripo公告额度等同SGS余额。

P09叙事→P10美术／声音→P11试用→P12范围决定→P13稳定性顺序不变，P14增加明确OS6.2兼容检查，P15复核最终依赖／素材；尚未使用的新相机／交互能力不冒称已替代旧探针／真机通路。七文档按各自职责同步；本轮不push、merge、发布、代发消息或接受收费。

**迁移回归中的证据修复（验收仍未先行勾选）：**第一轮投影完整UI、自检、PCA、迁移／零方差及续学均走完，但最终几何日志断言缺points=8 landings=8／preview=true。实际projection-native-state.txt只剩后段9行、从迁移题开始，logcat -g显示main环2MiB；没有将UI通过当整体验收。报告passed=false、checksPassed=false，原件／Wi-Fi／普通启动恢复true，失败报告保留。修复为P07／P08关键检查点按当前唯一产品PID读取对应tag并立即保存在主机，跨设备环覆盖／产品重启累计本轮快照，保留全部最终几何断言；不扩大客体缓冲、不修改数学或降低通过门槛。NativeStateLog三项测试先ModuleNotFound RED，最小实现后GREEN：环覆盖与进程重启仍保早段、PID缺失／歧义拒绝采集、不同运行不继承旧成功日志；全部18项Python通过。工具修订不改变已构建产品APK9fb1ab…，随后用独立新报告目录重跑完整投影，再运行映射。

**最终验收与收尾：**最终同一APK9fb1ab114063ec5694158637c2215bab732250903fb05fed6b9237e68e62a657在6.2模拟器emulator-5554下完成两个完整流程：`app/build/reports/a00-t04-sdk628-p07-checkpoints`（投影课程自动化路径299.203秒）与`app/build/reports/a00-t04-sdk628-p08`（映射314.804秒）。两份verification.json均passed／checksPassed／progressRestored／wifiRestored／appRestored=true；几何标志、PCA比较、四题来源、观察隔离、映射先学／双专题往返／续学、schema99原字节保护均通过，crash.txt为空，开始／结束／恢复均无ANR。耗时含CLI开销，不作用户学习时长；查看投影重构及映射分隔原生截图，点／框／边界／文字正常可辨，不声称完成P10美术或真机视觉。原6种进度文件字节／不存在清单与Wi-Fi已核对恢复，普通产品已重启；本轮测试包com.lcy.spatiallearning.test随后卸载Success，产品包保留。

整体独立只读审查无Critical／Important／Minor：另核95物理artifact摘要、66条嵌入notice原文字节、11项更新POM许可及APK内legal一致，18项Python独立复验通过。Editor实时连接、真机输入／性能、SGS在线生成及托管Run按未验证保留，不转为延期代码缺陷。七文档、原49个T项编号／状态／标题及本地链接复核，新增A00-T04不改旧任务历史；95项debug／release坐标与文件SHA和包内快照一致。A00-T04关闭，A00仍因T02等待外部条件未完成；下一项P09未开始。

本轮聚焦本地提交包含SDK约束、许可快照、日志保护工具／测试、托管资源忽略规则与七文档；不带本机技能／选择器／构建日志／账号配置。按既定范围保留issue/a00-t04与工作目录，不merge／push或清理固定分支；提交回执以Git当前记录为准。

## 2026-11-15：P09叙事、档案与可选线索

用户指定开发整个P09；起始工作区干净、issue/a00-t04=f07a14b，phase/p09-narrative尚不存在，从该已验收累计提交首次建立固定分支，不需merge。核P系列／A00后，T02外部条件非阻断，T04已关闭，P09依赖满足。按既定设计增量实施，正文稿集中design第6节供用户审看；不重新选择引擎／世界观或启用托管Run。具体稿未获得逐字认可前据实标起草；规则／状态／存储工作可独立推进，不把AI提案写成用户原话。

**稿件与实现：**将完整可审看稿集中design第6节，用户明确选择“增加一点科幻悬念”，据此增加未署名记录、共同“给下一位观察者”页脚与短结尾呼应；不宣称用户逐字确认，不增加角色／过场／镜头动画。archive.json作为第4份原创内容，旧两clueId／进度schema2保留。核心ArchiveRules先未实现编译RED→GREEN；状态／内容测试先缺API RED→GREEN，随后发现档案非法输入会覆盖数学反馈，专用测试RED；改为过期／非法档案动作无写入／不改当前状态后GREEN。结尾路由由UI remember移至ArchiveInspection，补“缺片段不可读／重开目录复位”RED→GREEN；SavedProgress不保存临时匹配／页面。保存失败回滚、并发重复查看只确认一次、双收集顺序及自由课程入口另有测试。

**CLI0.7审计边界：**复用上轮有效环境doctor，只刷新目标列表，6.2模拟器emulator-5554在线。新原生2D档案直接使用ROM query／act，无辅助APK／服务／坐标。inventory与project-audit发现NativeLearningScene.kt、SceneObjects.kt的SOURCE_PARSE_FAILED及旧未运行SceneHost.kt attachment契约缺失，runtime-audit因3项unresolved拒绝；这些文件Gradle编译通过，未将解析器诊断当Kotlin语法失败或伪造排除／静态绿灯。跨P项完整Spatial语义适配登记A00-T05（影响P13／P15完整覆盖，不阻断P09独立2D功能）；本轮不在P09分支绕过固定A-T分支修旧3D系统。

P09修改范围运行design-style脚本0error、6个旧collectAsState警告，Application StateFlow／既有生命周期管理保持，未增加依赖。全源首次包含旧PrototypeControls时另有硬编码色告警，未冒称全仓均绿；当前Panel原色在LearningPalette标注既有设计／已验收截图来源，玻璃已禁用，无ColorScheme替换。实验API检查通过，无新增实验opt-in。

**首轮原生失败与恢复：**p09-native-first绑定APK343c9d9a05715069fc798d76c7dff098c2a0d6238551dbd88cf516eb12b16ac9，已走过映射直接进入、开场／关闭、0片段目录、漏项／错配反馈及提示；用途字样同时存在右侧按钮和左侧已选记录stateDescription，文本act返回TARGET_AMBIGUOUS（2节点）。保留失败报告passed=false／checksPassed=false，三个恢复标志均true；未以动作发出当通过。验证器修为从当前快照唯一实际Button选返回node/action pair，仍仅公共ROM路径，performed不重放；再次完整回归另设p09-native-final，不复用旧成功记录。

**整体审查与修复：**一次独立只读审查评With fixes，无Critical、1 Important、1 Minor。Important为直接查看缺少当前片段guard：打开映射／目录后延迟收到投影viewed=true会错收／升级来源。新增aDelayedDirectViewCannotCollectAnotherFragmentOrUpgradeItsSource明确RED，再给DiscoverClue增加archive.clueId一致条件；覆盖目录、异片段、切课，旧Codec／存储probe及测试fixture先Open再View，保留旧schema语义；全部57core＋122app＝179 JVM GREEN，18工具测试通过。没有第二次审查，以失败复现、修复及完整回归证明。

第二次原生p09-native-final绑定APK1f2a59fc637b042360f0815369e7e64b57cfa8c61ddcb825eaa6a1cc08f04f3c，已通过两片段匹配、幂等、结尾与重启重读，随后目录第6步处TARGET_NOT_FOUND：新增短文使按钮位于需要滚动的正文，不能猜坐标或把不可见动作当通过。报告false／三个恢复true保留。为讲解／实验控制正文增加原生语义名，验证器仅用当前公开ScrollView／scroll_forward后重定位按钮，完整重跑用p09-accepted。另增加独立--learning-only完整走过两专题核心主线，验证无答案／无片段仍可浏览开合场与自由导航，两模式不并发设备。

审查Minor延期到既有P13-T02工具收尾：P09验证器停止应用／读取原件／建立持久备份在主体try/finally之前，若准备阶段失败会保持应用停止、报告仍为初始状态；此时尚未清进度，原件不会被修改。后续补外层失败原因落盘与可行普通启动恢复，不将本轮成功路径证明外推为准备失败保护已完成。该项不阻断已实现产品功能；不删除原件或伪造通过。审查未判断的真机辅助输入留P14；旧3D完整Spatial契约边界属A00-T05，当前仅声明P09原生2D公开操作与功能证据，风险是完整3D辅助通路仍缺覆盖，不宣称等价通过。

同一当时产品包c320f98514ce65f282dac70653af21374e15f59ab11696eb64cbc00ff535ec44的p09-accepted已补过目录滚动／真实第6步，但后续“参数”被脚本误限role=Button，ROM报告TARGET_NOT_FOUND；该SegmentControl不应套普通按钮角色。保留该轮false／三个恢复true，改用其公开文本／click，下一完整目录p09-accepted-rom。新工具测试同时覆盖分段控件不限定Button、返回node配返回actionId、歧义不重放、performed后观察失败也不重放；最后一项以非零退出＋performed=true＋后读失败先RED，改为先保留已执行事实再独立核UI／磁盘后GREEN，22项Python通过。产品APK未因验证器修订改变。

随后完整设备p09-accepted-rom在匹配／直接查看的双顺序、结尾与重启／重置之后，回顾页“中枢档案”位于滚动正文外，直接文本定位得到TARGET_NOT_FOUND；报告false／三个恢复true保留。同一APK未改，验证器为专题正文按真实ScrollView名称进行有界前／后滚动，避免把已接受动作重放。先独立跑p09-learning-only，149.424秒自动化、四标志均true，映射6步／投影8步核心主线全浏览、开合场重看、0线索0作答、回顾页开档案／跨步骤自动关闭／重开都通过；原件及Wi-Fi／普通启动恢复，crash空／无新增ANR。随后同一包完整收集复验用p09-final-archive。

p09-final-archive在收集／查看及跨步骤关闭都通过后，最后“返回中枢”同样位于专题正文的上方，直接定位未命中；false／三个恢复true保留。把所有相关专题返回统一纳入同一公开ScrollView的有界前／后滚动，先以p09-protected-exit单独核验最后schema99无写入退出，27.856秒、四标志true；最终完整模式统一用p09-full-archive。没有用失败报告或已发出动作当通过。

**首次完整业务验收（早于后续紧凑阅读／提示改进）：**产品APK SHA-256=c320f98514ce65f282dac70653af21374e15f59ab11696eb64cbc00ff535ec44。`app/build/reports/p09-full-archive`为archive-full、自动化总耗时346.617秒，passed／checksPassed／progressRestored／wifiRestored／appRestored均true。`app/build/reports/p09-learning-only`为learning-only、自动化总耗时149.424秒，passed／checksPassed／progressRestored／wifiRestored／appRestored均true。`app/build/reports/p09-protected-exit`为protected-exit、自动化总耗时27.856秒，passed／checksPassed／progressRestored／wifiRestored／appRestored均true。完整模式覆盖两片段匹配与反向直接查看、漏项／错配／提示、重复幂等、结尾、关闭／重开／重启、真实重置保留线索、跨步骤自动关闭与附注定位、schema99原字节无写入退出。零线索模式完整浏览映射6步／投影8步主线并重看开合场，clues与数学作答均为空；不以此宣称学习效果或新包全套PCA作答成绩。每次完整备份六种原件／摘要／不存在清单，finally逐字恢复、Wi-Fi还原、普通启动复验；crash.txt／restored-crash.txt为空，结束和恢复相对基线无新增产品ANR。耗时含CLI／ROM开销，不是学习者时长。查看最终档案、结尾及映射／投影浏览截图，原生文字／控件清楚，可滚动；真机字号／佩戴／输入／性能仍留P14。

179项JVM（57core＋122app）、22项Python通过；debug／androidTest构建及lint通过，0error／21warning／1hint。实验API检查通过，P09改动范围样式0error／6旧警告已说明；95项外部依赖未改变，无外部资源／新增联网权限／音频／费用。APK内4份内容JSON及legal原文与工作区一致。七文档按职责更新，P09两T项关闭；A00因T02／T05仍未完成，P10以后未实施；编号不重排，Minor按原审查留P13-T02。

本轮在phase/p09-narrative作聚焦本地提交，携带全部P09源码／原创内容、主机与ROM验证工具／测试、兼容旧probe的前置调整与七文档；不含.pico契约、机器选择器、技能副本、报告／进度原件或账号配置。不merge／push，保留固定分支与本机证据；提交回执以Git记录为准。

**视觉调查与判断纠正：**内联图片预览看起来缺少固定标题／不透明背景，当时怀疑Compose局部缺绘，临时重新打开P09验收，并试验页面key、强制invalidate、离屏合成等。随后用主机JDK ImageIO直接读取原PNG，证实旧p09-spatial-visual目录／片段／结尾均含完整背景像素（328081／293179／375509），固定标题浅色像素1283／1652／1653；其他试验图也有完整像素。缺绘判断无依据，已向用户说明并致歉；不能从内联预览异常推断SDK渲染缺陷。全部无依据的强制重绘／离屏合成改动已撤回，Panel原clip／background恢复。上述试验报告只记录当时包，不借给最终包。保留紧凑阅读页、重做对应、可循环提示及页面切换复位滚动等独立可用性改进，并增加状态回归；当前181项JVM、26项Python通过。

截图按已确认模拟器类型改用--spatial --size 1920x1080。新增开发期只读PanelSurfaceProbe.java／surface_guard.py：用已安装JDK的ImageIO读取原PNG，不安装图像包、不改图；固定相机验收比较同尺寸／同色面，基准暗面至少占FOV8%、后页保留至少60%基准像素，固定标题至少150像素、后页至少50%基准。该保护用于发现明显面／标题丢失，不能证明文字内容正确、所有视觉质量或真机舒适度；仍结合公开控件状态与实际原图核对。四项工具回归覆盖面丢失、坏基准、视口／色不一致、背景保留但标题丢失。

**最终修订包验收与本地交付：**产品APK SHA-256=05e0d00b232d594460be5552044931a313d969de3fb5c82cbddda9a1304eee74。`app/build/reports/p09-verified-visual`（spatial-visual，82.975秒）passed／checksPassed／progressRestored／wifiRestored／appRestored全部true；`app/build/reports/p09-verified-full`（archive-full，340.301秒）passed／checksPassed／progressRestored／wifiRestored／appRestored全部true；`app/build/reports/p09-verified-learning`（learning-only，142.512秒）passed／checksPassed／progressRestored／wifiRestored／appRestored全部true；三次均绑定同一最终包，六种进度原件／不存在状态、Wi-Fi与普通产品启动已恢复，crash／restored-crash为空，结束与恢复未新增产品ANR。完整收集复验包括重做后的幂等检查、双顺序、结尾、重启／重置保留、来源、跨步骤自动关窗与schema99无写入退出；零线索模式遍历映射6步／投影8步核心主线，无数学作答／收集。视觉目录、匹配、两级提示、紧凑片段与结尾的原PNG面／标题像素保护全部通过；不以像素阈值宣称全部视觉质量。耗时含CLI／ROM开销，不是学习时长。

最终主机57core＋124app＝181 JVM、26 Python通过，debug／androidTest构建及lint0error／21warning／1hint；改动范围样式0error／6旧警告、实验API检查通过。当前包4份内容JSON及legal原字节与源码一致，无新增运行时依赖／联网权限／外部素材。原50个T项编号／标题保留，新增A00-T05，P09两T项关闭；P10以后未实施，A00-T02／T05及P13-T02非阻断工具Minor按计划保留。七文档完成本轮同步，聚焦提交在phase/p09-narrative；不merge／push，不带忽略的报告、原件或机器配置，提交回执以Git记录为准。

## 2026-11-15：A00-T05 Spatial契约、可见性与公开动作

用户明确指定开发A00-T05；起始phase/p09-narrative=22841e7干净，固定issue/a00-t05不存在，首次从该累计已验收提交建分支，无merge／push。按executing-plans直接实施；七文档约束优先，临时ledger／分析留$TMPDIR/dt-a00-t05-20261115，不建额外根文档或.superpowers。当前授权覆盖已登记语义源改动、构建安装与审计，不重复技能第一使用审批；远端写入不在授权内。

**解析根因与语义：**原inventory／project-audit稳定复现2个SOURCE_PARSE_FAILED及旧SceneHost附件UNRESOLVED。只读临时复制CLI解析器用于错误节点诊断，未改安装CLI；分别确认前导小数点、泛型调用、infix until、带注解函数类型、标签lambda／return、解构for等合法Kotlin写法超出支持。改用等价语法：显式类型／括号／方法调用、显式语句界限、同条件嵌套守卫；初始化seed／ready／dispose和分批让出仍保留。匹配6.2知识查询完整health→激活→查询→恢复成功；官方assistive-3d-interactions／sample／API及实际6.2.8 AAR确认AccessibilityComponent、setAccessibilityActions／clear、主线程和配置全替换。图关系不作API保证，未调内部接口。

为真实点／平面和5个附件owner补描述、稳定业务ID／当前值、实际支持的动作。正式样本click与手势走同一ToggleSample；平面观察／重置与允许步骤的参数小步走同一InputAdapter。offer的3项测试先缺API RED，最小共享enqueue后覆盖点对选择／过期上下文、参数与观察隔离、队列关闭；首次测试误在锁定mapping.entry期待参数变化，实际拒绝是正确行为，fixture改为可调mapping.separate。true只说明受理队列，原生状态／磁盘另证实落地。schema2、数学／评分、依赖和预算不变；内容描述不把内部数据类字符串暴露给用户。

**真实可见性缺口与公开修复：**初次静态0error且正式runtime-audit找到6项，但普通query没有点／平面；验收仍失败，未用include-hidden算通过。失败报告及六原件／Wi-Fi／启动恢复保留。读取有界ROM公开spatial snapshot：宿主2560×1440；点1边界[261,-3143,412,-2992]、平面[-294,-6104,3854,-1956]，visibleToUser=false。第一次诊断extra-data key错误被ROM拒绝，随后使用CLI实际公开SPATIAL_NODE_DATA_V1；未将错误JSON当树。实际SDK字节码只读核对为root相对x/y线性换算，无FOV透视；附件1px中心fallback的visible不证明点云布局正确。getOrigin为RestrictTo，未调用或强设visible／空几何代理。

采用文档公开Modifier.scale3D(10)＋真实内容根／所有附件位置与比例逆变换0.1；世界积恒等，数学、观察、镜头与最终大小不变。实验包普通query出现平面与全部8点，点8实际动作更新状态；最终产品与实验前同场1920×1080原PNG逐像素读比：2073600中2073552完全相同（99.99769%），其余通道差≤10，平均绝对通道差0.000013。只读ImageIO比较，不改图；不把单幅一致外推为全部场景或真机证明。8→4→8缩池／再启用、两个专题复用同ID的内容／动作刷新另测。当前有限场景有证据，未来密度／素材须重验。

**契约与工具保护：**官方生成Contract保留9候选：7直接推导＋2计算ID家族由tools/spatial_contract.py按真实SDK声明与source anchor／digest完成，无exemption；原unresolved保留，project-audit仍0error／0warning。CLI仅支持每声明一个标量代表项，两个第1点不冒充完整点池；新检查另逐实例核描述／唯一ID／值／click、hidden／截断拒绝。契约补全4项、节点／审计3项、实际动作key解析2项、ROM公开树2项、恢复故障3项，各先缺接口RED再GREEN，全部40 Python通过。另将无线恢复返回false必须抛错的断言先RED（未抛错），修复为任何恢复标志非true均失败退出，避免JSON失败却打印成功；40项复验通过。query最高100项，128点用官方有界ROM快照而不减样本；未读私有ECS。

运行工具曾在切步后重复关已自动关闭的讲解窗，TARGET_NOT_FOUND；修验证步骤，不改产品自动关闭。带数字的本地化动作“观察向右5度”被CLI映为key“5”，直接--action触发e.trim错误且未执行；按新快照的node/actionId直接受理，不重建／重放动作key。current-product源描述、人类可读值及共享输入刷新持续保持。各失败报告保存，不作为最终通过。

**P03范围与临时入口：**保留SceneHost／SceneObjects源码没有从正式入口执行，不能把缺节点误报产品失败或伪造排除。仅构建期间将Main的DefaultStage内容替换为SceneHost(remember { PrototypeController() })，写下临时源码／产物并在finally逐字恢复Main；不提交测试入口、无伴随APK／服务。P03同包临时入口SHA-256=fe8b336a87b60d8010bcfe09a5972c90a6cb3abc77681518ae1689af7266785c，a00-t05-legacy-public为40.873秒；3项声明、32→128→32点、样本32／128及平面增量实际通过，四项检查／恢复true。该包只是保留owner／点池证明，非正式课程验收／旧验证台全部窗口。随后重建并重装正式入口，独立重新验收。

**最终产品验收：**APK SHA-256=e9e2d49e28cbaf349c11c030df4ccddb6332ff9b65b9dc0737e5b52d52c6b43e。`app/build/reports/a00-t05-spatial-accepted`（a00-t05-current-product-spatial，76.683秒）passed／checksPassed／progressRestored／wifiRestored／appRestored均true；`app/build/reports/a00-t05-learning-accepted`（learning-only，71.377秒）passed／checksPassed／progressRestored／wifiRestored／appRestored均true；`app/build/reports/a00-t05-visual-accepted`（spatial-visual，56.0秒）passed／checksPassed／progressRestored／wifiRestored／appRestored均true；正式6项与P03 3项的场景并集覆盖全9声明，保留各自pending列表与APK归属，不称单场景全仓成功。正式流程另验证点对选择、PCA参考后新generation动作、参数回手动、只观察不改数学、两专题与档案开关；零线索浏览两核心主线及空间档案／结尾复验均为同一最终产品包。六种原件字节／不存在清单、Wi-Fi及普通正式入口启动全部恢复；crash／restored-crash空，无新增产品ANR。模拟器范围，不声称TalkBack／头显手势、性能或教学效果；P14保持人工验收。耗时含CLI／ROM，不作学习时长。

最终57core＋127app＝184 JVM、40 Python、正式debug／androidTest构建与lint通过（0error／21warning／1hint），无实验opt-in。无新增运行时依赖／INTERNET／外部资源；4内容JSON及legal原字节与最终APK核对。七文档按职责同步，A00-T05关闭，A00仍因T02未完成；P10下一批，P09准备阶段异常收尾Minor仍属P13-T02。提交issue/a00-t05全部必要源码／工具测试与七文档，不带.pico生成Contract、临时launcher／APK、报告或原进度；未merge／push，Git记录为提交回执。

**独立整分支审查：**按executing-plans／requesting-code-review仅委派一次只读整分支审查，无Critical／Important，1项Minor：PrototypeDriver.query的public-rom-tree.json／native-snapshot.json被恢复启动的expect查询覆盖；全池32→128→32断言确实已执行且通过，但最终目录不能重新逐点核128项原始属性。按实际影响维持Minor，列入既有P13-T02，补分场景原树／规范化快照和检查数记录；本轮不把审计摘要当完整原始快照，不以登记替代未来修复。审查独立运行新增14项Python全过，读JVM XML核184项零失败，未读私有进度或写设备；没有第二轮review。

审查边界裁定：TalkBack／Switch Access／Voice Access与头显命中／舒适度仍P14，不能由模拟器替代；其他密度／新素材／未测布局须重验公开坐标框架；P03临时入口仅证保留owner／点池，不代验旧独立窗口或正式课程；P09准备失败Minor未改，仍P13-T02；私有原件不向审查者暴露，逐字／不存在校验由实际运行的备份恢复器及本机报告承担。风险分别是未来设备／布局效果未知、范围外窗口未测、旧准备失败仍缺收尾、独立审查不能自行读取用户私有原件，均未标通过。

本轮保留issue/a00-t05固定分支和工作目录，按项目Git约定选择仅本地提交，不因收尾技能菜单引入未请求的merge／push；临时工作区置系统目录代替技能默认.superpowers。动态家族标量契约＋全实例公开检查、公开等价坐标框架、独立临时P03入口的取舍与代价如上：后续必须随源变化刷新和复验、其他密度／真机不可外推、重做旧owner验证需重建该临时入口。提交回执以Git记录为准。
