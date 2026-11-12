# 开发历史

此处记录开发过程、完成方法、验证证据和问题处理。plan.md 只维护执行顺序、勾选与极简完成摘要。所有条目按单人开发描述，不记录人员分工。

## 2026-11-09：产品讨论与文档基线

### 产品收敛

- 从单独 KNN 演示发展为机器学习空间与几何专题，最终优先投影／PCA 与显式特征映射；KNN 为较短入门，PCA 分类反例为可选进阶。
- 目标用户可没有机器学习基础，但理解坐标、向量和基本函数。重点是直觉、解释和新案例预测，附少量简单计算。
- 确定自由进入专题、主动检查练习、针对性提示与重试；解谜线索不锁住学习。
- 确定探索者身份、稳定黑石中枢与关键空间变化。暗色和少量暖光提供氛围，最新修正要求提高黑石轮廓对比。
- 确定完全离线、无账号、本机存档；启动回中枢，可继续上次探索。资源新增预算为零，代码先私有。

### 原型与文件整理

曾制作本机 HTML 概念稿和生成环境图，用于比较中枢、折叠空间、档案群及明暗关系。它们不是原生产品，也不是已验证的头显效果。

按用户要求停止预览、删除临时稿及旧层级，改为根目录design.md，再初始化指定七文档；不恢复草图目录。

### 技术事实核对

核对官方原生 CLI 快速开始：CLI 是开发编排工具，正式应用使用 Kotlin／Compose／Spatial SDK；CLI 路线不强制 Android Studio，PDC 是可选的独立桌面工具。模拟器支持有限输入模拟，不能代替真实佩戴和性能验收。详细选型及来源集中到 technology_stack.md。

先前只读预检发现 Node.js／npm／Git 可用，PICO CLI、ADB 和命令行 Java 未就绪或未在常见位置发现；没有安装动作。此记录不是当前完整环境审计，P02 须重查。

### 本轮七文档初始化

- design.md 保留产品内容、体验与设计，技术选型迁往 technology_stack.md。
- plan.md 拆分完整开发阶段、任务依赖、文件接口和验收，第二节维护下一批。
- AGENTS.md 固定根目录规则、单人约束、自主 commit、push／merge 每次授权仅一条命令，以及阶段对应分支。
- README.md 面向用户介绍目标与预期使用，明确无 APK 或实机效果。
- THIRD_PARTY_NOTICES.md 参考用户指定仓库的分类结构；当前无工程和实际依赖，因此只初始化范围与登记规则，不复制参考项目的依赖版本或 MIT 项目许可。

当前未初始化 Git、创建远端、安装 PICO 工具或编写正式应用代码；这些属于后续计划，不得勾选为已完成。

### 文档校验结果

文档检查：根目录七Markdown、链接、章节复选框、ID／引用通过；16个开发阶段／46个小项，各至少三步及验收，均未完成。清理 `.DS_Store`，未初始化Git；补setup保护AGENTS规则。

## 2026-11-09：增加 A00 辅助阶段

按用户要求增加常驻 A00，复杂新问题从 A00-T01 顺序递增，编号永久保留，完成也不删除。可当即解决的问题直接处理或并入原小项，不更改原编号。

同步了 plan 第二节对 P／A00 的统一调度、受影响任务的依赖关系、A00 分支与复开规则；详细过程继续放本文件。当前未执行开发项，A00 没有实际问题，下一编号为 A00-T01，没有为了示例虚构待办。未初始化 Git、创建仓库或执行远端操作。

## 2026-11-09：暂定产品名与拟用仓库名

用户确认“维迹 / Dimensional Traces”和“机器学习的几何之旅”，提议 `PICO-Space-Dimensional-Traces` 表达PICO空间平台与产品身份，已同步设计／README／技术／计划。早期“看见分类”“维度之外”仅作历史名；尚无工程标识需改，未初始化Git／创建远端／上传，先私有。

## 2026-11-09：P01 本地版本基线与首次内容提交

用户已创建私有仓库 `lcy0121/PICO-Space-Dimensional-Traces` 并添加 MIT License，本次明确授权本地 Git 初始化、一次内容提交和一条推送命令。范围仅覆盖版本基线，不启动 SDK 安装或应用实现。

P01-T01 在 `phase/p01-foundation` 执行。通过 GitHub 元数据确认私有、默认分支 main、许可证 MIT；远程初始提交为 `f8ee0acfc09d3bd44f7582d181d9d61636c05f1a`，仅含 LICENSE，版权为 Copyright (c) 2026 lcy0121。本地初始化后添加 origin、fetch，检出远程初始提交再建立阶段分支，保留其历史与许可原文，不做无关联合并或强制覆盖。七文档同步实际仓库和许可状态。

P01-T02 添加必要 `.gitignore`，覆盖构建输出、本机配置、IDE 状态、签名材料、环境文件和 macOS 元数据。构建证据保留在 `app/build/reports/` 等构建目录，临时分析与长日志放系统临时目录；不建立新的文档层级或空目录。

本轮推送授权仅限一条命令：`git push origin phase/p01-foundation:main phase/p01-foundation:phase/p01-foundation`，同步默认分支与阶段分支。实际推送结果以远端引用核对和本次对话回执为准；失败不自动重试，不预先记为成功。

提交前验证：LICENSE 与远程初始版本逐字节一致；`git check-ignore --no-index` 的 11 个应忽略样例与 13 个应保留样例均符合预期；七文档本地链接均可解析，plan 保留 46 个唯一 P 系列任务及章节复选框。Git 作者身份已配置，根目录没有无关文件。当前无应用工程，本次不声称构建或设备测试通过。

首次内容提交主题 `docs: establish Dimensional Traces project foundation`；从HEAD读回七文档／忽略规则／LICENSE与工作区逐字节一致，原MIT提交仍为祖先、分支正确且干净。此检查及T01／T02状态补入同一未推提交；T03／SDK安装／应用实现未扩展。

实际推送结果：仅执行上述一条 `git push`，退出码 128，连接 github.com:443 约 75 秒后超时，未自动重试。只读 GitHub API 核对远程仍仅有 main，指向原始 `f8ee0ac`；仓库仍为私有。诊断期间 API 可达、网页 HTTPS 曾成功一次，但 Git HTTPS 与系统 Git 均发生连接超时，未发现 Git 代理配置，不据此判断为权限错误。连接问题登记为 A00-T01，等待网络恢复和新的一条推送授权，不阻断 P01-T03；本段与问题状态补入同一条本地内容提交，未上传。

## 2026-11-09：A00-T01 改用 gh CLI 同步

用户要求尝试gh，授权本次单条远端写入。原失败在github.com:443 TCP阶段，非已知认证拒绝，网络根因未定；gh keyring有效、API可达、main仍 `f8ee0ac`，不改全局认证／私有性。

在 `phase/a00-issues` 处理。gh 没有直接上传本地提交的 push 子命令，改用 GitHub GraphQL 的 createCommitOnBranch：单条 `gh api graphql --input $TMPDIR/dimensional-traces-gh-upload.json` 将七文档与 `.gitignore` 作为同一提交写到 main，expectedHeadOid 固定为远程当前值；保留既有 LICENSE 和父提交。参数以 GitHub 当前 GraphQL schema 只读核对；上传数据文件只放系统临时目录，不含认证令牌。此方式由 GitHub 生成提交身份与哈希，内容核对后本地采用对应远程提交，原本地 P01 提交保留在原阶段分支；不做 merge 或强制覆盖。

远端写入前本条仅记录准备与授权，实际成功与否以命令回执及后续远程树核对为准；不预先将 A00-T01 标记完成。

实际结果：该唯一一条 gh 写入命令成功，远程 main 提交为 `c7f01b855d2c0462291108b0aa3bd37ac6715533`，父提交仍为原 MIT 提交 `f8ee0ac`。远端树 `fef7c1ab5bac5fe6ba2d3e002888cbacfd08b1ab` 与本地上传前 `git write-tree` 完全一致，证明所有文件名、内容和模式一致；仓库仍为私有。只读 API 取回签名元数据，按原始格式重建 Git 对象并校验其 SHA 与远端相等，再在 A00 分支采用该对象、同步本地 origin/main 引用；原本地 P01 提交保留在原分支，无 merge 或额外远端写入。

同步目标已完成，关闭 A00-T01；此结果不代表底层 Git HTTPS 连接故障已消失。本段和 plan 完成状态形成一条本地验收记录提交，在本次上传之后产生，未再次上传；不以记录结果为由额外消耗另一条远端命令。

## 2026-11-09：P01-T03 时间、调试与免费真机条件核对

分支：从 `83e25e2` 累计成果创建 `phase/p01-foundation-r2`，保留 A00 成果，不合并旧 P01 分支。用户仅要求完成 P01-T03，本轮为公开资料调研及文档维护，不启动 P02。按计划执行技能核对验收；本项没有应用代码，不编造构建或单元测试，证据以实际官网响应和文档一致性检查为准。

### 来源与取证范围

核对时间为 **2026-11-09 02:05 左右，Asia/Shanghai（UTC+8）**。搜索工具不能直接读取赛事站，改用 HTTPS 只读取得公开 HTML、其页面使用的静态脚本和规则 PDF；用 `pdftotext -layout` 读规则，并调用页面按钮实际使用的公开 GET 接口。未调用报名、作品提交或预约的 POST 接口。

| 来源 | 用途与观察 |
| --- | --- |
| [官方日程](https://spaceprogram-cn.picoxr.com/#timeline) | 启动、截止、评审、入围公布、线下调试和决赛节点 |
| [官方 FAQ](https://spaceprogram-cn.picoxr.com/#faq) | 无设备参赛、入围后申请调试、三城预约、截止前更新说明 |
| [官网规则 PDF](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf) | 明确截止年份、北京时间 UTC+8、实机调试城市及线下决赛自费条件 |
| [作品提交状态 GET](https://spaceprogram-cn.picoxr.com/api/submit) | `open:false`，提示 11 月 25 日开放；当前不能提交作品 |
| [线下预约状态 GET](https://spaceprogram-cn.picoxr.com/api/booking) | `open:false`，提示预约尚未开放，开放后可选工区和时段 |
| [PICO 官方示例技术支持](https://github.com/Pico-Developer/PICO-Spatial-SDK-Samples/blob/main/README_zh.md#技术支持) | 支持工单入口及 `pico_devsupport@bytedance.com`，是咨询入口，不是设备已获批证明 |

临时证据在系统临时目录，不新增根目录报告或把官方文件复制入仓库。官网 HTML 的 SHA-256 为 `6523382d8be211ddbf5e280c2e8a8dd199e0794496d8c8fef4ef0a9abab450f8`；规则 PDF 为 `9622b8bd281606d40fee951ad7ab6aeefb53868db155b8968e5a6bdebf82eb9a`。哈希用于识别本次核对版本；临时文件可能被系统清理，后续应重新获取，不将链接可变内容当作永久快照。

### 赛程结论

| 节点（2026 年） | 官方安排及项目影响 |
| --- | --- |
| 10 月 29 日 | 报名启动，线上；本轮没有查询或声称用户已报名 |
| 11 月 25 日 | 作品提交通道开放，线上；开放的具体时刻未公布 |
| **12 月 19 日 09:00，北京时间 UTC+8** | **报名与作品提交同时截止**；相当于 12 月 19 日 01:00 UTC，不能理解为当日深夜；截止前可更新，最后有效版本进入评审 |
| 12 月 19–23 日 | 材料评审／初筛；不能以评审开始为由提前锁定官方允许更新的版本 |
| 12 月 24 日 09:00 | 官网日程公布决赛入选结果；按中国区赛程北京时间安排 |
| 尚未开放 | 北京、上海、广州字节工区线下调试，未来线上预约；未公布具体开放日和可用测试时段 |
| 12 月 26 日 | 北京线下决赛路演与颁奖；页面地点为大钟寺 F3 Lecture Room，具体到场安排以官方通知为准，未公布具体开始时刻 |

原计划的 12 月 17 日候选版本、12 月 18 日交付缓冲继续保留。P16 须再次核对官网与当期通知，本次调查不承诺赛程不会变化。

### 渠道、申请条件与缺口

**目前没有核实到已落实、可保证在截止前使用的免费兼容真机机会。**公开来源给出了以下候选和询问路径，不能把未标价格当作明确免费，也不能把入围后机会倒推成提交前一定可测。

| 候选路径 | 已核实条件 | 未确认项与下一步 |
| --- | --- | --- |
| 官方北京／上海／广州工区调试 | 日程、FAQ、公开预约接口均确认尚未开放；不是可立即预约的时间表 | 通过官网日程“预约调试”或 FAQ“申请真机调试”复查。开放后再核对日期、工区、名额、设备与费用；不预订或支付 |
| 入围后申请官方真机调试 | FAQ 允许先用模拟器开发，并说明入围后可申请 | 申请不等于获批；初筛与入围公布发生在提交截止之后，不能用于保障提交前 P14。需询问是否有面向未入围参赛者的截止前调试安排 |
| 官方支持／赛事通知渠道咨询 | 官方示例 README 提供 [Support Portal](https://picodevsupport.freshdesk.com/) 与上述支持邮箱；官网报名流程提供提交凭证及赛事通知方式 | 用户先检查是否已报名并保管凭证；若未报名，由用户决定后亲自完成。可通过已有赛事渠道或技术支持询问截止前的零费用测试、远程代测或临时借用政策；未发现可直接保证邮寄借机的当期政策 |
| 校内实验室或已有熟人设备 | 仅为可以询问的备选思路，没有核实到本用户可访问的设备资源 | 用户自行确认有无设备；即使免费，也先核对确切型号、OS 构建与当前 SDK、安装权限和可测试时段。不引用其他年份／赛事的 PICO 4 Ultra 借用活动充当本赛事支持 |

公开前端定义的预约表单要求报名邮箱、提交凭证、工区、日期、时段、姓名和手机号，可选填写调试需求；这仅是当前客户端定义，预约未开放，开放后以实际表单及官方要求为准。报名状态、凭证和私人联系信息均未读取或写入仓库。

需向渠道确认的问题清单：① 能否在 12 月 19 日截止前测试未入围作品；② 设备型号、OS 6 构建与 SDK 兼容版本；③ 能否安装自有离线 APK、连接调试电脑、抓日志和性能数据；④ 可用时长、能否重复预约、能否带少量试用者；⑤ 是否收测试／借用费、押金或运费，有无归还及损坏责任。询问文本属于准备，不等于已联系、预约或接受条件。

### 风险与可执行后续

- **独立风险：截止前真机渠道未落实。**由既有 P14-T01 承接，关联 P03 早期能力验证、P14、P15 和 P16；不为同一前置条件再建 A00 重复项。P02 可继续模拟器路线，P14 实际佩戴、交互与性能验收仍未通过。
- 建议在 **11 月 25 日**开放作品提交时复查预约与通知，在 **12 月 7 日**进入既定真机窗口前核实可用时段；如仍无设备，在 **12 月 14 日**候选准备开始时明确记录缺口，交由用户决定参赛版本策略。这里只记录复核点，未创建提醒或自动预约。
- 如获得有限调试时段，先准备固定提交的离线 APK、安装／恢复说明与测试清单，优先验证黑石暗部和文字可读性、输入准确性与舒适度、重复完整体验和实际性能；只有真实记录才能关闭 P14。
- **新增 A00-T02：零预算与线下决赛形式。**规则明确参赛者参加线下决赛的交通、住宿、餐食自理，未承诺报销或远程路演。现有设计明确的是零新增资源预算，不据此推断用户已禁止所有差旅，也不能据此认为差旅已获授权；需用户决定可接受的出行／费用边界。若希望远程或其他形式，需实际向主办方确认是否允许及其对资格、评分的影响。不推断无法到场必然失去资格，也不擅自增加预算。该决定不阻断本地开发。

P01-T03 的三条调研验收均已满足：时间、时区、候选渠道、条件和缺口有本日官方依据，下一步明确，且未产生外部报名／预约／联系／支出。P01 整阶段完成仅指准备基线清楚；不表示已取得设备、报名成功或产品可运行。同步 plan 的勾选、下一批 P02 待办与 A00-T02，并在 technology_stack 补充实际设备条件待核对状态。

验收检查通过：官网文件哈希与两项公开接口状态对应记录；46 个 P 系列任务编号保持不变，A00-T01 保留且 T02 顺增；P01 已勾选，P02–P16 与新增问题未误勾选；本地链接有效，分支继承最新累计成果，差异仅涉及 plan、history、technology_stack。独立只读复核对照官网原件，未发现阻断性事实错误或实质矛盾。`git diff --check` 通过，本次只做本地提交，未执行 push、merge 或任何外部写入。

## 2026-11-09：全部阶段分支同步与 main 本地汇总

用户先授权推送全部分支、不授权 merge；已执行唯一一条 `git -c http.proxy=http://127.0.0.1:7897 push --atomic --set-upstream origin --all`，成功上传 `phase/p01-foundation`（`9270701`）、`phase/a00-issues`（`83e25e2`）和 `phase/p01-foundation-r2`（`fe5c4bf`）。只读远端引用逐一匹配，main 仍为 `c7f01b8`，当时未执行任何合并。代理来自现有系统设置，仅用于命令，不修改永久网络配置。

随后用户要求本地切到 main，并将本地和远程全部分支合并到 main。本次只读核对全部远程引用，三个阶段分支与本地一致，远程 main 为最新累计分支的祖先。本地原无 main，因此从 `fe5c4bf` 创建并跟踪 origin/main；A00 及远程 main 已包含其中，唯一未包含的分支末端为原始 P01 的 `9270701`。

检查两个 P01 分支的内容差异后，确认最新累计分支保留产品设计并增加后续调研及问题记录；旧分支只保留较早的文档快照。执行本次获授权的唯一一条 `git merge --no-ff --no-commit -X ours phase/p01-foundation`，自动合并成功，无未解决冲突；提交前比较暂存区与工作区，内容均与最新 `fe5c4bf` 一致。这样保留两条父历史，不让旧快照覆盖已验收的最新文档；各原分支仍保留，不删除或改写。

随后仅维护 plan 的当前 main 状态及本段操作记录，完成本地 merge commit。按既有“每次授权只执行一条明确命令”的规则，本次 merge 授权用于上述一条合并；远程 main 的同步作为后续一条 push 展示具体命令获取授权，不自动复用上一轮已用完的 push 授权。

## 2026-11-09：P02-T01 宿主预检与兼容版本选择

用户明确以后以“P项／T项”代称一级开发项与其下任务，已写入 AGENTS，并统一当前 plan 的措辞；历史原文不追改，所有原编号保留。开始时 main 与 origin/main 同为 `b09c5a5`、工作区干净，从该累计提交创建 `phase/p02-toolchain`。上次用户授权的 `git -c http.proxy=http://127.0.0.1:7897 push origin main` 已成功，远端 API 核对一致；本轮无 push／merge 授权或动作。

### 实际环境

执行 `sw_vers`、`uname -m`、`sysctl`、`df -h .`、Node／npm／Git 版本查询、`java_home -V`、PATH 解析和默认位置检查。硬件 sysctl 在受限环境被拒绝后仅为只读查询提权重试，得到 Apple M5 与 25769803776 字节（24 GiB）内存。macOS26.6／25G72，arm64，工作盘可用约817GiB。磁盘与总内存满足官方列出的基本门槛；没有测量运行模拟器时的可用内存，不据此声称启动已通过。

Node26.13.0、npm11.20.0、Git2.56.0 位于 `/opt/homebrew/bin`，复用而不降级或重复安装。`/usr/bin/java`、`javac` 是系统入口，`java_home -V` 找不到 Java Runtime；系统 JDK 目录为空，常见 Homebrew JDK17／21 路径不存在。`adb`、`sdkmanager`、`pico-cli` 不在 PATH；`/usr/bin/pico` 是系统文本编辑器，不能算 PICO CLI。

未设置 JAVA_HOME／ANDROID_HOME／ANDROID_SDK_ROOT；`~/Library/Android`、`~/.android`、`~/Library/PICO`、`~/.pico`、`~/.pico-cli`、全局 `@picoxr` 包目录均未发现。`/Applications` 未见 PICO／Android／Java 相关应用。结论限于 PATH、环境变量和本次列明的默认位置，不声称遍历了整块磁盘；没有 SDK、工具或应用的安装动作。

### 官方证据与版本决策

1. [CLI 初始化](https://developer.picoxr.com/document/pico-cli/quickstart-common/)与[配置说明](https://developer.picoxr.com/document/pico-cli/config/)：Node >=20，CLI／Agent 插件／知识库解耦，知识库按 SDK major.minor 匹配；setup 不等于 SDK／Editor／Emulator 已全部安装。网页正文在 RSC 数据中，使用 JSON 解码提取 insert 文本核对，没有执行网页脚本。
2. [官方 npm 元数据](https://registry.npmjs.org/@picoxr%2fpico-cli)核对到0.6.1（engines Node>=20）。仅把发布包下载到 `$TMPDIR/dt-pico-cli-0.6.1.tgz`，SHA-512 与 npm dist.integrity 一致；静态读取 package.json 与 dist 源码，没有 npm install、npx 或执行包。包内 Primer 的 `PRIMER_REQUIRED_JAVA_MAJOR=21`，便携 JDK 解析为 Adoptium21；因此选 ARM64 JDK21，而非仅按 AGP 最低值选17。
3. [官方 Welcome Space 固定提交](https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-WelcomeSpace/tree/28e389f5b3a1a5022f5bfda873728f37899327a5)的 versions.toml／Wrapper／app 配置给出 SDK BOM6.1.9、AGP8.8.0、Kotlin2.0.0、Gradle8.10.2、compileSdk／targetSdk35、minSdk26 与 arm64-v8a。示例 JVM 字节码目标11，不能与构建进程 JDK 混淆；P02-T03 生成模板后再核对，不把本次参考视为已引入示例代码或依赖。
4. [AGP8.8 兼容表](https://developer.android.com/build/releases/agp-8-8-0-release-notes)确认 Gradle8.10.2、Build Tools35.0.0、JDK最低17；[Gradle兼容表](https://docs.gradle.org/current/userguide/compatibility.html)确认从8.5起可运行于Java21。选 JDK21 同时满足 CLI 的要求，实际编译仍待 T03。
5. CLI0.6.1 内置的[公开工具配置接口](https://is.snssdk.com/service/settings/v3/?app=1&aid=13&caller_name=spatial_plugin)在中国区 `sdk_config` 提供 macOS aarch64 的 Editor6.1.9、Emulator6.1.0；国际 `sdk_config_global` 的 Editor 为6.1.7，不混用。选择中国区稳定6.1线和SDK6.1.9、知识库6.1线；工具间不要求版本号相等。知识库补丁、插件和引擎具体发布版本待 T02 的实际解析记录；这是选定兼容线，不是已锁定并运行的整套工具。
6. [Emulator 宿主要求](https://developer.picoxr.com/document/spatial-toolkit/install-pico-emulator/)列 macOS14、16GB RAM、32GB磁盘与 Apple Silicon；[CLI Emulator 指南](https://developer.picoxr.com/document/pico-cli/emulator-guide/)建议至少12GB可用内存，单实例约6GB／6vCPU。只准备一个实例，不通过已满足最低参数推定 M5／macOS26.6 组合已官方实测。

选择的缺失组件、安装位置及依据已集中写 technology_stack 第4节。优先由兼容的 CLI 工作流准备 JDK21 与 Android工具；JDK21 补丁版本、platform-tools 发布版本及实际工具路径在 T02 安装后记录，不在本次捏造。计划 PICO_HOME 为 `~/Library/PICO/sdk`、Android SDK 为 `~/Library/Android/sdk`，当前均不存在；知识库及工具子目录按实际解析布局填写，不手工编造。Android Studio／PDC 保持可选，未扩展必装清单。

### 新问题 A00-T03 与验收边界

同一公开配置的6.1 Editor／Emulator 包均通过 uses-license 引用 `pico-spatial-tools-license`，其原文要求开发者已与 PICO 签署 Mutual Non-Disclosure Agreement，并引用 [SDK条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)。项目无用户已签署记录，元数据是否沿用旧文本、公开赛事是否有适用授权说明亦未确认。此次只检查元数据，没有下载这些工具包或接受协议；不能把公开下载地址当作前置条件已满足。

该跨 T项问题登记 A00-T03，影响 P02-T02 相关工具下载与后续原生验证，细节与依赖已写 plan；不替用户接受未知条件或发送咨询。它不妨碍完成本次技术预检及选型，但未厘清前不能宣称相关工具已获准使用。notices 同步候选工具的许可核对状态，无新增实际运行时依赖。

P02-T01 三条验收已满足：当前状态经实际查询，选择有官方包／源码／文档依据，缺失组件和计划位置明确；T02／T03 保持未完成。本次只读取得临时证据并编辑五份根目录文档，无工具安装、引擎运行、工程生成、设备启动或付费行为。

文档检查通过：46 个 P系列 T项编号未变，A00-T01／T02／T03 连续保留，问题计数与勾选一致，本地链接有效、LICENSE 未变；官方工具版本／架构与 Primer Java要求有原件对应，CLI tarball 完整性通过。独立只读复核确认兼容与验收边界，发现并修正 plan 第1节“P02尚未开始”的过期表述。`git diff --check` 通过；结果在本分支本地提交，不上传或合并。

## 2026-11-09：A00-T03 进一步核对与本机工具安装启动

用户授权按第二节推进 A00-T03、P02-T02、P02-T03，明确所有工具须安装到其 Mac 的持久目录，不以 Agent／沙箱环境代替。在干净的 `733e0f2` 基线上创建 `phase/a00-issues-r2` 先核对前置条件。按计划执行技能推进；历史与临时证据替代技能默认的额外文档层级，遵守项目七文档规则。

实际读取 [SDK公开条款](https://developer.picoxr.com/document/distribute/sdk-license-terms/)正文及 CLI0.6.1 包的 LICENSE：SDK 条款允许为 PICO 平台开发测试，CLI LICENSE 仅引用该公开条款；未发现 CLI 包自身要求预先签署 NDA。该网页条款没有解释 Editor／Emulator 配置中 NDA 文本是否已被替代，因此不把“网页未提 NDA”当作具体工具包条件自动失效。已向用户解释 NDA 为保密协议；用户表示不清楚含义，不能据此登记为已签署或已获得例外。未发送邮件、工单或代签协议。A00-T03 继续保留未完成，安装相关工具包的验收不提前勾选。

在不依赖该条件的范围内完成本机准备：`npm install --global @picoxr/pico-cli@0.6.1` 成功，npm 前缀实测 `/opt/homebrew`，`/opt/homebrew/bin/pico-cli --version` 返回0.6.1(public)、darwin-arm64、node26.13.0。不是 npx／临时 tarball 运行，实际包路径为 `/opt/homebrew/lib/node_modules/@picoxr/pico-cli`。核对其真实 setup 与 doctor help，未运行可能取得相关受限工具的 setup／fix。

`brew install openjdk@21` 成功，将 ARM64 OpenJDK21.0.13（Homebrew21.0.13.0.3）装入本机 `/opt/homebrew/Cellar/openjdk@21/21.0.13.0.3`。这是对 T01 优先复用便携 JDK 的常规实现调整：本机之前没有 JDK，采用共享且可直接验证的发行版，不再为 CLI 专门重复下载；不会改变选定 Java21 主版本。

首次 `pico-cli doctor --format json` 返回退出码3：Node／npm通过；platform、Agent与知识库未配置、PICO_HOME／AndroidSDK未准备，Java探测当时未就绪；Emulator检查skip，性能工具warn。只记录实际失败，不宣称 P02-T02 已完成。独立准备后仍需实际诊断；Editor／Emulator与原生构建受 A00-T03 影响，不用模拟结果或静态工程代替验收。

## 2026-11-09：P02-T02／T03 本机准备、官方咨询与中断边界

从 A00累计提交 `e38b0cb` 创建 `phase/p02-toolchain-r2`，继续用户已授权且不依赖未明确条件的准备。本轮不是整体完成记录：A00-T03、P02-T02、P02-T03 均保持未完成，不能因已花时间或工具自动接受而勾选。

### 本机安装与独立验证

- 将 Homebrew JDK 注册到 `~/Library/Java/JavaVirtualMachines/openjdk-21.jdk`，指向 `/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk`。`java_home -v21` 与新登录shell的 `java -version` 均实际返回本机21.0.13.0.3。
- 从 [Google官方工具目录](https://dl.google.com/android/repository/repository2-1.xml)选择稳定Command-line Tools23.0，下载包校验SHA-1与目录提供的 `112cf9618794a997ff273537d55bee02c22abffe` 一致。实际工具装在 `~/Library/Android/sdk/cmdline-tools/23.0`，`latest` 是指向该目录的链接；下载归档在同一本机SDK下的 `.downloads`，不是Agent专用环境。
- 该版本 `sdkmanager` 转接到 Android CLI1.1.16717390；先读实际help，再以 `android --sdk=... sdk install` 依次安装platform-tools37.0.1、platforms/android-35 r2、build-tools/35.0.0与sources/android-35 r1。官方安装命令均成功，实际source.properties与安装清单对应；手工展开的命令行工具在清单中显示unknown版本，但source.properties与实际CLI输出可核对，未把清单unknown说成全面诊断通过。
- 持久配置 `~/.pico/config.json` 的picoHome为 `~/Library/PICO/sdk`，并在 `~/.zprofile` 以独立标记块添加 JAVA_HOME、ANDROID_HOME、PICO_HOME及工具PATH，保留原内容。用 `zsh -n` 检查语法，并通过新的 `zsh -lc` 验证 pico-cli、java、sdkmanager、adb可发现；ADB返回37.0.1与本机安装路径。当前Agent进程一度找不到新增PATH，不等于本机安装失败；以绝对路径和新登录shell分别核验，没有改写HOME或使用Agent的skill-envs。
- Primer底层 `env doctor --format=json` 确认Java、AndroidSDK平台与Sources、M5／24GB／系统和磁盘要求通过；SDK Tools当时未装，CLI包装诊断仍返回退出码4和 `PICO_HOME_PROBE_FAILED`，不把已创建目录替代完整工具链验收。

### 已获授权发送的咨询

用户先表示不理解NDA；已解释为保密协议，未推定其已签署。随后展示了给官方 `pico_devsupport@bytedance.com` 的完整咨询正文，用户明确回复“授权发送这封咨询”。通过已连接Gmail仅发送这一封，主题“PICO Space Program 2026：Spatial Editor／Emulator 的 NDA 要求咨询”，获得SENT回执，线程ID `1a1bfb95ca0c1b45`。正文询问Editor6.1.9／Emulator6.1.0是否另需NDA，分别请求公开授权说明或官方签署入口；没有发送作品、密钥、身份材料，未报名或代签。

曾对已连接邮箱作与PICO／NDA／赛事直接有关的窄范围查询，未检到既有记录；该结果不证明用户从未在其他渠道获得授权。本轮结束前没有查到官方答复。发送成功不等于收到答复或条件已满足；没有擅自追加第二封邮件或创建自动监控。

### setup、模板和实际发现的条件扩展

第一次交互setup只作审阅并取消：审阅页默认SDK6.0，需核对实际项目线；列明动作只有插件／知识库／运行时，没有提示将要安装Editor或Emulator。后续独立尝试 `pico-cli project create --sdk-type spatial --sdk 6.1.9 --template stage --name DimensionalTraces --package com.lcy.spatiallearning --dir $TMPDIR/dt-stage-template-review`，从官方中国区源取到templates6.1.0，缓存实际位于本机 `~/Library/PICO/sdk/6.1/templates`，成功生成审查草稿。临时目录用于计划要求的工程审查，不作为工具安装位置。

实际模板为BOM6.1.9、AGP8.13.2／Gradle8.13／Kotlin2.1.20、API35／minSdk35、arm64-v8a，与T01参考的Welcome Space示例不同。核对[AGP8.13兼容表](https://developer.android.com/build/releases/agp-8-13-0-release-notes)后，决定若继续采用该模板应保留其官方配套组合，不回退旧示例版本。曾将草稿谨慎导入工作目录，补独立core构建模块、对齐src/main/kotlin，移除未用box.usdz及模板示例测试，并在Manifest禁用备份／移除联网权限；没有实现学习功能。尝试 `:core:build :app:assembleDebug :app:lintDebug`，只观察到Gradle8.13下载完成并启动单次daemon，未观察到编译成功。

公共插件setup的首次非交互尝试卡在Git源同步，定位本轮进程后中断，以仅作用于该次子进程的GIT_CONFIG代理重试，未改永久Git设置。公共Codex插件spatial0.6.1、general0.1.1随后注册成功，位于本机用户正常的 `~/.codex/plugins/cache/pico-xr` 配置中；这不是把CLI／JDK／Android SDK安装到Agent隔离环境。实际setup依据项目BOM拉取了agent-vault6.1.2到本机6.1目录，全局 `.pico/.pico-env.json` 也记录version6.1／platform spatial，说明审阅页6.0显示不是实际项目解析结果。graphify准备开始，uv下载了其Python运行时，但graphify没有安装完成。

**需纠正的检查范围：**检查已下载agent-vault的package.xml时发现它也引用同一NDA文本，setup日志还显示自动传入 `--accept-license`；进一步核对templates的package.xml同样如此。此前仅把Editor／Emulator列为受影响包，范围不够；公开模板／知识包也须在A00-T03中澄清。工具自动接受不代表用户已签署单独NDA，不能据此关闭问题。

发现后立即定位并停止本轮setup与Gradle进程，两者退出130，随后检查没有本轮setup／构建／graphify安装进程继续运行。不再查询知识数据或运行相关生成草稿；Editor／Emulator从未下载或启动，也没有APK或设备安装回执。未提交草稿与额外根目录插件指南完整移回 `$TMPDIR/dt-p02-stage-pending-license`，没有把这些模板材料提交或上传；正式根目录仍只维护七份长期Markdown。临时草稿可能被系统清理，后续可在条件明确后由官方模板重新生成，不能依赖它作为交付版本。AGENTS恢复原正文后，只补充用户要求的本机安装规则及此次隐式下载经验，未让SDK上下文覆盖用户规范。

本机已取得的templates／agent-vault及公开插件部分配置保留原状态、停止使用，记录在技术文档和notices中；不是声称未下载它们，也不是声称已获准使用。A00-T03沿原编号扩大到同一许可条件的实际覆盖范围，等待官方当期说明；当前邮件已问Editor／Emulator，若答复未覆盖其他包，需在用户另行授权后补问，不能自动追加通信。

本轮无Git push／merge，无可运行产品／模拟器验收结论。准备成果、实际中断点与下一步均维护于plan／technology_stack；README明确暂无通过设备验收的APK。

最终检查：七份根目录长期Markdown保留，正式目录无app或构建入口，三个T项均未勾选，46个P系列T项及3个A00编号未变，本地文档链接与LICENSE检查通过。主Agent实际检查相关setup／构建／graphify进程及Gradle8.13daemon均已停止；独立只读复核核对文档与日志，未独立执行进程检查，发现的旧状态措辞已修正。`git diff --check`通过；只提交规则、忽略配置和实际状态记录，未提交模板草稿或临时日志，不以取消构建充当测试成功。

## 2026-11-09：分支规则简化及新增钩子来源核对

用户明确修正规则：**每个P项只创建一个固定工作分支，该P项的所有T项与后续修订继续使用它；每个A项下的每个T项各自只创建一个固定工作分支，该T项后续修订也继续使用原分支。**不再为返工创建 `-r2`／`-r3` 等修订分支，A项也不再共用一个总分支。这条新规则已同步根目录七份长期文档；之前条目中的旧规则仅作为当时实际操作的历史，不再指导后续执行。

本次在既有 `phase/p02-toolchain-r2` 上维护规则，没有新建、删除、合并、重写或推送分支。为避免丢失最新累计成果，P02后续固定沿用该现有分支（名称虽带旧后缀，不再派生新分支），P01固定沿用已有 `phase/p01-foundation-r2`；其他旧P01／P02分支仅保留历史。A00-T01固定沿用既有 `phase/a00-issues`，A00-T03固定沿用既有 `phase/a00-issues-r2`；A00-T02无实际处理分支，计划首次处理时创建 `issue/a00-t02` 一次。将来新A项-T项可用 `issue/aXX-tYY`。已有固定分支缺少必要成果时先核对差异，并按原授权规则在该分支同步，不用新分支回避merge权限。

用户另问新出现的5个待审钩子是否由本次操作创建。只读检查本机已安装PICO插件及Codex插件配置，确认spatial0.6.1与general0.1.1已由此前的 `pico-cli setup` 注册并在Codex配置中enabled。这些钩子是该安装操作引入的插件自带文件，不是AI手写的新脚本；先前没有提前说明hooks和遥测入口，是执行说明中的遗漏。项目 `.git/hooks` 没有非sample钩子，不能把宿主hooks误认为Git hooks。

来源文件为 `~/.codex/plugins/cache/pico-xr/pico-general-agentic-tools/0.1.1/host-assets/codex/hooks/hooks.json`。该通用插件恰有5条命令hook注册：

| 注册点 | 匹配范围 | 实现入口 |
| --- | --- | --- |
| UserPromptSubmit | 用户提交提示事件，脚本内另作过滤 | ingest.mjs |
| PreToolUse | Bash | ingest.mjs |
| PreToolUse | PICO知识／Editor的MCP工具 | ingest.mjs |
| PostToolUse | 上述PICO MCP工具 | ingest.mjs |
| PostToolUseFailure | 上述PICO MCP工具失败 | ingest.mjs |

这些注册不是5份独立脚本；公共runtime将匹配事件的payload通过stdin交给 `pico-cli telemetry ingest-hook`，默认通过npx调用，缓存不足时有后台准备CLI的逻辑。具体过滤、脱敏及事件传输取决于CLI实现与遥测配置，本轮未做完整数据流审计，不能给出“完全本地”“不处理提示内容”等保证。

另在 `~/.codex/plugins/cache/pico-xr/pico-spatial-agentic-tools/0.6.1/host-assets/codex/hooks/hooks.json` 发现1条PreToolUse注册，入口capture-context.mjs，仅在匹配PICO工作流启动时调用 `pico-cli workflow capture-context` 捕获调用上下文。因此两插件配置合计6条注册；通用插件的5条与用户所述数量一致，但本轮没有读取审查界面，不能断言界面上5条逐项就是它们。插件enabled和钩子审查批准是不同状态；本次没有更改插件／钩子配置，没有手动运行钩子脚本、替用户批准或卸载它们，未据此断言宿主从未自动执行过钩子。

验证：七文档分支规则／链接通过，46个P系列与3个A00-T项ID／状态不变，7个本地分支保留，`git diff --check`通过；仅七文档、原P02分支、本地提交，无push／merge。

## 2026-11-09：调整可推进待办并收拢本地重复分支

用户要求稍调plan第2节，明确等待许可答复期间可做的工作，并把修订成果收回P项固定分支、删去重复分支。第2节改为“现在可推进／回复后恢复／其他外部条件”：先准备P04-T01的数学规格与手算案例，再准备P05-T01的投影学习脚本与练习草案；只调整排程，未实施。准备成果分别维护到technology_stack与design，过程写本文件，不为此新建辅助文档或任务编号；不依赖SDK、不生成正式工程、不提前勾选完整T项。同步分支表和P04／P05的前置说明，正式实现仍保留原有能力验证门槛。

整理前工作区干净，7个本地分支。检查提交图后确认两个P项均可快进，按用户本次授权执行一条merge，再就第二条单独提问并收到明确授权：

1. 在 `phase/p02-toolchain` 执行 `git merge --ff-only phase/p02-toolchain-r2`，从733e0f2快进至677d40e；用普通 `git branch -d` 删除已完整纳入的本地P02修订分支。
2. 用户另行授权后，在 `phase/p01-foundation` 执行 `git merge --ff-only main`，从9270701快进至b09c5a5。main已含原始9270701与修订fe5c4bf的全部历史，因此不用重复制造合并提交；随后用普通 `git branch -d` 删除本地P01修订分支。
3. A项按T项独立管理：已有 `phase/a00-issues` 改名为 `issue/a00-t01`（83e25e2），已有 `phase/a00-issues-r2` 改名为 `issue/a00-t03`（e38b0cb）。只改引用名称，不合并不同问题，不变更提交；A00-T02无执行分支，不创建占位。

返回 `phase/p02-toolchain` 更新本次文档。本地仅保留main、phase/p01-foundation、phase/p02-toolchain、issue/a00-t01、issue/a00-t03；未重写提交，未执行reset、rebase、cherry-pick或强制删除，main不变。AGENTS移除上轮“保留重复分支及沿用-r2”的过渡约定，固定分支名称与plan一致。远端分支未随本地改名／删除自动变化，其整理需明确的push命令授权，不把本次本地merge授权扩展为远端写入。

验证：46个P系列T项与3个A00-T项的编号及勾选状态不变，根目录文档链接有效；提交祖先检查确认P01的9270701／fe5c4bf及P02的733e0f2／e38b0cb／599db96／677d40e均由各自固定分支保留。main仍为b09c5a5，A项两个分支的提交不变，本地分支恰为上述5个；清除A00-T01对旧远端总分支名称的上游绑定。`git diff --check`通过，仅修改AGENTS、plan、history。通过GitHub API只读核对，远端此时仍是main、phase/a00-issues、phase/p01-foundation及其-r2共4个，未整理；不把本地完成说成远端完成。

用户随后明确授权一条远端命令：`git push --atomic --set-upstream origin phase/p01-foundation phase/p02-toolchain issue/a00-t01 issue/a00-t03 :phase/p01-foundation-r2 :phase/a00-issues`。命令退出0；P01远端快进至b09c5a5，P02上传至本轮文档提交375425c，两个A项-T项分支分别上传83e25e2／e38b0cb，删除两个旧远端名称，并设置四个固定分支的同名上游。未改变main，未执行第二次push或重试；先前“远端未改动”是本次授权前状态，不再代表当前结果。事后将结果同步本文件及plan，仅作本地记录提交，远端仍停在已授权上传的375425c。

远端验收：push后通过GitHub API重新列举heads，确认仅有main、phase/p01-foundation、phase/p02-toolchain、issue/a00-t01、issue/a00-t03，提交与本地对应；两个旧远端名称已消失，main仍为b09c5a5。Git本地跟踪引用和上游设置与API一致。

## 2026-11-09：P04-T01准备——投影规格、解析案例与独立核对

用户仅授权plan第2节的P04-T01准备部分。开始时工作区干净，P02固定分支最新累计提交为f00355c；首次创建唯一 `phase/p04-math`，不新建修订分支、不merge／push。复查A00：T01已关闭，T02外部参与条件待定，T03许可适用性等待答复；均不阻断本次独立数学准备，未访问或执行待确认的PICO包。

范围裁定（Ruling）：本次是规格与参考准备，尚非正式实现。遵循executing-plans的逐项核对与完成前验证；沿用户指定的现有工作目录和唯一P项分支工作，记录使用本history，临时脚本放系统临时目录，不另建worktree、根目录草稿或.superpowers账本。无生产代码可做RED→GREEN，不伪造Kotlin测试；将来正式实现仍需按计划先定义可执行预期再实现。若把准备当作正式验收会掩盖实际缺口，因此只勾第2节准备条目，P04、完整P04-T01及其三条实现／测试步骤仍未勾选。

前置接口复核：P04-T01的投影需与未来T02的中心化总体协方差保持一致，并向P05内容／练习提供同一套指标。统一除以N、平面过均值、二维表示与三维重构分开；MSE按每点完整三维平方误差平均，不额外除以3。成功结果补明mean、实际基、总方差和零方差状态，仍沿用plan的project接口方向，未创建任何源码或API实现。P05只消费这些参考，不在本次编写学习脚本。

技术规格集中写入technology_stack第6.1节：实验坐标与显示／观察变换、中心化与正交投影公式、残差和方差分解、等价基行为、独立的数值／基检查容差，以及空输入、非有限数、非法基、可归一化基、微小正交漂移和零方差的处理约定。对极小非零方差不使用普通绝对容差当作退化阈值；超出可表示范围不能伪装为成功。输入拒绝／修正与原生观察隔离只是契约，本轮没有可执行的生产逻辑来证明它们已实现。

解析推导摘要：

- 案例A以μ=(2,−1,3)和四个中心化偏移(±2,0,0)、(0,±1,0)构造。两对偏移相消，协方差对角分别为8/4、2/4、0；z=3平面逐点保留，V_total=V_keep=5/2，MSE=0。非零均值专门暴露“漏加回均值／投错原点平面”的错误。
- 案例B使用独立符号s、t、r∈{−1,+1}的八种组合，q=(3s,2t,r)。各符号均值和两两乘积均值为0，平方均值为1，故C=diag(9,4,1)。三个坐标平面分别保留13／10／5、丢失1／4／9，总和都为14；xy平面使r相反的样本两两重叠。基翻转／换轴／3-4-5平面内旋转只换二维坐标，不换重构点和指标。
- 案例C保留e₁与(0,4/5,−3/5)，法向为(0,3/5,4/5)。法向距离(6t+4r)/5的平方平均为(36+16)/25，交叉项因符号对称抵消；二维第二坐标(8t−3r)/5的平方平均为(64+9)/25，加第一坐标方差9得到298/25。两种独立计算路径给出同一总方差14。
- 案例D覆盖四个相同点和单点，输出零指标及null比例；另把案例B中心化偏移缩至10⁻⁶，指标按10⁻¹²缩放但比例仍为13/14。手算为精确预期，额外普通浮点核对用于确认非零均值下的中心化舍入在相对误差要求内。

验证命令：`python3 $TMPDIR/dt-p04-t01-prep-9Vd4KQ/verify_projection.py`，退出0，246项断言通过。脚本只在临时目录，使用Python标准库Fraction精确有理数及普通float，不安装新依赖，不纳入产品或正式工程。输出摘要位于同目录verification.json；完整公式与输入已写入技术文档，临时文件不作为唯一依据。

验证方法：按输入顺序独立算出均值／协方差，用平面基得到二维点和重构，另用单位法向的有符号距离得到残差；逐点核对两条几何路径，并用协方差迹再次核对保留方差。检查全部解析案例、翻转／换轴／平面内旋转、平移、四对重叠、相同点／单点、10⁻⁶缩放，以及小量只用相对容差而非1e−9绝对容差的浮点可行性。此结果只证明文档参考自洽，不是Kotlin单元测试或SDK、设备验收。

最终独立审查：按executing-plans要求调用一次只读审查，复核公式、逐点案例、基契约和计划边界，并独立重跑得到246项断言PASS；未发现数学或范围阻断。审查提出末尾“P03–P16未执行”的状态残留。最终裁定（Ruling）：这是权威计划状态的必要一致性修正，本轮就地处理；同时修正第1节同类措辞，明确“正式实现未执行，P04-T01准备完成”，不增加任务或测试代码。若保留歧义，会让后续执行误判已完成准备，因此不作为可选润色延期。

审查保留到后续验证的内容逐项裁定：Kotlin实现／JVM测试及具体错误类型，基修正／坏输入拒绝／极端浮点范围检测的运行行为，显示观察与状态隔离及SDK轴适配，模拟器／真机表现，PCA求解／练习评分，均不属于本次规格准备；保留原计划正式实现和验证要求，不将本轮参考计算当作它们的证据。未发现需延期的其他问题。

最终文档检查通过：49个完整T项的编号与勾选状态和本轮起点一致，仅第2节的P04-T01准备条目改为完成，P05准备仍待办；7份根目录文档和本地链接有效，无app／core正式工程。本轮仅修改technology_stack、plan、history，`git diff --check`通过。成果仅在phase/p04-math作本地提交，不push、不merge。下一项可推进P05-T01准备，但需用户指定后执行；A00-T03等待官方回复的状态不变。

## 2026-11-09：P05-T01准备——投影学习脚本、练习与反馈

用户授权完成plan第2节的P05-T01准备。开始时工作区干净，当前累计提交128f2d0已包含P04数学规格与解析参考，首次创建唯一固定分支 `phase/p05-learning-state`；不创建修订分支、不merge／push。A00-T02等待用户参与条件决定，T03依当前记录仍待许可澄清，不阻断本轮原创内容准备；没有安装或调用PICO工具／数据包，也不读取邮箱来推断新许可状态。

范围裁定（Ruling）：沿既定“现象→讲解→操作→解释→迁移自检”编写投影脚本，目标用户、黑石世界、自由学习与空间解谜沿用已确认设计。依brainstorming的现有设计核对和executing-plans的准备执行要求，将逐步文案、题目、时长与阈值作为实现者草案写入design，不把它们称为用户逐字确认或试用结论；不重新立项，不实施正式工程。history继续承担方法记录，不新增根目录草图、worktree或.superpowers账本；无产品代码，不伪造RED→GREEN或设备测试。

design第4.1.1节新增8步主线：入口45秒，发现重叠90秒，均值平面90秒，重构90秒，指标120秒，调整方向120秒，迁移120秒，回顾45秒，总计720秒。4道核心自检分别覆盖多对一、重构不等于唯一恢复、按保留方差调整平面、迁移选平面；每题给出题设、目标、操作、两级提示、正确／错误反馈与答案依据，另有不计入主线时长的零方差解释题和可直接查看的档案解谜。时长仅为作者估计，未招募用户或证明教学效果。

教学与数学接口复核：沿P04参考的总体方差和每点三维平方重构误差，不将保留比例叫作样本保留率或分类准确率；中心和平面方向是把二维数解释回三维重构的必要条件，原始对照不能当作从二维数据“恢复”的证据。主案例BOX_B按原符号枚举编号1–8，E1接受四对等价重叠；PLANE_A用于均值与不丢失位置说明，TILT_C复用BOX_B坐标，仅改变平面配置。PCA保留最多方差的概念可讲解，但通用求解／自动比较和分类反例未实现，不以预制动画冒充运行结果。

新迁移案例TRANSFER_XZ由四个原创确定性点构成，均值(1,2,−1)，中心化偏移(±2,0,0)、(0,0,±1)，故协方差diag(2,0,1/2)。xy投影有3个不同落点，保留2、MSE=1/2、比例4/5；xz投影有4个落点，保留5/2、MSE=0、比例1。改变均值与不变坐标，避免学生只记“xy最好”，不引入随机数、外部数据或新数学依赖。

作者取舍（Ruling）：E3以保留比例≥0.92作为操作目标，配合正确的目标解释；BOX_B的MSE=1+8n₁²+3n₂²≥1，因此最优13/14约92.9%确实可达，操作门槛等价MSE≤28/25。E4允许MSE/V_total≤0.01并要求对应新数据的解释，等价MSE≤1/40，xz预置能精确达到0。两者是待P11校准的教学操作容差，不能充当数值误差、实际用户成绩或固定角度限制；若阈值不合适会影响操作负担，后续以试用结果修订，不声称当前已证实合适。

交互边界：E1／E2固定题设平面，但可自由离开探索；E3／E4可调平面且都有精确预置，接受法向正负与同平面等价基。观察旋转不改变数学结果，用户无需走动或完成唯一手势；原始数据只可选不可改，不能靠缩放或修改点过题。提示、查看解释和帮助后正确分别标记，不冒充独立掌握；解谜与课程都可跳过，不相互锁定。自然操作、控件、观察隔离、视觉可读性、进度恢复和真机表现仅是后续实现要求，本次不予验收。

临时独立核对：`python3 $TMPDIR/dt-p05-t01-prep-BdR6zL/verify_lesson_references.py` 退出0，53项断言PASS。使用标准库Fraction从迁移原始输入复算均值、协方差、二维点和指标；从八点枚举找出全部E1答案并核对E2重构；用独立法向二次型检验E3解析上界、两个题目阈值的包含边界及若干法向反转／倾斜方向；核查八步时长和候选题目ID。摘要保存在同目录verification.json。只为数学参考与文档核查，不是Assessment实现或课程运行测试，未将临时脚本带入仓库。

最终只读审查：按executing-plans要求调用一次独立审查，核对步骤／题目引用、迁移数学、操作门槛与等价答案、自由探索／帮助记录／故事边界，并独立复跑53项断言PASS；未发现数学或范围阻断。审查指出E1反馈把“原始样本”误写成“原点”。最终裁定（Ruling）：这是面向初学者的数学术语准确性问题，本轮直接更正为“两个原始样本相同”，不作为可选润色延期；若不改会将坐标原点与原始数据混淆。没有修改题意、答案或范围。

审查留到后续的内容逐项裁定：原生平面操作／观察隔离／精确控件／可读性，Kotlin数学／Assessment／通用PCA，两专题资源／加载校验／状态／存档，实际时长／学习效果／提示与操作容差校准，模拟器／真机／性能／舒适度，均缺少本轮运行证据且不在准备授权内；保留对应P项验证门槛，不以脚本核对替代实现或用户试用。没有其他待延期问题。

最终核查：数学／内容引用脚本53项断言通过，49个完整T项的编号和勾选状态与起点一致；仅第2节P05准备条目及两项准备汇总标为完成，P05、完整P05-T01及正式步骤仍未完成。根目录仍为7份长期Markdown，文件链接可解析，没有app／core或新增依赖；仅修改design、plan、history，`git diff --check`通过。计划第2节、P05摘要及首末状态摘要同步，已排定的两项SDK无关准备均完成；后续关键路径仍是A00-T03澄清后恢复P02／P03，不自动追加特征映射脚本或其他准备。本轮仅在phase/p05-learning-state本地提交，不push或merge。

## 2026-11-09：全部分支汇入main及整库分支同步

用户本轮明确要求“把所有分支全部merge到main上面，然后把整个仓库push到远程”。两句分别授权一条合并命令和随后的一条推送命令，不把本次授权扩展为第二次push／merge、重试、强推或删分支。起点phase/p05-learning-state为01d3003，工作区干净，共7个本地分支，无tag。

远端检查：`git fetch --prune origin`因github.com:443连接超时退出128，未产生合并或远端写入。随后通过GitHub API只读列举实际heads，确认远端5个分支与现有跟踪引用完全一致，所有对应提交均已在本地。短时HTTPS探测恢复HTTP200；本次不以fetch失败推断存在缺失提交，也不以旧跟踪引用单独充当远端证据。

逐个祖先检查确认所有本地和已核对远端tip都包含于01d3003。切到main后，执行唯一合并命令：`git merge --ff-only issue/a00-t01 issue/a00-t03 phase/p01-foundation phase/p02-toolchain phase/p04-math phase/p05-learning-state origin/main origin/issue/a00-t01 origin/issue/a00-t03 origin/phase/p01-foundation origin/phase/p02-toolchain`。命令退出0，main从b09c5a5快进至01d3003，无冲突、无历史重写，全部7个本地分支保留。

仅在main补记此次仓库汇总并同步plan第2节的当前位置；产品、任务勾选及许可阻碍不变，不新增P项或分支。推送授权的具体命令为 `git push --atomic --set-upstream --all origin`：一次原子同步全部本地heads并设置同名上游，含首次上传P04／P05，不删除远端引用；仓库无tag需另推。先检查并提交本条记录，再执行这一条push。此段随待推提交写入，仅记录已完成合并和已获推送授权；推送成功须由随后实际命令及GitHub API／跟踪引用回读证明，不以预记作成功证明。为避免推送后又留一条未上传日志提交，最终远端结果在本次对话执行回执中报告，不再据此自动追加push。

## 2026-11-09：赛事群公告、报名名称与NDA群内咨询准备

用户确认报名名称为“维迹空间团队”，并已加入比赛交流群，提供群公告原文，要求将关键信息纳入根目录文档及拟定NDA提问。design和README补记报名名称，不改变按用户一个人开发的安排；本轮在当前main作统一资料记录，未进入A00修复或P项实现，不创建新分支、不merge／push、不继续安装。

公告来源为用户转录，未由Agent直接读取群消息。关键信息：赛事已启动，鼓励Spatial／Unity／Unreal路线；推荐npm安装CLI并执行setup，提供通用、Unity、Spatial快速开始、Unity文档及OpenXR／Unreal资源入口，开发问题可在群内交流。技术文档第3.1节集中保存链接并标明项目只选Kotlin／Spatial；其他路线是参考，不据此安装额外引擎或升级已固定版本。

Tripo公告口径为每队5000积分、足够生成200个3D模型，教程为用户给出的飞书链接。本轮浏览工具无法读取正文；对公开URL的HTTP请求出现重定向循环，未登录或尝试绕过权限。故只登记额度和数量的公告说法，领取细则／到账／有效期及实际模型使用许可未核实；本轮没有领取或调用／下载，项目也未登记额度已到账，不推断用户其他账号状态。design保留零现金预算，technology_stack登记P10-T01素材候选，notices明确未实际引入；不把候选服务改为产品在线依赖，不因有额度扩大内容体量。

NDA证据补充：本会话此前只读核对中国区开发文档和赛事页面，公开的环境准备、Emulator安装和CLI快速开始未列另签NDA前置；SDK公开许可正文亦未发现该前置。开发者服务协议第8节列非公开版本／技术及商业信息的保密义务及例外；赛事官网链接的规则PDF第7页“保密义务”要求保护参赛中知悉的非公开信息，未写安装前须另签双向NDA。公开文档与具体包文本的适用关系仍待确认，不把“未查到”写成全面豁免。本地直接可读证据是agent-vault和templates的package.xml第5行，license id为pico-spatial-tools-license；第7行引用SDK条款，第9行规定冲突时Agreement优先。

公开依据：[中国区环境准备](https://developer-cn.picoxr.com/document/spatial-sdk/set-up-development-environment/)、[模拟器安装](https://developer-cn.picoxr.com/document/spatial-toolkit/install-pico-emulator/)、[SDK许可](https://developer-cn.picoxr.com/document/distribute/sdk-license-terms/)、[开发者服务协议第8节](https://developer-cn.picoxr.com/terms/)、[赛事规则PDF第7页](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf#page=7)。当时公开页面和PDF的临时审查副本在$TMPDIR/dt-pico-official-nda-review；正文采用网站返回的文章数据及PDF文本读取，不把仅含页脚的抓取结果当作正文无条款的证据。

群内提问草案将由用户自行发送：说明按公告配置Spatial环境，列CLI取得的Agent Vault6.1.2／Templates6.1.0和许可id，询问普通参赛者是否另需签NDA、现有赛事／开发者协议是否已覆盖、需时从何签署、无需时该包内条款对公开参赛开发是否适用。可附第5行截图，请官方针对具体包版本确认；不预设条款已过时、不把一般“直接使用”推定为解决所有版本许可。没有代发群消息、追加咨询邮件或接受协议。

验证：仅修改design、technology_stack、plan、history、README、THIRD_PARTY_NOTICES六份文档；根目录7份长期Markdown保留，链接文件目标有效，全部公告入口已登记。49个完整T项的编号／勾选与起点一致，A00-T03仍未完成；没有新分支、正式代码或依赖，原有7个本地分支均保留，`git diff --check`通过。AGENTS现有规则足以覆盖来源与授权边界，不为复制公告重复新增规则。本次仅本地提交，不沿用上轮已用完的merge／push授权。

## 2026-11-10：飞书CLI与消息技能安装到本机

用户明确要求安装飞书接入工具，且须落在本机，不能只存在Agent隔离环境。用户此前确认使用个人飞书账号，目标比赛群带“外部”标记。本轮范围为CLI和认证／消息技能安装与本机验证，不创建应用或代为授权，不读取／发送群消息。项目起点main=7a706e3，工作区干净；辅助工具记录在main维护，不新建项目分支、merge或push，也不改变PICO工具暂停及原有T项验收。

只读预检确认Node v26.13.0、npm11.20.0均来自/opt/homebrew/bin，npm全局前缀/opt/homebrew，宿主arm64；原PATH无lark-cli。npm官方元数据当前版为@larksuite/cli1.0.99、Node>=16、MIT。下载npm归档到$TMPDIR/dt-lark-cli-install-w04d9I，SHA-512与registry dist.integrity一致；静态审阅postinstall、run入口与交互向导，确认全局包安装器下载对应GitHub release的darwin-arm64原生程序，并以包内checksums.txt校验归档SHA-256，交互install向导另含批量技能和应用配置步骤，本轮未运行该向导。

执行 `npm install --global --prefix /opt/homebrew @larksuite/cli@1.0.99`，退出0、增加7个包，但npm提示postinstall不在allowScripts放行范围，因此不能把包装程序已安装当作二进制就绪。随后仅执行已核对的 `node /opt/homebrew/lib/node_modules/@larksuite/cli/scripts/install.js`，退出0并显示1.0.99安装成功；未修改npm全局脚本放行设置。实际入口/opt/homebrew/bin/lark-cli链接至全局包scripts/run.js，原生程序位于包内bin/lark-cli，file确认为Mach-O64位arm64；二进制SHA-256为a8f652c2a62577a152467a983ec60548570fb0a08715e95fa3f579438c81885b。原生程序不在临时目录，临时目录只用于审阅和下载缓存。

以新的 `/bin/zsh -lc` 执行command -v、--version和--help，均退出0，显示本机/opt/homebrew/bin/lark-cli和1.0.99；npm全局列表同样确认该固定版本，证明不依赖当前Agent的临时PATH。读取嵌入认证／输出契约参考后，执行本地 `auth status --json`，只报告状态与错误类型，不输出凭据：退出3、config/not_configured。这是未完成账号接入的实际状态，不是安装失败，也不是外部群已可读的证据；没有执行config init、auth login或verify网络认证。

配套技能使用Codex官方skill-installer的install-skill-from-github.py，从v1.0.99标签对应的固定提交8d8357d39dd15ac5e9aa815d4ab2639d56bd3239下载，仅安装skills/lark-shared与skills/lark-im到~/.codex/skills。技能版本分别为1.1.0／1.0.0；SKILL.md与同提交审阅副本逐字节一致。原安装结果含7／61个文件，随后为每个目录补存同提交根LICENSE，共8／62个文件。两个目录均无hooks.json／yaml／toml注册配置；技能安装步骤未改Codex插件配置或自动覆盖项目AGENTS，本轮另按经验手动维护AGENTS。只安装用户级技能，不安装其他飞书业务域。MIT原文同时保留于CLI包与两项技能目录。

technology_stack记录实际位置、来源、验证和账号边界，notices登记仅开发工具，plan补明授权读取仍待后续；AGENTS积累npm脚本未执行时须验证原生程序的经验。下一步若用户要完成接入，需执行应用配置并由用户在浏览器确认，再按最小必要群聊读取权限授权、实测指定比赛群及话题回复；个人账号／外部群的具体可见范围不能仅凭安装推定。凭据不进入项目或Git，技能可在后续对话加载。

最终检查通过：CLI实际二进制路径与SHA-256一致，两份技能含完整相对引用及许可证；根目录仍为7份长期文档，49个完整T项的编号与勾选未变，仅维护AGENTS、technology_stack、plan、history、notices，`git diff --check`通过。安装、帮助与新登录shell验证已执行；账号未配置的状态保持如实记录。工作成果仅本地提交，不push或merge，不将安装成功当作群聊接入验收。

## 后续记录方式

每条围绕任务 ID 记录：日期、阶段与实际分支、解决的问题、关键方法／取舍、修改文件、执行的检查及结果、证据位置、提交（如有）和下一步。外部命令授权及执行结果简明记录；失败、未验证和已通过分开写。长日志留在临时或构建输出目录，文档保留必要摘要和可定位证据。


## 2026-11-10：A00-T03官方澄清、关闭与恢复工具链

在用户授权下使用本机飞书CLI、显式user身份读取“PICO 开发者大赛问题反馈群”（外部群），定位13:20原问题，随后按thread读取全部3条回复，分页complete=true／has_more=false。只读取与NDA有关的话题，未发送消息。沙箱钥匙串访问失败后，本机授权读取成功，未降级存储或重新配置凭据。

[原话题](https://applink.feishu.cn/client/thread/open?open_chat_id=oc_5e41befe5c910b51230a7fe336532d25&open_thread_id=omt_1997217e728e1ba2)：用户问题message_id=om_x100b601ed5b8c4b0c0e2532bf78dfa0，列明CLI0.6.1、Agent Vault6.1.2／Templates6.1.0及package.xml中的NDA文字。北京时间15:20，付龙（Dragon Fu）回复：“PICO CLI, Spatial SDK及其工具链都已正式外发, 不需要签署NDA”（om_x100b601813ebbca8cefcd871fe72616）；15:21询问是否遗留内容及0.7.0状态（om_x100b601810096c80b0eaec21ae585e8）；15:22娄帅（Shuai Lou）确认“这个是才识别到的，目前还没去掉”，正跟进修改（om_x100b60182ccd6cb8b3252faf5842941）。未据此推定0.7.0已修复。

针对原问题的正式答复足以解除A00-T03的工具使用阻碍，无需继续等待先前邮件。本地agent-vault／templates的package.xml第5行旧文本不改写；其他SDK条款、各资源使用／分发条款继续逐项核对。已更新七份根目录文档，飞书账号与指定外部群只读验证也同步为实际状态。P02-T02／T03仍待各自实际验收。

Git：用户单独授权后，在原issue/a00-t03执行git merge --ff-only main，从e38b0cb快进至21d697c；未改动远端。


## 2026-11-10：P02-T02／T03本机工具链恢复与原生闭环

### 分支及执行边界

用户另行授权后，切回既有phase/p02-toolchain并只执行一次 `git merge --ff-only issue/a00-t03`，从f00355c快进到21cadf4。后续修订继续该分支，未新建修订分支，未merge到main、未push。本轮只完成P02启动工程，没有开始P03黑石／点云或P04数学实现；先前P04／P05准备内容完整保留。

### 本机安装与修复证据

- CLI public0.6.1更新查询返回最新仍为0.6.1，未按群聊提及臆测0.7.0可用或升级。Editor以 `pico-cli editor install --editor-version 6.1.9 --yes` 安装，约805MB归档校验通过，落在用户 `~/Library/PICO/sdk/6.1/editor/Spatial Editor.app`。Emulator以 `pico-cli emulator install 6.1.0 --source cn --format json --yes` 安装在同一持久PICO_HOME；没有装入临时目录或Agent专属环境。
- 执行setup前将AGENTS复制至系统临时目录。首次setup先遇GitHub连接超时，重试取到官方插件；其 `codex plugin list` 全市场枚举久候约3分钟，停止本次子检查后setup继续安装运行时，但Host状态未完整提交，最终报插件验证失败。没有把这个退出结果写成setup成功。限定 `codex plugin list --marketplace pico-xr --json` 实测两插件installed／enabled；完整doctor随后也完成插件检查。短暂启动的doctor --fix在发现setup已进入同一运行时安装后停止，未让重叠安装继续。
- setup通过本机uv取得Graphify0.6.2，环境 `~/.local/share/uv/tools/graphify-vault`，入口 `~/.local/bin/graphify`，Python3.11.13；其doctor4项通过。knowledge doctor确认6.1工作区、graph.json及serve探测全部通过。
- 后续官方 `pico-cli plugin install --scope global --agent-tool codex --platform spatial --project . --format json --yes` 再次遇Git网络超时。确认macOS既有系统代理为本机127.0.0.1:7897且只读ls-remote通过后，仅在该命令注入 `GIT_CONFIG_COUNT=1 GIT_CONFIG_KEY_0=http.proxy GIT_CONFIG_VALUE_0=http://127.0.0.1:7897`，官方修复返回SUCCESS，Host ensured，spatial0.6.1／general0.1.1，restartRequired=true。没有修改全局代理、Git配置或私有项目远端。
- setup／修复只刷新既有插件版本，没有替用户批准hooks。生成的两份根目录指南移至系统临时目录，AGENTS的自动链接块改为已安装插件及知识库路径入口，保留用户规则与七文档约束。该选择会让context doctor继续警告，不能宣称该特定检查通过。
- 新 `/bin/zsh -lc` 实测CLI、Java、ADB路径及PICO_HOME／ANDROID_HOME持久有效。完整doctor返回PARTIAL、无阻断error：CLI0.6.1、插件0.6.1、SDK6.1.9、知识6.1、Emulator6.1.0、Editor6.1.9；保留性能工具依赖警告与项目context警告。性能工具待真正性能采集时按需准备。

### 真实知识查询与Editor连接

当前Codex已加载的工具列表没有知识工具，未声称同会话完成Host工具重新加载。使用本机Graphify环境中的MCP客户端，经 `pico-cli knowledge server` 的标准stdio协议实际initialize、tools/list，发现query_graph／graph_stats／switch_workspace；stats返回7549节点、128201边。以DefaultStage、SpatialView、SpatialAppScope为查询，返回6.1工作区中声明Stage和附件面板的文档路径。随后阅读命中的真实文档与模板源代码，未只凭图中INFERRED关系生成API。直接MCP协议链已通过；插件重载需新会话／刷新，作为Host加载边界保留。

通过已连接Editor托管工具指定version6.1.9、临时验证项目，返回phase=ready、headless、editorRunning=true、backendConnected=true、mcpConnected=true、backendToolCallable=true。提示宿主应刷新动态schema，未因此声称已加载全部新工具。验证项目在 `$TMPDIR/dt-p02-editor-readiness`，不导入产品。后续插件修复后gateway stop提示无托管实例；CLI editor status交叉确认无运行Editor／MCP实例，无遗留临时场景进程。

### Stage工程与资源

在 `$TMPDIR/dt-p02-stage-fresh-20261110` 用真实project create生成stage、包名com.lcy.spatiallearning、SDK6.1.9；实际下载源为cn，templates6.1.0已安装且匹配。审查后只导入app、Gradle配置与Wrapper必要文件；源码迁到约定的src/main/kotlin，未覆盖根目录文档。模板入口为SpatialLaunchActivity、Application.launch(::mainApp)、DefaultStage和SpatialView附件面板，位置Vector3(0,1.5,-1.5)，文字明确为工具链验证、课程未开放。没有新增课程数学或空core模块。

保留实际模板AGP8.13.2／Kotlin2.1.20，使用本机官方Gradle8.13在临时空工程生成Wrapper并加入官方分发SHA-256。移除模板box.usdz、全部模板PNG／3D图标和无意义占位测试，使用项目原创XML矢量图标；清理未用颜色、默认备份规则并关闭系统云备份。应用versionCode1、versionName0.1.0-dev、compile／target／minSdk35、arm64-v8a、JVM目标11。local.properties仅本机使用，不入Git。

实际debug／release运行时各解析94个物理组件；POM与AAR/JAR嵌入声明核对后，assets/legal保存逐组件坐标、artifact SHA-256、POM许可、内嵌license／notice映射及原始文本，重复内容按哈希去重。Guava许可取父POM，4个PICO Compose衍生AAR同时保留Apache和PICO声明；不能只看POM。部分AAR的PICO声明也仍含旧NDA文字，属于同一A00-T03已澄清问题，保留原文，不重新虚构未签NDA阻断。本次并非发布许可审查完成，P15仍复核实际发布包及原生组件。

### 构建、安装与观察证据

首次 `./gradlew :app:assembleDebug :app:lintDebug` 在本机完成（9m55s，47项任务）；清理后再次通过。lint无error，警告为较新可用版本、target35及模板要求的系统启动主题，不为清除警告升级已配套工具。没有执行不存在的core测试，也没有将已删除的模板算术占位测试当作产品测试。

Emulator创建前列表为空，仅创建Dimensional_Traces_6_1。直接使用本机签名QEMU启动，pid17494，ADB emulator-5554，bootCompleted=true／getprop=1；镜像实际Android16／API36、build.display.id=6.1.0。启动日志存在Vulkan/MoltenVK警告，保留证据；实际应用画面可见，不由此推定其他GPU效果通过。

APK安装Success，前台Activity为com.lcy.spatiallearning/.platform.LaunchActivity，取得实际画面。`--spatial --size`截图被该镜像screencap拒绝，改用标准截图成功，画面可见原生启动文字面板及模拟器默认房间；不称其为最终产品美术。app stop后pidof为空，重新launch成功并再次取得PID；检查crash缓冲区无启动崩溃记录。apksigner验证debug APK的v2签名通过，aapt核对包名、版本及API35。APK在app/build/outputs/apk/debug/app-debug.apk，截图在app/build/reports/bootstrap-emulator.png，均为忽略的本机构建产物。真机、输入、舒适度、最终视觉和课程学习效果未测。

主要原始日志保存在系统临时目录：dt-p02-setup.log、dt-p02-plugin-repair-proxy.log、dt-p02-doctor-after.json、dt-p02-knowledge-doctor.json、dt-p02-knowledge-query.json、dt-p02-editor-doctor.json、dt-p02-emulator-start.json、dt-p02-build*.log、dt-p02-crash-*.log；临时日志不入Git。

最终资源合入后的构建／lint再次通过（28s）；7份根目录文档及全部本地文档链接有效，49个T项编号保持不变，本批仅A00-T03／P02-T02／P02-T03从未完成转为完成。94项运行时ledger及notice路径与APK assets一致。当前APK31,320,809字节，SHA-256 `c8e486f1b4ea4cd4c02ab7f687a63be87641fcf1555506482bff31af7adde902`。

### 最终复核修正及用户可见窗口

独立只读复核（gpt-6-astra）核对21d697c..b08959a：94项依赖哈希与本机实际AAR/JAR一致，APK31,320,809字节及SHA-256正确，所有legal资源与APK逐字节匹配；确认构建成功、lint0 error／11 warning、原生截图可见。发现README末尾残留“模板未入库”的旧段落，本轮已修正，并同步notices的未来时措辞。lint警告还包含DataExtractionRules（显式allowBackup=false的本地开发版），不改为已实现存档迁移。

最终哈希APK重装后的立即启动曾返回“ADB start activity did not create a running process”。检查crash缓冲区为空、exit-info只记录上一进程因PACKAGE UPDATED正常终止；显式app stop后再launch恢复，PID10886，并在后续观察仍存活。属于当前T03当即解决的问题，保持编号；未据此认定确定的SDK内部故障原因。README安装顺序已补入stop。后续对同一最终APK再次采集停止后PID为空、重启后PID及画面／crash结果，见dt-p02-accepted-*日志。

用户问模拟器Dock名称与Editor无窗口：实测模拟器主进程为PICO_HOME内qemu/darwin-aarch64/qemu-system-aarch64，运行同一Dimensional_Traces_6_1，名称为底层ARM64模拟器可执行文件。Editor首轮验证使用headless，故不展示窗口；用户反馈后调用官方show_editor_window指定同一临时验证工程，返回GUI ready、headless=false且后端可调用。原生UI只读核对存在标题ToolchainReadiness的标准窗口、Hierarchy、Project Browser等控件，未改变用户编辑内容，保留该GUI供查看。该临时工程不是产品场景。

最终复核Ruling：真机输入／性能、黑石及课程属于P03以后，发布变体完整许可审计留P15，不扩大本批；当前宿主知识MCP重新加载不冒称通过，已通过直接stdio查询。普通跨提交diff --check会提示原始Windows Wrapper CRLF、上游许可与模板尾部空行；原文保留，不能无条件声称该完整命令零提示。原生代码未因文档修正改变，已通过的构建结果继续适用。

最终验收补记：同一哈希APK执行stop成功，停止后pidof输出0字节，再launch成功、PID6388；crash缓冲区为空，标准截图重新采集到app/build/reports/bootstrap-emulator.png。再次核对APK哈希仍为c8e486f1b4ea4cd4c02ab7f687a63be87641fcf1555506482bff31af7adde902。最终doctor为PARTIAL、无error，插件context和项目context警告同属七文档约束的已知取舍，性能依赖另按需准备；独立复核指出的README旧状态及notices未来时已修正。


## 2026-11-10：七文档精简与本轮整合授权

按用户指定顺序先精简根目录七文档，再本地提交、将所有分支合入main、推送全部仓库分支。规则集中于AGENTS，plan第2节只留状态／P03待办／外部阻碍，已完成准备细节归原T项；历史仍保留各次版本、操作、失败、恢复与证据。顺带修正design末尾旧“工程未入库”及A00未完成数：目前仅T02未关闭（原汇总误写2）。

校验：49个T项ID／勾选及任务步骤状态不变；design和technology_stack的表格、围栏公式原样保留；七文档全部外部来源链接与行内代码事实可追溯，本地链接有效，仅移除plan第2节旧2.1／2.2／2.3子标题。压缩前223,680字节，记录本条前213,174字节；plan第2节由3,015降至928字节（约减69%）。只改七文档，未改应用源码／许可资源，不重跑无关应用测试。

用户本轮明确授权一次all-branch merge及一次all-branch push；待文档提交后列明并各执行一条命令，原分支保留、不强推或删除。最终同步结果以命令回执及远端引用核对为准，不预记成功。

文档压缩提交为 `6453d85`。随后在main执行本轮唯一 `git merge --ff-only phase/p02-toolchain`，从21d697c快进至6453d85；合并前独立头检查证明其已累计全部其他本地／远端分支，合并后 `git branch --no-merged main`、`git branch -r --no-merged main`、`git log --all --not main --oneline` 均空。未删除或重写分支；仅补本条及plan当前main状态。

本轮唯一推送命令为 `git -c http.proxy=http://127.0.0.1:7897 push --atomic --set-upstream origin --all`，同步全部7个本地分支（无tag待推），代理仅作用此命令。推送后只读核对全部远端引用与私有性；实际结果在对话回执报告，不为追加上传日志再消耗另一条push。


## 2026-11-10：P03-T01／T02／T03原生能力验证

### 范围、分支与实施

用户授权开发整个P03。起点main=43e8bbb、工作区干净；首次创建唯一`phase/p03-native-proof`，未新建修订分支、merge或push。只实现原生可行性实验台；保留既有P04／P05准备，不实现投影／PCA、课程、存档或P10最终美术。A00复核：T01／T03已关闭，T02外部参与条件仍等待；不阻断P03。全部七份根目录文档同步，没有新增根目录指南或草图目录。

使用executing-plans及PICO场景／运行技能。项目规则优先：不建立`.superpowers/`工作目录、不另写计划；临时ledger、失败日志与审查数据在`$TMPDIR/dt-p03-*`。按固定P03分支直接在当前工作目录实施。环境doctor的沙箱检查因Editor状态锁EPERM不完整，本机通道重新检查为PARTIAL且errors为空：CLI0.6.1、插件0.6.1、SDK6.1.9、知识6.1、Editor6.1.9、Emulator6.1.0；保留性能依赖和七文档context警告，未升级或安装额外工具。

知识MCP已在本会话直接查询；随后阅读真实6.1 mesh／material／model／dynamic-lighting／SpatialView／gesture／WindowContainer文档。对Gesture说明和样例的命名差异核对安装AAR的公开签名，没有根据编译报错猜SDK符号。Scene Builder托管Workflow入口先拒绝文档所述契约，后返回Unsupported Editor Workflow input contract；裁定采用已证实SDK和本机Wrapper构建，不伪造托管成功。Editor readiness临时项目位于`$TMPDIR/dt-p03-workflow-editor`；结束调用stop_editor，实际回执stopped=true、发现的pid21779已停止。临时项目不是产品资源。

### 原生场景与操作

新增`SceneHost`／`SceneObjects`及`PrototypeState`／`PrototypeController`，`HomeStage`改为场景入口；Main DSL增加两个原生Planar WindowContainer。非有界Stage中的观察根与平面子节点分离，所有实体使用米和SDK坐标；Double角度仅在渲染适配时转Float。观察旋转点云和平面，不改变平面参数或固定样本。32／64／128为确定性格点前缀，预分配128实例，共享球网格、点材质和碰撞球；切换只改enabled，不宣称测得独立分配32／64／128的成本。

黑石为PBR盒体与底座，单暖色点光源、原创暖线；不引入外部模型、图片或声音。最初全暗背景下主体接近黑，实际截图不能满足轮廓门槛，补低亮度emissive底色后最终截图中主体和边界可辨。Unlit数据、透明双面平面和边框用于检查遮挡与方向；深度测试保留、透明面不写深度。无空气可见光束或体积光，不扩展课程以掩盖未确认视觉能力。

基础通路包含原生按钮点选、Slider实际拖动、5°步进、独立观察与平面重置、两个可分别开关的原生窗口。共享Controller在应用DSL创建；窗口关闭／重开不重建实验状态，但进程退出恢复初始值，不冒称学习存档。减少动态两档在本版本均无自动动画与镜头移动，没有虚构动画降级验证。增强Spatial Tap／Drag接入碰撞与交互组件，直接3D操作／真实手柄和手势仍未实测，未作为核心唯一入口。

### ANR定位与修复

首个版本真实出现ANR：21:34:22等待LaunchActivity FocusEvent超过5001ms；`/data/anr/anr_2026-11-10-21-34-22-696`主线程栈落在`ModelEntity`构造及SceneObjects点循环。原始栈保存`dt-p03-anr-trace.txt`，不是仅凭截图猜原因。改为主线程每4点暂停16ms、分批创建；网格和材质继续复用，不将Entity操作移到SDK禁止的后台线程。后续启动日志及画面对应新构建。

旧系统ANR提示曾跨应用重装残留，lastanr时间仍是21:34；本轮通过同一模拟器普通重启恢复验收基线，未wipe-data、卸载应用或改系统设置。重启后的最终APK与正常重启复验未产生新ANR，crash缓冲区对最终进程为空。不能以重启本身代替源码修复。保留SDK／模拟器的BoostFramework缺少高通类、渲染IPC等警告，不将这些平台日志误报为应用Fatal，也不声称所有底层警告已修复。

### 自动化与实测证据

先为P03角度／状态写期望测试，最小未实现版本5项中4项按预期失败；实现后5/5通过，覆盖观察不改实验、有限／非法输入、角度界限、独立重置及点数配置。最终执行`./gradlew :app:testDebugUnitTest :app:assembleDebug :app:lintDebug`成功；lint 0 error／14 warning，保留兼容版本／模板主题等警告。没有建立空core模块或冒称P04测试通过。Junit4.13.2及Hamcrest1.3仅testImplementation，运行时版本不变。

普通FOV点击不适用于空间容器，本轮未用其返回码验收；GUI接管也不能绑定qemu应用。试验用原生Accessibility ACTION_CLICK返回true却不改变64点状态，测试明确失败，临时测试APK探针源码已移除，不留生产测试钩子。随后发现并读取镜像`input`的真实帮助，实证`tap/swipe ... --layerid ID`能定向到原生面板；按uiautomator返回的当时局部bounds和layer-id输入后，真实state与applied日志变为64。该特定镜像能力不是通用空间射线／手势模拟。

正式验证脚本`tools/verify_p03.py`每次重新读取控件节点再执行定向输入，检查实际文本变化，输出JSON、PNG和meminfo。最终APK完整运行有16项文本状态检查、实际Slider由0°拖到29°、说明和控制窗口分别开关／重开、减少动态开关及恢复初始状态，result=PASS。观察配套日志为`view=15.0,0.0 plane=5.0,0.0`，重置观察后view=0而plane仍5，之后重置平面为0；对应`p03-observe.png`，不只靠平面文本不变推定观察生效。独立窗口截图文字清楚；未声称脚本完整证明两个同时存在窗口的隔离性。

最终证据目录为`app/build/reports/p03-final/`，包括32／64／128、observe、info、controls、final实际2160×2158 PNG及验证JSON。镜像明确拒绝`--spatial`，采用标准合成截图，不称其为空间FOV API已通过。布局与暗部已按最终截图实际核对；截图不证明佩戴舒适、立体透明排序在真机的效果或GPU帧率。

同一最终进程6056的PSS单次观察：32点129445KB、64点127274KB、128点127306KB；128实例始终已分配，读数包含GC、窗口／缓存等影响，不能推导点数越多内存越低。128点分批populate约2225.681ms（包含主动等待），64／128启用应用状态耗时约3.252／5.831ms，其余角度更新多数在0.2–1.5ms。场景Update为30回调一组，32／64／128实际组均值区间16.351–17.779／16.648–18.870／16.123–25.015ms；采样条件包括静态、操作和窗口变化，长度不同，不能作为受控GPU性能对比或真机帧率结论。初次ANR模态期回调降到约1000ms，已纠正最初frameSample命名为sceneTick。

最终调试APK SHA-256：`6de0bcd6efc2d69b2c1a858cf91046be3195480da6cdbae30f2d04c95d5d8b80`。原始本机日志包括dt-p03-final-build.log、dt-p03-final-verification.log、dt-p03-final-runtime.log、dt-p03-final-crash.log、dt-p03-final-anr.log；构建与截图产物均不提交。仅P03验收勾选，后续P04正式实现仍未开始；旧P04分支缺累计原生成果，复用前先审差异并就同步命令另获授权。

### 独立复核与裁定

按executing-plans要求使用一次只读独立审查（gpt-6-astra）：未发现已证实的Critical／Important；新材质最终截图消除了黑石低对比疑点。审查指出Slider检查若状态文本缺失可能假阳性，本轮补为必须解析到合法非零角度，并用最终29°原始记录和3组缺失／未变化负例核对。窗口同名控件匹配的自动化范围有限，保留该限制；未把直接3D手势、GPU、快速进出压力测试或真机改为通过。placement源检查通过，唯一启发式提示来自`points.contains(entity)`，是实体集合成员判定，不是空间包含约束，不需为消除误报改代码。

本轮一条日志读取曾因自动审批服务额度未能完成审核而未执行，并非安全性否决；用户再次要求继续后重新申请并成功执行，未绕过审批。所有Git元数据写入走获准本机通道；本轮仅本地提交，未使用此前已耗尽的merge／push授权。

最终正常停止／重启复验：卸载本轮临时`com.lcy.spatiallearning.test`测试包，app stop后pidof退出1且没有PID，再launch成功、PID8166；等待后采集`p03-final/p03-restarted.png`，最终进程crash缓冲区为空，lastanr仍为本次开机后无ANR。保留应用与模拟器供用户查看。七文档校验通过、49个T项ID与顺序不变，仅P03-T01／T02／T03改为完成；`git diff --check`通过。无额外根目录文档、没有生成图片充当场景或修改上游许可；新增tools的Python缓存忽略，缓存不提交。

Git结果：P03源码、测试与七文档已在`phase/p03-native-proof`本地提交`70a421b`（feat: complete P03 native scene and control proof）；本补记仅记录该实际回执，不改变已验收代码或APK。未merge／push，固定分支保留。


## 2026-11-10：P04-T01／T02／T03数学与练习判定基础

### 授权、范围与分支

用户要求开发整个P04。起点`phase/p03-native-proof`=1774387、工作区干净；既有P04分支停在128f2d0准备稿，没有Gradle／原生工程。先审40文件差异和祖先关系，证明可以快进；说明目标和作用后，用户单独授权一次`git merge --ff-only phase/p03-native-proof`。切换到原`phase/p04-math`，只执行这一条merge并成功快进128f2d0→1774387，授权耗尽；未另开修订分支、重置引用、cherry-pick、push或merge回main。A00复核T01／T03关闭，T02外部参与条件不阻断本次；没有新增独立A项。

沿executing-plans逐T项实现并进行一次独立全分支审查。遵守七文档／固定工作目录，临时ledger和日志放`$TMPDIR/dt-p04-*`，没有新计划目录、worktree或根目录报告。只实现数学／规则底座，P03界面保持原状；P05内容／状态／存储、P07／P08专题可视化未执行。没有调用PICO运行工具、安装新工具、启动模拟器验收或用新构建覆盖旧原生测试结论。

### 模块与数学实现

新增`core`纯Kotlin/JVM模块，复用Kotlin2.1.20、JDK21并输出JVM11字节码，app增加自有项目依赖。生产模块只依赖原有Kotlin标准库，不依赖Android、Compose／PICO或外部数值库。测试复用JUnit4.13.2。核心入口与错误约定集中于technology_stack第6节，以下只记方法和验证。

T01：实现Vec2／Vec3／PlaneBasis、稳定基归一化、1e−8内微小正交漂移修正、中心化总体协方差和投影／重构／残差／指标。均值以锚点差和补偿和累计；在平方前按sqrt(N)缩放，让可表示的平均方差不因单点平方先溢出而失败。MSE由实际中心化残差计算，不用总方差减保留方差。任意缩放基可归一化，斜基／平行／零向量不悄悄修为正确；完全常量包括正负零给ratio=null。所有聚合入口检查非有限输入、空数据和数值范围，失败不产出可评分结果。

T02：原创3×3对称最大非对角元Jacobi求解，归一化矩阵、hypot旋转参数、64次上限和1e−14收敛阈值。特征值／方向共同降序，区分轴重根与截止处主平面不唯一；零方差无主平面，非零退化给代表平面但明确非唯一。主平面比较使用子空间／目标值，不比较向量符号。参考Anderson平面旋转数学资料，未复制文献代码或引入算法库，来源链接在技术文档。

独立路径使用用户本机既有`~/.codex/skill-envs/core/bin/python`与NumPy2.5.3，未安装依赖。`tools/generate_math_reference.py`以PCG64种子20261110生成36组原创样本，含旋转、平移、1／1e−6／1e6尺度；按q.T@q/N和NumPy的LAPACK eigh计算协方差、谱及主子空间投影矩阵，输出TSV。Kotlin测试逐组比较矩阵、谱、Cv−λv残差、正交性、子空间及最优投影目标；手算diag(9,4,1)、重复谱、秩一／秩二、各向同性与零方差另验。参考文件SHA-256为`96becaa0b5b90528b3c88dc85c70f94eafc1baa49a4b227fb96c9f6d512055ee`，不以待测求解器生成自身期望。

T03：实现显式lift、严格`映射高度>=height`的classify以及Circle／WholePlane／None等值集合；amount=0不除零，半径和映射高度用必要缩放避免中间上溢。边界指等值集合，不把amount>0／height=0的原点等值集合误说成只有原点为正类。5780组网格点／参数／阈值组合比较原公式、映射后高度与分类，另验边界内外、同心圆、负阈值、非有限和不可表示结果。练习结果区分Correct／TryAgain／InvalidInput／NotApplicable；投影默认相对目标损失0.02，计算容差1e−10另设，零方差不自动判对。

### RED→GREEN与独立审查修复

T01的11项契约测试在未实现入口全部失败后实现并通过；T02新增8项测试失败、其后19项全通过；T03新增14项失败、其后33项全通过。随后补正负零、各向同性／秩二和数值范围回归；正负零及非零残差／比例下溢确实先失败再修正。没有把缺文件或占位算术测试当成数学验收。

一次只读独立审查（gpt-6-astra）用本机JDK21及现有编译产物复现两个Important：四点(±1e−160,±1e150,0)中可表示的1e−320协方差在除最大项时抹零，错误得到小特征值0；四点(±1e−160,0,0)配基((1,0,5e−164),Y)残差约±Double.MIN_VALUE，在除sqrt(4)时先抹零，错误返回MSE=0。对fitPca／assessment及残差路径新增3个回归，实测39项中3项失败，然后在对应缩放点检查非零→零、返回NUMERICAL_RANGE；整套通过。没有只在最终值有限或最大特征值非零处检查，也没有通过放宽评分阈值掩盖问题。

审查另指出Minor：Kotlin只读List可被Java List.set或强转改写。裁定属于本次结果边界可即时解决的一致性问题，成本是小规模结果的线性复制；为各数学工厂输出做防御复制和不可修改包装。先实测两个所有权测试失败，再修正投影列表、PCA谱／方向及lift输出，最终全套绿色；调用者不得通过改写计算结果影响后续评分。其余合理边界按审查保留：有限精度不保证任意动态范围，不引入任意精度库；显式范围错误不算正常教学数据失败；课程、存档及真机不属于P04。不重复派发审查，以覆盖缺陷的回归及全套通过作为修复依据。

### 最终验证与依赖

最终执行`./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:lintDebug`成功（日志`dt-p04-final-check.log`）：core 41项（Projection14、PCA10、FeatureMapping8、Assessment7、ResultOwnership2）及既有app5项全部通过，零跳过／失败／error；core包含36组独立参考，不能误称成36个JUnit测试。lint 0 error／15 warning，主要是固定配套版本／target、启动主题、已有备份／未用启动字符串及依赖目录建议，未为清告警升级工具链。报告在`core/build/reports/tests/test/`、`app/build/reports/`，不提交构建日志。最终debug APK SHA-256为`69a8343fac063cd979b72ddcda12654f03cb9339851f2e1a84692e8b50e5f16e`；仅构建集成通过，未安装／启动该APK，不沿用P03旧APK哈希证明新运行。

临时Gradle只读审计任务解析debugRuntimeClasspath与releaseRuntimeClasspath，按ModuleComponentIdentifier排除自有core，重新对比外部artifact坐标和SHA-256：各94项，与包内dependencies.json逐项一致，无新增／缺失／哈希变化；结果`dt-p04-runtime-audit.json`。core是项目原创MIT，NumPy仅开发参考工具，本机发行包复合License-Expression已据实际METADATA登记notices；Python、文献与NumPy源码不进入APK。没有修改既有第三方许可原文。

完成后plan只勾P04-T01～T03及对应步骤，编号保留，下一批转P05；七文档分别维护实际职责，不复制完整运行日志。AGENTS新增分步检查下溢与计算结果所有权经验。没有对新原生画面、美术、课程或真机作完成声明；用户前一轮对视觉质量的要求保持，P06～P08逐步改善和P10美术打磨继续按计划进行。

最终文档／Git核对：根目录仍为七份长期Markdown，本地文件链接有效，49个T项编号／顺序不变，仅P04-T01／T02／T03及其步骤转为完成；`git diff --check`通过。P04代码、测试与文档已在原固定分支本地提交`4f98fac`（feat: complete P04 math and assessment core），本补记记录实际回执；没有push或合回main，既有P03分支保持不动。

## 2026-11-11：P05内容、学习状态与本地存档

### 范围与分支

用户明确要求开发整个P05。先复核P／A系列：A00-T02仍等待线下／费用决定，不阻断；P14真机未落实。P05旧固定分支缺P03／P04工程，确认01d3003为f540f0e祖先、差异均为累计已验收成果；用户单独授权后，只执行一次`git merge --ff-only phase/p04-math`，在phase/p05-learning-state上成功快进至f540f0e，授权已耗尽。没有push、远端写入、合并main或创建修订分支。

按plan调用executing-plans，自己完成实现；七文档与既有固定分支优先，临时ledger／RED→GREEN日志置于$TMPDIR/dt-p05-*。P05仅交付内容、状态、存储和应用加载／异常提示，不提前做P06大厅或P07／P08课程场景；最后进行一次只读独立全分支审查。

### T01内容与T02状态

3份schemaVersion=1原创JSON，投影10步（8主线＋2可选）、映射7步（6主线＋1可选）、6组确定性数据、9题、2档案；DISTANCE为不可用空占位。ContentRepository一次性加载并严格验证ID、引用、字段类型、有限维度／范围和题型语义；坏资源给路径错误，不返回半加载目录。保留准备稿稳定标识，包括projection.reconstruction。固定预测题核对core.classify与答案一致。

LearningReducer独立于PICO，消费core数学；按Check才产生答题反馈。允许任一步进入、跨专题继续、跳过线索，区分独立正确、提示使用、解释查看与解释后正确；ResetExperiment只复位当前参数，ClearAll清全部。Observe不改变参数／revision；视图以后统一消费Application拥有的LearningService。重新核对脚本发现重叠题不能仅验证预指定点对的原因，补齐SelectSamples与全部4对数学检查；重试清本次选择，点对索引随存档保存。映射迁移数据采用半径0.5／1.5，旧h=4确实失败、新h=1成功，避免“照搬旧高度”也能过题的矛盾。

T01原8项RED失败于NotImplemented后通过；T02原9项RED后通过；新增非法可选labels、固定题错误答案两项真实RED后修复；新增点对／迁移两项RED后补齐，点对往返存档真实RED后补齐。完整内容／状态／codec边界详见测试源码，原始日志不入Git。

### T03事务、恢复与应用接入

选平台AtomicFile而非早期候选DataStore：一份带版本JSON、应用唯一Repository＋Mutex串行事务；AtomicFile本身不负责并发锁，write后回读核对才确认。LearningService串行动作、写入成功才发布StateFlow；保存失败保留先前状态并产生可见saveError，NonCancellable覆盖提交到发布的间隙。加载首次／正常／恢复异常／未知版本／I/O失败有不同结果。Application在IO协程加载内容和服务，P03面板显示就绪／异常，不把验证台角度冒称课程存档。

schema2只保存必要步骤、参数、选择、帮助／答题记录、线索和设置，不保存路由／观察／反馈；重开领域状态回中枢、Continue恢复参数与稳定默认观察，真实大厅交互留P06。规定并测试未发布schema1旧格式迁移，不虚构旧版发布史。未知版本每次写前检查，拒绝覆盖；损坏／可恢复异常在开始改写前留一份最新.recovery原件、附notice，load不立即改写原档。超过1MiB／I/O失败阻止操作并保留原件。陈旧／冲突revision拒绝，正常更新无无限历史。

Codec5项、Repository6项、Service3项均先RED再GREEN；覆盖并发、写失败、未来文件、越界恢复、损坏字节、旧格式和已确认状态。42项app测试含原P03的5项，core仍41项，全83项通过；`:app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug`成功。当前lint无error，原模板兼容／主题等警告保留，不为通过测试升级SDK。

### 模拟器实测与依赖

环境沿用本机CLI0.6.1、SDK6.1.9、Emulator6.1.0／emulator-5554（Android16 API36），未安装或更新工具。本次只读root doctor卡在其启动的全市场`codex plugin list`，不把空输出当成功；终止仅本次诊断及子进程。复用同一宿主此前P03 doctor PARTIAL／errors=[]及已核验路径／SDK知识6.1，无工具变化；本次adb设备、构建、安装、启动均实际通过，不声称这次完整doctor通过。

P05StorageProbe使用真正Android AtomicFile，仅操作filesDir/p05-storage-probe；不写正式progress.json。最终APK在Wi-Fi关闭时seed→强停（pidof无进程）→正常launch→新进程verify，参数／步骤／设置／线索完整；prepare-interruption留未完成.new→强停→verify-interruption，恢复上次已确认完整版本；abnormal验证坏字节先备份、未来schema99逐字节不变和20并发动作最终磁盘／内存一致。全部PASS，cleanup通过；工具finally恢复原wifi_on=1，测试目录已清理、测试APK已卸载。镜像无phone服务，不将一次svc data失败算作关闭蜂窝成功；覆盖Wi-Fi关闭，本应用合并Manifest无INTERNET权限且allowBackup=false，不推定头显真机通过。

可复现入口tools/verify_p05.py，最终15条实际设备命令与6次PASS记录在忽略的app/build/reports/p05-final/storage.json。原生课程布局、手势／佩戴、真机性能和学习效果均未测，不以本项完成替代P06–P08／P13／P14验收。

新增固定kotlinx-serialization-json1.7.3，协程core1.9.0复用已解析版本；独立物理运行时由94增至95，唯一新增json-jvm的SHA-256为b1e9138499ed8d20375edda3f2b1c95f3103a258eff6af9edc5ea07100f2b29c，POM为Apache-2.0、JAR无额外notice。debug／release其余坐标与哈希未变；Gradle原始列表重复列同一androidx.core AAR，按物理artifact去重计数。许可映射和原创内容来源已更新并随APK打包。

### 独立审查与收尾

本地实现提交3705135。按executing-plans要求，唯一新上下文只读审查覆盖f540f0e..3705135；未发现Critical／Important实现缺陷。指出一个报告聚合状态问题：核心检查后即写passed=true，finally清理／无线恢复失败时JSON可能仍为成功。因JSON是可单独读取的验收记录，将其按重要证据缺陷修正；两项故障注入先实际失败，再将总结果改为checksPassed／cleanupPassed／wifiRestored三者合取，两项通过，无二次审查。审查建议下次修改存储时补充取消／非轴平面覆盖，未发现对应现有缺陷。

审查未评价的三项按原范围保留：P06–P08大厅／课程呈现未交付；头显舒适度、手势及性能留P14；教学效果／时长留试用。没有以这些未测项阻断已独立可验的P05，也没有替它们勾选。原生提示去掉P编号，只显示用户可理解的离线就绪状态。

采用finishing-a-development-branch核对收尾；依项目固定分支／逐条merge与push授权规则保留本地分支，不套用菜单要求发起额外集成，不删分支或工作目录。差异检查、49个T项ID保留、七文档与相对链接、95个运行时artifact坐标／哈希均已核对；详细临时记录不另建根目录报告。

最终复验：41项core＋42项app＋2项报告故障测试全部通过，debug／androidTest构建及lint通过（0error、19warning）；修复后的脚本在最终APK上重新完成6模式PASS，checksPassed／cleanupPassed／wifiRestored均true。APK SHA-256为15f10145ef9804bc40629ab01d3a721fa5e1ac323df3731bef83126f13d3b2f9。最终正常启动原生就绪提示可见，crash缓冲区为空；测试APK移除、Wi-Fi还原。

本次提交收据：3705135为P05实现与初验，8cab86f为审查后的报告误报修复、两项故障测试与正式验收勾选；均仅本地提交在phase/p05-learning-state。当前保留固定分支与工作目录，没有push、merge main、PR、公开发布或安装新工具。后续P06须单独任务授权，必要累计同步仍逐命令获授权。

## 2026-11-11：P06中枢、公共输入与原生窗口

用户授权整个P06。先核对P05已验收累计提交6bdd1f2、工作区干净及P／A系列：A00-T02和P14真机仍是原外部等待，不阻断本项。P06固定分支此前不存在，直接从6bdd1f2首次创建phase/p06-hub-input，无需merge；没有远端写入。沿executing-plans自己完成实现，保留七文档和既有工作目录；临时ledger／测试日志在$TMPDIR/dt-p06-*，未新建根目录设计稿或.superpowers目录。

### 实现范围与状态所有权

正式启动路径由P03实验台改为LearningAccess→HubScene／NativeLearningScene，Main只声明Full Stage与讲解／控制／设置三个WindowContainer。目录仅开放两个实际可进入的主专题，DISTANCE不显示；可继续每专题最近步骤与参数，返回中枢、任意目录跳转、提示／解释、点对选择和检查使用P05状态。P07的二维投影落点、残差、PCA比较和P08边界对照未在本项伪造；P03旧验证代码保留但不读入正式界面。

Application唯一LearningService加唯一InputAdapter，窗口不创建第二个Repository／答案库。队列非阻塞接收类型化意图，连续同控件Set合并、空间Drag增量合并，在检查／重置／导航前收束；Nudge按执行时最新状态增减，设置分字段更新避免双窗口覆盖。InputContext包含lesson／step／generation，切步、重置、停止调整后旧输入被拒绝，换步回观察模式；观察不改变数学参数或存档revision。保存失败维持旧状态并显示重试说明，后续队列仍可用。

ExperimentPresenter纯Kotlin生成原生数据快照；投影以均值中心化、按固定原始数据范围显示，平面方向改变不缩放数据。Euler法向适配依据公开SDK extrinsic ZXY角度约定；映射第三特征沿世界竖直，(x,y,z)→(x,z,−y)，固定0.13m尺度。NativeLearningScene在initial只建立一份owner和8点池，复用网格／材质／碰撞形状，切步设enabled／位姿／材质槽，观察在父节点、实验平面在子节点；组合释放销毁owner，无重复场景订阅。点选／拖动增强走同一输入意图；原生手势与真实头显仍未验收，按钮／预置／步进／滑块覆盖基础通路。

### RED→GREEN与原生验收中的修正

最初10项Presenter／InputAdapter契约测试确实失败于NotImplemented，随后通过。样本选择／两种拖动新增1项失败后接入；两个独立设置字段新增1项失败后修正；高频Drag合并／换步观察模式新增1项失败后修正。另检查停止后可重新输入、非法有限值与上下限、非轴平面保存后重开等真实边界。原core41项＋app57项通过，完整debug构建与lint通过；P03原5项仍保留，不将它们冒称P06验证。

原生基线导出中无“从这里开始”；接入后实际中枢、两专题与独立窗口出现。安装后一次launch未创建进程，系统日志明确current Full Space不允许fullscreen启动，exit-info仅PACKAGE UPDATED、无新应用崩溃；后续普通启动成功，不把首次失败藏掉或称构建即运行通过。

WindowContainer的顶部关闭按钮实测未触发监听，移出系统标题命中区域，改为明确id/tag关闭后实际通过。控制窗口内容较长，检查反馈曾落在滚动区域外；将标题／关闭／存储提示／答题反馈固定在上部、正文滚动后检查反馈可见。声音／减少动态原生Switch导出为checkable的View，组件内部覆盖传入modifier语义；外层clearAndSetSemantics补名称／状态／可访问动作，保留原生Switch的指针／hover／触感，再以实际节点确认两个开关名称与checked值。没有用自绘控件替换原生组件或制造另一份设置状态。

设备脚本只允许开发模拟器，先停止并逐项备份原progress及其原子／异常备份，测试在finally逐字节恢复原件与Wi-Fi，恢复状态纳入总结果。自查发现“文件存在但备份读失败”可能被误当不存在，两个故障测试分别以非零读取／畸形base64先失败后修正；备份无法验证时在任何清理／改写前退出，不能删除原档。P05报告失败回归一并保持通过。

### 工具与证据边界

限定claude-code宿主范围的doctor返回PARTIAL、errors=[]，CLI0.6.1 public、SDK6.1.9、知识6.1、Emulator6.1.0、Editor6.1.9；该宿主范围插件not-installed不等于当前Codex已加载插件缺失，未修复／升级工具。匹配知识MCP检索后读取公开的SpatialNavigator、ModelComponent.MaterialArray、EulerAngles和窗口文档，再使用现有本机Wrapper；托管Codegen网关仍拒绝Unsupported Editor Workflow input contract，插件所称verify_spatial_ui_design.py文件不存在。本项采用实际SDK文档、编译、原生设备行为与图像证据，未虚构托管校验成功，不擅自安装替代工具或扩大架构迁移。

镜像UIAutomator有时只导出当前窗口且漏layer-id；按实际局部根尺寸匹配dumpsys window windows中唯一可见应用窗口layerId后操作，歧义即失败，不用FOV坐标猜测。每次删除旧XML再导出，避免把未刷新的层次当当前UI；SurfaceFlinger列表被系统拒绝后未提权。输入失败必须结合实际ui-action／状态变化核对，不能据tap返回成功验收。原始screencap帮助不支持spatial／layer参数，常规场景截图有效；窗口首帧可能尚未绘出，使用后续实际稳定截图观察其原生渲染，不伪造独立图层截图。

运行时审计：debug／release各95个唯一物理artifact的坐标／SHA-256与包内dependencies.json逐项一致。未新增第三方运行时、资源、图标、字体或音频；窗口代码与程序化几何为项目原创，原文许可未改动。

### 独立审查修正

实现本地提交69cb4a7后进行唯一新上下文只读全分支审查。审查者确认已完成变更源代码／测试／计划范围的静态检查，未发现Critical，并发来两个Important：存档Blocked时连退出也被禁用；设备验收原件只在Python内存，恢复时又过早删除／逐个移除本地副本，传输失败或进程中断时缺少完整可恢复备份。审查随后因工具使用额度中止，未返回最后汇总判定；不写成完整“审查通过”，不要求用户购买额度，也不再派第二次审查。

两项在同一修复批处理：ExitPrompt的4项测试先RED后GREEN，受保护原件可在无待提交操作时无写入离开，保存失败时提示未确认而非声称全部保存；退出确认替换当前中枢内容，避免按钮堆到滚动区外。ProgressBackup的3项测试先RED后GREEN：删除任何设备文件前先fsync保存完整原始字节、SHA-256和不存在文件清单，恢复前验证整套原件，第二次传输失败／备份损坏时仍保留完整磁盘副本，未验证成功不清除备份。验收输出记录backupPath与各恢复状态，完整备份作为忽略的本机构建产物保留。

审查另提出SpatialView初始构建与update／释放顺序疑点，但未据公开资料证实旧代码的实际触发顺序或崩溃。因此不伪报已复现SDK缺陷，采用ScenePublication协议消除顺序依赖：3项回归先RED后GREEN，初始闭包不覆盖较新更新，点池完成后才应用最新帧，释放后拒绝发布；分批创建在让出前后检查存活，不再向已销毁owner添加对象。P07／P08完整专题视觉与P14真机仍保持未完成。

完整原生脚本已验证至点对／边界检查、两设置独立保存及取消清空；一轮在强停后立刻launch遇到镜像Full Space租约未释放，报告为false且原件／无线均恢复。新增有界启动等待：仅当实测系统日志明确同一Full Space拒绝且crash缓冲区为空时才记录后重试，其他启动失败立即报告，不用重试掩盖应用崩溃。最终正常启动／恢复也纳入总验收状态。

完整原生回归后发现同一长列表的检查按钮在惯性滚动／固定标题视口下不易稳定命中，保留失败记录，不用重试答案伪造通过。按P06“只呈当前需的信息”将控制窗口改为官方SegmentControl的观察／参数／自检三组；选择仅为本地界面状态，数值／选择／答案继续来自唯一服务，切组只提交已有Mode意图。核对本机匹配版本spatial-ui_segmentcontrol公开参数后实现，没有猜API或另建渲染答案。构建、原105项JVM测试和7项工具保护测试保持通过；最终原生回归按新分组执行。

整体验收在app/build/reports/p06-final/verification.json返回case=full、passed=true，checksPassed／progressRestored／wifiRestored／appRestored均true；确认schema99原字节未变，crash缓冲区为空，完整原件清单的restored=true。该轮APK SHA-256为2eb11a19659c6473ea63d64822503574ad92b5df24f5424c1fc3942fe2563491。实际覆盖两个入口／续学／目录跳转、独立窗口关闭与上下文清理、观察不落盘、平面步进／滑块、实验与观察重置、点对与边界检查、两项设置保存、强停恢复、取消／确认清空、退出取消／确认及受保护存档退出。未把原生手势、两窗口同时交互或头显性能算入通过。

复看实际截图发现新SegmentItem默认文字为黑色，与暗色表面对比不足；显式使用同一PicoTheme浅色前景，复构建／lint通过。新增可选--layout-only补验仅切换三组原生控件并截图，复用同一完整备份／恢复流程。首次补验脚本把“平面偏航”与带实时数值的实际标签作全等匹配而失败，原存档／Wi-Fi／正常启动均已恢复，失败记录保留；改用已有expect的包含匹配，不重试答案或隐藏产品错误。浅色标签的实际observe.png已观察到清晰可辨，其他分组按修正脚本继续补验。

### 正式验收与本地收尾

最终对比度修正版APK SHA-256为bd2a5cec3e6981b791b5ef9c5540794da9fd6d35ad978f965beccc4c64dc7a78；最后产品变更仅为分段标签主题前景。app/build/reports/p06-layout-final/verification.json为case=layout、passed=true，四个检查／恢复标志均true，三组实际截图均已查看，标签可辨、切组内容正确。保留完整流程与补验各自结果，不把前一APK整体验证冒记为后一APK重新跑过全流程。未知版本无写入退出已由完整流程及独立protected-exit补验实际通过，最终颜色修正未改该逻辑。恢复后的正常启动回中枢，原六种进度文件的存在／字节状态全部一致；完整备份与清单仍保留在忽略的本机构建目录。

累计41项core＋64项app共105项JVM与7项Python保护测试通过；debug／androidTest构建通过，最后颜色变更的debug构建与lint再次通过。lint为0error、21warning、1hint；其中Panel／Action两项可选Modifier约定为本项新增，其他主要为固定版本／模板／备份／未用字符串提示，未称零警告。没有增加或更新依赖，95个物理运行时坐标／哈希与许可清单一致。CLI提示0.7.0可用但本次仍固定0.6.1，未因提示执行升级。

plan勾选P06-T01～T03，仅表示公共工作区与模拟器范围完成；下一批改为P07-T01～T03，用户另行指定后实施。保留同一phase/p06-hub-input及工作目录；没有push、merge、PR、上传或公开发布。独立审查最后汇总未取得、托管网关／缺失校验脚本、完整专题／最终美术与真机边界均如上保留，不因本地提交改写为通过。

本次提交收据：69cb4a7为P06中枢／统一输入／原生窗口实现；9c1ba68为同一固定分支上的审查修复、分组与对比度修正、持久备份保护及正式验收勾选。后续收据仅补记录，不改变已验收APK；两者均为本地提交，未合并main或上传。

## 2026-11-11：P07投影与PCA主专题（实施中）

用户授权整个P07。工作区从P06验收提交c272b52开始干净，P07固定分支此前不存在，首次创建phase/p07-projection；没有merge、push或其他远端写入。复核P／A：A00-T02线下形式／费用与P14免费真机仍为外部等待，不阻断本项。沿executing-plans在既有工作目录自行实现，临时ledger／日志在$TMPDIR/dt-p07-*，不另建根目录设计包或.superpowers目录。

### 领域与原生呈现

ProjectionPresenter直接消费P04的project／fitPca，输出原始／中心化／二维坐标／重构／残差和显示快照；Double计算，到SDK适配时才转Float。原始与重构共用经过均值的同一实验变换；二维记录在独立的原生实体板内展示Bᵀq，并非将二维坐标当成世界重构位置。尺度只按原始数据固定范围确定，不在换平面或PCA预览时重新拟合。重合按数据坐标的数值容差分组，样本仍完整保留；原始实心点、空心重构方框、当前查看点的残差连线及计数／文字共同解释，不只靠颜色。

沿用Full Stage、唯一LearningService／InputAdapter与P06三个窗口；新增用户主动打开的投影数据WindowContainer，固定id/tag，切步／专题时关闭旧上下文。样本检查和PCA预览使用同一LearningState的临时ProjectionInspection，不另存数学参数；保存快照明确清除临时观察／检查／预览。PCA参考切换真实显示结果，保留手动参数，预览时禁用检查且领域层再次保护；调手动参数自动回手动结果。零方差没有有意义的PCA平面；主轴不唯一和主平面不唯一分别说明，不要求相同向量符号。

算法参考会揭示答案，不能在之后误记成独立作答。新增边界测试先失败于没有帮助记录，再复用既有explanationViewed记录参考使用，不增加存档字段或版本；用户点击前明确提示此规则。手动参数不被参考覆盖，但相应帮助记录须获存储确认。返回手动结果本身不增加保存；零方差不伪造可查看的参考。

ProjectionAssessment按课程的最小保留比例／最大相对重构误差判题，操作阈值与1e-10数值余量分开；区分精确／最优正确、容差内近似可接受、尚需调整及不适用。近似达标可记正确，但保留提示／解释来源。汇总仅看四道主线题，浏览、看解释和可选题不替代正确作答，不称掌握认证。未新增分类反例、KNN、P08边界表现或P09解谜。

### 测试与运行调查

8项呈现契约、7项检查／预览状态、4项PCA适配（含P04全部36组独立参考）先实际失败再实现；另有统一输入、近似判定接入、参考帮助与两项焦点隔离的先失败后修正。6项core目标判定及3项主线完成来源测试先RED再GREEN。坐标／非轴平面、固定尺度、真实连线端点、等价基、零方差／非唯一、旧输入拒绝和观察不落盘均有对应验证；详细命令在本机临时日志，最终累计数量在收尾记录。

匹配BOM6.1.9后查询知识MCP并读取本机6.1公开mesh、AttachmentPanel和TransformComponent／Euler文档，再编译真实API。项目无本地.pico-env.json，不把全局知识状态冒称项目选择器证明；版本事实以Gradle声明和匹配文档路径为准。托管Codegen入口仍返回Unsupported Editor Workflow input contract，未伪造托管通过，不安装／升级工具。复用同宿主未变动的P06 doctor结果；当前device info确认emulator-5554为pico_spaceos_emulator_arm64、Android16／API36，非真机。

首轮真实中枢截图正常，但stock uiautomator只导出最后一个附件根，新增只读标题会与另一个同尺寸标题产生图层匹配歧义。使用Android35本地公开UiAutomation／FLAG_RETRIEVE_INTERACTIVE_WINDOWS读取全部根，测试探针单独target测试APK自身，不重启产品进程。AGP会替换测试Manifest第一个instrumentation，明确同时保留原P05探针和P07自目标探针；首次Kotlin自目标探针因测试APK没有产品Kotlin运行时崩溃，产品PID未变，原日志已留存；改用Java公共API，无新增依赖。Java实测读到5个根及86个节点。

各次未通过的布局脚本均保留false收据与完整备份，原进度／Wi-Fi／普通启动均恢复。调查发现Stage的WMS layerId与dumpsys input内同名窗口Surface id不同；新增逐根匹配及真实输入id测试先RED再GREEN，不用数值加减猜id。即使匹配到观察过的id，镜像input命令也未触发目标按钮，不能据命令成功声称命中；无效layer参数亦未报错，未将旧P06脚本在聚焦窗口的结果扩展成跨附件指针能力。继续用Android公开无障碍动作定位原生可点击祖先，核对实际监听／画面／保存后才可记通过；不直接调用领域服务、伪造答案或声称空间指针／手柄通过。

可访问根在启动后延迟出现，加入30秒有界中枢就绪检查，记录的12～15秒包括测试探针／可访问服务连接，不能称为用户首帧耗时。实际无法读取时报告失败，不隐藏应用崩溃；历史测试探针崩溃先归档到输出再清理本轮crash缓冲，新的异常仍导致失败。完整课程自动化复用P06的磁盘备份／校验／恢复和总状态合取，不复制第二套存档恢复逻辑。

### 2026-11-12续作：真实材质生命周期崩溃

上轮完整验收实际通过点对错误反馈、提示后正确及均值／中心化数据显示；在数据窗口“查看2”后退出到模拟器环境。续作读取保留的crash缓冲和exit-info，确认是产品进程APP CRASH(EXCEPTION)：NativeLearningScene.apply在ModelComponent.MaterialArray.set复用了closed UnlitMaterial，不是测试读取器暂时失效。失败现场、原件清单及false收据均保留，原进度／Wi-Fi／普通启动已恢复。

因高亮从编号较小的点移到后面的点时，循环先解绑旧点再绑定新点，最后一个native材质引用会短暂归零；Kotlin字段本身不持有SDK引用计数。该问题来自P06共用点材质切换，在P07当前授权的原生对照任务内就地修复，不另开修订分支。先扩展原生smoke为查看2→1→8→1并要求坐标更新、已保存数学状态不变，在旧APK复现；知识MCP后读取匹配6.1公开Resource overview／API，确认toGlobal持有及owner销毁后close语义，再修复并复验，不用仿造SDK计数的JVM测试代替真实资源回归。

修复后`p07-material-green/verification.json`的checksPassed／progressRestored／wifiRestored／appRestored均true；真实查看2→1→8→1都更新对应原坐标，保存的数学与答题状态不变，crash缓冲为空。共享材质创建后toGlobal，owner销毁后close，并清理附件引用；原138项JVM、12项工具保护测试和debug／androidTest／lint继续通过。原生整段课程继续单独验收，不把本smoke当作完整课程已通过。

本地实现提交dd9ac2d已保存P07原生对象／数据窗／真实PCA比较／目标判定／来源汇总及验证工具；该提交文档仍标整体验收中。当前修复APK SHA-256为c2f7ab5edf8843bbdd4cd532af2e8d24666e3fbe5294184e344adc8a4dcc7a3e。按executing-plans要求，对c272b52..dd9ac2d发起一次新上下文只读整分支审查；与正在运行的课程验证仅并行读取，不允许审查操作模拟器或修改工程。

### 独立审查与最后一轮验证修正

新上下文只读整分支审查完成：未发现确认的Critical或数学／状态／存档阻断；提出1项Important——关闭动作只确认无障碍接受，没有等待窗口实际消失，而PCA截图仍被控制窗遮挡，不能据此宣称无遮挡空间对照已验收。该项作为验收缺口修复，不先推断SDK窗口关闭有产品缺陷。两个自动化保护测试先RED（缺少关闭后置条件），再实现有界等待：同时需要仍可见的产品中枢／返回锚点、目标原生窗口不再可见；产品消失、窗口仍在均不得通过。14项工具测试GREEN，原生补验单独保留收据。

完整候选课程p07-course-final实际通过四道主线题、错误／提示／解释来源、真实PCA往返、斜向不达标、近似通过和新数据独立正确；到回顾时脚本先expect再reveal，滚动区下方汇总未出现在可访问树，故总收据false。原件／Wi-Fi／普通启动三项均恢复。改为先实际滚动揭示再核对，不改产品答案／数学或忽略缺失，整段课程重新执行后才可最终勾选。

审查保留项均按项目既定验收处理：真机输入／佩戴／性能仍归P14，初学者学习时长与效果归P11，托管Unsupported不改称通过，P08／最终美术／可选分类反例不在本次实现。课程最终结果须由本轮实际收据裁定；窗口关闭根因需实际根与画面补验，无静态猜测结论。上述边界若未补足，代价是不能据P07开发验收推断真机或教学效果。审查没有延期Minor。

窗口补验p07-window-barrier/verification.json实际passed=true，四项检查／恢复标志均true。关闭投影数据、关闭控制（PCA参考与返回手动各一次）、返回中枢后旧上下文均等待可见根消失；pca-reference-unoccluded.png已实际查看，原始／空心重构模型与二维板可见，控制窗没有遮挡。确认需要的是异步关闭结果屏障，未据旧截图猜测SDK产品缺陷。保持同一APK，按修正脚本重跑完整课程；无第二轮审查。

### 正式验收（2026-11-12）

`app/build/reports/p07-accepted-course/verification.json`为case=projection-course、passed=true；checksPassed／progressRestored／wifiRestored／appRestored均true，原六种存档文件不存在状态全部一致，完整磁盘清单restored=true。crash.txt为0字节，未知schema99退出的exactBytesUnchanged／originalUnchanged为true。关闭声音、未收集线索完成四道主线；点对提示后正确、重构解释后正确、保留方差参考后近似达标、迁移曾独立正确，course-progress.json与真实汇总画面均逐项核对。观察不落盘、手动/PCA往返不改参数、零方差不适用、强停续学、映射无投影板残留、再次进入保持专题位置均实际通过。

自动化课程走查506.018秒（约8分26秒），含CLI／探针／等待与截图开销，仅作开发流程记录，不表示初学者达到10–15分钟学习目标。卡点和修正为：多附件读取与输入定位、共享材质归零崩溃、关闭异步结果与淡出、滚动下方汇总应先揭示再检查；失败收据全部保留，未用重试答案或更改数学阈值伪造通过。

最终产品APK仍为c2f7ab5edf8843bbdd4cd532af2e8d24666e3fbe5294184e344adc8a4dcc7a3e。审查修复后的完整JVM套件用--rerun-tasks实跑，47core＋91app无失败／错误／跳过；工具14项通过。构建／lint的实际范围见技术栈，未称零warning。plan勾选P07及T01～T03，下一批仅列P08-T01～T03，尚未实施。

收尾采用finishing-a-development-branch的保留分支路线：用户明确每P固定分支、远端／merge逐条授权，本次只开发P07；保留phase/p07-projection与当前工作目录，不要求额外集成选择，也不执行merge／push／PR／公开上传。代价是成果尚未进入main或远端；无需为普通本地提交重复询问。

最终截图补验`p07-final-layout/verification.json`为passed=true、四项检查／恢复标志均true；同一产品APK，新增截图前等待已观察到的关闭淡出结束。该轮直接跳入第6步，从手动71.43%／MSE4进入真实PCA92.86%／MSE1后关闭控制窗，`pca-reference-unoccluded.png`已实际查看，模型、重构方框、二维记录和来源／指标均清楚，控制／数据／讲解窗口无残留。该补验只强化窗口结果与截图，不将完整课程冒记为另一产品APK；产品哈希未变化。

本地收据：dd9ac2d为P07实现，daa1c2d为独立审查关闭屏障修复、保护测试及正式验收文档。完整课程和最终布局均通过后，卸载仅用于验证的com.lcy.spatiallearning.test，保留产品普通中枢和原进度。所有提交复用phase/p07-projection；没有merge、push、远端创建、PR或公开上传。

卸载测试包后最终只读核对：产品进程仍在，普通中枢实际截图已查看；files下只有profileInstalled，无六种进度文件，与原不存在清单一致；Wi-Fi为原值1，crash为空，包列表只有产品包。main仍为43e8bbb6，未改动。

## 2026-11-12：P08显式特征映射主专题（实施中）

用户授权整个P08。初始工作区干净，固定分支尚不存在，从已验收429afd3首次创建phase/p08-feature-mapping，无merge／push。复核P／A后，A00-T02与P14仍为非阻断外部等待。沿用七文档、既有唯一服务／领域状态与Stage，临时ledger放/private/tmp，不新建草图包或.superpowers目录。现有设计4.2、plan10及P05脚本作为增量设计依据，不另建JSON／HTML设计或第二套存储／ViewModel架构；代价为专项追踪与行为验证。

MCP先检索匹配BOM6.1.9／知识6.1的原生mesh／transform／材质生命周期，再读取本机公开mesh、Resource资料，复用已验证API。托管root入口先返回具体缺字段校验，按反馈补全mode／workspace／goal／acceptanceCriteria／previews后返回Unsupported Editor Workflow input contract；不虚报托管通过，不升级或setup工具。同一宿主工具未改变，复用既有doctor范围；项目无本地选择器配置，不声称其已对齐。

MappingPresenter的5个契约实际RED（NotImplementedError）后GREEN，涵盖连续中间坐标、原始编号／固定尺度、24组t/h分类与计数、退化／超界边界、独立等号探针、迁移与防御快照。core MappingAssessment的5项实际RED后GREEN，严格>=含等号、错分比例、迁移阈值、退化混合标签与非法输入；4项状态测试中临时焦点与导航实际失败再修复，查看不落盘不替代答案，观察隔离与提示来源沿用既有规则。完成汇总3项先NotImplementedError再GREEN，浏览／解释／可选档案不替代四题成功。

原生对象池静态绑定材质，只改位姿／enabled，避免已复现过的最后材质引用归零问题；72段边界与点池分批创建并检查owner存活，切专题不累积。Stage复用既有标题与读数槽位，新增主动打开的映射数据窗口；原空间与三维预测、原标签、当前查看样本与探针来自同一数学快照。首轮完整原生课程正在执行，仍未勾选P08。

当前52项core＋103项app共155项JVM全部通过，15项Python工具保护测试通过；debug／androidTest构建成功，lint为0error、21warning、1hint。未把当前已通过的局部／构建结果作为原生整体验收或真机／学习效果证据。

首轮p08-course在关闭设置时读不到目标根，failure现场仍见设置、crash为空，三项恢复均true。最初按探针连接窗口列表延迟调查，在动作前增加5秒只读获取等待（找不到不执行，保持唯一匹配，不重试动作）。随后p08-course-rerun截图实际出现“维迹没有响应”，普通启动恢复false，原进度与Wi-Fi仍true；没有忽略失败。读取系统lastanr、dropbox与exit-info确认FocusEvent等待5000ms，主线程在MappingObjects构造器的grid addChild；先前单凭读取失效的解释不足。将新增静态几何构造移入suspend populate，网格逐组让出主循环并检查owner存活，回归以真实启动／完整流程为准。旧ANR及系统crash_dump helper日志归档，不冒称应用crash为空就不存在ANR。

启动修复候选APK为a97f9b9d568e3a419434e6ce48c125adee24b4d9dcea9a63b7f73ff80c8dae6d。最后一次失败画面仍为旧13:48:54 ANR系统窗口，lastanr时间未更新；重新安装／force-stop未自动移除该系统对话框。通过实际uiautomator导出的系统包、layer6577和“关闭应用”控件边界操作一次，核对该窗口消失及普通中枢画面，不使用FOV猜测。新增ANR检测保护先RED后GREEN：只比较最新ANR时间及Reason中的产品身份，不把其他应用或历史记录误认为本轮失败；检查末尾与普通启动恢复后都执行比对。

当前debug／release各95个去重后的实际物理依赖坐标／文件／SHA-256均与P07及bundled legal/dependencies.json一致（原解析列表96条含重复物理项），无新增／升级运行时依赖。工具15项通过，155项JVM通过；最终原生整段流程继续执行，P08仍不勾选。

P08实现候选本地提交dff1939，范围429afd3..dff1939。按executing-plans发起一次新上下文只读整分支审查，不分派实现、不操作正在验证的模拟器、不增加第二轮审查。当前原生带ANR保护流程已过中枢、映射优先进入、逐点查看、t=.5／1与对应圆半径；仍不先行宣布完整通过。AGENTS将既有分批规则补充到构造器／静态网格与资源，避免再次只分批点池。

### 独立审查与修复

对429afd3..dff1939的一次只读整分支审查完成，无Critical；确认1项Important：初始化挂起前创建的center／probe／probe3d尚未挂到owner，若此时释放场景，层级销毁不能覆盖；尚未绑定的cube／材质也需要主动close。依据本机公开entity/resource生命周期，修正为轻量节点在首次挂起前归属owner，所有私有mesh／material创建时登记清理，在root销毁后对仍valid资源close。InitializationCleanup的4项协议测试先NotImplementedError RED，再实现LIFO、幂等、已释放后登记立即清理、单项失败不中断其他清理后GREEN；这是纯所有权协议验证，不伪造SDK计数或声称实测内存增长。完整159项JVM与15项工具测试通过，构建／lint继续通过。

审查另把图例范围列Minor，执行者按实际影响提升Important：核心分类目标可能被“映射负类球体旁写负类为方块”误教。明确形状图例适用原空间，并说明原空间十字对应映射亮球探针。按项目AGENTS第5节不为可逆文案写镜像测试，通过实际最终原生画面核对。没有延期Minor，也不再派第二轮审查。真机／学习效果、最终美术音频和可选扩展、托管Unsupported均继续保持原验收边界，不因代码审查改称通过。

首个完整带ANR保护收据p08-anr-guarded-course为passed=true，检查／原件／Wi-Fi／普通启动四项均true，旧13:48:54 ANR未新增，crash为空；自动化走查525.446秒，包含CLI开销，不代表学习时长。直接先学映射、四道主线、等号探针／退化条件、不同半径迁移、提示／解释／独立来源、无声音／无线索、强停续学、P07往返与schema99原件不变均通过。审查后仅清理协议／图例改变，最终产品APK为cad0a9cca142c5c68c633aaaba86e141ee9d10e0707b4c59f1e7f4c5b9cb1aeb，正执行p08-final-course完整复验，未先行勾选。

### 正式验收与本地收尾（2026-11-12）

`app/build/reports/p08-final-course/verification.json`为mapping-course、passed=true，checksPassed／progressRestored／wifiRestored／appRestored均true，crash.txt为空；pre-existing-anr／anr／restored-anr的产品ANR身份未变，没有新增产品ANR。完整原六种存档文件不存在状态全部一致，磁盘清单restored=true；未知schema99退出exactBytesUnchanged=true。最终APK仍为cad0a9cca142c5c68c633aaaba86e141ee9d10e0707b4c59f1e7f4c5b9cb1aeb，实际最终原生图已查看，图例明确原空间，边界／计数／空间高度匹配。

完整走查498.742秒（约8分19秒），含CLI／探针／等待等开销，仅为开发自动化流程，不是学习时长。实际覆盖直接先学映射、声音关闭／无线索、样本8→1查看不写数学状态、t中间值、t/h零／负／等号探针、错误／提示／解释来源、实验与观察重置、新半径阈值迁移、四题完成汇总、强停继续、P07两章往返和受保护存档退出。52core＋107app及15工具测试通过，构建／lint实际范围见技术栈，不宣称无warning或已测原生内存增长。

本地实现dff1939、独立审查修复1a321bb均保留在phase/p08-feature-mapping。按项目固定分支与逐命令集成规则，采用finishing-a-development-branch保留分支收尾，不请求不必要的集成选择，不执行merge／push／PR／公开上传；代价为main／远端尚无P08成果。plan勾选P08及T01～T03，下一批仅列P09-T01／T02，尚未实施；最终美术音频、试用与真机仍各自等待验收。完整验收后卸载仅用于开发的测试APK，保留产品与备份证据。

卸载测试包后最终只读审计：普通中枢截图已实际查看，产品进程仍在；files下只有profileInstalled，无六种进度文件，与原不存在清单一致；Wi-Fi为原值1、crash为空，包列表仅产品包。main仍为43e8bbb6，产品APK哈希未变。
