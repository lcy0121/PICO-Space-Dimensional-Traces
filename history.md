# 开发历史

截至2026-11-18。下表的提交固定各分支整理前的原文。用 `git show 提交:文件名` 可在本地逐字恢复，包括历次压缩前的索引、引用和日志说明。设备报告留在产生它们的开发机。

| 原文基准 | 覆盖记录 |
| --- | --- |
| [P10 · 5b93144](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md) | 七文档最新布局、旁白与设备记录；完整提交 `5b9314422108d567a469c3e1ac20e6f6ea5f3b72` |
| [A00-T06 · 5a2ba3e](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5a2ba3e5fc8d5821db8c3330a021da4dd2384f91/history.md) | 档案回归修复、独立KNN设计及验收条件；完整提交 `5a2ba3e5fc8d5821db8c3330a021da4dd2384f91` |
| [main · 05ec8ac](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/05ec8ace85b7f0d468af43fad984778ad8ff4eb2/history.md) | 同伴负责P10、等待交付的历史决定；完整提交 `05ec8ace85b7f0d468af43fad984778ad8ff4eb2` |

**P10整理前七份原件**（字节／SHA-256）

| 文件 | 字节 | SHA-256 |
| --- | ---: | --- |
| [AGENTS.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/AGENTS.md) | 12491 | `c23dfe8b284b4e175fbe076b0fdad0fac311ef7592819b55d303d2ec373e9068` |
| [README.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/README.md) | 8025 | `18362d431b2b65eb84e7b31ad260f9782dd3513ad84a878af32fbe7f6094feda` |
| [THIRD_PARTY_NOTICES.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/THIRD_PARTY_NOTICES.md) | 14685 | `584ebb8ed50b4e10c9c4fdfe2061a67b40b7d142736e5aaec2621234d917f647` |
| [design.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/design.md) | 23778 | `99d495821ed8f6cae5ec1b651a6bc1c119f3c0a4129be9923497733e6b18cf74` |
| [history.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md) | 47640 | `b93f777bf99342b76fe108ed2755a1ac9e093066006b981d55d747b47bb61627` |
| [plan.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/plan.md) | 47151 | `6786e6aad118d433ea1caf1c62869e7c77fe0b4cd2798a709c48328aac6cbe33` |
| [technology_stack.md](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/technology_stack.md) | 55609 | `007331fe4317d1a0b06d48e34746b754fcb94b95c6d6b578145384f1e4c9392d` |

## 过程与证据索引

| 日期／任务 | 已记录的结果 | 完整原文 |
| --- | --- | --- |
| 此前归档 | 2026-11-09起的原文、SHA及递归索引 | [L5–49](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L5-L49) |
| 11-09至12 · P01–P08 | 立项、赛事与许可、原生闭环、数学与内容、输入、投影和映射 | [L50–69](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L50-L69) |
| 11-14至15 · A00-T04 | CLI 0.7.0与SDK 6.2.8迁移、持久安装与回归 | [L70–79](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L70-L79) |
| 11-15 · P09 | 档案、自由学习、存档和模拟器验收 | [L80–89](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L80-L89) |
| 11-15 · A00-T05 | 定位SDK可见边界、运行时契约、公开动作与动态点池 | [L90–107](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L90-L107) |
| 11-15 · 七文档与分支 | 当时安装包、依赖、审计、整合与远端记录 | [L108–141](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L108-L141) |
| 11-16 · 同伴交接 | 同伴接手P10，AI等候交付 | [L142–146](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/05ec8ace85b7f0d468af43fad984778ad8ff4eb2/history.md#L142-L146) |
| 11-17 · P10首稿 | 首稿模型／图标来源、构建、模拟器加载与遗留问题 | [L142–181](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L142-L181) |
| 11-18 · P10定稿 | 黑金环轨观测站、离线声音、用户定稿及两组模拟器回归 | [L182–193](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L182-L193) |
| 11-18 · A00-T06／KNN | 专题切换同名按钮2→1，只点唯一节点一次；两轮完整档案通过。确认P11后制作独立近邻观测台。 | [L194–202](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5a2ba3e5fc8d5821db8c3330a021da4dd2384f91/history.md#L194-L202) |
| 11-18 · P10面板 | 中枢底行、摘要、数据和六窗正文分页、关键操作固定可见 | [L194–211](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L194-L211) |
| 11-18 · 课程文案 | 核对两专题17步、9道题，重新生成10段旁白 | [L212–219](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L212-L219) |
| 11-18 · 空间布局 | 旋转三维图与二维板分列；辅助窗居中，两侧8个样本分别逐点验证 | [L220–232](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/5b9314422108d567a469c3e1ac20e6f6ea5f3b72/history.md#L220-L232) |

赛事历史来源：[timeline](https://spaceprogram-cn.picoxr.com/#timeline)、[FAQ](https://spaceprogram-cn.picoxr.com/#faq)、[规则PDF](https://spaceprogram-cn.picoxr.com/docs/pico-space-program-rules.pdf)、[booking](https://spaceprogram-cn.picoxr.com/api/booking)。官方许可澄清：[原话题](https://applink.feishu.cn/client/thread/open?open_chat_id=oc_5e41befe5c910b51230a7fe336532d25&open_thread_id=omt_1997217e728e1ba2)。精确读取日期／原文摘要／咨询授权／回复ID按归档，不将旧读取称本轮复查。

## 当前验收与后续工作

P10布局包 SHA-256 `e3caef73b100707cb9833dad36f25bfd8ad11ee4df1124f070a998379e62bb27`。在emulator-5554上，`app/build/reports/p10-stage-spacing/` 下的 release-sightlines、release-actions、release-spatial、release-windows 均通过，各轮恢复原存档、Wi-Fi和普通启动。截图涵盖投影第10步、观察角和映射高度极值、档案和切窗；六窗报告另含12张原图。A00-T06两轮完整收集使用当时的黑金包 `5aa1b4dabdf20c95ce0fbcfff1b72be41b73697d90c21da09a897ad66898ae30`，原报告在 `app/build/reports/a00-t06-full-{1,2}/`。

P11等待学习者；P13-T02有两项验证脚本收尾，P14等待兼容头显，A00-T02等待线下参与条件。状态、步骤与验收统一见[计划](plan.md)。

## 11-18 · 七文档全仓核对

对照P10、A00-T06与main的分歧，纠正KNN选择、档案回归状态与布局记录。完成项索引保留各自的固定提交及行号；待办留有步骤和验收。此次文档提交只修改这七份文件。

遍历183个追踪文件，逐项读取并计算摘要；解析全部Python、JSON、XML和GLB头，核对Gradle配置、合并Manifest、课程及练习ID、音频与模型清单。debug APK内各项源assets逐字节一致。debug／release两种实际依赖闭包各95项，坐标和SHA-256与包内清单一致；解包核对66条原始声明及两份去重全文。七文档本地链接、固定Git原稿及引用行号通过检查。52个T项的编号、标题和状态与两条分支的最新决定一致（34项完成、18项待办）；P12-T01根据已选KNN纠正原有“若为空”分支，其余待办T项按已确认版本保留全部步骤与验收。

离线Gradle构建、测试与lint通过（57项core、132项app，lint 0 error／13 warning／1 hint），Spatial静态审计9项、0 error／0 warning。P10原树40项Python测试通过；用共同祖先对三份开发脚本生成逐文件三方对照，在临时副本复跑42项均通过。原有四组布局设备报告的APK摘要与本次构建物相同。

三方对照脚本在上述P10布局APK上重跑P09默认完整档案流程，通过两种收集顺序、切换到投影、存档重启及受保护退出；四项恢复与检查标志均为true。报告在 `app/build/reports/p10-integrated-doc-audit/p09/verification.json`。

文档提交 `a4658dd` 仅改七份原件，209,379 → 141,473字节。整合时保留原main、P10和A00-T06三个父提交。用共同祖先逐路径核对非文档文件：P10提供全部产品改动，三份测试／驱动脚本另取三方结果。P09与P10共用有界等候唯一节点的动作，保留新文案、已有学习进度时的设置／退出检查。实际合并工作树的42项Python测试通过。

合并工作树的P10脚本已用同一正式布局包验过六个模型、离线讲解／静音、切换前后台、映射参数和有进度时的中枢操作；原进度、Wi-Fi与普通启动均恢复。报告在 `app/build/reports/p10-integrated-doc-audit/p10/verification.json`。
