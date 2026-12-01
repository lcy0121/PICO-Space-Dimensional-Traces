'''Candidate A monolith: original composition drawn from the P10 palette. No screenshots, no third-party assets.'''
import os
import sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from PIL import ImageDraw
from common import C, font, tw, SERIF_B, SANS_B, SANS_R, text, vignette, export
from fx import vgrad, glow, stars, aa, arc

CAND = 'A_monolith'
PTS = [(.22, -.2, 0), (.6, -.27, 0), (.82, 0, 0), (.45, .08, 0), (.66, .26, 1)]
CARDS = [('01', '投影与 PCA', '压成二维时，保留了什么，又丢失了什么？'),
         ('02', '显式非线性特征映射', '换一种表示，为什么更容易分开？'),
         ('03', '距离与 KNN', '同一个信标，为什么会得到两种预测？')]


def fit(img, xy, s, path, size, maxw, fill, anchor='l', sp=0):
    while tw(s, font(path, size), sp) > maxw:
        size -= 2
    return text(img, xy, s, font(path, size), fill, anchor, sp)


def scene(w, h, seed, ex, ey, er, rx, ry, r0, floor_y=0):
    img = vgrad(w, h, (6, 9, 17), (3, 4, 9))
    stars(img, seed, w * h // 3500)
    glow(img, ex, ey, er * 1.15, C['warm'], .3)
    ImageDraw.Draw(img).ellipse((ex - er, ey - er, ex + er, ey + er), fill=(5, 7, 12))
    arc(img, ex, ey, er, max(3, er // 55), C['gold'], 200, 340)
    for i, (wd, col, al) in enumerate(((10, (38, 46, 60), 255), (3, C['gold'], 200), (14, (30, 37, 50), 255), (2, C['frame'], 150))):
        arc(img, rx, ry, r0 + i * (er // 6), wd, col, 195, 345, al)
    if floor_y:
        img.paste(vgrad(w, h - floor_y, (17, 22, 32), (3, 4, 8)), (0, floor_y))
        ImageDraw.Draw(img).line((0, floor_y, w, floor_y), fill=(120, 96, 56), width=2)
    return img


def monolith(img, cx, base, h):
    w = h * .34
    d = w * .36
    x0, x1, y0 = int(cx - w / 2), int(cx + w / 2), int(base - h)
    glow(img, cx, base - h / 2, h * .6, C['warm'], .1)
    img.paste(vgrad(x1 - x0, int(h), (50, 60, 80), (20, 25, 35)), (x0, y0))
    dr = ImageDraw.Draw(img)
    dr.polygon([(x1, y0), (x1 + d, y0 - d * .45), (x1 + d, base - d * .45), (x1, base)], fill=(12, 16, 23))
    dr.polygon([(x0, y0), (x0 + d, y0 - d * .45), (x1 + d, y0 - d * .45), (x1, y0)], fill=(70, 84, 106))
    dr.rectangle((x0, y0, x0 + max(2, int(w * .03)), base), fill=(66, 78, 98))
    sx, sw = int(cx - w * .02), max(4, int(w * .045))
    glow(img, sx + sw / 2, base - h / 2, h * .3, C['warm'], .55)
    dr = ImageDraw.Draw(img)
    dr.rectangle((sx, int(y0 + h * .13), sx + sw, int(base - h * .13)), fill=C['warm'])
    p0, p1 = int(cx - w * .85), int(cx + w * .85 + d)
    dr.rectangle((p0, int(base), p1, int(base + h * .05)), fill=C['plinth'])
    dr.rectangle((p0, int(base), p1, int(base + max(2, h * .008))), fill=C['frame'])
    return x1 + d


def plane(img, x, cy, hgt):
    pw = hgt * .62
    pts = [(x, cy - hgt * .42), (x + pw, cy - hgt * .52), (x + pw, cy + hgt * .42), (x, cy + hgt * .5)]

    def fn(d, P, S):
        d.polygon([P(*p) for p in pts], fill=C['plane'] + (62,))
        d.line([P(*p) for p in pts + pts[:1]], fill=C['frame'] + (230,), width=int(3 * S))
    aa(img, fn, (x - 6, cy - hgt * .6, x + pw + 6, cy + hgt * .6), 2)
    for fx, fy, wm in PTS:
        px, py, r = x + pw * fx, cy + hgt * fy, hgt * .018
        col = C['warm'] if wm else C['sample']
        glow(img, px, py, hgt * .04, col, .7)
        ImageDraw.Draw(img).ellipse((px - r, py - r, px + r, py + r), fill=col)


def scrim(img, x0, ramp=280, peak=.85):
    '''Fade the scene toward the backdrop colour on the text side so orbit arcs and stars do not run through type.'''
    import numpy as np
    from PIL import Image
    k = (np.clip((np.arange(img.width) - x0) / ramp, 0, 1) * peak)[None, :, None]
    a = np.asarray(img, float) * (1 - k) + np.array(C['backdrop'], float) * k
    img.paste(Image.fromarray(a.astype(np.uint8)))


def card(img, x, y, w, h, n, title, q):
    ImageDraw.Draw(img).rounded_rectangle((x, y, x + w, y + h), 28, fill=(18, 23, 33), outline=C['gold'], width=3)
    text(img, (x + 56, y + 70), n, font(SERIF_B, 110), C['gold'])
    fit(img, (x + 300, y + 56), title, SANS_B, 64, w - 440, C['textWarm'])
    fit(img, (x + 300, y + 138), q, SANS_R, 44, w - 340, C['textSec'])
    text(img, (x + w - 50, y + 66), '开始探索', font(SANS_B, 34), C['warm'], 'r', 4)


def a_icon():
    img = scene(1024, 1024, 5, 500, 420, 250, 512, 1200, 640)
    monolith(img, 350, 760, 520)
    plane(img, 530, 500, 380)
    return img


def a_wide():
    img = scene(2560, 1440, 11, 760, 520, 330, 900, 1700, 1000, 1100)
    monolith(img, 760, 1130, 740)
    plane(img, 1010, 770, 500)
    scrim(img, 1250)
    text(img, (1490, 360), '维迹', font(SERIF_B, 300), C['textWarm'], 'l', 24, 4)
    text(img, (1494, 700), 'DIMENSIONAL TRACES', font(SANS_B, 60), C['gold'], 'l', 10)
    ImageDraw.Draw(img).line((1494, 800, 2350, 800), fill=C['gold'], width=3)
    fit(img, (1494, 840), '机器学习的几何之旅', SERIF_B, 88, 860, (240, 232, 214), 'l', 8)
    fit(img, (1494, 980), '投影与 PCA · 显式非线性特征映射 · 距离与 KNN', SANS_R, 44, 860, C['textSec'], 'l', 2)
    return img


def a_square():
    img = scene(1024, 1024, 21, 512, 330, 200, 512, 1000, 520, 680)
    monolith(img, 380, 710, 440)
    plane(img, 535, 500, 310)
    text(img, (512, 752), '维迹', font(SERIF_B, 110), C['textWarm'], 'm', 14, 3)
    fit(img, (512, 878), '机器学习的几何之旅', SERIF_B, 38, 860, (240, 232, 214), 'm', 6)
    text(img, (512, 940), 'DIMENSIONAL TRACES', font(SANS_B, 24), C['gold'], 'm', 8)
    return img


def a_detail():
    img = scene(2560, 1440, 31, 540, 560, 330, 540, 1750, 1000, 1180)
    monolith(img, 540, 1210, 760)
    scrim(img, 1100, 250)
    text(img, (1180, 150), '维迹', font(SERIF_B, 150), C['textWarm'], 'l', 12, 3)
    text(img, (1184, 330), 'DIMENSIONAL TRACES', font(SANS_B, 42), C['gold'], 'l', 8)
    for i, (n, t, q) in enumerate(CARDS):
        card(img, 1180, 460 + i * 290, 1200, 250, n, t, q)
    return img


if __name__ == '__main__':
    for kind, fn in (('icon', a_icon), ('wide', a_wide), ('square', a_square), ('detail', a_detail)):
        img = vignette(fn(), 1.8, .35 if kind == 'icon' else .5)
        print(kind, export(img, CAND, kind))
