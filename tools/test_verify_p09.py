"""Guard the public ROM selectors and prevent repeated side effects in archive acceptance."""
import json
from pathlib import Path
from types import SimpleNamespace
import unittest
from unittest.mock import Mock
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
