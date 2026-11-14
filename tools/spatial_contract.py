"""Refresh CLI 0.7 Spatial Contract; explicitly describe its scalar view of dynamic pools.

The CLI can audit one representative per dynamic declaration. Runtime verification must
separately check every enabled pool instance; this does not create an exclusion.
"""
import argparse
import copy
import hashlib
import json
from pathlib import Path
import subprocess

FAMILIES = [
    {'file':'app/src/main/kotlin/com/lcy/spatiallearning/spatial/NativeLearningScene.kt',
     'semanticId':'learning.sample.1','label':'学习样本1','prefix':'learning.sample.',
     'maximum':8,'scope':'current dataset sample slots; dataset identity is in value'},
    {'file':'app/src/main/kotlin/com/lcy/spatiallearning/spatial/SceneObjects.kt',
     'semanticId':'prototype.sample.1','label':'P03样本1','prefix':'prototype.sample.',
     'maximum':128,'scope':'dormant P03 fixed lattice; not a product entry point'},
]


def complete_families(contract,inventory,families,digests):
    result=copy.deepcopy(contract)
    resolved=set()
    for family in families:
        matches=[c for c in inventory['candidates'] if c['source']['file']==family['file']
                 and c['source'].get('symbol')=='publishAccessibility'
                 and c.get('binding',{}).get('ownerExpression')=='point']
        if len(matches)!=1:raise ValueError('Dynamic owner missing or ambiguous: '+family['file'])
        c=matches[0];binding=c.get('binding',{})
        if not (binding.get('sdkComponentDeclaration') is True and binding.get('sdkActionRegistration') is True):
            raise ValueError('Dynamic owner lacks real SDK declaration proof')
        resolved.add(c['candidateId'])
        component={'contractId':c['candidateId'],'semanticAnchor':c['semanticAnchor'],'kind':c['kind'],
                   'source':copy.deepcopy(c['source']),'semanticId':family['semanticId'],'label':family['label'],
                   'runtimeSelector':{'semanticId':family['semanticId']},'stateSources':['value'],
                   'actions':[{'key':key,'parameters':[]} for key in c['actionHints']],
                   'binding':copy.deepcopy(binding)}
        component['binding']['sourceDependencies']=[{'file':family['file'],'sha256':digests[family['file']]}]
        component['dynamicFamily']=copy.deepcopy(family) # descriptive evidence, not a CLI wildcard
        result['components']=[x for x in result['components'] if x['contractId']!=c['candidateId']]+[component]
    for item in inventory.get('unresolved',[]):
        if item['code']!='UNRESOLVED_CANDIDATE' or item.get('candidateId') not in resolved:
            raise ValueError('Unresolved declaration is outside reviewed pool families: '+item['code'])
    return result


def cli(*args):
    run=subprocess.run(['pico-cli',*args,'--format','json'],capture_output=True,text=True,check=True)
    return json.loads(run.stdout)


def main():
    parser=argparse.ArgumentParser(description=__doc__);parser.add_argument('--project',type=Path,default=Path('.'))
    args=parser.parse_args();root=args.project.resolve()
    inventory=cli('accessibility','inventory','--project',str(root))['data']
    cli('accessibility','contract','init','--project',str(root),'--package','com.lcy.spatiallearning','--force')
    path=root/'.pico/accessibility/contract.json'
    digests={f['file']:hashlib.sha256((root/f['file']).read_bytes()).hexdigest() for f in FAMILIES}
    contract=complete_families(json.loads(path.read_text()),inventory,FAMILIES,digests)
    path.write_text(json.dumps(contract,ensure_ascii=False,indent=2)+'\n')
    print(json.dumps({'contract':str(path),'components':len(contract['components']),
                      'reviewedDynamicFamilies':FAMILIES,'exclusions':0},ensure_ascii=False,indent=2))


if __name__=='__main__':main()
