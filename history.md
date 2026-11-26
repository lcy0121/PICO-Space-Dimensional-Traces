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

## 下一步

P12-T01确定独立KNN的交付范围及可选PCA分类反例，再做P12-T02。P13-T02留两项工具收尾，P14待免费兼容头显，A00-T02待线下参赛与费用决定。
