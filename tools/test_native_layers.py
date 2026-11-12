import unittest
import xml.etree.ElementTree as E
from native_layers import assign_layers

PACKAGE='com.lcy.spatiallearning'
def window(layer,width,height):
    return f'  Window #{layer} Window{{w{layer} u0 Sys:{PACKAGE}}}:\n package={PACKAGE}\n isOnScreen=true\n isVisible=true\n mHasSurface=true\n SpaceWindowAttributes{{size=[{width}, {height}]}}\n taskId [0], layerId [{layer}], containerId [0]\n'
def root(width,height,text,clickable='false'):
    return E.fromstring(f'<node package="{PACKAGE}" bounds="[0,0][{width},{height}]"><node package="{PACKAGE}" text="{text}" clickable="{clickable}" bounds="[40,70][200,120]"/></node>')

class NativeLayerTest(unittest.TestCase):
    def test_stage_input_surface_id_can_differ_from_window_layer_id(self):
        roots=[root(1400,1200,'hub','true')]
        input_dump=f'  11: name=w10 Sys:{PACKAGE}, id=3769, displayId=0, inputConfig=0x0, frame=[0,0][1400,1200], token=abc\n'
        assign_layers(roots,window(10,1400,1200),PACKAGE,input_dump)
        self.assertEqual('3769',roots[0][0].get('layer-id'))
    def test_each_root_matches_its_own_size_instead_of_the_largest_global_root(self):
        roots=[root(1400,1200,'hub','true'),root(1960,660,'readout','true')]
        assign_layers(roots,window(10,1400,1200)+window(20,1960,660),PACKAGE)
        self.assertEqual(['10','20'],[n[0].get('layer-id') for n in roots])
    def test_ambiguous_readonly_titles_never_get_a_guessed_input_layer(self):
        roots=[root(1280,220,'cloud title'),root(1280,220,'record title'),root(1400,1200,'hub','true')]
        assign_layers(roots,window(1,1280,220)+window(2,1280,220)+window(3,1400,1200),PACKAGE)
        self.assertIsNone(roots[0][0].get('layer-id'));self.assertIsNone(roots[1][0].get('layer-id'))
        self.assertEqual('3',roots[2][0].get('layer-id'))
    def test_ambiguous_interactive_root_fails_without_inventing_coordinates(self):
        with self.assertRaises(AssertionError):
            assign_layers([root(800,760,'button','true')],window(1,800,760)+window(2,800,760),PACKAGE)

class AnrEvidenceTest(unittest.TestCase):
    def test_new_product_anr_is_not_hidden_by_empty_crash_buffer_or_stale_history(self):
        from native_layers import new_product_anr
        old='ANR time: yesterday\nReason: Input dispatching timed out (com.lcy.spatiallearning/.LaunchActivity)'
        new=old.replace('yesterday','today')
        self.assertFalse(new_product_anr(old,old,'com.lcy.spatiallearning'))
        self.assertTrue(new_product_anr(old,new,'com.lcy.spatiallearning'))
        self.assertFalse(new_product_anr(old,new.replace('Reason: Input dispatching timed out (com.lcy.spatiallearning','Reason: Input dispatching timed out (other.app')+'\nRunning: com.lcy.spatiallearning','com.lcy.spatiallearning'))
