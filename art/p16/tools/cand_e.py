"""E: a printed projection plate derived from the eight BOX_B samples."""
import os
import sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

from PIL import Image, ImageDraw

from common import SERIF_R, SANS_R, export
from press import capture, rule, title

NAME = 'E_projection'
PAPER, BLUE, ORANGE = '#f5efdc', '#193fa4', '#bb3e19'
INK, RULE = '#17294f', '#a1adc1'


def plate(size):
    # An oblique view of the centred BOX_B points (±3, ±2, ±1) and the xy plane.
    im = Image.new('RGBA', (2000, 2000))
    d = ImageDraw.Draw(im)

    def p(x, y, z=0):
        return (2 * (500 + 76*x - 64*y), 2 * (565 + 25*x + 39*y - 184*z))

    def dot(xy, radius, color, outline=None):
        x, y = xy
        d.ellipse((x-radius*2, y-radius*2, x+radius*2, y+radius*2),
                  fill=color, outline=outline, width=6)

    frame = [p(-3.85,-2.75), p(3.85,-2.75), p(3.85,2.75), p(-3.85,2.75)]
    lip = [(x, y+30) for x, y in frame]
    d.polygon([frame[i] for i in (1,2,3)] + [lip[i] for i in (3,2,1)], fill=BLUE)
    d.polygon(frame, fill='#d5e5ec', outline=BLUE, width=6)
    for x in range(-3, 4):
        d.line([p(x,-2.75), p(x,2.75)], fill='#7896b7', width=3)
    for y in range(-2, 3):
        d.line([p(-3.85,y), p(3.85,y)], fill='#7896b7', width=3)
    for x, y in [(-3,-2), (-3,2), (3,-2), (3,2)]:
        a, b, c = p(x,y,1), p(x,y), p(x,y,-1)
        d.line([a,b], fill=ORANGE, width=7)
        for step in range(0, 14, 2):
            d.line([p(x,y,-step/14), p(x,y,-(step+1)/14)], fill=ORANGE, width=6)
        dot(c, 14, PAPER, ORANGE)
        d.rectangle((b[0]-15,b[1]-15,b[0]+15,b[1]+15), fill=BLUE)
        dot(a, 18, ORANGE)
    return im.resize((size, size), Image.Resampling.LANCZOS)


def e_icon():
    im = Image.new('RGB', (2048, 2048), PAPER)
    d = ImageDraw.Draw(im)
    d.polygon([(210,1248),(1188,817),(1840,1115),(863,1567)], fill=BLUE)
    d.ellipse((943,1158,1105,1240), fill=PAPER)
    for y in (693, 837, 981):
        d.rectangle((996,y,1052,y+92), fill=ORANGE)
    d.ellipse((821,249,1227,655), fill=ORANGE)
    return im.resize((1024,1024), Image.Resampling.LANCZOS)


def e_wide():
    im = Image.new('RGB', (2560,1440), PAPER)
    title(im, 107, 74, '维迹', 83, BLUE, spacing=2)
    title(im, 330, 100, 'DIMENSIONAL TRACES', 31, INK, spacing=4)
    title(im, 2451, 107, '机器学习的几何之旅', 34, INK, SANS_R, anchor='r')
    rule(im, (110,207), (2450,207), BLUE, 3)
    diagram = plate(1280)
    im.paste(diagram, (1142,24), diagram)
    title(im, 106, 356, '投影与 PCA', 42, ORANGE)
    title(im, 95, 518, '投影之后，', 150, BLUE)
    title(im, 95, 741, '还剩下什么？', 150, BLUE)
    title(im, 109, 1062, '把八个样本投到一个平面上。', 50, INK, SERIF_R)
    rule(im, (110,1251), (2450,1251), RULE)
    title(im, 110, 1298, 'ORTHOGONAL PROJECTION', 33, BLUE, spacing=4)
    title(im, 2450, 1300, '八个样本   /   四个落点', 39, INK, anchor='r')
    return im


def e_square():
    im = Image.new('RGB', (1024,1024), PAPER)
    title(im, 52, 34, '维迹', 67, BLUE)
    title(im, 970, 63, 'DIMENSIONAL TRACES', 23, INK, spacing=3, anchor='r')
    rule(im, (54,134), (970,134), BLUE, 3)
    diagram = plate(780)
    im.paste(diagram, (135,23), diagram)
    title(im, 56, 709, '投影与 PCA', 30, ORANGE)
    title(im, 50, 777, '投影之后，还剩下什么？', 77, BLUE)
    rule(im, (55,903), (970,903), RULE)
    title(im, 54, 932, '机器学习的几何之旅', 33, INK, SERIF_R)
    return im


def e_detail():
    im = Image.new('RGB', (2560,1440), PAPER)
    title(im, 95, 85, '维迹   /   投影与 PCA', 43, BLUE)
    title(im, 91, 322, '八个样本', 132, BLUE)
    title(im, 91, 510, '四个落点', 132, BLUE)
    rule(im, (96,750), (798,750), RULE, 3)
    title(im, 98, 815, '点选一个原样本，', 55, INK, SERIF_R)
    title(im, 98, 910, '找出共享落点的另一个。', 55, INK, SERIF_R)
    title(im, 97, 1190, '图中样本 1 与 2 共享落点。', 43, ORANGE)
    title(im, 97, 1325, 'RC1 模拟器实景 · 局部放大', 30, INK, SANS_R)
    im.paste(capture('projection', (420,82,1640,1030), (1562,1214)), (899,116))
    return im


if __name__ == '__main__':
    for kind, draw in [('icon',e_icon), ('wide',e_wide), ('square',e_square), ('detail',e_detail)]:
        print(export(draw(), NAME, kind))
