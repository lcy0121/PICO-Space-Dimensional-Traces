'''P16 art effects: gradients, glows, stars, supersampled shapes. Pure Pillow + numpy.'''
import random

import numpy as np
from PIL import Image, ImageDraw

from common import C


def vgrad(w, h, top, bottom):
    t = np.linspace(0, 1, h)[:, None, None]
    a = np.array(top, float) * (1 - t) + np.array(bottom, float) * t
    return Image.fromarray(np.repeat(a, w, axis=1).astype(np.uint8))


def glow(img, cx, cy, r, color, strength=1.0):
    '''Screen-blend a soft radial glow into an RGB image, in place.'''
    x0, y0 = max(int(cx - 2.5 * r), 0), max(int(cy - 2.5 * r), 0)
    x1, y1 = min(int(cx + 2.5 * r), img.width), min(int(cy + 2.5 * r), img.height)
    if x1 <= x0 or y1 <= y0:
        return
    yy, xx = np.mgrid[y0:y1, x0:x1]
    k = np.exp(-((xx - cx) ** 2 + (yy - cy) ** 2) / (2 * (r / 1.6) ** 2))[..., None] * strength
    base = np.asarray(img.crop((x0, y0, x1, y1)), float) / 255
    add = np.clip(np.array(color, float) / 255 * k, 0, 1)
    img.paste(Image.fromarray((255 * (1 - (1 - base) * (1 - add))).astype(np.uint8)), (x0, y0))


def stars(img, seed, n, box=None, warm=0.25):
    rnd = random.Random(seed)
    x0, y0, x1, y1 = box or (0, 0, img.width, img.height)
    d = ImageDraw.Draw(img)
    for _ in range(n):
        x, y, b = rnd.uniform(x0, x1), rnd.uniform(y0, y1), rnd.random() ** 3
        col = C['warm'] if rnd.random() < warm else (205, 222, 255)
        r = 0.6 + 1.5 * b
        d.ellipse((x - r, y - r, x + r, y + r), fill=tuple(int(c * (0.25 + 0.75 * b)) for c in col))


def aa(img, fn, box=None, ss=3):
    '''Antialiased drawing. fn(d, P, S) draws on a supersampled RGBA tile: P maps canvas (x, y) to tile coords, S scales widths.'''
    x0, y0, x1, y1 = box or (0, 0, img.width, img.height)
    x0, y0, x1, y1 = max(int(x0), 0), max(int(y0), 0), min(int(x1), img.width), min(int(y1), img.height)
    if x1 <= x0 or y1 <= y0:
        return
    tile = Image.new('RGBA', ((x1 - x0) * ss, (y1 - y0) * ss), (0, 0, 0, 0))
    fn(ImageDraw.Draw(tile), lambda x, y: ((x - x0) * ss, (y - y0) * ss), ss)
    base = img.crop((x0, y0, x1, y1)).convert('RGBA')
    base.alpha_composite(tile.resize((x1 - x0, y1 - y0), Image.LANCZOS))
    img.paste(base.convert('RGB'), (x0, y0))


def arc(img, cx, cy, r, width, color, a0=0, a1=360, alpha=255):
    m = r + width + 3

    def draw(d, P, S):
        d.arc([*P(cx - r, cy - r), *P(cx + r, cy + r)], a0, a1, fill=tuple(color) + (alpha,), width=max(1, int(width * S)))
    aa(img, draw, (cx - m, cy - m, cx + m, cy + m), 4 if r < 250 else 2)


def line(img, pts, width, color, alpha=255):
    xs, ys = [p[0] for p in pts], [p[1] for p in pts]
    m = width + 3

    def draw(d, P, S):
        d.line([P(*p) for p in pts], fill=tuple(color) + (alpha,), width=max(1, int(width * S)), joint='curve')
    aa(img, draw, (min(xs) - m, min(ys) - m, max(xs) + m, max(ys) + m), 3)


def spark(img, x, y, size, color, alpha=220):
    '''Four-point star flare with a soft core glow.'''
    def draw(d, P, S):
        for dx, dy in ((1, 0), (0, 1)):
            d.line([P(x - dx * size, y - dy * size), P(x + dx * size, y + dy * size)], fill=tuple(color) + (alpha,), width=max(1, int(1.4 * S)))
    aa(img, draw, (x - size - 2, y - size - 2, x + size + 2, y + size + 2), 3)
    glow(img, x, y, size * 0.35, color, 0.6)
