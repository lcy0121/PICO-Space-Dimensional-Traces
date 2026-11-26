"""Guard the public ROM selectors and prevent repeated side effects in archive acceptance."""
import json
from pathlib import Path
from types import SimpleNamespace
import unittest
from unittest.mock import Mock, patch
from verify_p09 import ArchiveDriver


class ArchiveRomActionTest(unittest.TestCase):
    def driver(self,data,code=0):
        driver=ArchiveDriver('emulator-test',Path('/unused'))
        driver.cli=Mock(return_value=SimpleNamespace(stdout=json.dumps(data),returncode=code,stderr=''))
        return driver

    def test_segment_control_does_not_require_a_button_role(self):
        d=self.driver({'performed':True})
        accepted,_=d.act('参数',role=None)
        self.assertTrue(accepted)
        self.assertNotIn('--role',d.cli.call_args.args)

    def test_exact_current_node_uses_the_published_action_id(self):
        d=self.driver({'performed':True})
        accepted,_=d.act('当前用途',node={'node':'fresh-public-node','actions':[{'key':'click','id':41}]})
        self.assertTrue(accepted)
        args=d.cli.call_args.args
        self.assertEqual('fresh-public-node',args[args.index('--node')+1])
        self.assertEqual('41',args[args.index('--action-id')+1])

    def test_performed_action_is_never_replayed_for_a_post_read_failure(self):
        d=self.driver({'performed':True,'observationFailure':{'code':'SNAPSHOT_FAILED'},'errors':[{'code':'TARGET_NOT_FOUND'}]},2)
        d.click('关闭档案',scroll=True)
        self.assertEqual(1,d.cli.call_count)

    def test_ambiguous_selector_is_not_replayed_or_scrolled(self):
        d=self.driver({'errors':[{'code':'TARGET_AMBIGUOUS'}]},2)
        with self.assertRaises(AssertionError):d.click('未确认的目标',scroll=True)
        self.assertEqual(1,d.cli.call_count)

    def test_transition_waits_for_unique_exact_node_before_acting(self):
        d=self.driver({'performed': True})
        button={'role':'Button','name':'讲解与目录','node':'new','actions':[{'key':'click','id':16}]}
        old=dict(button,node='old')
        heading=dict(button,role='Text')
        d.query=Mock(side_effect=[{'controls':[old,button]}, {'controls':[heading,button]}])
        with patch('verify_p09.time.sleep'):
            d.click_after_transition('讲解与目录')
        self.assertEqual(2,d.query.call_count)
        self.assertEqual(1,d.cli.call_count)
        self.assertIn('new',d.cli.call_args.args)

    def test_persistent_duplicates_never_dispatch(self):
        d=self.driver({'performed': True})
        d.query=Mock(return_value={'controls':[{'role':'Button','name':'同名','node':i} for i in ('a','b')]})
        with patch('verify_p09.time.sleep'), self.assertRaisesRegex(AssertionError,'unique'):
            d.click_after_transition('同名')
        d.cli.assert_not_called()

class ArchivePreparationTests(unittest.TestCase):
    def test_read_or_backup_failure_preserves_originals_and_relaunches(self):
        import tempfile
        from verify_p09 import run_emulator_course
        for stage in ('read','backup'):
            with self.subTest(stage=stage), tempfile.TemporaryDirectory() as folder:
                d=Mock(device='emulator-test',out=Path(folder),records=[])
                apk=Path(folder)/'fixture.apk';apk.write_bytes(b'fixture')
                def shell(*args):
                    import hashlib
                    if args[:2]==('pm','path'):return SimpleNamespace(stdout='package:/example/base.apk')
                    if args[0]=='sha256sum':return SimpleNamespace(stdout=hashlib.sha256(apk.read_bytes()).hexdigest())
                    return SimpleNamespace(stdout='1' if args[:2]==('settings','get') else '')
                d.shell.side_effect=shell
                d.read.side_effect=OSError('original read') if stage=='read' else lambda name: None
                with patch('verify_p09.ProgressBackup.capture',side_effect=OSError('backup write')), self.assertRaises(OSError):
                    run_emulator_course(d,'p09-preparation',Mock(),apk=apk)
                d.clear.assert_not_called()
                d.install_file.assert_not_called()
                d.launch.assert_called_once()
                report=json.loads((Path(folder)/'verification.json').read_text())
                self.assertFalse(report['passed'])
                self.assertIn('OSError',report['error'])
                self.assertTrue(report['progressUntouched'] and report['wifiUntouched'])
                self.assertTrue(report['progressRestored'] and report['wifiRestored'] and report['appRestored'])
