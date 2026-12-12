"""P13 full-app offline flow and continuous native stability on the development emulator."""
import argparse
import hashlib
import json
import os
import shutil
import subprocess
from zipfile import ZipFile
import xml.etree.ElementTree as ET
from pathlib import Path
import re
import statistics
import time

from verify_a00_t05 import action, run_emulator_course
from verify_p09 import PACKAGE
from verify_p10 import expect_players
from verify_p12 import LessonDriver, TITLE, choose, CONTROLS

TOPICS = {'MAPPING':'显式非线性特征映射', 'PROJECTION':'投影与PCA', 'DISTANCE':TITLE}
APK = Path('app/build/outputs/apk/debug/app-debug.apk')


def inspect_package(out):
    release=Path('app/build/outputs/apk/release/app-release-unsigned.apk')
    merged=Path('app/build/intermediates/packaged_manifests/release/processReleaseManifestForPackage/AndroidManifest.xml')
    analyzer=shutil.which('apkanalyzer')
    if not analyzer:
        sdk=Path(os.environ.get('ANDROID_HOME') or os.environ['ANDROID_SDK_ROOT'])
        analyzer=str(sdk/'cmdline-tools/latest/bin/apkanalyzer')
    manifest=subprocess.check_output([analyzer,'manifest','print',str(release)])
    (out/'release-manifest.xml').write_bytes(manifest)
    android='{http://schemas.android.com/apk/res/android}'
    for tree in [ET.fromstring(manifest),ET.parse(merged).getroot()]:
        permissions=[node.get(android+'name') for node in tree.findall('uses-permission')]
        internal=PACKAGE+'.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION'
        assert permissions==[internal],permissions
        assert any(n.get(android+'name')==internal and n.get(android+'protectionLevel') in ('signature','0x2','0x00000002','2')
                   for n in tree.findall('permission'))
        assert tree.find('application').get(android+'allowBackup')=='false'
    assets=Path('app/src/main/assets')
    source={p.relative_to(assets).as_posix():p for p in assets.rglob('*') if p.is_file()}
    evidence={}
    for apk in [APK,release]:
        with ZipFile(apk) as bundle:
            for name,path in source.items():
                assert bundle.read('assets/'+name)==path.read_bytes(),name
            lessons=json.loads(bundle.read('assets/content/lessons.json'))['lessons']
            assert {l['id'] for l in lessons if l['available']}==set(TOPICS)
            steps=[s['id'] for lesson in lessons for s in lesson['steps']]
            audio={n for n in bundle.namelist() if n.startswith('assets/audio/')}
            assert audio=={'assets/audio/'+name+'.m4a' for name in
                           ['station','signal','signal_confirm','signal_review']},audio
            assert all(bundle.getinfo(n).compress_type==0 for n in audio)
        evidence[apk.name]={'sha256':hashlib.sha256(apk.read_bytes()).hexdigest(),'sourceAssets':len(source),'lessonSteps':len(steps),'audio':sorted(audio)}
    (out/'package.json').write_text(json.dumps({'passed':True,'permissions':permissions,'allowBackup':False,
                                               'artifacts':evidence},indent=2)+'\n')


def airplane(d,enabled):
    d.shell('cmd','connectivity','airplane-mode','enable' if enabled else 'disable')
    assert d.shell('settings','get','global','airplane_mode_on').stdout.strip()==str(int(enabled))


def verify_offline(d):
    assert d.shell('settings','get','global','wifi_on').stdout.strip()=='0'
    assert d.shell('settings','get','global','airplane_mode_on').stdout.strip()=='1'
    state=d.shell('dumpsys','connectivity').stdout
    assert re.search(r'Active default network:\s*(none|null)',state,re.I), 'Default network is active'
    (d.out/'connectivity.txt').write_text(state)


def fresh_install(d):
    """Use only a new AVD. An existing package is never removed or reset here."""
    packages=d.shell('pm','list','packages',PACKAGE).stdout.splitlines()
    assert 'package:'+PACKAGE not in packages,'Fresh-install case requires an unused AVD'
    result={'passed':False,'packageAbsentBeforeInstall':True,'apkSha256':hashlib.sha256(APK.read_bytes()).hexdigest()}
    original_wifi=d.shell('settings','get','global','wifi_on').stdout.strip()
    original_air=d.shell('settings','get','global','airplane_mode_on').stdout.strip()
    assert original_wifi in ('0','1') and original_air in ('0','1')
    try:
        airplane(d,True)
        d.shell('svc','wifi','disable')
        verify_offline(d)
        d.cli('app','install',str(APK))
        d.launch()
        for title in TOPICS.values():
            d.expect(title+'  ·  开始探索')
        assert d.read('progress.json') is None
        result['threeTopicsReady']=True
    except BaseException as error:
        result['error']=repr(error)
        raise
    finally:
        try:
            airplane(d,original_air=='1')
            d.shell('svc','wifi','enable' if original_wifi=='1' else 'disable')
            assert d.shell('settings','get','global','wifi_on').stdout.strip()==original_wifi
            result['networkRestored']=True
            result['passed']=result.get('threeTopicsReady',False)
        except BaseException as error:
            result['restorationError']=repr(error)
            raise
        finally:
            (d.out/'fresh-install.json').write_text(json.dumps(result,indent=2)+'\n')


def functional(d):
    # Start with mapping, bypass all clues, use explanation, extrema, interrupted input and resume.
    d.click_after_transition(TOPICS['MAPPING']+'  ·  开始探索')
    d.click('设置')
    d.click('声音开关',role=None)
    assert d.saved()['settings']['reducedMotion']
    d.click('减少动态开关',role=None)
    assert d.saved()['settings']['reducedMotion'] is False
    d.click('减少动态开关',role=None)
    assert d.saved()['settings']['reducedMotion'] is True
    d.click('关闭设置')
    pid=d.shell('pidof',PACKAGE).stdout.strip()
    expect_players(d,pid,0)
    d.click('讲解与目录')
    d.click('3. 寻找分隔平面',scroll='讲解正文')
    d.click('实验控制')
    d.click('对照',role=None)
    d.click('t=1.000',scroll='实验控制正文')
    d.click('h=-1.000',scroll='实验控制正文')
    d.expect('没有等值边界')
    d.click('关闭控制')
    before=d.saved()['lessons']
    action(d,'learning.plane','观察向右5度')
    assert d.saved()['lessons']==before
    d.click('实验控制')
    d.click('参数',role=None)
    d.click('停止调整',scroll='实验控制正文')
    assert d.saved()['lessons']==before
    d.click('重置实验',scroll='实验控制正文')
    assert d.saved()['lessons']['MAPPING']['parameters']['height']==4
    d.click('自检',role=None)
    d.click('查看解释',scroll='实验控制正文')
    d.click('关闭控制')
    d.click('返回中枢')
    for topic in ('PROJECTION','DISTANCE'):
        d.click_after_transition(TOPICS[topic]+'  ·  开始探索')
        d.click('下一步')
        assert d.saved()['lessons'][topic]['stepId'].startswith(topic.lower()+'.')
        d.click('返回中枢')
    d.click_after_transition(TOPICS['MAPPING']+'  ·  继续探索')
    d.expect('3 / 7 · 寻找分隔平面')
    expected=d.saved()
    assert not expected['clues'] and expected['settings']['audioEnabled'] is False
    assert any(e['explanationViewed'] for e in expected['lessons']['MAPPING']['exercises'].values())
    d.stop()
    d.launch()
    d.click_after_transition('继续上次探索')
    assert d.saved()['lessons']==expected['lessons'] and d.saved()['settings']==expected['settings']
    d.click('返回中枢')
    # Re-enter the two original mainlines and complete each of their four core self-checks.
    for topic,checks in (
        ('MAPPING', [
            ('2. 改变特征表示','新特征x²+y²',None),
            ('3. 寻找分隔平面','不同半径产生不同高度',None),
            ('4. 边界上的样本','正类（含边界）',None),
            ('5. 换一组数据','按当前映射高度分隔',None)]),
        ('PROJECTION',[
            ('2. 同一个落点','法向分量没有保留','pair'),
            ('4. 记录与重构','平面上的重构点',None),
            ('6. 寻找方向','保留相对中心的分散程度','XY平面'),
            ('7. 换一组数据','本组y固定为2，保留x与z','XZ平面')])):
        d.click_after_transition(TOPICS[topic]+'  ·  继续探索')
        for entry,answer,setup in checks:
            d.click('讲解与目录')
            d.click(entry,scroll='讲解正文')
            d.click('实验控制')
            if setup=='pair':
                d.click('样本1',scroll=CONTROLS)
                d.click('样本2',scroll=CONTROLS)
            elif setup:
                d.click('参数',role=None)
                d.click(setup,scroll=CONTROLS)
                d.click('自检',role=None)
            choose(d,answer)
            d.click('关闭控制')
            if topic=='PROJECTION' and entry.startswith(('2.', '4.')):
                d.click('下一步')
                d.expect('3 / 10 · 中心与平面' if entry.startswith('2.') else '5 / 10 · 保留与丢失')
        d.click('下一步')
        assert sum(e['solved'] for e in d.saved()['lessons'][topic]['exercises'].values())==4
        d.picture('flow-review-'+topic.lower())
        d.click('下一步')
        if topic=='PROJECTION':
            d.expect('9 / 10 · 没有变化的样本')
            d.click('实验控制')
            choose(d,'不适用')
            d.click('关闭控制')
            d.click('下一步')
        d.expect('可选记录附注')
        d.click('返回中枢')
    assert not d.saved()['clues']
    d.click_after_transition(TITLE+'  ·  继续探索')
    d.click('设置')
    d.click('声音开关',role=None)
    d.click('关闭设置')
    d.click('讲解与目录')
    d.expect('关闭讲解')
    assert not any('朗读' in n for n in d.names())
    expect_players(d,d.shell('pidof',PACKAGE).stdout.strip(),1)
    d.click('关闭讲解')
    for entry,answer,preset in [
            ('1. 开始观察','A1，预测 A 类',None),
            ('3. 改变邻居数','B1 和 B2 加入，B 类占两票','K=3'),
            ('4. 改变度量尺度','A2、A3 的加权距离变短，进入前三','尺度 ×0.50'),
            ('5. 换一组数据','B2、A1、A3 入选，预测 A 类',None)]:
        d.click('讲解与目录')
        d.click(entry,scroll='讲解正文')
        d.click('实验控制')
        if preset:
            d.click('参数',role=None)
            d.click(preset,scroll=CONTROLS)
            d.click('自检',role=None)
        choose(d,answer)
        d.click('关闭控制')
    d.click('下一步')
    finished=d.saved()
    for topic, (steps, exercises) in {'PROJECTION':(10,5), 'MAPPING':(7,4), 'DISTANCE':(6,4)}.items():
        lesson = finished['lessons'][topic]
        assert len(set(lesson['visited'])) == steps
        assert sum(e['solved'] for e in lesson['exercises'].values()) == exercises
    assert finished['clues']=={}
    d.stop()
    d.launch()
    d.click_after_transition('继续上次探索')
    d.expect('6 / 6 · 回顾与自由探索')
    assert d.saved()['lessons']==finished['lessons']
    d.picture('flow-review-distance')
    d.records.append({'coreChecksInOneSave':12,'optionalChecks':1,'visitedSteps':23,
                      'restartedAtKnnReview':True,'offlineKnnTextWithMusic':True})
    d.records.append({'freshMappingFirst':True,'threeTopics':True,'resumed':True,'observationInvariant':True})


def sample(d,pid,elapsed):
    assert d.shell('pidof',PACKAGE).stdout.strip()==pid, 'Product process restarted during soak'
    mem=d.shell('dumpsys','meminfo',pid).stdout
    (d.out/('memory-%04d.txt'%elapsed)).write_text(mem)
    pss=re.search(r'TOTAL PSS:\s*([\d,]+)',mem)
    assert pss,mem[-1500:]
    fds=d.shell('run-as',PACKAGE,'ls','/proc/'+pid+'/fd').stdout.split()
    assert fds and all(v.isdigit() for v in fds)
    status=d.shell('run-as',PACKAGE,'cat','/proc/'+pid+'/status').stdout
    threads=int(re.search(r'^Threads:\s*(\d+)',status,re.M)[1])
    objects={key:int(re.search(r'\b'+key+r':\s*(\d+)',mem)[1])
             for key in ('Views','ViewRootImpl','Activities')}
    return {'seconds':round(elapsed,2),'pssKiB':int(pss[1].replace(',','')),'fds':len(fds),'threads':threads,**objects}


def soak(d):
    started=time.monotonic()
    pid=d.shell('pidof',PACKAGE).stdout.strip()
    assert pid.isdigit()
    (d.out/'threads-start.txt').write_text(d.shell('ps','-T','-p',pid,'-o','PID,TID,CMD').stdout)
    samples=[]
    visited=set()
    iteration=0
    logs=d.out/'soak-samples.jsonl'
    with logs.open('w') as sink:
        while True:
            topic=list(TOPICS)[iteration%len(TOPICS)]
            lesson=d.saved()['lessons'][topic] if visited or d.read('progress.json') is not None else {}
            previous=lesson.get('visited',[])
            d.click_after_transition(TOPICS[topic]+('  ·  继续探索' if previous else '  ·  开始探索'))
            d.expect('返回中枢')
            ledger=d.saved()['lessons']
            step=ledger[topic]['stepId']
            # Alternate first and second steps. Every transition must change the durable business state.
            d.click('下一步' if step.endswith('.entry') else '上一步')
            changed=d.saved()['lessons'][topic]
            assert changed['stepId']!=step
            action(d,'learning.plane','重置观察')
            if topic=='MAPPING' and changed['stepId']=='mapping.lift':
                d.click('实验控制')
                d.click('参数',role=None)
                d.click('抬升 t +',scroll=CONTROLS)
                assert d.saved()['lessons'][topic]['parameters']['amount']>0
                d.click('重置实验',scroll=CONTROLS)
                assert d.saved()['lessons'][topic]['parameters']['amount']==0
                d.click('关闭控制')
            if iteration%3==1:
                d.click('中枢档案');d.expect('关闭档案');d.click('关闭档案')
            else:
                d.click('讲解与目录');d.expect('关闭讲解');d.click('关闭讲解')
            d.click('返回中枢')
            d.expect('继续上次探索')
            tree=d.query()
            assert not any(n.get('semanticId','').startswith('learning.sample.') for n in tree['controls'])
            assert not any(n.get('name','') in ('关闭讲解','关闭档案','关闭控制') for n in tree['controls'])
            expect_players(d,pid,1)
            row=sample(d,pid,time.monotonic()-started)
            row.update(topic=topic,step=changed['stepId'],revision=d.saved()['revision'])
            current=d.saved()['lessons']
            assert all(current[k]==v for k,v in ledger.items() if k!=topic)
            assert set(ledger[topic]['visited'])<=set(current[topic]['visited'])
            if samples: assert row['revision']>samples[-1]['revision']
            samples.append(row);visited.add(topic)
            sink.write(json.dumps(row)+'\n');sink.flush()
            iteration+=1
            if time.monotonic()-started>=1800: break
            time.sleep(min(22,max(0,1800-(time.monotonic()-started))))
    elapsed=time.monotonic()-started
    assert elapsed>=1800 and visited==set(TOPICS) and len(samples)>=9
    (d.out/'threads-end.txt').write_text(d.shell('ps','-T','-p',pid,'-o','PID,TID,CMD').stdout)
    tail=d.shell('logcat','-d','--pid',pid,'-s','P06:I','P10:W','AndroidRuntime:E').stdout
    (d.out/'product-log.txt').write_text(tail)
    assert 'FATAL EXCEPTION' not in tail and 'art-load-failed' not in tail and 'art-attach-failed' not in tail
    # Compare warmed-up observations from the identical hub state, and retain all raw samples for review.
    warm=samples[3:6]
    recent=samples[-3:]
    delta={key:statistics.median(r[key] for r in recent)-statistics.median(r[key] for r in warm)
           for key in ('pssKiB','fds','threads')}
    d.records.append({'soakSeconds':round(elapsed,2),'cycles':iteration,'pid':pid,'warmToFinalMedianDelta':delta,
                      'sampleFile':logs.name,'setOfTopics':sorted(visited)})
    (d.out/'soak-summary.json').write_text(json.dumps(d.records[-1],indent=2)+'\n')
    assert delta['fds']<24 and delta['threads']<16 and delta['pssKiB']<96*1024,delta


def main():
    p=argparse.ArgumentParser(description=__doc__)
    p.add_argument('--device')
    p.add_argument('--out',type=Path,required=True)
    p.add_argument('--case',choices=['package','fresh-install','flow','soak'],required=True)
    args=p.parse_args()
    args.out.mkdir(parents=True,exist_ok=True)
    if args.case=='package':
        inspect_package(args.out)
        return
    if not args.device or not args.device.startswith('emulator-'):p.error('Select a development emulator')
    d=LessonDriver(args.device,args.out)
    if args.case=='fresh-install':
        fresh_install(d)
        return
    def run(driver):
        old=driver.shell('settings','get','global','airplane_mode_on').stdout.strip()
        assert old in ('0','1')
        try:
            airplane(driver,True)
            verify_offline(driver)
            (functional if args.case=='flow' else soak)(driver)
        finally:
            airplane(driver,old=='1')
    run_emulator_course(d,'p13-'+args.case,run)


if __name__=='__main__':
    main()
