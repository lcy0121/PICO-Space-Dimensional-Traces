"""Native evidence must survive a device log ring rollover without reusing another run."""
from pathlib import Path
from types import SimpleNamespace
import tempfile
import unittest
from unittest.mock import Mock


class NativeStateLogTest(unittest.TestCase):
    def test_checkpoints_keep_earlier_native_states_after_ring_rollover_and_restart(self):
        from native_state_log import NativeStateLog
        with tempfile.TemporaryDirectory() as directory:
            path=Path(directory)/'native.txt'
            shell=Mock(side_effect=[SimpleNamespace(stdout='42\n'),SimpleNamespace(stdout='points=8 landings=8\n'),
                                    SimpleNamespace(stdout='43\n'),SimpleNamespace(stdout='points=4 landings=1\n')])
            evidence=NativeStateLog(SimpleNamespace(shell=shell,package="com.lcy.spatiallearning"), 'P07', path)
            evidence.capture('tilt')
            self.assertIn('points=8 landings=8',path.read_text())
            result=evidence.capture('zero-after-restart')
            self.assertIn('points=8 landings=8',result)
            self.assertIn('points=4 landings=1',result)
            self.assertEqual(result,path.read_text())
            self.assertIn('--pid',shell.call_args_list[1].args)
            self.assertIn('42',shell.call_args_list[1].args)
            self.assertIn('43',shell.call_args_list[3].args)

    def test_missing_or_ambiguous_product_pid_cannot_reuse_old_device_evidence(self):
        from native_state_log import NativeStateLog
        for pid in ['', '42 43', 'permission denied']:
            with self.subTest(pid=pid),tempfile.TemporaryDirectory() as directory:
                shell=Mock(return_value=SimpleNamespace(stdout=pid))
                evidence=NativeStateLog(SimpleNamespace(shell=shell,package="com.lcy.spatiallearning"),'P07',Path(directory)/'native.txt')
                with self.assertRaisesRegex(AssertionError,'product PID'):
                    evidence.capture('entry')
                self.assertEqual(1,shell.call_count)

    def test_new_run_does_not_inherit_an_existing_success_log(self):
        from native_state_log import NativeStateLog
        with tempfile.TemporaryDirectory() as directory:
            path=Path(directory)/'native.txt';path.write_text('stale-preview=true')
            shell=Mock(side_effect=[SimpleNamespace(stdout='99'),SimpleNamespace(stdout='preview=false')])
            evidence=NativeStateLog(SimpleNamespace(shell=shell,package="com.lcy.spatiallearning"),'P08',path)
            result=evidence.capture('new-entry')
            self.assertNotIn('stale',result)
            self.assertNotIn('stale',path.read_text())
