# Third-Party Notices

更新：2026-11-10。

本文件记录本项目实际引入或分发的第三方软件、代码和资源。项目采用根目录的 [MIT License](LICENSE)，版权为 Copyright (c) 2026 lcy0121；第三方内容保留其自身许可证、版权与告知要求。

结构参考 [dsh-plugin-compat-check 的 THIRD_PARTY_NOTICES.md](https://github.com/lcy0121/dsh-plugin-compat-check/blob/main/THIRD_PARTY_NOTICES.md)，不复制该项目的依赖清单、版本、项目许可证或与本项目无关的许可正文。

## 1. 当前清单范围

当前工作目录只有原创项目文档，没有 Android 工程、依赖锁定清单、已引入的第三方代码、正式资源或可分发 APK。因此下列正式清单暂时没有条目，**不表示未来产品没有第三方依赖，也不表示已经完成发布审查**。

历史讨论使用过生成概念图与 HTML 草图，现已从工作目录删除；不能将其登记为当前 APK 资源。后续重新引入时记录具体来源与用途。

## 2. 随 APK 分发的直接依赖

尚无已锁定并引入的条目。工程建立后依据实际 Gradle 解析结果填写：名称／坐标、锁定版本、许可证、版权、来源、用途、NOTICE／LICENSE 位置。

## 3. 随 APK 分发的传递依赖

尚无条目。不得只检查直接依赖；应从发布变体实际依赖闭包生成并核对清单，排除不随 APK 分发的测试依赖，处理同名不同版本及原生二进制组件。

## 4. 开发与构建工具

已本机安装 PICO CLI0.6.1 与 Homebrew OpenJDK21.0.13，均为开发工具，不是 APK 运行时组件。CLI 来源为官方 npm 包，版权 PICO Immersive Pte. Ltd.，LICENSE 引用 [PICO SDK License Terms](https://developer.picoxr.com/document/distribute/sdk-license-terms/)，包内另有 ThirdPartyNoticeText.txt，随本机包保留；OpenJDK 来源 Homebrew openjdk@21，遵循其发行包所附 GPLv2 with Classpath Exception 等告知，不把其许可扩展到应用代码。尚未引入项目运行时依赖或打包资源。Editor6.1.9／Emulator6.1.0 元数据引用含 NDA 前置条件的 `pico-spatial-tools-license`，2026-11-10官方针对原话题确认工具链已正式外发、无需签署NDA，遗留文本尚未移除，A00-T03已关闭；不据此声称用户曾签署NDA。实际采用前确认对应包许可，不把整个 SDK 当作 MIT 项目的一部分。

已安装的 Google Android 开发组件：Command-line Tools23.0（含Android CLI1.1.16717390）、platform-tools37.0.1、Android API35 r2、Sources35 r1、Build Tools35.0.0。来源为 [Google官方工具目录](https://dl.google.com/android/repository/repository2-1.xml)，均在本机 `~/Library/Android/sdk`，遵循 [Android SDK License](https://developer.android.com/studio/terms) 及各包随附的 NOTICE／许可；`licenses/android-sdk-license` 已由官方安装流程保存，不随本项目当作APK组件分发。

公共 PICO 插件spatial0.6.1／general0.1.1已注册到本机Codex，来自 [PICO-Intelligent-Plugins](https://github.com/Pico-Developer/PICO-Intelligent-Plugins)，按各文件／插件随附许可使用；它们的公共许可不扩展到工具下载数据包。agent-vault6.1.2和templates6.1.0已由官方流程下载到本机，实际package.xml同样引用含NDA前置的许可；此前暂停查询／构建，现依据官方答复恢复；这不替代实际引入资源及APK依赖的分发许可核对。模板生成草稿及图标未纳入本仓库提交，未据其他示例的Apache／CC许可替它们指定许可证。Gradle8.13仅作为本机开发工具缓存，遵循其发行包随附许可；本项目尚无已分发APK依赖清单。

飞书上下文读取开发工具已于2026-11-10安装到用户本机：`@larksuite/cli@1.0.99`，来自[官方npm包](https://www.npmjs.com/package/@larksuite/cli/v/1.0.99)与[larksuite/cli](https://github.com/larksuite/cli)，MIT，Copyright (c) 2026 Lark Technologies Pte. Ltd.。CLI完整LICENSE保留在 `/opt/homebrew/lib/node_modules/@larksuite/cli/LICENSE`。配套 `lark-shared`、`lark-im`技能来自同仓库固定提交8d8357d39dd15ac5e9aa815d4ab2639d56bd3239，安装于用户Codex技能目录，各自补存同提交的MIT LICENSE。本条归类为仅开发工具与Agent技能，不是改编入产品的代码或APK组件；用户已自行完成账号授权，本轮已只读验证指定外部比赛群话题；未引入飞书聊天或媒体为产品资源。

## 5. 参考或改编的代码

当前没有导入代码。拟参考的 PICO 官方示例仅作为候选：

| 候选 | 当前状态 | 引入前必须核对 |
| --- | --- | --- |
| PICO Spatial SDK／SpatialUI | 技术选型，尚无实际版本 | 具体分发包的 SDK 条款，不能假定与示例代码同许可 |
| Welcome Space／SpatialUI Samples | 阅读参考，未复制 | 具体提交、被复制文件的 LICENSE／NOTICE、修改说明和原始版权 |
| Kotlin／Compose／协程／DataStore 等 | 计划依赖，未锁定 | 实际坐标、版本、许可证与发布依赖闭包 |

[PICO 示例合集](https://github.com/Pico-Developer/PICO-Spatial-SDK-Samples)及 [Welcome Space](https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-WelcomeSpace)当前说明示例代码与资源采用不同许可；后续必须以所选版本和文件为准，不将示例许可扩展到整个 SDK。

## 6. 模型、图片、材质、字体、声音与数据

当前正式资源清单为空。引入每项资源时记录：作者／来源 URL、版本或下载日期、具体文件、许可文本或授权证据、随应用分发权限、署名要求及修改情况。免费不等于无授权条件。

自制数据标明生成方法和种子；外部数据单独核对许可。课程课件、影视、音乐和互联网图片不能因可访问而直接打包。

生成式工具产物另行记录工具、生成日期、提示词、输入来源、后续修改和项目文件路径，不自动标为某个开源许可证，也不冒称为外部开源项目。

**候选服务，尚未引入：Tripo API赛事积分。**用户2026-11-09提供的比赛群公告称每队5000积分、可生成200个3D模型，附[积分发放教程](https://my.feishu.cn/docx/A6mPdVeUeo7VR2xCCs9c9SS6nPb?from=from_copylink)。本项目尚无额度到账、API调用或生成／下载模型的记录，正式资源清单仍为空。教程正文本轮未能读取，免费额度不等于模型已获分发许可；实际采用时再记录服务适用条款、生成记录、输入来源、模型文件及随包使用要求。不把候选额度登记为APK依赖或已取得的授权。

## 7. 每项正式登记格式

以下为填写格式，不是实际依赖：

```text
名称／坐标：
锁定版本／提交／文件摘要：
类别：APK 直接／APK 传递／仅开发／改编代码／资源
来源与取得日期：
许可证及原始版权：
许可证据文件或 URL：
用途与本项目路径：
是否修改及修改说明：
是否随 APK 分发：
要求保留的署名、NOTICE、许可全文：
实际告知位置：
核对日期与状态：
```

## 8. 许可正文与发布核对

目前没有需要复制到本文件的实际组件许可正文。依赖引入后保留实际要求的完整文本，不只用 SPDX 名称或 URL 替代必须随分发提供的声明；如实际产物要求单独许可证资源，在工程对应资源目录保存并从本文件链接。

在引入、升级、删除、改编依赖或更换资源时同步更新本文件。发布前核对实际 APK、Gradle 发布闭包和素材路径；未知许可条目不得在“已核对”状态下分发。项目根目录不因此新增无关报告文件。

维护分支遵循项目规则：每个P项一个固定分支、每个A项下的每个T项各一个固定分支，所有后续修订复用原分支，不为告知或许可记录的修订另开分支。具体映射见plan，历史记录见history。

PICO插件的宿主钩子也属于开发工具引入范围：general0.1.1带5条Codex hook注册，spatial0.6.1另带1条。来源为已安装插件的 `host-assets/codex/hooks/hooks.json`，不属于APK依赖，也不是本仓库Git钩子。本条仅记录来源与数量，不表示这些钩子已获用户批准或已完成行为审查。
