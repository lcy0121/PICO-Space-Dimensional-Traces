# 维迹 / Dimensional Traces

你在环轨观测站接班。黑石里有三条判断，一条写着「按落点清点，今天只来了四个样本。」选个样本，看看谁和它落在同一处。

懂坐标、向量和基本函数即可。三课任选，离线免账号。

我们是两名计算机专业大三本科生，以维迹空间团队参加 [PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/)。[源码](https://github.com/lcy0121/PICO-Space-Dimensional-Traces) · [MIT](LICENSE) · [第三方许可](THIRD_PARTY_NOTICES.md)

**[1.0.0《下一班观察者》](history.md#p16-t01-100-定版)** 已于 2026 年 12 月 15 日在中国区 Vibe Lab [通过复审并上架](history.md#100-复审与交接)。[图标修正版](history.md#p16-t02-金底-y-图标)使用金底三近邻信标。沿用 P14 画面、离线 AI 男声与[《静轨》](app/src/main/assets/audio/station.m4a)。[首发 RC3](history.md#12-06--rc3-上架与赛事官网确认)用旧文案、朗读和环境音。

![P14 模拟器原图，黑石旁的三条判断与课程进度](media/p14-handover-hub.png)

| 课程与实景 | 步数／自检 | 动手试一试 |
| --- | --- | --- |
| [投影与 PCA](media/p14-voice-projection.png) | 10／5，含可选 2 步 1 题 | 找出 8 个样本的 4 个落点，比较重构、残差和保留方差。看 PCA 后返回手动结果再核对。 |
| [特征映射](media/p14-voice-mapping.png) | 7／4，含一步可选 | 调 t 抬升同心环，调 h 分开两类。看 (2,0) 边界探针，换样本试旧刻度。 |
| [距离与 KNN](media/p14-voice-knn.png) | 6／4 | 先猜再看。第 4 步 K＝3，横轴尺度 1→0.5。结果栏显示 A2、A3 替下 B1、B2，预测 B→A。「距离排序」或「实验控制 → 对照」可查排名。 |

## 使用
1. 点「接班核对」（RC3「开始探索」），左做实验，右读坐标。用上下步或目录导航，正文可滚动翻页。「实验控制 → 参数」按步提供预置、滑块、步进。观察与实验分别复位。
2. 每课 4 道核心题，投影另有 1 道可选题。「实验控制 → 自检」可取提示、查依据。仅「核对判断」计次，回顾区分独立与受助作答。
3. 「中枢档案」可读[交班规矩的来历](media/p14-handover-archive.png)。开场与引言无配音。两页附注可匹配、直读或重做，收齐解锁结尾，不影响课程。
4. 每步可点「播放讲解」、暂停、继续。在「讲解与目录」重播或停止。关窗续播，切步停前段。试听 [投影](app/src/main/assets/audio/projection.entry.m4a) · [映射](app/src/main/assets/audio/mapping.separate.m4a) · [KNN](app/src/main/assets/audio/distance.ranking.m4a)。
5. 中枢点[设置与进度](media/p14-voice-settings.png)，课内点「设置」。默认音乐开启（25%）、反馈音 50%、讲解点播 75%，每档 25%，0% 静音。「声音」管总开关，单关音乐保留反馈与音量。开「自动讲解」进新步即播。讲解时音乐减弱，暂停或结束恢复。关「减少动态」（默认开）可看计算轨迹。
6. 重启点「回到上次记录」或「继续核对」恢复参数，上下步和目录用初值。保存失败可重试，坏档备份，未知版保档退出。重置实验保档，确认「清空全部进度」重置课程、档案与设置。卸载或清数据可能丢档。

**实测**　首轮试用投影与映射，[二轮](history.md#p14-t03-交班规矩的来历)只建议补世界观，已采纳。RC3、1.0.0 版本码 7 在模拟器断网完成 23 步 13 题，退出续学 KNN。RC3 [长测 70 轮](history.md#p16-t01-rc3-全流程与长测)（30 分 8 秒）无崩溃或无响应。[Space Pro 初试](history.md#p14-真机工作收尾与第二轮试用)逻辑正常，有发热反馈，现场版未知。P14 模拟器[逐步验播](history.md#p14-三课离线男声讲解)，头显未复测听感、显示、输入、佩戴与性能。PCA 分类反例延期。

## 安装本地签名版
向团队获取 1.0.0（版本码 8，金底 Y 图标）。需 PICO OS ≥6.2、API ≥35、arm64-v8a。替换路径和设备 ID，核 SHA-256 `060ebdec8cefd4c775559e05599eb3fc7e5122d7b64f1d7bfa450a468b3c010a`。

```sh
RC=app/build/outputs/p16/Dimensional-Traces-1.0.0.apk
shasum -a 256 "$RC"
pico-cli device list --format json
DEVICE_ID=列表中的设备ID
pico-cli app install "$RC" --device "$DEVICE_ID"
pico-cli app launch com.lcy.spatiallearning --device "$DEVICE_ID"
```

本地 RC1–RC3 与 1.0.0 同签。从本地旧签名版保档升级用 `pico-cli app install "$RC" --replace --device "$DEVICE_ID"`。开发包、平台包另签，请保档并分设备安装。离线告知见 `unzip -p "$RC" assets/legal/resources.txt`。

## 开发版构建与运行
根目录用 JDK 17、Gradle 8.13、Android SDK 35／Build Tools 35.0.0、Spatial SDK 6.2.8，首次解析联网。PICO CLI 0.7.0 需 Node ≥20，音频全测需 `ffmpeg`、`ffprobe`。Editor、Android Studio、PDC 可选。无 AVD 先执行 `pico-cli emulator create --avd Dimensional_Traces_6_2 --version 6.2.1 --yes`。

```sh
JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home ./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug
python3 -m unittest discover -s tools -p 'test_*.py'
pico-cli emulator start --avd Dimensional_Traces_6_2 --version 6.2.1 --yes
pico-cli device list --format json
```

`1.0.0-dev` 用空白或同开发签名设备。[旧档](media/p14-voice-upgrade.png)首存迁至 schema 6，旧版无法读取。更新先停再启，退出用 stop。

```sh
DEVICE_ID=模拟器设备ID
pico-cli app install app/build/outputs/apk/debug/app-debug.apk --replace --device "$DEVICE_ID"
pico-cli app stop com.lcy.spatiallearning --device "$DEVICE_ID"
pico-cli app launch com.lcy.spatiallearning --device "$DEVICE_ID"
```

## 验证
先装同摘要开发包，用 `python3 tools/verify_p10.py --device "$DEVICE_ID" --out app/build/reports/voice --all-steps` 验 23 段自动讲解，每轮换目录。RC3 全流程用 `88959b8` 脚本。[构建](technology_stack.md#8-可复现验证与交付) · [P15 许可与签名](technology_stack.md#p15-候选构建与核对) · [全流程与长测](technology_stack.md#p16-维护交接)

## 开发资料
Horizon20182201 交付 P10 美术初稿、P14 文案与性能优化、P16 参赛图原稿。[现行 Y 系列](art/p16/selected/Y_station/)

[设计](design.md) · [技术栈](technology_stack.md) · [计划](plan.md) · [历史与原稿](history.md) · [规则](AGENTS.md) · [模拟器原图](media/) · [Y 系列入选图与来源](art/p16/README.md)
