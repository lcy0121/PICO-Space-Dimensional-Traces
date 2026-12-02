# Dimensional Traces · P16 参赛美术定稿

2026-12-02 确认采用 **Y · 黑金观测站**。[入选的 7 张 JPEG](selected/Y_station/) · [入选清单与摘要](selected/MANIFEST.txt) · [投稿文案与组长待填字段](submission_copy_draft.md)

## 入选素材

| 用途 | 文件 |
| --- | --- |
| 作品图标（1024×1024） | [三近邻信标](selected/Y_station/icon_1024.jpg) |
| 宣传海报 | [方形 1024×1024](selected/Y_station/poster_square_1024.jpg) · [宽幅 2560×1440](selected/Y_station/poster_wide_2560x1440.jpg) |
| 详情 01 · 黑石中枢 | [从黑石中枢选一门课](selected/Y_station/detail_01_2560x1440.jpg) |
| 详情 02 · 投影与 PCA | [八个样本落在四处](selected/Y_station/detail_02_2560x1440.jpg) |
| 详情 03 · 显式特征映射 | [把同心环抬到不同高度](selected/Y_station/detail_03_2560x1440.jpg) |
| 详情 04 · 距离与 KNN | [横轴尺度减半，近邻换了](selected/Y_station/detail_04_2560x1440.jpg) |

Y 用黄铜金、石墨黑与信标青绘制三近邻图标，两张海报沿用 C 的原件，投影、映射与 KNN 等幅并列。四张详情均为 2560×1440，每张含一幅 1920×1080 的 RC2 模拟器完整原图及同帧局部。已与当前 RC3 的四幅首装截图核对，取图来源仍标 RC2。[原图摘要](source/SOURCES.sha256) · [版本核对记录](../../history.md#p16-t01-y-系列定稿)

## 落选归档

[七套落选素材](archive/)共 31 张。[归档清单与摘要](archive/MANIFEST.txt) · [历史八套总览](previews/overview.png) · [X、Y 对照](previews/overview_XY.png) · [D、E、F 对照](previews/overview_DEF.png) · [小尺寸图标](previews/icons_small.png)

| 归档系列 | 内容 |
| --- | --- |
| [A · 黑石](archive/A_monolith/) | 黑石、金色光缝与学习平面的原创插画 |
| [B · 观测站](archive/B_observatory/) | RC1 模拟器原图为主体，图标为「维」字星盘徽章 |
| [C · 三课几何](archive/C_geometry/) | 三课各一幅线稿，展示投影、抬升与近邻 |
| [D · 环轨观测站](archive/D_orbital/) | 启动图标沿用 RC1 黑石，海报取中枢舷窗外的行星，详情图展示选课台 |
| [E · 投影图谱](archive/E_projection/) | 米白与群青色几何图表现八个样本的四个共享落点，详情图放大 RC1 投影实验 |
| [F · 近邻信标](archive/F_signal/) | 珊瑚红海报标出改变尺度后的三名近邻，详情图并排展示 RC1 同一帧中的加权坐标和原始坐标 |
| [X · 电光紫与荧光青柠](archive/X_neon/) | C 的三课海报构图搭配 F 的三近邻图标，采用浅紫、薄荷青和荧光青柠。 |

A–F 每套四张 JPEG，X、Y 每套七张。图标与方形海报为 1024×1024，宽幅海报与详情图为 2560×1440。体积上限按十进制 MB 计算，图标 4 MB，其余 5 MB。所有候选中最大文件约 1.10 MB。

## 要点

- X、Y 的四张详情图依次对应黑石中枢、投影与 PCA、显式特征映射、距离与 KNN（文件编号 01–04）。每张在 2560×1440 画布中以原像素放置完整的 RC2 模拟器截图，旁边的局部取自同一帧，截图保留原色。
- 小尺寸辨识度：B 的图标缩到 48 像素仍可辨，A、C 缩小后细节糊成一团。
- B 与 D 的海报取材于 RC1 中枢。D、E、F 的详情图分别裁取 RC1 的中枢、投影和 KNN 原图。A、C 及 E、F 的课程海报使用示意图。
- B 详情图把 1920×1080 原图缩到 1120×630，窗口小字比原图略小。
- A–C 原稿用 Noto Serif/Sans CJK，D–F 及 X、Y 的新增排版使用简中思源宋体和思源黑体。Y 的两张海报与 C 的原文件逐字节相同。成品内的字均已栅格化。
- D 的[启动图标 SVG](source/rc1-launcher.svg) 来自 P10 美术首稿。已逐项比对 RC1 源码提交 `d63bb1ea09722879ffa3b82cdb31a590219c8dbf` 中[启动图标](../../app/src/main/res/drawable/ic_launcher.xml)的视口、路径、颜色和透明度。sharp 将 SVG 栅格化为[无损 PNG](source/rc1-launcher-1024.png)，排版脚本再输出 JPEG。

## 重新生成

在仓库根目录运行以下命令。第一条用 Pillow 解码 38 张 JPEG，核对两个目录的文件列表、尺寸、体积与清单摘要。第二条核对原始素材。

```sh
python3 -I -B art/p16/tools/check_and_sheet.py --check
shasum -a 256 -c art/p16/source/SOURCES.sha256
```

若需重现排版，请在仓库副本的 `art/p16/` 运行下列命令。生成器会写入相应系列目录，最后一条会重建两份清单和历史对照图。需要 Python 3、Pillow 和 NumPy。脚本默认查找 Linux 的 Noto CJK 或本机缓存中的思源字体，也可用 `DT_CJK_FONT_DIR` 指定目录。要复现相应批次的字形，请使用该批次所列字体的 Sans、Serif 两个字族，各含 Regular、Bold。可单独运行对应的候选脚本，最后生成清单及预览。

```
python3 -I -B tools/cand_a.py
python3 -I -B tools/cand_b.py
python3 -I -B tools/cand_c.py
python3 -I -B tools/cand_d.py
python3 -I -B tools/cand_e.py
python3 -I -B tools/cand_f.py
python3 -I -B tools/cand_xy.py
python3 -I -B tools/check_and_sheet.py
```
