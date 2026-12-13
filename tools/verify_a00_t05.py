#!/usr/bin/env python3
"""A00-T05 current-product Spatial audits/actions; preserve emulator originals.
--prototype requires a separately built temporary SceneHost launcher APK.
Dormant P03 owners are audited there, never falsely required on the product Stage.
"""
import argparse
import json
from pathlib import Path
import time
from verify_p09 import ArchiveDriver,PACKAGE,run_emulator_course
from spatial_runtime import check_family,check_audit,published_action,public_tree_snapshot


class SpatialDriver(ArchiveDriver):
    def query(self):
        # A cold Stage may need longer than a single 2 s ROM query to publish its window.
        # Repeat only a read with that exact error. Never replay an action or accept a partial tree.
        for attempt in range(3):
            reply=self.cli('interact','query','--package',PACKAGE,'--limit','100','--format','json',allow_failure=True)
            r=json.loads(reply.stdout)
            if reply.returncode==0:
                break
            if attempt==2 or [e.get('code') for e in r.get('errors',[])]!=['TARGET_ROOT_TIMEOUT']:
                raise RuntimeError(reply.stdout+reply.stderr)
            time.sleep(.4)
        assert r.get('package')==PACKAGE and r.get('partial') is False,r
        assert r['total']==len(r.get('controls',[]))+len(r.get('content',[])),r
        (self.out/'native-snapshot.json').write_text(json.dumps(r,ensure_ascii=False,indent=2)+'\n')
        return r


class PrototypeDriver(SpatialDriver):
    def query(self):
        raw=json.loads(self.shell('uiautomator spatial snapshot --package '+PACKAGE+' --extra-data-key com.pico.spatial.accessibility.extra.SPATIAL_NODE_DATA_V1').stdout)
        (self.out/'public-rom-tree.json').write_text(json.dumps(raw,ensure_ascii=False,indent=2)+'\n')
        q=public_tree_snapshot(raw)
        (self.out/'native-snapshot.json').write_text(json.dumps(q,ensure_ascii=False,indent=2)+'\n')
        return q
    def launch(self):
        self.cli('app','launch',PACKAGE);self.expect('维迹 · 空间实验台')


def audit(d,name,ids):
    c=json.loads(Path('.pico/accessibility/contract.json').read_text())
    chosen=[x['contractId'] for x in c['components'] if x['semanticId'] in ids]
    assert len(chosen)==len(ids),'Missing reviewed Contract component'
    r=d.cli('accessibility','runtime-audit','--project','.','--package',PACKAGE,'--scenario',name,'--components',','.join(chosen),'--format','json')
    value=json.loads(r.stdout);(d.out/('audit-'+name+'.json')).write_text(json.dumps(value,ensure_ascii=False,indent=2)+'\n')
    check_audit(value);d.records.append({'scenario':name,'runtimeAuditPassed':True,'required':ids})


def action(d,semantic_id,key):
    q=json.loads(d.cli('interact','query','--package',PACKAGE,'--semantic-id',semantic_id,'--compact','--format','json').stdout)
    node,a=published_action(q,semantic_id,key)
    r=d.cli('interact','act','--package',PACKAGE,'--semantic-id',semantic_id,'--node',node['node'],'--action-id',str(a['id']),'--refresh','never','--compact','--format','json',allow_failure=True)
    value=json.loads(r.stdout);d.records.append({'semanticId':semantic_id,'action':key,'result':value})
    assert value.get('performed') is True,value
    time.sleep(.3)


def nodes(d,name,count):
    q=d.query()
    if name=='projection-eight':d.picture(name+'-fov')
    if not any(n.get('semanticId','').startswith('learning.sample.') for group in ['controls','content'] for n in q.get(group,[])):
        raw=d.cli('interact','query','--package',PACKAGE,'--semantic-id','learning.sample.1','--include-hidden','--format','json')
        (d.out/('diagnostic-'+name+'.json')).write_text(raw.stdout)
        tree=d.shell('uiautomator spatial snapshot --package '+PACKAGE+' --extra-data-key com.pico.spatial.accessibility.extra.SPATIAL_NODE_DATA_V1')
        (d.out/('diagnostic-tree-'+name+'.json')).write_text(tree.stdout)
        d.picture(name+'-fov')
    check_family(q,'learning.sample.',count)
    (d.out/('nodes-'+name+'.json')).write_text(json.dumps(q,ensure_ascii=False,indent=2)+'\n')
    return q


def course(d):
    audit(d,'hub',['learning.panel.primary'])
    d.click('投影与 PCA  ·  接班核对');d.expect('1 / 10 · 清点来访的样本')
    all_ids=['learning.panel.primary','learning.panel.original','learning.panel.representation','learning.panel.readout','learning.plane','learning.sample.1']
    audit(d,'projection',all_ids);nodes(d,'projection-eight',8)
    action(d,'learning.sample.8','click');q=nodes(d,'projection-selected-eight',8)
    point=next(n for n in q['controls'] if n.get('semanticId')=='learning.sample.8');assert '已查看或选中' in point['value']
    d.click('讲解与目录');d.click('2. 一处，两份记录',scroll='讲解正文')
    action(d,'learning.sample.1','click');action(d,'learning.sample.2','click')
    assert d.saved()['lessons']['PROJECTION']['exercises']['projection.overlap_pair']['selectedSamples']==[0,1]
    d.expect('样本 2')
    d.click('投影数据');d.click('查看1');d.expect('样本 1')
    assert d.saved()['lessons']['PROJECTION']['exercises']['projection.overlap_pair']['selectedSamples']==[0,1]
    d.click('关闭投影数据')
    d.click('讲解与目录');d.click('3. 先对准原点',scroll='讲解正文')
    nodes(d,'projection-four',4);audit(d,'projection-four',all_ids)
    d.click('讲解与目录');d.click('6. 上一班选了哪一面',scroll='讲解正文')
    audit(d,'projection-adjustable',all_ids);q=nodes(d,'projection-eight-again',8)
    before=d.saved()['lessons'];action(d,'learning.plane','观察向右5度');assert d.saved()['lessons']==before
    action(d,'learning.plane','重置观察');action(d,'learning.plane','增加平面参数')
    assert d.saved()['lessons']['PROJECTION']['parameters']!=before['PROJECTION']['parameters']
    d.click('实验控制');d.click('参数',role=None)
    nodes(d,'projection-with-controls',8)
    d.click('查看 PCA 结果',scroll='实验控制正文')
    q=d.query();plane=next(n for g in ['controls','content'] for n in q.get(g,[]) if n.get('semanticId')=='learning.plane')
    assert '正在显示PCA参考' in plane['value'],plane
    d.expect('PCA 参考 · 8个原始样本');d.expect('返回手动结果后再核对')
    action(d,'learning.sample.8','click') # A post-preview generation must use refreshed callbacks.
    action(d,'learning.plane','增加平面参数')
    q=d.query();plane=next(n for g in ['controls','content'] for n in q.get(g,[]) if n.get('semanticId')=='learning.plane')
    assert '显示手动平面' in plane['value'] and '正在显示PCA参考' not in plane['value'],plane
    d.click('重置实验',scroll='实验控制正文');d.click('关闭控制')
    d.click('返回中枢',scroll='投影与 PCA');audit(d,'hub-again',['learning.panel.primary'])
    assert not [n for group in ['controls','content'] for n in d.query().get(group,[]) if n.get('semanticId','').startswith('learning.sample.')]
    d.click('特征映射  ·  接班核对');d.click('讲解与目录');d.click('3. 让两圈错开',scroll='讲解正文')
    nodes(d,'mapping',8);audit(d,'mapping',all_ids)
    before=d.saved()['lessons'];action(d,'learning.plane','增加平面参数')
    after=d.saved()['lessons'];assert after['MAPPING']['parameters']['height']==before['MAPPING']['parameters']['height']+.25
    assert after['MAPPING']['parameters']['amount']==before['MAPPING']['parameters']['amount']
    action(d,'learning.sample.8','click');nodes(d,'mapping-selected-eight',8)
    d.click('中枢档案');d.expect('已收集 0/2')
    nodes(d,'mapping-with-archive',8);action(d,'learning.sample.1','click')
    d.click('关闭档案')
    d.click('返回中枢',scroll='特征映射')
    d.click_after_transition('距离与 KNN  ·  接班核对')
    d.click_after_transition('讲解与目录')
    d.click('4. 谁换了尺子',scroll='讲解正文')
    audit(d,'distance',all_ids)
    tree=nodes(d,'distance-five',5)
    for index,beacon in enumerate(('A1','A2','A3','B1','B2'),1):
        node,=[n for n in tree['controls'] if n.get('semanticId')=='learning.sample.'+str(index)]
        assert node['value'].startswith(beacon+' '),node
    action(d,'learning.sample.5','click')
    d.expect('当前查看 B2')
    before=d.saved()['lessons']['DISTANCE']['parameters']['xScale']
    action(d,'learning.plane','减少平面参数')
    assert d.saved()['lessons']['DISTANCE']['parameters']['xScale']==before-.25
    d.click('返回中枢')
    audit(d,'hub-final',['learning.panel.primary'])


def record_prototype_pool(d,name,count):
    tree=d.query()
    checked=check_family(tree,'prototype.sample.',count)
    raw=(d.out/'public-rom-tree.json').read_bytes()
    (d.out/(name+'-raw.json')).write_bytes(raw)
    normalized=name+'-normalized.json'
    (d.out/normalized).write_text(json.dumps(tree,ensure_ascii=False,indent=2)+'\n')
    d.records.append({'scenario':name,'checkedInstances':len(checked),'raw':name+'-raw.json','normalized':normalized})


def prototype_course(d):
    ids=['prototype.panel.controls','prototype.plane','prototype.sample.1']
    audit(d,'prototype-32',ids);record_prototype_pool(d,'prototype-32',32)
    action(d,'prototype.sample.32','click');d.expect('已选中样本 32')
    d.click('128点');record_prototype_pool(d,'prototype-128',128);audit(d,'prototype-128',ids)
    action(d,'prototype.sample.128','click');d.expect('已选中样本 128')
    action(d,'prototype.plane','增加平面方向')
    q=d.query();plane=next(n for g in ['controls','content'] for n in q.get(g,[]) if n.get('semanticId')=='prototype.plane')
    assert '5.0' in plane['value'],plane
    d.click('32点');record_prototype_pool(d,'prototype-32-again',32);audit(d,'prototype-32-again',ids)
    d.picture('prototype-a11y')


def main():
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('--apk',type=Path,help='Optional local APK to match against the installed prototype');p.add_argument('--prototype',action='store_true');p.add_argument('--device',required=True);p.add_argument('--out',type=Path,required=True);a=p.parse_args()
    if not a.device.startswith('emulator-'):raise SystemExit('Development emulator only')
    driver=(PrototypeDriver if a.prototype else SpatialDriver)(a.device,a.out)
    case='a00-t05-dormant-prototype-harness' if a.prototype else 'a00-t05-current-product-spatial'
    run_emulator_course(driver,case,prototype_course if a.prototype else course,apk=a.apk)


if __name__=='__main__':main()
