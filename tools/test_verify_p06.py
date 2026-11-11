"""Protect original emulator progress if preparing the UI regression cannot read it."""
import contextlib
import io
from pathlib import Path
import runpy
import subprocess
import sys
import tempfile
import unittest
from unittest.mock import patch


class ProgressBackupTest(unittest.TestCase):
    def exercise_backup_failure(self, code, output):
        deleted = []
        wifi = "1"

        def command(args, **_kwargs):
            nonlocal wifi
            if "svc" in args:
                wifi = "0" if args[-3] == "disable" else "1"
                return subprocess.CompletedProcess(args, 0, "", "")
            if 'base64' in args:
                return subprocess.CompletedProcess(args, code, output, 'Permission denied' if code else '')
            if 'settings' in args:
                return subprocess.CompletedProcess(args, 0, wifi+'\n', '')
            if 'ls' in args:
                return subprocess.CompletedProcess(args, 0, 'progress.json\n', '')
            if 'rm' in args and any('files/progress' in a for a in args):
                deleted.append(args)
            if 'uiautomator' in args:
                raise RuntimeError('Stop fake UI: backup should have aborted first')
            return subprocess.CompletedProcess(args, 0, '', '')

        with tempfile.TemporaryDirectory() as directory:
            argv = ['verify_p06.py', '--device', 'emulator-test', '--out', directory]
            with patch.object(sys, 'argv', argv), patch('subprocess.run', side_effect=command), patch('time.sleep', return_value=None), contextlib.redirect_stdout(io.StringIO()):
                with self.assertRaises((RuntimeError, ValueError)):
                    runpy.run_path(str(Path(__file__).with_name('verify_p06.py')), run_name='__main__')
        self.assertEqual([], deleted, 'Unreadable existing progress must be preserved before any reset')

    def test_existing_unreadable_progress_is_never_deleted(self):
        self.exercise_backup_failure(1, '')

    def test_malformed_backup_is_rejected_before_any_reset(self):
        self.exercise_backup_failure(0, '####')


if __name__ == '__main__':
    unittest.main()
