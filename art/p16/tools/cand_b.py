'''Candidate B observatory: real RC1 emulator screenshots at native pixels or downscaled, on a blurred backdrop. The emblem icon is original.'''
import math
import os
import sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import numpy as np
from PIL import Image, ImageDraw, ImageFilter
from common import C, font, SERIF_B, SANS_B, SANS_R, text, cover, export, shot
from fx import vgrad, glow, stars, arc, line
from cand_a import fit

CAND = 'B_observatory'
SHOTS = {'hub': 'p15-rc1-hub.png', 'proj': 'p15-rc1-projection.png', 'map': 'p15-rc1-mapping.png', 'knn': 'p15-rc1-knn.png'}
CREAM = (240, 232, 214)
TILES = [('hub', '维迹 · 黑石中枢'), ('proj', '01 投影与 PCA'), ('map', '02 显式非线性特征映射'), ('knn', '03 距离与 KNN')]


def load(k):
    return Image.open(shot(SHOTS[k])).convert('RGB')


def backdrop(w, h, dim=.3, focus=.62):
    bg = cover(shot(SHOTS['hub']), w, h, focus, .5).filter(ImageFilter.GaussianBlur(36))
    return Image.fromarray((np.asarray(bg, float) * dim).astype(np.uint8))


def framed(img, im, x, y):
    '''Paste a screenshot with a soft warm glow and a gold hairline.'''
    glow(img, x + im.width / 2, y + im.height / 2, im.height * .55, C['warm'], .12)
    img.paste(im, (x, y))
    ImageDraw.Draw(img).rectangle((x - 2, y - 2, x + im.width + 1, y + im.height + 1), outline=C['gold'], width=2)


def b_icon():
    S, c = 1024, 512
    img = vgrad(S, S, (8, 11, 19), (3, 4, 8))
    stars(img, 7, 240)
    glow(img, c, c, 380, C['warm'], .2)
    arc(img, c, c, 400, 6, C['gold'])
    arc(img, c, c, 366, 2, C['frame'], alpha=170)
    for i in range(72):
        a, major = math.radians(i * 5), i % 6 == 0
        r0, r1 = 408, (444 if major else 424)
        line(img, [(c + r0 * math.cos(a), c + r0 * math.sin(a)), (c + r1 * math.cos(a), c + r1 * math.sin(a))], 4 if major else 2, C['gold'], 230 if major else 150)
    text(img, (c, c - 238), '维', font(SERIF_B, 470), C['textWarm'], 'm', 0, 0)
    for ang, col in ((-40, C['sample']), (150, C['warm'])):
        a = math.radians(ang)
        x, y = c + 366 * math.cos(a), c + 366 * math.sin(a)
        glow(img, x, y, 30, col, .8)
        ImageDraw.Draw(img).ellipse((x - 12, y - 12, x + 12, y + 12), fill=col)
    return img


def b_wide():
    img = backdrop(2560, 1440)
    stars(img, 3, 400)
    framed(img, load('hub'), 600, 180)
    cx = 300
    text(img, (cx, 300), '维迹', font(SERIF_B, 190), C['textWarm'], 'm', 14, 3)
    ImageDraw.Draw(img).line((70, 540, 530, 540), fill=C['gold'], width=3)
    fit(img, (cx, 570), 'DIMENSIONAL TRACES', SANS_B, 30, 470, C['gold'], 'm', 6)
    fit(img, (cx, 640), '机器学习的几何之旅', SERIF_B, 44, 470, CREAM, 'm', 4)
    for i, s in enumerate(('投影与 PCA', '显式非线性特征映射', '距离与 KNN')):
        fit(img, (cx, 760 + i * 58), s, SANS_R, 34, 470, C['textSec'], 'm', 2)
    return img


def b_square():
    img = backdrop(1024, 1024, .3, .5)
    stars(img, 5, 160)
    framed(img, load('hub').crop((380, 230, 1320, 910)), 42, 296)
    text(img, (512, 28), '维迹', font(SERIF_B, 128), C['textWarm'], 'm', 12, 3)
    fit(img, (512, 170), '机器学习的几何之旅', SERIF_B, 40, 860, CREAM, 'm', 6)
    text(img, (512, 228), 'DIMENSIONAL TRACES', font(SANS_B, 22), C['gold'], 'm', 8)
    return img


def b_detail():
    img = backdrop(2560, 1440, .22)
    stars(img, 9, 300)
    w, h, lab = 1120, 630, 56
    for i, (k, label) in enumerate(TILES):
        x, y = 148 + (i % 2) * (w + 24), 24 + (i // 2) * (h + lab + 14)
        framed(img, load(k).resize((w, h), Image.LANCZOS), x, y)
        text(img, (x + 4, y + h + 10), label, font(SANS_B, 38), C['textWarm'])
    return img


if __name__ == '__main__':
    for kind, fn in (('icon', b_icon), ('wide', b_wide), ('square', b_square), ('detail', b_detail)):
        print(kind, export(fn(), CAND, kind))
