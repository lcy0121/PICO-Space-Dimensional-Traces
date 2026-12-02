"""X and Y share C's poster compositions, F's icon and four native RC2 frames."""
import os
from shutil import copyfile
import sys
from typing import NamedTuple
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

from PIL import Image, ImageColor, ImageDraw

from cand_c import POSTER, c_square, c_wide
from cand_f import f_icon
from assets import NAMES, series_dir
from common import MEDIA, SANS_B, SANS_R, SERIF_B, export
from press import rule, title


def rgb_colors(**colors):
    return {key: ImageColor.getrgb(value) for key, value in colors.items()}


X = {**POSTER, **rgb_colors(
    top='#e9dcff', bottom='#b9a1ff', masthead='#2b164b', imprint='#492674',
    subtitle='#331b54', panel='#292044', minorGrid='#382c56', grid='#62547d',
    gold='#c5ff78', warm='#ff90c1', sample='#69f4de', pale='#eee6ff',
    plane='#8765ff', frame='#a18bec', textWarm='#fcf2ff', textSec='#e0d2f6',
    muted='#c1b3d9', iconGround='#ac85ff'), 'stars': False}
Y = {**POSTER, 'iconGround': (214, 170, 96)}


class Case(NamedTuple):
    scene: str
    name: str
    headline: str
    measure: str
    value: str
    lines: tuple
    crop: tuple
    caption: str


CASES = (
    Case('hub', '黑石中枢', '从黑石中枢选一门课', '可选专题', '3',
         ('转动投影平面、抬升同心环，', '或给信标寻找近邻。'),
         (711, 310, 1185, 626), '中枢面板上的三门课'),
    Case('projection', '投影与 PCA', '八个样本落在四处', '样本数 → 落点数', '8 → 4',
         ('点选样本 1 和 2，', '它们共享同一组二维坐标。'),
         (1048, 448, 1240, 576), '右板上共享的投影点'),
    Case('mapping', '显式特征映射', '把同心环抬到不同高度', '符合分类目标的样本', '8 / 8',
         ('抬升程度调到 1，', '高度为 4 的平面分开两类。'),
         (1115, 317, 1445, 537), '原空间中的圆形边界'),
    Case('knn', '距离与 KNN', '横轴尺度减半，近邻换了', 'A 票数 ∶ B 票数', '3 ∶ 0',
         ('固定 K = 3，横轴缩至一半。', 'A1、A2、A3 成为近邻。'),
         (1110, 317, 1440, 537), '原坐标中的等距椭圆'),
)


def detail(case, palette):
    im = Image.new('RGB', (2560, 1440), palette['top'])
    title(im, 62, 42, '维迹    /    DIMENSIONAL TRACES', 31, palette['imprint'], spacing=2)
    title(im, 2498, 42, case.name, 33, palette['imprint'], anchor='r')
    rule(im, (64, 104), (2496, 104), palette['imprint'])
    title(im, 59, 124, case.headline, 101, palette['masthead'], SERIF_B)

    # The main view stays at native resolution. The excerpt is the only resized region.
    with Image.open(MEDIA / f'p15-rc2-{case.scene}.png') as source:
        frame = source.convert('RGB')
    if frame.size != (1920, 1080):
        raise ValueError(f'Unexpected RC2 frame dimensions for {case.scene}: {frame.size}')
    im.paste(frame, (64, 256))
    draw = ImageDraw.Draw(im)
    draw.rectangle((63, 255, 1984, 1336), outline=palette['imprint'], width=1)
    draw.rectangle((2008, 256, 2496, 1335), fill=palette['panel'])
    x = 2040
    title(im, x, 309, case.measure, 33, palette['textSec'])
    title(im, x - 4, 385, case.value, 118, palette['gold'])
    rule(im, (x, 569), (2464, 569), palette['frame'])
    for i, line in enumerate(case.lines):
        title(im, x, 621 + 62*i, line, 31, palette['textWarm'], SANS_R)
    inset = frame.crop(case.crop).resize((426, 284), Image.Resampling.LANCZOS)
    im.paste(inset, (2039, 844))
    draw.rectangle((2038, 843, 2465, 1128), outline=palette['frame'])
    title(im, x, 1162, case.caption, 32, palette['textWarm'], SANS_B)
    title(im, x, 1227, '同帧局部', 25, palette['muted'], SANS_R)
    title(im, 65, 1366, 'PICO OS 6.2 模拟器实景   /   RC2', 29, palette['imprint'])
    return im


def render(name, palette):
    print(export(f_icon(palette['iconGround'], palette['panel'], palette['pale'],
                        palette['gold'] if name == 'X_neon' else palette['sample'],
                        align_right=True), name, 'icon'))
    for kind, draw in [('square', c_square), ('wide', c_wide)]:
        if name == 'Y_station':
            # C already uses the project palette. Keep its original typography and JPEG bytes.
            copyfile(series_dir('C_geometry') / NAMES[kind], series_dir(name) / NAMES[kind])
        else:
            print(export(draw(palette), name, kind))
    for index, case in enumerate(CASES, start=1):
        print(export(detail(case, palette), name, 'detail', f'detail_{index:02d}_2560x1440.jpg'))


if __name__ == '__main__':
    render('X_neon', X)
    render('Y_station', Y)
