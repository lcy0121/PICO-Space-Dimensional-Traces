'''Candidate C line-art diagrams for the three lessons: projection, feature lift, nearest neighbours. Pure Pillow.'''
import math
from PIL import ImageDraw
from common import C
from fx import aa, line, glow

CHART = {**C, 'panel': (10, 14, 22), 'minorGrid': (18, 28, 40)}
# beacons from design.md 4.3: (id, x, y, is_class_B)
BEACONS = [('A1', .75, 0, 0), ('A2', 1.1, .45, 0), ('A3', 1.2, -.4, 0), ('B1', .1, 1, 1), ('B2', -.1, -1.1, 1)]


def pt(box):
    x0, y0, x1, y1 = box
    return lambda u, v: (x0 + (x1 - x0) * u, y0 + (y1 - y0) * v)


def kk(box):
    return max(.45, (box[2] - box[0]) / 740)


def panel(img, box, r=26, palette=CHART):
    x0, y0, x1, y1 = box
    d = ImageDraw.Draw(img)
    d.rounded_rectangle(box, r, fill=palette['panel'], outline=palette['gold'], width=3)
    step = (x1 - x0) / 10
    for i in range(1, 10):
        d.line((x0 + i * step, y0 + 8, x0 + i * step, y1 - 8), fill=palette['minorGrid'], width=1)
    y = y0 + step
    while y < y1 - 8:
        d.line((x0 + 8, y, x1 - 8, y), fill=palette['minorGrid'], width=1)
        y += step


def dot(img, x, y, r, col, fill=True):
    if fill:
        glow(img, x, y, r * 2.4, col, .55)
    ImageDraw.Draw(img).ellipse((x - r, y - r, x + r, y + r), fill=col if fill else None, outline=col, width=max(2, int(r * .3)))


def sq(img, x, y, r, col, fill=True):
    if fill:
        glow(img, x, y, r * 2.4, col, .55)
    ImageDraw.Draw(img).rectangle((x - r, y - r, x + r, y + r), fill=col if fill else None, outline=col, width=max(2, int(r * .3)))


def dash(img, p, q, w, col, n=14, alpha=210):
    for i in range(0, n, 2):
        a, b = i / n, (i + 1) / n
        line(img, [(p[0] + (q[0] - p[0]) * a, p[1] + (q[1] - p[1]) * a), (p[0] + (q[0] - p[0]) * b, p[1] + (q[1] - p[1]) * b)], w, col, alpha)


def quad(img, pts, fill, edge, w):
    def fn(d, Q, S):
        d.polygon([Q(*p) for p in pts], fill=fill)
        d.line([Q(*p) for p in pts + pts[:1]], fill=edge, width=max(1, int(w * S)))
    aa(img, fn, (min(p[0] for p in pts) - 8, min(p[1] for p in pts) - 8, max(p[0] for p in pts) + 8, max(p[1] for p in pts) + 8), 2)


def projection(img, box, palette=CHART):
    '''Points above a tilted plane drop vertically onto it; two points share one footprint.'''
    P, k = pt(box), kk(box)
    quad(img, [P(.10, .70), P(.72, .62), P(.94, .84), P(.32, .94)], palette['plane'] + (70,), palette['frame'] + (235,), 4 * k)
    for (fu, fv), hs in (((.36, .80), [.30, .54]), ((.64, .74), [.34]), ((.52, .88), [.28]), ((.80, .80), [.42])):
        px, py = P(fu, fv)
        sq(img, px, py, 10 * k, palette['pale'], False)
        for h in hs:
            top = (px, py - h * (box[3] - box[1]))
            dash(img, top, (px, py), 2.5 * k, palette['pale'])
            dot(img, top[0], top[1], 13 * k, palette['sample'])


def lift(img, box, palette=CHART):
    '''Inner ring stays low, outer ring is lifted by t(x^2+y^2); a gold plane separates them.'''
    P, k = pt(box), kk(box)
    cx, cy, rx, ry, H = .50, .78, .42, .13, .52
    for r in (1.0, .4):
        ring = [(cx + r * rx * math.cos(i * math.pi / 30), cy + r * ry * math.sin(i * math.pi / 30)) for i in range(61)]
        line(img, [P(*p) for p in ring], (3 if r == 1 else 2) * k, palette['frame'], 150)
    quad(img, [P(.04, .50), P(.70, .40), P(.96, .52), P(.30, .62)], palette['gold'] + (46,), palette['gold'] + (230,), 3 * k)
    hh = box[3] - box[1]
    for i in range(4):
        t = math.radians(45 + 90 * i)
        bx, by = P(cx + .4 * rx * math.cos(t), cy + .4 * ry * math.sin(t))
        top = by - H * .16 * hh
        sq(img, bx, by, 8 * k, palette['sample'], False)
        dash(img, (bx, by), (bx, top), 2.5 * k, palette['sample'])
        sq(img, bx, top, 11 * k, palette['sample'])
    for i in range(6):
        t = math.radians(30 + 60 * i)
        bx, by = P(cx + rx * math.cos(t), cy + ry * math.sin(t))
        top = by - H * hh
        dot(img, bx, by, 8 * k, palette['warm'], False)
        dash(img, (bx, by), (bx, top), 2.5 * k, palette['warm'])
        dot(img, bx, top, 12 * k, palette['warm'])


def knn(img, box, palette=CHART):
    '''K=3, x scale 0.5: the gold ellipse passes through the third neighbour A3 (weighted distance 0.7211).'''
    k = kk(box)
    x0, y0, x1, y1 = box
    cx, cy = (x0 + x1) / 2, (y0 + y1) / 2
    u = min((x1 - x0) * .46 / 1.5, (y1 - y0) * .44 / 1.2)
    d = ImageDraw.Draw(img)
    d.line((x0 + 14, cy, x1 - 14, cy), fill=palette['grid'], width=max(1, int(2 * k)))
    d.line((cx, y0 + 14, cx, y1 - 14), fill=palette['grid'], width=max(1, int(2 * k)))
    rx, ry = .7211 / .5 * u, .7211 * u
    line(img, [(cx + rx * math.cos(i * math.pi / 36), cy + ry * math.sin(i * math.pi / 36)) for i in range(73)], 4 * k, palette['gold'])
    for name, bx, by, b in BEACONS:
        if not b:
            line(img, [(cx, cy), (cx + bx * u, cy - by * u)], 3 * k, palette['gold'], 190)
    for name, bx, by, b in BEACONS:
        x, y = cx + bx * u, cy - by * u
        if b:
            dot(img, x, y, 13 * k, palette['warm'])
        else:
            sq(img, x, y, 12 * k, palette['sample'])
    line(img, [(cx - 20 * k, cy), (cx + 20 * k, cy)], 5 * k, palette['pale'])
    line(img, [(cx, cy - 20 * k), (cx, cy + 20 * k)], 5 * k, palette['pale'])
