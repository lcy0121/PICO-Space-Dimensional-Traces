"""A public control can exist while its native panel's pixels are missing."""
import unittest
from surface_guard import assert_surface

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
