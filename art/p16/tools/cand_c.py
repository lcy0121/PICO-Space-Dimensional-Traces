'''Candidate C three-lesson geometry: original line-art diagrams on black-gold panels. No screenshots.'''
import math
import os
import sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from PIL import ImageDraw
from common import C, font, SERIF_B, SANS_B, SANS_R, text, export
from fx import vgrad, glow, stars, arc, line
from cand_a import fit
from c_shapes import CHART, panel, projection, lift, knn, dot, sq

CAND = 'C_geometry'
CREAM, DIM = (240, 232, 214), (150, 168, 188)
LESSONS = [('01', '投影与 PCA', '压成二维时，保留了什么，又丢失了什么？', '点选样本，对照共享落点、重构与残差。', projection),
           ('02', '显式非线性特征映射', '换一种表示，为什么更容易分开？', '调抬升程度 t 和分隔高度 h，对照原空间边界。', lift),
           ('03', '距离与 KNN', '同一个信标，为什么会得到两种预测？', '改 K 或横轴尺度，看预测翻转。', knn)]


POSTER = {**CHART, 'top': (7, 10, 18), 'bottom': (3, 4, 9),
          'masthead': C['textWarm'], 'imprint': C['gold'], 'subtitle': CREAM,
          'muted': DIM, 'stars': True}


def base(w, h, seed, palette=POSTER):
    img = vgrad(w, h, palette['top'], palette['bottom'])
    if palette['stars']:
        stars(img, seed, w * h // 5000)
    return img


def c_icon():
    S, c = 1024, 512
    img = base(S, S, 8)
    glow(img, c, c, 420, C['warm'], .12)
    for r in (150, 390):
        arc(img, c, c, r, 3, C['frame'], alpha=120)
    for a0 in range(0, 360, 24):
        arc(img, c, c, 270, 6, C['gold'], a0, a0 + 14)
    for i in range(4):
        a = math.radians(45 + 90 * i)
        x, y = c + 150 * math.cos(a), c + 150 * math.sin(a)
        if i < 3:
            line(img, [(c, c), (x, y)], 4, C['gold'], 200)
        sq(img, x, y, 28, C['sample'])
    for i in range(8):
        a = math.radians(22.5 + 45 * i)
        dot(img, c + 390 * math.cos(a), c + 390 * math.sin(a), 32, C['warm'])
    line(img, [(c - 44, c), (c + 44, c)], 12, C['pale'])
    line(img, [(c, c - 44), (c, c + 44)], 12, C['pale'])
    return img


def c_wide(palette=POSTER, *, lessons=LESSONS, accents=None):
    img = base(2560, 1440, 41, palette)
    glow(img, 2000, 120, 700, palette['warm'], .10)
    text(img, (150, 70), '维迹', font(SERIF_B, 190), palette['masthead'], 'l', 20, 3)
    text(img, (640, 112), 'DIMENSIONAL TRACES', font(SANS_B, 52), palette['imprint'], 'l', 10)
    fit(img, (640, 190), '机器学习的几何之旅', SERIF_B, 84, 900, palette['subtitle'], 'l', 8)
    if accents:
        text(img, (2400, 113), '环轨观测站   /   交班笔记', font(SANS_B, 38), palette['imprint'], 'r', 4)
        text(img, (2400, 190), '下一班观察者', font(SERIF_B, 76), palette['subtitle'], 'r', 7)
    ImageDraw.Draw(img).line((150, 320, 2410, 320), fill=palette['imprint'], width=3)
    for i, (n, t, q, a, fn) in enumerate(lessons):
        x = 70 + i * 820
        accent = accents[i] if accents else palette['gold']
        panel(img, (x, 360, x + 780, 1340), palette=palette)
        fn(img, (x + 30, 400, x + 750, 1090), palette)
        text(img, (x + 40, 1120), n, font(SERIF_B, 70), accent)
        fit(img, (x + 170, 1128), t, SANS_B, 56, 570, accent if accents else palette['textWarm'])
        fit(img, (x + 40, 1230), q, SANS_R, 38, 700, palette['textSec'])
        fit(img, (x + 40, 1280), a, SANS_R, 30, 700, palette['muted'])
    return img


def c_square(palette=POSTER, *, lessons=LESSONS, accents=None):
    img = base(1024, 1024, 43, palette)
    text(img, (512, 36), '维迹', font(SERIF_B, 130), palette['masthead'], 'm', 14, 3)
    text(img, (512, 182), 'DIMENSIONAL TRACES', font(SANS_B, 26), palette['imprint'], 'm', 8)
    fit(img, (512, 228), '机器学习的几何之旅', SERIF_B, 42, 860, palette['subtitle'], 'm', 6)
    for i, (n, t, q, a, fn) in enumerate(lessons):
        y = 330 + i * 226
        accent = accents[i] if accents else palette['gold']
        panel(img, (42, y, 982, y + 202), 22, palette)
        fn(img, (54, y + 8, 254, y + 194), palette)
        text(img, (290, y + 26), n, font(SERIF_B, 46), accent)
        fit(img, (370, y + 30), t, SANS_B, 40, 590, accent if accents else palette['textWarm'])
        fit(img, (290, y + 100), q, SANS_R, 27, 670, palette['textSec'])
    return img


def c_detail():
    img = base(2560, 1440, 47)
    for i, (n, t, q, a, fn) in enumerate(LESSONS):
        y = 60 + i * 450
        panel(img, (80, y, 780, y + 410))
        fn(img, (96, y + 14, 764, y + 396))
        text(img, (860, y + 40), n, font(SERIF_B, 110), C['gold'])
        fit(img, (1040, y + 36), t, SANS_B, 84, 1380, C['textWarm'])
        text(img, (2480, y + 52), '开始探索', font(SANS_B, 40), C['warm'], 'r', 6)
        fit(img, (1040, y + 160), q, SANS_R, 52, 1440, C['textSec'])
        fit(img, (1040, y + 250), a, SANS_R, 44, 1440, DIM)
    return img


if __name__ == '__main__':
    for kind, fn in (('icon', c_icon), ('wide', c_wide), ('square', c_square), ('detail', c_detail)):
        print(kind, export(fn(), CAND, kind))
