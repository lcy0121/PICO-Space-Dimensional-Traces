"""F: a two-colour signal chart for the KNN scale experiment."""
import math
import os
import sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

from PIL import Image, ImageDraw

from common import SANS_R, export
from c_shapes import BEACONS
from press import capture, rule, title

NAME = 'F_signal'
RED, BLACK, PAPER, LIME = '#fa6549', '#11272b', '#fff2d1', '#d6f174'
GRID, MUTED = '#3a5658', '#8fa6a1'


def signal(size, labels=True):
    # The shot uses K=3 and horizontal scale 0.5. Equal-distance contours
    # in original coordinates have twice the horizontal radius.
    im = Image.new('RGBA', (1800,1800))
    d = ImageDraw.Draw(im)
    center = 900
    d.ellipse((24,24,1776,1776), fill=BLACK)
    cutoff = math.hypot(0.5 * 1.2, -0.4)  # third neighbour A3
    unit = 485
    for factor in (.35, .66, 1., 1.16):
        ry = unit * cutoff * factor
        rx = 2 * ry
        box = (center-rx,center-ry,center+rx,center+ry)
        d.ellipse(box, outline=LIME if factor == 1 else GRID, width=8 if factor == 1 else 4)
    for theta in range(0,360,5):
        a = math.radians(theta)
        inner = 801 if theta % 30 == 0 else 819
        d.line([(center+inner*math.cos(a), center+inner*math.sin(a)),
                (center+835*math.cos(a), center+835*math.sin(a))], fill=MUTED, width=4)
    for name, x, y, is_b in BEACONS:
        px, py = center + x*unit, center - y*unit
        if not is_b:
            d.line([(center,center),(px,py)], fill=PAPER, width=7)
    for name, x, y, is_b in BEACONS:
        px, py = center + x*unit, center - y*unit
        bounds = (px-24,py-24,px+24,py+24)
        if is_b:
            d.ellipse(bounds, fill=RED)
        else:
            d.rectangle(bounds, fill=LIME)
        if labels:
            title(im, px+40, py-66, name, 40, PAPER)
    d.line((868,900,932,900), fill=PAPER, width=12)
    d.line((900,868,900,932), fill=PAPER, width=12)
    return im.resize((size,size), Image.Resampling.LANCZOS)


def f_icon(ground=RED, dial=BLACK, links=PAPER, nodes=LIME, *, align_right=False):
    im = Image.new('RGB', (2048,2048), ground)
    d = ImageDraw.Draw(im)
    d.ellipse((154,154,1894,1894), fill=dial)
    hub = (747,1050)
    right_y = hub[1] if align_right else 1003
    for x, y in [(1120,541),(1445,right_y),(1120,1490)]:
        d.line([hub,(x,y)], fill=links, width=66)
        d.rectangle((x-105,y-105,x+105,y+105), fill=nodes)
    d.rectangle((hub[0]-140,hub[1]-37,hub[0]+140,hub[1]+37),fill=ground)
    d.rectangle((hub[0]-37,hub[1]-140,hub[0]+37,hub[1]+140),fill=ground)
    return im.resize((1024,1024), Image.Resampling.LANCZOS)


def f_wide():
    im = Image.new('RGB', (2560,1440), RED)
    title(im, 103, 75, '维迹', 86, BLACK)
    title(im, 334, 103, 'DIMENSIONAL TRACES', 31, BLACK, spacing=4)
    rule(im, (108,220), (1113,220), BLACK, 3)
    title(im, 81, 231, 'KNN', 398, BLACK)
    title(im, 106, 760, '谁是最近邻？', 141, BLACK)
    title(im, 114, 1007, '改变横轴尺度，观察预测翻转。', 50, BLACK)
    rule(im, (110,1191), (1108,1191), BLACK, 3)
    title(im, 111, 1266, '机器学习的几何之旅', 42, BLACK, SANS_R)
    chart = signal(1270)
    im.paste(chart, (1210,43), chart)
    title(im, 1842, 1335, 'K = 3      /      横轴尺度 ×0.5', 33, BLACK, anchor='m')
    return im


def f_square():
    im = Image.new('RGB', (1024,1024), RED)
    title(im, 48, 37, '维迹', 66, BLACK)
    title(im, 975, 64, 'DIMENSIONAL TRACES', 25, BLACK, spacing=2, anchor='r')
    rule(im, (51,137), (973,137), BLACK, 3)
    title(im, 44, 158, 'KNN', 161, BLACK)
    title(im, 56, 413, '谁是', 69, BLACK)
    title(im, 54, 508, '最近邻？', 69, BLACK)
    chart = signal(640, labels=False)
    im.paste(chart, (357,262), chart)
    title(im, 54, 792, 'K = 3', 35, BLACK)
    title(im, 54, 851, '横轴尺度 ×0.5', 31, BLACK)
    rule(im, (52,927), (973,927), BLACK, 2)
    title(im, 53, 946, '机器学习的几何之旅', 29, BLACK, SANS_R)
    return im


def f_detail():
    im = Image.new('RGB', (2560,1440), BLACK)
    title(im, 106, 57, '维迹   /   距离与 KNN', 38, RED)
    title(im, 98, 142, '谁投出了这三票？', 118, PAPER)
    title(im, 2450, 206, 'K = 3      /      横轴尺度 ×0.5', 47, LIME, anchor='r')
    rule(im, (106,325), (2453,325), GRID, 3)
    for x, crop, label in [
        (107, (300,157,985,687), '加权坐标  /  三条连线指向近邻'),
        (1320, (933,177,1618,707), '原始坐标  /  等距轮廓随尺度改变')
    ]:
        im.paste(capture('knn', crop, (1130,874)), (x,365))
        title(im, x, 1264, label, 43, PAPER)
    title(im, 108, 1363, 'A1、A2、A3 各投一票，预测为 A 类。', 34, LIME)
    title(im, 2450, 1364, 'RC1 模拟器实景 · 同一帧的两个局部', 30, MUTED, anchor='r')
    return im


if __name__ == '__main__':
    for kind, draw in [('icon',f_icon), ('wide',f_wide), ('square',f_square), ('detail',f_detail)]:
        print(export(draw(), NAME, kind))
