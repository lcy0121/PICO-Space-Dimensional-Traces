'''Validate the selected and archived artwork. By default also refresh manifests and previews.'''
import argparse
import hashlib
import os
import sys
import xml.etree.ElementTree as ET
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from PIL import Image, ImageDraw
from assets import ARCHIVED, SELECTED, ROOT, SPEC, NAMES, series_dir

parser = argparse.ArgumentParser(description=__doc__)
mode = parser.add_mutually_exclusive_group()
mode.add_argument('--check', action='store_true', help='verify the two saved manifests without writing files')
mode.add_argument('--manifests-only', action='store_true', help='refresh manifests and preserve historical previews')
args = parser.parse_args()
pair = {'X_neon': 'X   电光紫与荧光青柠', 'Y_station': 'Y   黑金观测站'}
CANDS = [*ARCHIVED, SELECTED]


def path(series, kind):
    return series_dir(series) / NAMES[kind]


def rows_for(series):
    folder = series_dir(series)
    files = list(NAMES.items())
    if series in pair:
        files.extend(('detail', f'detail_{i:02d}_2560x1440.jpg') for i in range(2, 5))
    if {p.name for p in folder.iterdir()} != {name for _, name in files}:
        sys.exit(f'Unexpected or missing artwork in {folder}')
    for kind, filename in files:
        asset = folder / filename
        w, h, limit = SPEC[kind]
        size = asset.stat().st_size
        with Image.open(asset) as image:
            image.load()
            if image.format != 'JPEG' or image.size != (w, h) or size > limit:
                sys.exit(f'Invalid JPEG dimensions, format or size: {asset}')
        digest = hashlib.sha256(asset.read_bytes()).hexdigest()
        yield f'{digest}  {series}/{filename}  {w}x{h}  {size}'


manifests = {}
for group, series_names in [('selected', (SELECTED,)), ('archive', ARCHIVED)]:
    folder = ROOT / group
    if {p.name for p in folder.iterdir() if p.name != 'MANIFEST.txt'} != set(series_names):
        sys.exit(f'Unexpected or missing series in {folder}')
    rows = [row for series in series_names for row in rows_for(series)]
    manifests[folder / 'MANIFEST.txt'] = '\n'.join(rows) + '\n'
    print(f'{group}: {len(rows)} JPEGs')

if args.check:
    for manifest, contents in manifests.items():
        if not manifest.is_file() or manifest.read_text() != contents:
            sys.exit(f'Manifest mismatch: {manifest}')
    # The store artwork and the installed launcher must represent the same app.
    main = ROOT.parents[1] / 'app/src/main'
    app = ET.parse(main / 'AndroidManifest.xml').find('application')
    android = '{http://schemas.android.com/apk/res/android}'
    launchers = [entry for entry in app if entry.find(
        f"intent-filter/category[@{android}name='android.intent.category.LAUNCHER']") is not None]
    if len(launchers) != 1 or any(node.get(android + key) != '@mipmap/ic_launcher'
                                  for node in (app, *launchers) for key in ('icon', 'roundIcon')):
        sys.exit('Application and launcher must both declare the selected icon and round icon')
    if any(android + key in item.attrib for item in launchers[0].findall('intent-filter')
           for key in ('icon', 'roundIcon')):
        sys.exit('Launcher intent filter must inherit the activity icons')
    launcher = main / 'res/mipmap-nodpi/ic_launcher.jpg'
    if list(main.parent.glob('*/res/*/ic_launcher.*')) != [launcher] or (
            launcher.read_bytes() != path(SELECTED, 'icon').read_bytes()):
        sys.exit('Launcher must use the selected Vibe Lab icon without overrides')
    print('Launcher and round icon match the selected artwork')
    sys.exit(0)

for manifest, contents in manifests.items():
    manifest.write_text(contents)
if args.manifests_only:
    sys.exit(0)

from common import C, font, SANS_B, text

PRE = ROOT / 'previews'
PRE.mkdir(exist_ok=True)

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
        with Image.open(series_dir(candidate) / filename) as source:
            comparison.paste(source.resize(size, Image.Resampling.LANCZOS), (x + left, top))
        text(comparison, (x + left, top + size[1] + 8), caption, font(SANS_B, 21), '#dddde5')
comparison.save(os.path.join(PRE, 'overview_XY.png'))
print('sheets saved:', sorted(os.listdir(PRE)))
