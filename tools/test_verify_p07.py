"""Invalid verification modes must be rejected before touching the emulator."""
import contextlib
import io
from pathlib import Path
import runpy
import sys
import tempfile
import unittest
from unittest.mock import patch


class VerificationModeTest(unittest.TestCase):
    def test_incomplete_course_or_accessibility_mode_cannot_relabel_a_partial_run(self):
        for options in [['--course-smoke'],['--accessibility-input'],['--projection-course'],['--mapping-course']]:
            with self.subTest(options=options), tempfile.TemporaryDirectory() as directory:
                arguments=['verify_p06.py','--device','emulator-test','--out',directory,*options]
                with patch.object(sys,'argv',arguments), patch('subprocess.run') as command, contextlib.redirect_stderr(io.StringIO()):
                    with self.assertRaises(SystemExit) as stopped:
                        runpy.run_path(str(Path(__file__).with_name('verify_p06.py')),run_name='__main__')
                    self.assertEqual(2,stopped.exception.code)
                    command.assert_not_called()


class NativeWindowClosureTest(unittest.TestCase):
    def test_close_waits_for_root_disappearance_and_keeps_the_product_anchor(self):
        from verify_p07 import close_panel
        from types import SimpleNamespace
        calls=[]
        windows=iter([
            [{'text':'关闭控制','layer-id':'2'},{'text':'返回中枢','layer-id':'1'}],
            [{'text':'关闭控制','layer-id':'2'},{'text':'返回中枢','layer-id':'1'}],
            [{'text':'返回中枢','layer-id':'1'}]])
        driver=SimpleNamespace(choose=lambda *a:calls.append(a),nodes=lambda:next(windows),records=[])
        with patch('verify_p07.time.sleep'):
            close_panel(driver,'关闭控制','2')
        self.assertEqual([('关闭控制','2')],calls)
        self.assertTrue(driver.records[-1]['nativeWindowClosed'])

    def test_accepted_action_cannot_pass_when_the_panel_remains_or_product_disappears(self):
        from verify_p07 import close_panel
        from types import SimpleNamespace
        for nodes in [[{'text':'关闭控制','layer-id':'2'},{'text':'返回中枢','layer-id':'1'}],[]]:
            driver=SimpleNamespace(choose=lambda *a:None,nodes=lambda:nodes,records=[])
            with patch('verify_p07.time.monotonic',side_effect=[0,0,20]),patch('verify_p07.time.sleep'):
                with self.assertRaisesRegex(AssertionError,'关闭控制'):
                    close_panel(driver,'关闭控制','2')
            self.assertEqual([],driver.records)
