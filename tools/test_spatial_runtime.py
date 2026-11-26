import unittest
from spatial_runtime import check_family,check_audit

class SpatialRuntimeTests(unittest.TestCase):
    def node(self,i):return {'semanticId':f'learning.sample.{i}','name':f'样本{i}','value':'数据集A；未选中','actions':[{'id':16,'key':'click','parameters':{}}]}
    def test_every_enabled_instance_has_identity_label_state_and_click(self):
        self.assertEqual(2,len(check_family({'controls':[self.node(1),self.node(2)],'content':[]},'learning.sample.',2)))
    def test_missing_duplicate_empty_or_unactionable_instances_fail(self):
        one=self.node(1);two=self.node(2)
        for nodes in [[one],[one,one],[one,dict(two,name='')],[one,dict(two,value='')],[one,dict(two,actions=[])]]:
            with self.assertRaises(AssertionError):check_family({'controls':nodes,'content':[]},'learning.sample.',2)
    def test_empty_or_truncated_runtime_audit_is_not_a_pass(self):
        good={'tool_status':'SUCCESS','data':{'passed':True,'snapshot':{'nodeCount':12,'truncated':False},'coverage':{'requiredComponents':2,'discoveredComponents':2},'counts':{'error':0}}}
        check_audit(good)
        for altered in [dict(good,data=dict(good['data'],snapshot={'nodeCount':0,'truncated':False})),dict(good,data=dict(good['data'],snapshot={'nodeCount':12,'truncated':True})),dict(good,data=dict(good['data'],counts={'error':1}))]:
            with self.assertRaises(AssertionError):check_audit(altered)

class PublishedActionTests(unittest.TestCase):
    def test_resolves_the_actual_published_key_instead_of_rebuilding_it_from_label(self):
        from spatial_runtime import published_action
        q={'controls':[{'node':'fresh','semanticId':'learning.plane','actions':[{'id':33685504,'key':'5','label':'观察向右5度','parameters':{}}]}],'content':[]}
        node,action=published_action(q,'learning.plane','观察向右5度')
        self.assertEqual('fresh',node['node']);self.assertEqual(33685504,action['id']);self.assertEqual('5',action['key'])
    def test_ambiguous_or_hidden_targets_are_rejected(self):
        from spatial_runtime import published_action
        n={'node':'one','semanticId':'learning.plane','state':['hidden'],'actions':[{'id':16,'key':'click'}]}
        for nodes in [[n],[dict(n,state=[]),dict(n,node='two',state=[])]]:
            with self.assertRaises(AssertionError):published_action({'controls':nodes},'learning.plane','click')

class PublicTreeTests(unittest.TestCase):
    def test_uses_actual_public_visibility_identity_label_and_actions(self):
        from spatial_runtime import public_tree_snapshot
        n={'id':'raw-one','visibleToUser':True,'contentDescription':'样本1','text':'已选中','clickable':True,'actions':[{'id':16,'label':'选择'}],'spatialExtraData':{'pico.a11y.semantic_id':'learning.sample.1'}}
        q=public_tree_snapshot({'ok':True,'truncated':False,'packageName':'com.lcy.spatiallearning','nodes':[n,dict(n,id='hidden',visibleToUser=False)]})
        self.assertEqual(1,len(q['controls']));check_family(q,'learning.sample.',1)
    def test_rejects_failed_empty_or_truncated_raw_rom_snapshots(self):
        from spatial_runtime import public_tree_snapshot
        for r in [{'ok':False},{'ok':True,'truncated':True,'nodes':[{}]},{'ok':True,'truncated':False,'nodes':[]}]:
            with self.assertRaises(AssertionError):public_tree_snapshot(r)

class CleanupTests(unittest.TestCase):
    def test_restoration_failure_still_restores_wifi_but_does_not_launch_unverified_data(self):
        from spatial_runtime import restore_native_state
        calls=[];r={k:False for k in ['progressRestored','wifiRestored','appRestored']}
        def fail():calls.append('originals');raise OSError('disk')
        with self.assertRaises(OSError):restore_native_state(r,fail,lambda:calls.append('wifi') or True,lambda:calls.append('launch') or True)
        self.assertEqual(['originals','wifi'],calls);self.assertTrue(r['wifiRestored']);self.assertFalse(r['appRestored'])
    def test_wifi_failure_cannot_be_reported_as_a_successful_normal_launch(self):
        from spatial_runtime import restore_native_state
        calls=[];r={k:False for k in ['progressRestored','wifiRestored','appRestored']}
        with self.assertRaises(RuntimeError):restore_native_state(r,lambda:True,lambda:False,lambda:calls.append('launch') or True)
        self.assertTrue(r['progressRestored']);self.assertFalse(r['wifiRestored']);self.assertEqual([],calls)
    def test_success_requires_all_three_real_callbacks(self):
        from spatial_runtime import restore_native_state
        calls=[];r={k:False for k in ['progressRestored','wifiRestored','appRestored']}
        restore_native_state(r,lambda:calls.append('originals') or True,lambda:calls.append('wifi') or True,lambda:calls.append('launch') or True)
        self.assertEqual(['originals','wifi','launch'],calls);self.assertTrue(all(r.values()))


class PrototypeEvidenceTests(unittest.TestCase):
    def test_named_snapshots_survive_later_queries(self):
        import json
        import tempfile
        from pathlib import Path
        from types import SimpleNamespace
        from verify_a00_t05 import record_prototype_pool

        with tempfile.TemporaryDirectory() as folder:
            out=Path(folder)
            driver=SimpleNamespace(out=out,records=[])
            for scenario,count in [('first',32),('large',128),('again',32)]:
                def query():
                    nodes=[{'semanticId':'prototype.sample.'+str(i),'name':str(i),'value':scenario,
                            'actions':[{'key':'click'}]} for i in range(1,count+1)]
                    (out/'public-rom-tree.json').write_text(json.dumps({'scenario':scenario,'nodes':nodes}))
                    return {'controls':nodes}
                driver.query=query
                record_prototype_pool(driver,scenario,count)
            for record in driver.records:
                raw=json.loads((out/record['raw']).read_text())
                tree=json.loads((out/record['normalized']).read_text())
                self.assertEqual(record['scenario'],raw['scenario'])
                self.assertEqual(record['checkedInstances'],len(tree['controls']))
                self.assertEqual(raw['nodes'],tree['controls'])
