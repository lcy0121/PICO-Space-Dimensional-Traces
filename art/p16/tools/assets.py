# P16 artwork locations and upload specifications.
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SELECTED = 'Y_station'
ARCHIVED = ('A_monolith', 'B_observatory', 'C_geometry', 'D_orbital',
            'E_projection', 'F_signal', 'X_neon')


def series_dir(series):
    if series == SELECTED:
        return ROOT / 'selected' / series
    if series in ARCHIVED:
        return ROOT / 'archive' / series
    raise ValueError(f'Unknown P16 art series: {series}')


# P16-T01 platform spec: kind -> (width, height, max bytes). Limits use decimal MB, stricter than MiB.
SPEC = {'icon': (1024, 1024, 4_000_000), 'wide': (2560, 1440, 5_000_000),
        'square': (1024, 1024, 5_000_000), 'detail': (2560, 1440, 5_000_000)}
NAMES = {'icon': 'icon_1024.jpg', 'wide': 'poster_wide_2560x1440.jpg',
         'square': 'poster_square_1024.jpg', 'detail': 'detail_01_2560x1440.jpg'}
