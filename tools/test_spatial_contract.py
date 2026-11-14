import unittest
from spatial_contract import complete_families

class SpatialContractTests(unittest.TestCase):
    def candidate(self):
        return {'candidateId':'entity:a','semanticAnchor':'a','kind':'entity',
                'source':{'file':'point.kt','line':7,'symbol':'publishAccessibility'},
                'binding':{'kind':'spatial','ownerExpression':'point','sdkComponentDeclaration':True,'sdkActionRegistration':True,'dynamicActions':True,'dynamicActionsDigest':'a'*64},'actionHints':[]}
    def family(self):
        return {'file':'point.kt','semanticId':'learning.sample.1','label':'学习样本1','prefix':'learning.sample.','maximum':8,'scope':'current lesson sample slots'}
    def test_completes_a_real_sdk_declaration_without_excluding_it(self):
        c=self.candidate();u={'candidateId':'entity:a','code':'UNRESOLVED_CANDIDATE','source':c['source']}
        original={'contractVersion':1,'components':[],'unresolved':[u]}
        result=complete_families(original,{'candidates':[c],'unresolved':[u]},[self.family()],{'point.kt':'b'*64})
        item=result['components'][0]
        self.assertEqual('learning.sample.1',item['semanticId']);self.assertEqual('entity:a',item['contractId'])
        self.assertNotIn('exemption',item);self.assertEqual([u],result['unresolved'])
        self.assertEqual([],original['components'])
        self.assertEqual('b'*64,item['binding']['sourceDependencies'][0]['sha256'])
    def test_parse_failures_cannot_be_completed_or_hidden(self):
        with self.assertRaises(ValueError):
            complete_families({'components':[]},{'candidates':[self.candidate()],'unresolved':[{'code':'SOURCE_PARSE_FAILED'}]},[self.family()],{'point.kt':'b'*64})
    def test_missing_or_ambiguous_owner_and_incomplete_sdk_proof_fail_closed(self):
        c=self.candidate();u={'candidateId':'entity:a','code':'UNRESOLVED_CANDIDATE'}
        for candidates in [[],[c,c],[dict(c,binding={'kind':'spatial','ownerExpression':'point'})]]:
            with self.assertRaises(ValueError):
                complete_families({'components':[]},{'candidates':candidates,'unresolved':[u]},[self.family()],{'point.kt':'b'*64})
    def test_unknown_unresolved_owner_cannot_be_silently_dropped(self):
        c=self.candidate()
        with self.assertRaises(ValueError):
            complete_families({'components':[]},{'candidates':[c],'unresolved':[{'candidateId':'entity:other','code':'UNRESOLVED_CANDIDATE'}]},[self.family()],{'point.kt':'b'*64})
