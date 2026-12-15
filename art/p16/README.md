# Dimensional Traces · P16 参赛美术定稿

2026-12-02 选定 **Y · 黑金观测站**，12-14 沿用原版式更新至 1.0.0，12-15 将启动图标与后台统一。[入选 7 图](selected/Y_station/) · [清单与摘要](selected/MANIFEST.txt) · [1.0.0 投稿稿](submission_1.0.0.md) · [RC3 首发稿](submission_copy_draft.md)

## 入选素材

| 用途 | 文件 |
| --- | --- |
| 作品图标（1024×1024） | [三近邻信标](selected/Y_station/icon_1024.jpg) |
| 宣传海报 | [方形 1024×1024](selected/Y_station/poster_square_1024.jpg) · [宽幅 2560×1440](selected/Y_station/poster_wide_2560x1440.jpg) |
| 详情 01 · 黑石中枢 | [观察者，轮到你接班了](selected/Y_station/detail_01_2560x1440.jpg) |
| 详情 02 · 投影与 PCA | [八个样本，为什么只有四个落点？](selected/Y_station/detail_02_2560x1440.jpg) |
| 详情 03 · 显式特征映射 | [抬高两圈样本，一张平面就够了](selected/Y_station/detail_03_2560x1440.jpg) |
| 详情 04 · 距离与 KNN | [横轴尺度减半，近邻换了](selected/Y_station/detail_04_2560x1440.jpg) |

作品图标沿用首发「三近邻信标」。应用和启动页的普通、圆形图标均指向[同一份 Y 原图](../../app/src/main/res/mipmap-nodpi/ic_launcher.jpg)。两张海报保留 C 的构图，按课内配色用蓝、绿、金区分投影、映射和 KNN。详情页保留黑金版式，用[签名版 1.0.0 实景](source/1.0.0/)替换 RC2 画面。每页按原尺寸放置一幅 1920×1080 的 PICO 模拟器画面，右侧放大同帧局部。[原图摘要](source/SOURCES.sha256) · [首发 Y 原件](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/tree/b4f5401c3cb468ff39dea27d1e258fce065115fb/art/p16/selected/) · [版本核对](../../history.md#p16-t01-100-定版)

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

- 历史对照图保留评选时的 Y。X 与首发 Y 依次用 RC2 中枢、投影、映射、KNN 的完整原图与同帧局部，首发 Y 海报与 C 逐字节相同。
- 小尺寸辨识度：B 的图标缩到 48 像素仍可辨，A、C 缩小后细节糊成一团。
- B 与 D 的海报取材于 RC1 中枢。D、E、F 的详情图分别裁取 RC1 的中枢、投影和 KNN 原图。A、C 及 E、F 的课程海报使用示意图。
- B 详情图把 1920×1080 原图缩到 1120×630，窗口小字比原图略小。
- A–C 和 1.0.0 新排文字用 Noto Serif/Sans CJK，D–F、X 及首发 Y 新排文字用简中思源宋体和思源黑体。成品字均已栅格化。
- D 的[启动图标 SVG](source/rc1-launcher.svg) 来自 P10 美术首稿。已逐项比对 RC1 源码提交 `d63bb1ea09722879ffa3b82cdb31a590219c8dbf` 中[历史启动图标](https://github.com/lcy0121/PICO-Space-Dimensional-Traces/blob/d63bb1ea09722879ffa3b82cdb31a590219c8dbf/app/src/main/res/drawable/ic_launcher.xml)的视口、路径、颜色和透明度。sharp 将 SVG 栅格化为[无损 PNG](source/rc1-launcher-1024.png)，排版脚本再输出 JPEG。

## 重新生成

在仓库根目录运行以下命令。第一条用 Pillow 解码 38 张 JPEG，核对两个目录的文件列表、尺寸、体积与清单摘要，并检查启动入口及应用图标与 Y 原图一致。第二条核对原始素材。

```sh
python3 -I -B art/p16/tools/check_and_sheet.py --check
shasum -a 256 -c art/p16/source/SOURCES.sha256
```

在仓库副本的 `art/p16/` 运行以下命令更新 Y 和清单，保留图标、落选图及历史预览。先核上面的原图摘要。1.0.0 使用 Python 3.12、Pillow 12.3、NumPy 2.5.5，`DT_CJK_FONT_DIR` 指向含 NotoSansCJK、NotoSerifCJK 的 Regular 和 Bold 四份 TTC 的目录。

```sh
python3 -B tools/cand_xy.py
python3 -B tools/check_and_sheet.py --manifests-only
```

仅在副本中按需运行下列历史脚本。重排旧批次须切换至相应字体。`--include-x` 同时写 X 与当前 Y，最后一条按当前图片重建清单与预览。首发展示图及脚本可从 `b4f5401:art/p16` 取回。

```
python3 -I -B tools/cand_a.py
python3 -I -B tools/cand_b.py
python3 -I -B tools/cand_c.py
python3 -I -B tools/cand_d.py
python3 -I -B tools/cand_e.py
python3 -I -B tools/cand_f.py
python3 -I -B tools/cand_xy.py --include-x
python3 -I -B tools/check_and_sheet.py
```
