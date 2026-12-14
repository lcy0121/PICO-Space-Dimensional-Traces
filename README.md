# 维迹 / Dimensional Traces

你在环轨观测站接班。黑石里有三条判断，其中一条写着「按落点清点，今天只来了四个样本。」选个样本，看看谁和它落在同一处。

三课任选，离线免账号。懂坐标、向量和基本函数即可。
我们是两名计算机专业大三本科生，以维迹空间团队参加 [PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/)。[源码](https://github.com/lcy0121/PICO-Space-Dimensional-Traces) · [MIT](LICENSE) · [第三方许可](THIRD_PARTY_NOTICES.md)

**1.0.0《下一班观察者》**　[本地定版](history.md#p16-t01-100-定版)沿用 P14 画面、离线 AI 男声和[《静轨》](app/src/main/assets/audio/station.m4a)。[首发 RC3](history.md#12-06--rc3-上架与赛事官网确认)用旧文案、朗读和环境音。

![P14 模拟器原图，黑石旁并列三条待核对的判断和各课浏览进度](media/p14-handover-hub.png)

| 课程与实景 | 步数／自检 | 动手试一试 |
| --- | --- | --- |
| [投影与 PCA](media/p14-voice-projection.png) | 10／5，含可选 2 步 1 题 | 看 8 个样本落在 4 处，比较重构、残差和保留方差。看过 PCA 参考后回手动平面核对。 |
| [特征映射](media/p14-voice-mapping.png) | 7／4，含一步可选 | 调 t 抬升同心环，调 h 分开两类。先观察 (2,0) 边界探针，再换样本试旧刻度。 |
| [距离与 KNN](media/p14-voice-knn.png) | 6／4 | 先猜再看。第 4 步固定 K＝3，横轴尺度 1→0.5。结果栏显示 A2、A3 替下 B1、B2，预测 B→A。点「距离排序」或「实验控制 → 对照」查排名。 |

## 使用
1. 点「接班核对」（RC3 为「开始探索」）。左看实验，右读坐标。上下步或目录切步，正文可滚动翻页。「实验控制 → 参数」按步骤提供预置、滑块、步进。观察与实验分别复位。
2. 每课 4 道核心题，投影另有 1 道可选题。「实验控制 → 自检」可取提示、查依据，点「核对判断」才计次。回顾区分独立与受助作答。
3. 在「中枢档案」读[交班规矩的来历](media/p14-handover-archive.png)。开场与引言仅文字。两页附注可匹配、直读或重做，收齐解锁结尾，不影响课程。
4. 每步可点「播放讲解」、暂停和继续。「讲解与目录」可从头播放或停止，关窗继续听，切步停前段。试听 [投影](app/src/main/assets/audio/projection.entry.m4a) · [映射](app/src/main/assets/audio/mapping.separate.m4a) · [KNN](app/src/main/assets/audio/distance.ranking.m4a)。
5. 中枢点[设置与进度](media/p14-voice-settings.png)，课内进「设置」。新档音乐开 25%、反馈音 50%、讲解点播 75%，每档 25%，0% 静音。「声音」管总开关，单关音乐保留反馈和音量设置。「自动讲解」进新步时播放。讲解时配乐减弱，暂停或结束恢复。关掉默认开启的「减少动态」可看计算轨迹。
6. 重启点「回到上次记录」或「继续核对」恢复参数，目录和上下步用初值。保存失败可重试，损坏留备份，未知版保档退出。重置实验保留档案，确认「清空全部进度」重置课程、档案和设置。卸载或清数据可能丢档。

**实测范围**　首轮覆盖投影与映射，[第二轮](history.md#p14-t03-交班规矩的来历)唯一建议「补充世界观」已采纳。RC3 与 1.0.0 均在模拟器断网走完 23 步 13 题，退出后续学 KNN。RC3 另[长测 70 轮](history.md#p16-t01-rc3-全流程与长测)（30 分 8 秒），未见崩溃或无响应。[Space Pro 初试](history.md#p14-真机工作收尾与第二轮试用)逻辑正常，有发热反馈，现场版未核实。P14 模拟器已[逐步验播](history.md#p14-三课离线男声讲解)，头显未复测听感、显示、输入、佩戴和性能。PCA 分类反例延期。

## 安装本地签名版
向团队获取 1.0.0（版本码 7）。需 PICO OS ≥6.2、API ≥35、arm64-v8a。替换路径与设备 ID，核 SHA-256 `965cae4a76754cf8aa2657c6577e3810c0017570d870b2f4062dd11763a6091d`。

```sh
RC=app/build/outputs/p16/Dimensional-Traces-1.0.0.apk
shasum -a 256 "$RC"
pico-cli device list --format json
DEVICE_ID=在这里填入列表中的设备ID
pico-cli app install "$RC" --device "$DEVICE_ID"
pico-cli app launch com.lcy.spatiallearning --device "$DEVICE_ID"
```

本地 RC1–RC3 与 1.0.0 同签。RC3 保档升级用 `pico-cli app install "$RC" --replace --device "$DEVICE_ID"`。开发包与平台包另签，请保档、分设备安装。用 `unzip -p "$RC" assets/legal/resources.txt` 查离线告知。

## 开发版构建与运行
根目录用 JDK 17、Gradle 8.13、Android SDK 35／Build Tools 35.0.0、Spatial SDK 6.2.8，首次解析联网。PICO CLI 0.7.0 需 Node ≥20，完整音频测试需 `ffmpeg`、`ffprobe`。Editor、Android Studio、PDC 可选。无 AVD 先运行 `pico-cli emulator create --avd Dimensional_Traces_6_2 --version 6.2.1 --yes`。

```sh
JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home ./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug
python3 -m unittest discover -s tools -p 'test_*.py'
pico-cli emulator start --avd Dimensional_Traces_6_2 --version 6.2.1 --yes
pico-cli device list --format json
```

`1.0.0-dev` 用空白或同开发签名设备。[旧档](media/p14-voice-upgrade.png)首存迁至 schema 6，旧版无法读取。更新后先停再启，退出用 stop。

```sh
DEVICE_ID=模拟器设备ID
pico-cli app install app/build/outputs/apk/debug/app-debug.apk --replace --device "$DEVICE_ID"
pico-cli app stop com.lcy.spatiallearning --device "$DEVICE_ID"
pico-cli app launch com.lcy.spatiallearning --device "$DEVICE_ID"
```

## 验证
先装同摘要开发包。验 23 段自动讲解用 `python3 tools/verify_p10.py --device "$DEVICE_ID" --out app/build/reports/voice --all-steps`，每次用新目录。RC3 用 `88959b8` 脚本。[测试与构建](technology_stack.md#8-可复现验证与交付) · [P15 许可与签名](technology_stack.md#p15-候选构建与核对) · [P16 全流程与长测](technology_stack.md#p16-维护交接)。

## 开发资料
Horizon20182201 完成 P10 美术初稿、P14 文案与性能优化、P16 [参赛素材](art/p16/selected/Y_station/)。

[设计](design.md) · [技术栈](technology_stack.md) · [计划](plan.md) · [历史与原稿](history.md) · [规则](AGENTS.md) · [模拟器原图](media/) · [Y 系列入选图与来源](art/p16/README.md)
