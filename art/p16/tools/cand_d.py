"""D: an observatory porthole, the RC1 hub and its own launcher icon."""
import math
import os
import sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

from PIL import Image, ImageDraw

from common import ROOT, SERIF_B, SERIF_R, SANS_R, export
from fx import arc, stars, vgrad
from press import capture, rule, title

NAME = 'D_orbital'
IVORY, BRASS, DIM = '#f4e8cb', '#e1ae70', '#a8b8b5'
EDGE = (103, 132, 133)


def sky(size):
    im = vgrad(*size, (7, 22, 29), (12, 39, 46))
    stars(im, 941, int(size[0] * size[1] / 5800))
    return im


def porthole(im, cx, cy, radius):
    diameter = radius * 2
    frame = capture('hub', (1195, 0, 1820, 625), (diameter, diameter))
    mask = Image.new('L', (diameter * 2, diameter * 2))
    ImageDraw.Draw(mask).ellipse((0, 0, mask.width - 1, mask.height - 1), fill=255)
    im.paste(frame, (cx - radius, cy - radius), mask.resize(frame.size, Image.Resampling.LANCZOS))
    arc(im, cx, cy, radius + 1, 3, (228, 191, 134))
    arc(im, cx, cy, radius * 1.075, 2, EDGE)
    arc(im, cx, cy, radius * 1.20, 1.5, EDGE, 150, 324, 135)
    d = ImageDraw.Draw(im)
    for degree in range(0, 360, 3):
        angle = math.radians(degree)
        tick = radius * (.045 if degree % 30 == 0 else .012)
        r0 = radius * 1.075
        a = (cx + r0 * math.cos(angle), cy + r0 * math.sin(angle))
        b = (a[0] + tick * math.cos(angle), a[1] + tick * math.sin(angle))
        d.line([a, b], fill=BRASS if degree % 30 == 0 else EDGE, width=2)


def d_wide():
    im = sky((2560, 1440))
    porthole(im, 1802, 695, 572)
    title(im, 116, 110, '环轨观测站', 38, BRASS, spacing=8)
    title(im, 117, 177, 'ORBITAL OBSERVATORY', 25, DIM, spacing=7)
    title(im, 88, 385, '维迹', 340, IVORY, SERIF_B, 4)
    title(im, 122, 790, 'DIMENSIONAL TRACES', 46, BRASS, SERIF_R, 7)
    rule(im, (120, 923), (850, 923), EDGE)
    title(im, 120, 977, '机器学习的几何之旅', 71, IVORY, SERIF_R, 2)
    title(im, 120, 1262, '投影与 PCA    /    特征映射    /    距离与 KNN', 35, DIM, SANS_R)
    return im


def d_square():
    im = sky((1024, 1024))
    porthole(im, 713, 330, 295)
    title(im, 60, 66, '环轨观测站', 29, BRASS, spacing=4)
    title(im, 62, 119, 'ORBITAL', 18, DIM, spacing=3)
    title(im, 62, 148, 'OBSERVATORY', 18, DIM, spacing=3)
    title(im, 43, 527, '维迹', 201, IVORY, SERIF_B, 7)
    title(im, 65, 774, 'DIMENSIONAL TRACES', 32, BRASS, SERIF_R, 5)
    rule(im, (64, 852), (960, 852), EDGE)
    title(im, 63, 891, '机器学习的几何之旅', 49, IVORY, SERIF_R, 2)
    return im


def d_detail():
    im = sky((2560, 1440))
    im.paste(capture('hub', (0, 95, 1920, 920), (2560, 1100)), (0, 0))
    rule(im, (0, 1099), (2560, 1099), BRASS, 4)
    title(im, 98, 1142, '黑石中枢', 116, IVORY, SERIF_B, 3)
    title(im, 106, 1324, '维迹   /   DIMENSIONAL TRACES', 26, BRASS, spacing=2)
    rule(im, (948, 1169), (948, 1366), EDGE)
    title(im, 1035, 1170, '从观测站选择你的第一堂实验课。', 60, IVORY, SERIF_R)
    title(im, 1038, 1290, '投影与 PCA    /    显式特征映射    /    距离与 KNN', 39, DIM, SANS_R)
    title(im, 2448, 1380, 'RC1 模拟器实景 · 裁切', 23, DIM, anchor='r')
    return im


if __name__ == '__main__':
    with Image.open(os.path.join(ROOT, 'source', 'rc1-launcher-1024.png')) as icon:
        print(export(icon, NAME, 'icon'))
    for kind, draw in [('wide', d_wide), ('square', d_square), ('detail', d_detail)]:
        print(export(draw(), NAME, kind))
