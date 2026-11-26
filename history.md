# 开发历史

2026-11-23。此次整理前，P10的七份原稿固定在 `e0ba7fba65dc3c8f797204c837ebb0673418be55`，同期main固定在 `b76ff0568c7ecb2d504b2c0f71ad353cb383886f`。在仓库根目录用 `git show e0ba7fb:文件名` 可逐字恢复任一原件；main独有的整合记录可用相同方式从第二个提交读取。

## 原始记录索引

| 日期与任务 | 结果与原文 |
| --- | --- |
| 11-09至11-15 · P01–P09、A00-T01／T03–T05 | 立项、赛事及工具许可澄清、主机构建、模拟器、数学参考、存储／输入、两门课、档案与Spatial契约。历次七文档原件SHA、赛程／许可官方来源与早期验收入口见[历史索引](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L3-L24)。 |
| 11-16至11-18 · P10及A00-T06 | 同伴交接，黑金观测站定稿。完成离线声音、17步文案、9题、六窗分页和两图分列。切窗同名节点收敛后只点一次。独立KNN排在P11后。[逐项证据](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L14-L27) |
| 11-19 · 仪器与黑石 | 三件仪器和新石座，九视点布局、九个GLB、六窗、空间取点及离线声音通过模拟器。文档提交 `8fbbf49` 合入main，保留A00-T06的唯一节点断言，复验42项Python测试与P09／P10两轮模拟器流程。[模型与审计](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L29-L39) · [原main整合回执](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/b76ff0568c7ecb2d504b2c0f71ad353cb383886f/history.md#L37-L41) |
| 11-23 · P10-T01 近景 | Blender重建控制台、黑石与底座，原生点选面留净空；重导出与APK一致，离线美术、语音、六窗及恢复通过。[模型、摘要与原始视场](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L41-L49) |
| 11-23 · P10-T01／T03 环轨与排版 | 观测站88,132三角形、16图元、4张内嵌纹理。中文系统宋／黑体与等宽读数统一；档案像素探针改按最大连通底面定位标题，复验六窗与旧档案原图。[背景、字号、探针与相机记录](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L51-L63) |
| 11-23 · P10-T01／T03 课程仪器 | 重做观察腔、坐标仪与三个入口标记，五件共32,020三角形、7图元。九份Blender源文件可复导出随包GLB，全部局部16位索引。两专题游标、图例与样本详情随查看联动。[尺寸、材质、交互与对照原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/history.md#L65-L79) |

## 11-23 · 安装包与文档复核

P10代码提交 `e0ba7fb`。debug APK SHA-256 为 `704a122c48f88207ddfa4a218a3726ec97349a3cabf8ff4bf05f7a57334dba4d`。emulator-5554的原始验收在本机 `app/build/reports/p10-chart-qualified/{art,windows,spatial-final}/verification.json`。三份回执对应同一包，记录了离线两专题、九个模型、声音、六窗与公开空间动作，以及各自的存档、Wi-Fi和普通启动恢复。

投影样本1与8的读数分别为(−3,−2)和(3,2)，旋转观察后读数保持不变；复看已选样本1仍保留两条残差。映射样本1、8分别为(1,0)、(0,−3)。两课各8行均可查看。[投影原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/media/p10-projection-instrument.png) · [映射原图](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/e0ba7fba65dc3c8f797204c837ebb0673418be55/media/p10-mapping-instrument.png) · [模型细节渲染](media/p10-chart-detail.png)

此次七文档核对遍历207个Git追踪文件，对照构建、Manifest、课程JSON、判题实现、字体、空间布局、验收脚本、包内资源及第三方清单。修正重构题的选项、字体与附件倍率、设备探针路径及通用判定结果。逐项核对52个T项的编号、状态、正文、原始步骤与验收链接。P10分支离线构建、57项core、133项app、44项Python测试通过；Android lint为0错误、13警告、1提示，Spatial项目静态审计0错误、0警告。debug／release各95个实际外部artifact的坐标与SHA-256吻合，逐字节复核66条内嵌声明与两份去重全文。

## 11-26 · P10-T01／T03　课程图例牌

按用户反馈重做投影、映射两课的图标题。左牌采用七叶机械光圈和切角短底板，分别显示投影符号键、映射高度公式。右牌的两个凹槽分别容纳一轴，随查看样本更新轴值，格距与样本编号列在左侧。字体、符号和数字由原生附件绘制。首次视场走查发现光圈紧贴文字，左内边距从88调至116dp。计入牌体厚度后，九视点布局测试发现右铭牌离坐标板过近，牌心相对板心从1.13m上移到1.18m。

两件可编辑源文件位于 `art/p10/legend_{optics,register}.blend`。光圈牌2,758个三角形，读数牌2,036个，各1图元、2张内嵌图。独立重导出的GLB与仓库及debug APK内资源逐字节相同。

最终 debug APK SHA-256 为 `8b453dc719c1ba60a8bdb20046b0bfe5c9400c161356ad01212ce94b372f0b96`。通过57项core、133项app和44项Python测试。布局测试覆盖两课、开关窗及九个视点。Android lint 0错误、13警告、1提示。Spatial静态审计0错误、0警告。emulator-5554的离线美术与音频、六窗及公开空间动作三份回执位于 `app/build/reports/p10-nameplates/{art,windows,spatial}/verification.json`。两课均核对样本1与8的坐标。每轮结束恢复存档、Wi-Fi与普通启动。[投影原图](media/p10-projection-instrument.png) · [映射原图](media/p10-mapping-instrument.png) · [双牌局部](media/p10-lesson-nameplates.png)

## 下一步

P11-T01组织真实学习者试用，T02修复并复验卡点。独立KNN排在P11后；P13-T02跟进两项验证工具收尾，P14等待免费兼容头显，A00-T02等待线下参与及费用决定。[任务与验收](plan.md)
