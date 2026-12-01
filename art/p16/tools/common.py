'''P16 art helpers: palette, fonts, text, screenshot crop, vignette, JPEG export. Pure Pillow + numpy, no third-party assets.'''
import math
import os
from pathlib import Path

import numpy as np
from PIL import Image, ImageDraw, ImageFont

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
MEDIA = Path(ROOT).parents[1] / 'media'
OUT = os.path.join(ROOT, 'candidates')
def cjk_faces():
    configured = os.environ.get('DT_CJK_FONT_DIR')
    folders = [Path(configured)] if configured else [
        Path('/usr/share/fonts/opentype/noto'), Path.home() / '.cache/babeldoc/fonts'
    ]
    for folder in folders:
        for template in ('Noto{}CJK-{}.ttc', 'SourceHan{}CN-{}.ttf'):
            faces = [folder / template.format(family, weight)
                     for family in ('Serif', 'Sans') for weight in ('Bold', 'Regular')]
            if all(face.is_file() for face in faces):
                return faces
    raise FileNotFoundError('Set DT_CJK_FONT_DIR to a folder with the four Noto CJK or Source Han CN faces.')


SERIF_B, SERIF_R, SANS_B, SANS_R = cjk_faces()
# P16-T01 platform spec: kind -> (width, height, max bytes). Limits use decimal MB, stricter than MiB.
SPEC = {'icon': (1024, 1024, 4_000_000), 'wide': (2560, 1440, 5_000_000),
        'square': (1024, 1024, 5_000_000), 'detail': (2560, 1440, 5_000_000)}
NAMES = {'icon': 'icon_1024.jpg', 'wide': 'poster_wide_2560x1440.jpg',
         'square': 'poster_square_1024.jpg', 'detail': 'detail_01_2560x1440.jpg'}
# colours copied from P10 palette.json so the art matches the accepted black-gold scene
C = dict(backdrop=(4, 6, 11), stone=(36, 45, 60), plinth=(19, 24, 33), warm=(255, 168, 74),
         sample=(76, 212, 242), selected=(255, 255, 212), pale=(255, 245, 184), frame=(97, 145, 184),
         plane=(51, 153, 199), grid=(41, 74, 102), gold=(214, 170, 96), textWarm=(255, 204, 135),
         textSec=(188, 205, 221))


def shot(name):
    return MEDIA / name


def font(path, size):
    return ImageFont.truetype(path, size, index=2 if Path(path).suffix == '.ttc' else 0)


def tw(s, f, sp=0):
    return sum(f.getlength(ch) for ch in s) + sp * (len(s) - 1)


def text(img, xy, s, f, fill, anchor='l', sp=0, shadow=0):
    '''Letter-spaced text. anchor l/m/r applies to x. y is the top of the em box, so a CJK glyph spans y..y+size.
    (The default Pillow anchor starts the glyph 0.28em lower than y, which made titles run into the line below.)'''
    x, y = xy
    base = y + 0.88 * f.size  # Noto CJK keeps its baseline 0.88em below the top of the em box
    w = tw(s, f, sp)
    x = x - w / 2 if anchor == 'm' else x - w if anchor == 'r' else x
    d = ImageDraw.Draw(img)
    for ch in s:
        if shadow:
            d.text((x + shadow, base + shadow), ch, font=f, fill=(0, 0, 0), anchor='ls')
        d.text((x, base), ch, font=f, fill=fill, anchor='ls')
        x += f.getlength(ch) + sp
    return w


def cover(path, w, h, fx=0.5, fy=0.5, zoom=1.0):
    '''Crop a real screenshot to w:h around focus (fx, fy) in 0..1, zoom >= 1, then resize. Only scales real pixels.'''
    im = Image.open(path).convert('RGB')
    sw, sh = im.size
    s = max(w / sw, h / sh) * zoom
    cw, ch = w / s, h / s
    x0 = min(max(fx * sw - cw / 2, 0), sw - cw)
    y0 = min(max(fy * sh - ch / 2, 0), sh - ch)
    return im.crop((int(x0), int(y0), int(x0 + cw), int(y0 + ch))).resize((w, h), Image.LANCZOS)


def vignette(img, power=1.6, amount=0.65):
    w, h = img.size
    yy, xx = np.mgrid[0:h, 0:w]
    d = np.sqrt(((xx - w / 2) / (w / 2)) ** 2 + ((yy - h / 2) / (h / 2)) ** 2) / math.sqrt(2)
    k = 1 - amount * np.clip(d, 0, 1) ** power
    return Image.fromarray((np.asarray(img.convert('RGB'), float) * k[..., None]).astype(np.uint8))


def export(img, cand, kind, name=None):
    '''Check the size against SPEC, then save a JPEG that fits the byte limit. Returns (path, bytes, quality).'''
    w, h, limit = SPEC[kind]
    assert img.size == (w, h), (kind, img.size)
    d = os.path.join(OUT, cand)
    os.makedirs(d, exist_ok=True)
    p = os.path.join(d, name or NAMES[kind])
    for q in (95, 92, 88, 84, 80, 74):
        img.convert('RGB').save(p, 'JPEG', quality=q, subsampling=0, optimize=True)
        if os.path.getsize(p) <= limit:
            break
    return p, os.path.getsize(p), q
