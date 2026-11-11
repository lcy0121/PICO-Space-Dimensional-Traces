"""Failure-path tests for the device verification receipt; never runs a real device command."""
import contextlib
import io
import json
from pathlib import Path
import runpy
import subprocess
import sys
import tempfile
import unittest
from unittest.mock import patch


class VerificationReceiptTest(unittest.TestCase):
    def exercise_failure(self, failure):
        wifi = '1'

        def command(args, **_kwargs):
            nonlocal wifi
            code, output = 0, ''
            if 'settings' in args:
                output = wifi + '\n'
            elif 'svc' in args:
                wifi = '0' if args[-1] == 'disable' else ('0' if failure == 'restore' else '1')
            elif 'pidof' in args:
                code = 1
            elif 'instrument' in args:
                mode = args[args.index('mode') + 1]
                if mode == 'cleanup' and failure == 'cleanup':
                    code, output = 1, 'cleanup failed'
                else:
                    output = f'INSTRUMENTATION_RESULT: result=PASS:{mode}\nINSTRUMENTATION_CODE: -1\n'
            return subprocess.CompletedProcess(args, code, output, '')

        with tempfile.TemporaryDirectory() as directory:
            argv = ['verify_p05.py', '--device', 'emulator-test', '--out', directory]
            with patch.object(sys, 'argv', argv), patch('subprocess.run', side_effect=command), contextlib.redirect_stdout(io.StringIO()):
                with self.assertRaises((AssertionError, RuntimeError)):
                    runpy.run_path(str(Path(__file__).with_name('verify_p05.py')), run_name='__main__')
            receipt = json.loads((Path(directory) / 'storage.json').read_text())
            self.assertFalse(receipt['passed'], 'Cleanup/restoration failure must never leave a passing receipt')
            self.assertTrue(receipt['records'], 'Retain diagnostic commands even on failure')

    def test_failed_cleanup_never_reports_aggregate_pass(self):
        self.exercise_failure('cleanup')

    def test_failed_wifi_restoration_never_reports_aggregate_pass(self):
        self.exercise_failure('restore')


if __name__ == '__main__':
    unittest.main()
