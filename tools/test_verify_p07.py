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
        for options in [['--course-smoke'],['--accessibility-input'],['--projection-course']]:
            with self.subTest(options=options), tempfile.TemporaryDirectory() as directory:
                arguments=['verify_p06.py','--device','emulator-test','--out',directory,*options]
                with patch.object(sys,'argv',arguments), patch('subprocess.run') as command, contextlib.redirect_stderr(io.StringIO()):
                    with self.assertRaises(SystemExit) as stopped:
                        runpy.run_path(str(Path(__file__).with_name('verify_p06.py')),run_name='__main__')
                    self.assertEqual(2,stopped.exception.code)
                    command.assert_not_called()
