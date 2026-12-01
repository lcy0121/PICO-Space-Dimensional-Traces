"""Print-layout helpers for the second series of P16 candidates."""
from functools import lru_cache

from PIL import Image, ImageDraw

from common import SANS_B, font, shot, text


@lru_cache(maxsize=96)
def face(path, size):
    return font(path, size)


def title(im, x, y, words, size, color, style=SANS_B, spacing=0, anchor='l'):
    text(im, (x, y), words, face(style, size), color, anchor, spacing)


def rule(im, p, q, color, width=2):
    ImageDraw.Draw(im).line([p, q], fill=color, width=width)


def capture(name, crop=None, size=None):
    with Image.open(shot('p15-rc1-' + name + '.png')) as source:
        im = source.convert('RGB')
    if crop:
        im = im.crop(crop)
    if size and size != im.size:
        im = im.resize(size, Image.Resampling.LANCZOS)
    return im
