# 维迹 / Dimensional Traces

你在环轨观测站接班。上一班在黑石里留了三条判断，其中一条写着「按落点清点，今天只来了四个样本。」选中一个样本，看看还有谁落在同一处。

三门并列的空间实验课，面向懂坐标、向量和基本函数的初学者。离线免账号，任选一课开始。
维迹空间团队参加 [PICO Space Program 2026](https://spaceprogram-cn.picoxr.com/)。[源码](https://github.com/lcy0121/PICO-Space-Dimensional-Traces) · [MIT](LICENSE) · [第三方许可](THIRD_PARTY_NOTICES.md)

**版本说明**　下图和用法对应 `main` 上的 P14 开发版 `0.1.3-dev`，含《下一班观察者》、离线 AI 男声和配乐[《静轨》](app/src/main/assets/audio/station.m4a)。[12 月 6 日确认上架的 RC3](history.md#12-06--rc3-上架与赛事官网确认) 仍用旧文案、朗读和环境音。P14 尚未投稿。

![P14 模拟器原图，黑石旁并列三条待核对的判断和各课浏览进度](media/p14-handover-hub.png)

| 课程与实景 | 步数／自检 | 动手试一试 |
| --- | --- | --- |
| [投影与 PCA](media/p14-voice-projection.png) | 10／5，含两步一题可选 | 找出 8 个样本的 4 处落点，比较重构、残差和保留方差。查看 PCA 参考后切回手动平面核对。 |
| [特征映射](media/p14-voice-mapping.png) | 7／4，含一步可选 | 调 t 抬升同心环，调 h 分开两类。先观察 (2,0) 边界探针，再换样本试旧刻度。 |
| [距离与 KNN](media/p14-voice-knn.png) | 6／4 | 先猜再揭晓。固定 K＝3，横轴尺度从 1 调到 0.5，在「实验控制 → 对照 → 距离排序」看 A2、A3 替换 B1、B2，预测从 B 翻到 A。 |

## 使用

1. 在中枢点「接班核对」（RC3 为「开始探索」）。用上一步、下一步或目录切步，正文可滚动、翻页。左看实验，右读坐标，在可调步骤打开「实验控制 → 参数」，用预置、滑块或步进调参。观察与实验可分别复位。
2. 在「实验控制 → 自检」作答，点「核对判断」才记尝试。每课有 4 道核心题，投影另有 1 道可选题。可取提示或查看依据，回顾区分独立作答与帮助。想知道交班规矩的来历，可打开[中枢档案](media/p14-handover-archive.png)。两页附注可匹配、直接查看或重做，收齐解锁结尾，不影响课程。
3. 点「播放讲解」听本步，可暂停、继续，在「讲解与目录」点「从头播放」或「停止讲解」。关闭目录可继续听，切步会停止上一段。试听 [投影](app/src/main/assets/audio/projection.entry.m4a) · [映射](app/src/main/assets/audio/mapping.separate.m4a) · [KNN](app/src/main/assets/audio/distance.ranking.m4a)。
4. 中枢进[设置与进度](media/p14-voice-settings.png)，课内进「设置」。新档音乐开 25%、反馈音 50%、讲解点播 75%，可开自动讲解。各轨每次调 25%，0% 静音。「声音」控制全部，单关音乐保留提示音，重开沿用原音量。讲解时配乐减弱，暂停或结束后恢复。关闭默认的「减少动态」可看一次计算轨迹。
5. 重启点「回到上次记录」或课卡「继续核对」可恢复参数。用目录、「上一步」或「下一步」切换时，载入目标步骤的初值。保存失败可重试，损坏保备份，未知版本可保档退出。重置实验保留档案。「清空全部进度」经确认后同时重置课程记录、档案和设置。卸载或清数据可能丢档。

**实测范围**　投影、映射已完成首轮试用。RC3 在断网模拟器同档完成 23 步、13 题，退出后可续 KNN，独立[长测 70 轮](history.md#p16-t01-rc3-全流程与长测)持续 30 分 8 秒，未见应用崩溃或无响应。PICO Space Pro 初试反馈核心逻辑正常，现场版本未确认。初试有发热反馈。P14 已在模拟器[逐步验播](history.md#p14-三课离线男声讲解)，未在头显复测听感、显示、输入、佩戴或性能。[第二轮试用进行中](history.md#p14-真机工作收尾与第二轮试用)。PCA 分类反例延期。

## 安装本地试用版 RC3

向团队获取 `0.1.1-rc3` 签名包（版本码 4）。两版均面向 PICO OS 6.2 起、API 35 起、arm64-v8a。替换路径和设备 ID，核对 SHA-256 为 `a7c9f1ea3140606c15daacfe9b18c9bce3de779f69a888f41a0992c06f4e6bf7`。

```sh
RC=app/build/outputs/p15/Dimensional-Traces-0.1.1-rc3.apk
shasum -a 256 "$RC"
pico-cli device list --format json
DEVICE_ID=在这里填入列表中的设备ID
pico-cli app install "$RC" --device "$DEVICE_ID"
pico-cli app launch com.lcy.spatiallearning --device "$DEVICE_ID"
```

RC1–RC3 共用本地试用证书。由 RC2 升级时用 `pico-cli app install "$RC" --replace --device "$DEVICE_ID"` 以保留进度。开发签名不同，请保留原档并另用空白设备。离线告知用 `unzip -p "$RC" assets/legal/resources.txt` 查看。

## 开发版构建与运行

根目录用 JDK 17、Gradle 8.13、Android SDK 35／Build Tools 35.0.0、Spatial SDK 6.2.8，首次解析需联网。PICO CLI 0.7.0 需 Node ≥20。Editor、Android Studio 和 PDC 可选，完整音频测试需 `ffmpeg` 和 `ffprobe`。无 AVD 时先执行 `pico-cli emulator create --avd Dimensional_Traces_6_2 --version 6.2.1 --yes`。

```sh
JAVA_HOME=/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home ./gradlew :core:test :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug
python3 -m unittest discover -s tools -p 'test_*.py'
pico-cli emulator start --avd Dimensional_Traces_6_2 --version 6.2.1 --yes
pico-cli device list --format json
```

选空白或同开发签名设备，替换 ID。版本码 6，[旧档](media/p14-voice-upgrade.png)首次保存迁至 schema 6，旧版无法读取。更新后先 stop 再 launch，退出用 stop。

```sh
DEVICE_ID=模拟器设备ID
pico-cli app install app/build/outputs/apk/debug/app-debug.apk --replace --device "$DEVICE_ID"
pico-cli app stop com.lcy.spatiallearning --device "$DEVICE_ID"
pico-cli app launch com.lcy.spatiallearning --device "$DEVICE_ID"
```

## 验证

模拟器脚本传 `--device 设备ID --out 独立报告目录`，例如 `python3 tools/verify_p10.py --device "$DEVICE_ID" --out app/build/reports/voice --all-steps` 核对 23 段自动讲解。复跑 RC3 使用 `88959b8` 的脚本。见[测试与构建](technology_stack.md#8-可复现验证与交付) · [P15 许可与签名](technology_stack.md#p15-候选构建与核对) · [P16 全流程与长测](technology_stack.md#p16-维护交接)。

## 开发资料

团队与 AI 协作开发。Horizon20182201 完成 P10 美术初稿、P14 文案与性能优化，以及 P16 [参赛素材](art/p16/selected/Y_station/)。

[设计](design.md) · [技术栈](technology_stack.md) · [计划](plan.md) · [历史与原稿](history.md) · [规则](AGENTS.md) · [模拟器原图](media/) · [Y 系列入选图与来源](art/p16/README.md)
