'''Check P16 image formats, dimensions and file sizes, then write the manifest and previews.'''
import hashlib
import os
import sys
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from PIL import Image, ImageDraw
from common import ROOT, OUT, SPEC, NAMES, C, font, SANS_B, text

CANDS = sorted(d for d in os.listdir(OUT) if os.path.isdir(os.path.join(OUT, d)))
pair = {'X_neon': 'X   电光紫与荧光青柠', 'Y_station': 'Y   黑金观测站'}
required = {'A_monolith', 'B_observatory', 'C_geometry', 'D_orbital', 'E_projection', 'F_signal'} | pair.keys()
missing = required.difference(CANDS)
if missing:
    sys.exit('Missing candidate directories: ' + ', '.join(sorted(missing)))
PRE = os.path.join(ROOT, 'previews')
os.makedirs(PRE, exist_ok=True)


def path(c, kind):
    return os.path.join(OUT, c, NAMES[kind])


ok, manifest = True, []
for c in CANDS:
    files = list(NAMES.items())
    if c in pair:
        files.extend(('detail', f'detail_{i:02d}_2560x1440.jpg') for i in range(2, 5))
    for kind, filename in files:
        p = os.path.join(OUT, c, filename)
        if not os.path.exists(p):
            print('MISSING', c, kind)
            ok = False
            continue
        w, h, lim = SPEC[kind]
        size = os.path.getsize(p)
        with Image.open(p) as im:
            im.load()
            good = im.format == 'JPEG' and im.size == (w, h) and size <= lim
            ok = ok and good
            print('%-14s %-28s %s %dx%d %9d B (limit %d) %s' % (c, filename, im.format, im.width, im.height, size, lim, 'OK' if good else 'FAIL'))
        with open(p, 'rb') as source:
            digest = hashlib.sha256(source.read()).hexdigest()
        manifest.append('%s  %s/%s  %dx%d  %d' % (digest, c, filename, w, h, size))
if not ok:
    sys.exit(1)
open(os.path.join(OUT, 'MANIFEST.txt'), 'w').write('\n'.join(manifest) + '\n')

# sheet 1: every asset side by side, one row per candidate
cell = {'icon': (360, 360), 'square': (360, 360), 'wide': (640, 360), 'detail': (640, 360)}
G, LAB = 20, 56
W = G + sum(v[0] + G for v in cell.values())
sheet = Image.new('RGB', (W, G + len(CANDS) * (LAB + 360 + G)), (12, 14, 20))
for i, c in enumerate(CANDS):
    y = G + i * (LAB + 360 + G)
    text(sheet, (G, y + 6), c, font(SANS_B, 38), C['textWarm'])
    x = G
    for kind, (cw, ch) in cell.items():
        sheet.paste(Image.open(path(c, kind)).convert('RGB').resize((cw, ch), Image.LANCZOS), (x, y + LAB))
        x += cw + G
sheet.save(os.path.join(PRE, 'overview.png'))
second_series = ['D_orbital', 'E_projection', 'F_signal']
if all(c in CANDS for c in second_series):
    row_height = LAB + 360 + G
    new_sheet = Image.new('RGB', (W, G + len(second_series) * row_height), (12, 14, 20))
    for i, candidate in enumerate(second_series):
        top = G + CANDS.index(candidate) * row_height
        new_sheet.paste(sheet.crop((0, top, W, top + row_height)), (0, G + i * row_height))
    new_sheet.save(os.path.join(PRE, 'overview_DEF.png'))

# sheet 2: the icon at store-list sizes on a mid-grey page
sizes = (256, 128, 64, 48)
S2 = Image.new('RGB', (G + 420 + sum(s + G for s in sizes), G + len(CANDS) * (256 + G)), (30, 32, 38))
for i, c in enumerate(CANDS):
    y = G + i * (256 + G)
    text(S2, (G, y + 100), c, font(SANS_B, 38), C['textWarm'])
    x = G + 420
    for s in sizes:
        S2.paste(Image.open(path(c, 'icon')).convert('RGB').resize((s, s), Image.LANCZOS), (x, y + (256 - s) // 2))
        x += s + G
S2.save(os.path.join(PRE, 'icons_small.png'))

# Two columns put the same asset at the same height in each colourway.
comparison = Image.new('RGB', (1800, 996), '#18191e')
for col, (candidate, label) in enumerate(pair.items()):
    x = 26 + col * 898
    ink = '#d1baff' if col == 0 else '#ebc787'
    ImageDraw.Draw(comparison).line((x, 88, x + 848, 88), fill=ink, width=2)
    text(comparison, (x, 21), label, font(SANS_B, 39), ink)
    groups = [
        (NAMES['icon'], '图标', 0, 118, (170, 170)),
        (NAMES['square'], '方形海报', 192, 118, (170, 170)),
        (NAMES['wide'], '宽幅海报', 384, 118, (464, 261)),
    ]
    for i, topic in enumerate(('黑石中枢', '投影与 PCA', '显式特征映射', '距离与 KNN')):
        groups.append((f'detail_{i+1:02d}_2560x1440.jpg', topic,
                       (i % 2) * 432, 432 + (i // 2) * 278, (416, 234)))
    for filename, caption, left, top, size in groups:
        with Image.open(os.path.join(OUT, candidate, filename)) as source:
            comparison.paste(source.resize(size, Image.Resampling.LANCZOS), (x + left, top))
        text(comparison, (x + left, top + size[1] + 8), caption, font(SANS_B, 21), '#dddde5')
comparison.save(os.path.join(PRE, 'overview_XY.png'))
print('sheets saved:', sorted(os.listdir(PRE)))
