# 开发历史

七文档本轮整理前的P10原稿固定于 `661b25f78bdb89538e1ee919d8c85400c7b9e116`，同期main为 `580073a3a662565da0dbefbb9600b1d4eee941b8`。用 `git show 661b25f:文件名` 或 `git show 580073a:文件名` 逐字恢复。更早各版、赛程来源和官方答复可沿下表追溯。

| 日期 | 结果与原始证据 |
| --- | --- |
| 11-09至11-15 | P01–P09和A00-T01／T03–T05完成立项、数学、原生两课、存储、档案、工具许可及Spatial契约验收。[阶段记录及早期七文档原件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L3-L24) |
| 11-16至11-19 | 同伴交接P10，选定黑金方向。17步、9题、离线声音、六窗与两图分列完成；A00-T06修复同名按钮，KNN排在P11后。仪器与石座通过九视点及模拟器回归。[美术与行为](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L14-L39) · [main整合](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/b76ff0568c7ecb2d504b2c0f71ad353cb383886f/history.md#L37-L41) |
| 11-23 | Blender重建控制台、黑石、底座、站体及课程仪器／入口。站体88,132三角形，后五件32,020三角形；九件模型可重导出，原生游标与样本详情联动。[建模、字体与原生视场](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L41-L79) |
| 11-23 | 审计207个文件、52项任务、包内资源和许可。P10的44项Python测试、main整合后的46项及P09／P10模拟器回归通过。[当日APK、截图与审计](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L16-L22) · [main回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/580073a3a662565da0dbefbb9600b1d4eee941b8/history.md#L24-L28) |

## 11-26 · P10铭牌

`661b25f`。投影和映射两课共用光圈短牌与双轴坐标牌，文字和数值由原生附件绘制。光圈调整至116dp文字内边距；坐标牌上移至板心上方1.18m，九视点布局通过。两件模型分别为2,758／2,036个三角形，各1图元、2张内嵌图。独立重导出与APK资源逐字节一致。[原始方法与验收](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/661b25f78bdb89538e1ee919d8c85400c7b9e116/history.md#L24-L30) · [投影视场](media/p10-projection-instrument.png) · [映射视场](media/p10-mapping-instrument.png) · [双牌局部](media/p10-lesson-nameplates.png)

debug APK SHA-256 为 `8b453dc719c1ba60a8bdb20046b0bfe5c9400c161356ad01212ce94b372f0b96`。本机 `app/build/reports/p10-nameplates/{art,windows,spatial}/verification.json` 对应同一包。emulator-5554验证十一件模型、两课选样读数、六窗、离线声音及空间动作，三轮均恢复原存档、Wi-Fi和普通启动。主机57项core、133项app、44项Python测试通过；Android lint 0错误、13警告、1提示，Spatial静态审计0错误、0警告。

## 11-26 · 七文档核对

遍历212个跟踪文件，逐项核对52个T项（34已验收、18待办）与50处固定版本链接，18项待办的步骤和验收保持原文。课程有6组数据、17步和9题，DISTANCE为空占位。十一件Blender模型分别重导出，与仓库及APK逐字节一致。核对debug／release各95个外部依赖的坐标和SHA-256，以及66条内嵌声明的两份去重全文。复核牌体、字体和残差显示，区分P10与main切窗脚本的测试数量。官方规则PDF重核了开放提交、截止、北京线下决赛及费用条款，见[计划](plan.md)。

## 11-26 · main整合

用户授权按序提交七文档、合并所有分支并推送。P10文档提交 `0432673` 将七文档从117,880压至105,429字节。另14个工作分支已在原main历史中。本次合并同时保留P10的十一模型断言和main的同名按钮唯一匹配逻辑。合并树通过57项core、133项app、46项Python测试及离线构建、lint和依赖复核。

模拟器实际安装包与上列APK摘要一致。合并后的P10离线美术／声音和P09双顺序收集／受保护存档退出均通过；两轮均恢复存档、Wi-Fi及普通启动。本机回执在 `app/build/reports/dt-20261126-main/{p09,p10}/verification.json`。

## P11 试用结项

2026-11-26，用户确认第一轮试用已完成，没有额外意见，并要求关闭P11。P11-T01据此记录定性反馈。试用人数、个人使用的构建与设备、用时、提示次数及前后测结果未单独记录。

P11-T02复核了用户在开发过程中提出的意见及处理结果：

| 用户反馈 | 已交付的修订 |
| --- | --- |
| 底部按钮被裁切，开窗后板块重叠 | 中枢保留底部操作区，辅助窗正文可分页；开窗时两图向两侧让位。（`fe77547`、`8313b73`、`5b93144`） |
| 说明绕，图表和小标题难读 | 学习文案直接写操作与结果；图例区分原样本、重构、中心与残差，两轴分别显示读数。（`b38fe0c`、`e0ba7fb`、`661b25f`） |
| 背景、黑石及仪器需要更精致的黑金造型 | 用Blender重做站体、黑石、控制台及课程仪器，原生画面见[投影](media/p10-projection-instrument.png)和[映射](media/p10-mapping-instrument.png)。（`2dc3786`、`4a25dce`、`e0ba7fb`） |

结项基线为 `ebb6fbe`。上文记录了这一版本在 emulator-5554 上的六窗、两课与离线回归。本轮没有新增修复项。用户此前提出的独立KNN专题已列入P12-T02。

## 下一步

P12-T01确定独立KNN的交付范围及可选PCA分类反例的取舍，再推进P12-T02。P13-T02跟进两项工具收尾，P14等待免费兼容头显，A00-T02待线下参与及费用决定。
