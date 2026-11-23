"""A public control can exist while its native panel's pixels are missing."""
from pathlib import Path
import struct
import tempfile
import unittest
from surface_guard import assert_surface, sample_surface

class SurfaceGuardTest(unittest.TestCase):
    def setUp(self):self.base={'width':1920,'height':1080,'color':'172333','pixels':300000,'headerPixels':1000}
    def test_dense_controls_may_reduce_background_but_not_erase_the_panel(self):
        assert_surface(self.base,dict(self.base,pixels=230000))
        with self.assertRaisesRegex(AssertionError,'lost'):
            assert_surface(self.base,dict(self.base,pixels=1000))
    def test_an_already_damaged_baseline_cannot_make_later_damage_pass(self):
        with self.assertRaisesRegex(AssertionError,'baseline'):
            assert_surface(dict(self.base,pixels=1000),dict(self.base,pixels=1000))
    def test_different_views_or_colors_cannot_be_compared_as_equivalent(self):
        with self.assertRaises(AssertionError):assert_surface(self.base,dict(self.base,width=1280))
        with self.assertRaises(AssertionError):assert_surface(self.base,dict(self.base,color='000000'))
    def test_a_retained_background_cannot_hide_a_missing_fixed_header(self):
        with self.assertRaisesRegex(AssertionError,'header'):
            assert_surface(self.base,dict(self.base,headerPixels=0))

    def test_same_color_scenery_does_not_move_the_archive_title_probe(self):
        width, height = 320, 200
        graphite = bytes((33, 30, 29))  # BGR in a 24-bit bitmap
        rows = [bytearray(width * 3) for _ in range(height)]

        def paint(left, top, right, bottom, color):
            for y in range(top, bottom):
                rows[y][left * 3:right * 3] = color * (right - left)

        def write_bitmap(path):
            data = b''.join(reversed(rows))  # width * 3 is already four-byte aligned
            header = struct.pack('<2sIHHI', b'BM', 54 + len(data), 0, 0, 54)
            info = struct.pack('<IiiHH6I', 40, width, height, 1, 24, 0, len(data), 0, 0, 0, 0)
            path.write_bytes(header + info + data)

        paint(0, 0, 140, 3, graphite)                 # detached ceiling
        paint(64, 40, 256, 160, graphite)             # centered archive panel
        paint(70, 44, 102, 51, bytes((200, 220, 240)))
        with tempfile.TemporaryDirectory() as folder:
            path = Path(folder) / 'surface.bmp'
            write_bitmap(path)
            baseline = sample_surface(path)
            self.assertEqual(32 * 7, baseline['headerPixels'])
            assert_surface(baseline, baseline)
            paint(70, 44, 102, 51, graphite)
            paint(70, 95, 102, 102, bytes((200, 220, 240)))  # intact body text
            write_bitmap(path)
            with self.assertRaisesRegex(AssertionError, 'header'):
                assert_surface(baseline, sample_surface(path, baseline))
