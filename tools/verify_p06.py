#!/usr/bin/env python3
"""Native P06 controls regression. Emulator only; restores all original progress bytes and Wi-Fi.

Uses this image's actual layer-directed input. Does not simulate physical hands/controllers.
"""
import argparse
import base64
import json
from pathlib import Path
import re
import subprocess
import time
import xml.etree.ElementTree as ET

parser=argparse.ArgumentParser(description=__doc__)
parser.add_argument('--device',required=True)
parser.add_argument('--out',type=Path,required=True)
args=parser.parse_args()
if not args.device.startswith('emulator-'):
    raise SystemExit('Development emulator only.')
args.out.mkdir(parents=True,exist_ok=True)
package='com.lcy.spatiallearning'
records=[]
progress_files=['progress.json','progress.json.bak','progress.json.new','progress.json.recovery','progress.json.recovery.bak','progress.json.recovery.new']

def cli(*parts,allow_failure=False):
    result=subprocess.run(['pico-cli',*parts,'--device',args.device],capture_output=True,text=True,timeout=60)
    if result.returncode and not allow_failure:
        raise RuntimeError(result.stdout+result.stderr)
    return result

def shell(*parts,**kwargs):
    return cli('shell',*parts,**kwargs)

def nodes():
    raw = None
    for _ in range(4):
        shell('rm','-f','/data/local/tmp/dt-p06-verification.xml')
        shell('uiautomator','dump','--verbose','/data/local/tmp/dt-p06-verification.xml')
        read=shell('cat','/data/local/tmp/dt-p06-verification.xml',allow_failure=True)
        if read.returncode==0 and '<hierarchy' in read.stdout:
            raw=read.stdout
            break
        time.sleep(.4)
    if raw is None:
        return []
    # This image repeats a virtual root. Unique layer/bounds/text identifies actual controls.
    found={}
    def walk(n, viewport=None):
        if n.get('class')=='android.widget.ScrollView':
            viewport=list(map(int,re.findall(r'\d+',n.get('bounds',''))))
        if viewport is not None:
            n.set('_scroll-viewport',json.dumps(viewport))
        if n.tag=='node':
            found[(n.get('layer-id'),n.get('bounds'),n.get('text'),n.get('class'))]=n
        for child in n:
            walk(child,viewport)
    walk(ET.fromstring(raw))
    result=list(found.values())
    app_nodes=[n for n in result if n.get('package')==package]
    if app_nodes and not any(n.get('layer-id') for n in app_nodes):
        # Some focused WindowContainer dumps omit the extension attribute. Match the
        # actual local root size to the system's visible app window, never FOV pixels.
        rectangles=[list(map(int,re.findall(r'\d+',n.get('bounds','')))) for n in app_nodes]
        rectangles=[r for r in rectangles if len(r)==4 and r[0]==r[1]==0]
        if not rectangles:
            return result
        rect=max(rectangles,key=lambda r:r[2]*r[3]);size=(rect[2],rect[3])
        windows=shell('dumpsys','window','windows').stdout
        candidates=[]
        for block in re.split(r'\n  Window #\d+ ',windows)[1:]:
            if package not in block.split('\n',1)[0] or 'isVisible=true' not in block or 'mHasSurface=true' not in block:
                continue
            dimensions=re.search(r'SpaceWindowAttributes.*?size=\[(\d+), (\d+)\]',block)
            layer=re.search(r'layerId \[(\d+)\]',block)
            if dimensions and layer and tuple(map(int,dimensions.groups()))==size:
                candidates.append(layer[1])
        if len(set(candidates))!=1:
            raise AssertionError(f'Ambiguous native input layer for {size}: {candidates}')
        layer=candidates[0]
        for n in app_nodes: n.set('layer-id',layer)
        records.append({'inputLayerSource':'dumpsys window windows','size':size,'layer':layer})
    return result

def find(text,layer=None):
    return [n for n in nodes() if n.get('text')==text and n.get('layer-id') and (layer is None or n.get('layer-id')==layer)]

def expect(text):
    for _ in range(5):
        if any(text in n.get('text','') for n in nodes()):
            records.append({'expect':text,'pass':True});print('PASS',text,flush=True);return
        time.sleep(.3)
    raise AssertionError(f'Missing {text}: {[n.get("text") for n in nodes() if n.get("text")]}')

def wait_find(text,layer=None):
    for _ in range(5):
        found=find(text,layer)
        if found:
            return found
        time.sleep(.3)
    capture('missing-control')
    raise AssertionError(f'Missing control: {text}; nodes={[(n.get("text"),n.get("bounds"),n.get("layer-id")) for n in nodes() if n.get("text")]}')

def tap_node(n):
    x1,y1,x2,y2=map(int,re.findall(r'\d+',n.get('bounds')))
    shell('input','tap',str((x1+x2)//2),str((y1+y2)//2),'--layerid',n.get('layer-id'))
    time.sleep(.25)

def click(text,layer=None):
    found=wait_find(text,layer)
    if len(found)!=1:
        raise AssertionError(f'Expected one {text!r} control, found {len(found)}')
    n=reveal(text,found[0].get('layer-id'))
    tap_node(n)
    return n.get('layer-id')

def scroll(layer,up=True):
    views=[n for n in nodes() if n.get('class')=='android.widget.ScrollView' and n.get('layer-id')==layer]
    if len(views)!=1:
        raise AssertionError(f'Need one actual scroll viewport, got {len(views)}')
    x1,y1,x2,y2=map(int,re.findall(r'\d+',views[0].get('bounds')))
    height=y2-y1
    start=y1+int(height*(.82 if up else .25));end=y1+int(height*(.25 if up else .82))
    shell('input','swipe',str(x2-24),str(start),str(x2-24),str(end),'700','--layerid',layer)
    time.sleep(1.0)  # Let the native kinetic scroll settle before reading a target's bounds.

def reveal(text,layer):
    for direction in (True,False):
        for _ in range(8):
            visible=nodes()
            candidates=[n for n in visible if n.get('text')==text and n.get('layer-id')==layer]
            if candidates:
                n=candidates[0];box=list(map(int,re.findall(r'\d+',n.get('bounds'))))
                viewport=json.loads(n.get('_scroll-viewport','null'))
                if viewport is None or (box[1]>=viewport[1]+12 and box[3]<=viewport[3]-20):
                    return n
                scroll(layer,up=box[3]>viewport[3]-20)
            else:
                scroll(layer,direction)
    raise AssertionError(f'Could not reveal {text!r}')

def choose(text,layer):
    n=reveal(text,layer)
    records.append({'tap':text,'bounds':n.get('bounds'),'layer':layer,'viewport':n.get('_scroll-viewport')})
    tap_node(n)


def capture(name):
    cli('capture','screenshot','--out',str((args.out/(name+'.png')).resolve()),'--replace')

def saved():
    result=shell('run-as',package,'cat','files/progress.json')
    return json.loads(result.stdout)

def reset_test_progress():
    shell('run-as',package,'rm','-f',*['files/'+n for n in progress_files])

original={}
checks=restored=wifi_restored=False
wifi=shell('settings','get','global','wifi_on').stdout.strip()
if wifi not in ('0','1'):
    raise SystemExit(f'Unrecognized Wi-Fi state {wifi}; no changes made')
cli('app','stop',package)
available=set(shell('run-as',package,'ls','files').stdout.split())
for name in progress_files:
    result=shell('run-as',package,'base64','files/'+name,allow_failure=True)
    if result.returncode and name in available:
        raise RuntimeError(f'Cannot back up existing {name}; original files preserved, test not started')
    original[name]=base64.b64decode(''.join(result.stdout.split()),validate=True) if result.returncode==0 else None
try:
    reset_test_progress()
    shell('svc','wifi','disable')
    assert shell('settings','get','global','wifi_on').stdout.strip()=='0'
    cli('app','launch',package)
    expect('从这里开始');capture('hub')
    click('显式非线性特征映射  ·  开始探索')
    expect('1 / 7 · 开始观察')
    primary_button=wait_find('实验控制')[0]
    primary_layer=click('实验控制');expect('观察角度 0.00° / 0.00°')
    layer=wait_find('关闭控制')[0].get('layer-id')
    assert len(find('关闭控制'))==1,'Duplicate control window'
    before=saved();click('向右看',layer);expect('观察角度 15.00° / 0.00°')
    assert saved()==before,'Observation must not write experiment progress'
    click('关闭控制',layer);click('下一步');expect('2 / 7 · 改变特征表示')
    click('实验控制');layer=wait_find('关闭控制')[0].get('layer-id')
    choose('抬升 t +',layer)
    assert abs(saved()['lessons']['MAPPING']['parameters']['amount']-.1)<1e-8
    choose('关闭控制',layer);click('返回中枢')
    assert not find('关闭控制'),'Context window leaked on return to hub'
    click('投影与PCA  ·  开始探索');expect('1 / 10 · 开始观察')
    click('讲解与目录');expect('讲解与目录')
    info=wait_find('关闭讲解')[0].get('layer-id')
    choose('6. 寻找方向',info);expect('6 / 10 · 寻找方向')
    assert not find('关闭讲解'),'Old explanation window was not closed'
    click('实验控制');layer=wait_find('关闭控制')[0].get('layer-id')
    choose('XY平面',layer)
    choose('平面偏航 +',layer)
    before=saved();assert before['lessons']['PROJECTION']['parameters']['u']!=[1.,0.,0.]
    choose('向右看',layer);assert saved()==before
    choose('重置观察',layer);assert saved()==before
    capture('projection-controls')
    # Actual native slider swipe in the control window; locate the current first slider.
    reveal('平面偏航',layer) if find('平面偏航',layer) else None
    sliders=[n for n in nodes() if n.get('class')=='android.widget.SeekBar' and n.get('layer-id')==layer]
    if not sliders:
        scroll(layer,False);sliders=[n for n in nodes() if n.get('class')=='android.widget.SeekBar' and n.get('layer-id')==layer]
    assert sliders,'No native slider'
    n=sliders[0];x1,y1,x2,y2=map(int,re.findall(r'\d+',n.get('bounds')))
    shell('input','swipe',str((x1+x2)//2),str((y1+y2)//2),str(x1+(x2-x1)*3//4),str((y1+y2)//2),'600','--layerid',layer)
    time.sleep(.6)
    assert saved()['lessons']['PROJECTION']['parameters']!=before['lessons']['PROJECTION']['parameters'],'Slider did not change acknowledged parameters'
    choose('重置实验',layer);expect('平面俯仰 90.00')
    choose('关闭控制',layer)
    click('讲解与目录');info=wait_find('关闭讲解')[0].get('layer-id')
    choose('2. 同一个落点',info);expect('2 / 10 · 同一个落点')
    click('实验控制');layer=wait_find('关闭控制')[0].get('layer-id')
    choose('样本1',layer);choose('样本2',layer);choose('法向分量没有保留',layer)
    selected=saved()['lessons']['PROJECTION']['exercises']['projection.overlap_pair']
    assert selected['selectedSamples']==[0,1] and selected['attempts']==0
    assert selected['answer']=='lost','The native tap must select the intended answer before Check'
    choose('检查',layer);expect('本次检查正确')
    assert saved()['lessons']['PROJECTION']['exercises']['projection.overlap_pair']['independentCorrect']
    choose('关闭控制',layer);click('返回中枢')
    click('显式非线性特征映射  ·  继续探索');expect('2 / 7 · 改变特征表示')
    assert abs(saved()['lessons']['MAPPING']['parameters']['amount']-.1)<1e-8
    for _ in range(2): click('下一步')
    expect('4 / 7 · 边界上的样本');capture('mapping')
    click('实验控制');layer=wait_find('关闭控制')[0].get('layer-id')
    choose('正类（含边界）',layer);choose('检查',layer);expect('本次检查正确')
    choose('关闭控制',layer);click('设置')
    settings=wait_find('关闭设置')[0].get('layer-id')
    switches=[n for n in nodes() if n.get('content-desc') in ('减少动态开关','声音开关') and n.get('layer-id')==settings]
    assert len(switches)==2,f'Switch semantics missing: {[(n.get("class"),n.get("text")) for n in nodes() if n.get("layer-id")==settings]}'
    for n in switches: tap_node(n)
    time.sleep(.4);assert saved()['settings']=={'audioEnabled':False,'reducedMotion':False}
    choose('清空全部进度',settings);expect('清空全部学习进度');choose('取消清空',settings)
    assert saved()['lessons']['MAPPING']['stepId']=='mapping.boundary'
    choose('关闭设置',settings)
    snapshot=saved();cli('app','stop',package);cli('app','launch',package)
    expect('从这里开始');click('继续上次探索');expect('4 / 7 · 边界上的样本')
    assert saved()['lessons']==snapshot['lessons']
    click('实验控制');expect('观察角度 0.00° / 0.00°');click('关闭控制')
    click('返回中枢');click('设置与进度');settings=wait_find('关闭设置')[0].get('layer-id')
    choose('清空全部进度',settings);choose('确认清空全部',settings)
    assert saved()['lastLesson'] is None and not saved()['clues']
    for p in saved()['lessons'].values(): assert not p['exercises'] and not p['visited']
    capture('settings-cleared');choose('关闭设置',settings)
    click('退出应用');expect('离开学习空间');click('继续留在这里');expect('从这里开始')
    click('退出应用');click('保存并离开');time.sleep(.5)
    cli('app','launch',package);expect('从这里开始')
    crash=shell('logcat','-b','crash','-d','-t','80').stdout
    (args.out/'crash.txt').write_text(crash)
    assert not crash.strip(),'Crash buffer is not empty'
    log=shell('logcat','-d','-s','P06:I','*:S').stdout
    (args.out/'native-state.txt').write_text(log)
    assert 'owner=1 capacity=8' in log and 'samples=8' in log,'Native owner/state application evidence missing'
    checks=True
finally:
    try:
        cli('app','stop',package);reset_test_progress()
        for name,data in original.items():
            if data is not None:
                local=args.out/('restore-'+name);local.write_bytes(data)
                cli('files','push',str(local.resolve()),'/data/local/tmp/dt-p06-restore')
                shell('run-as',package,'cp','/data/local/tmp/dt-p06-restore','files/'+name)
                local.unlink()
        for name,data in original.items():
            actual=shell('run-as',package,'base64','files/'+name,allow_failure=True)
            assert (base64.b64decode(''.join(actual.stdout.split()),validate=True) if actual.returncode==0 else None)==data
        shell('rm','-f','/data/local/tmp/dt-p06-restore','/data/local/tmp/dt-p06-verification.xml')
        restored=True
    finally:
        try:
            shell('svc','wifi','enable' if wifi=='1' else 'disable')
            assert shell('settings','get','global','wifi_on').stdout.strip()==wifi
            wifi_restored=True
        finally:
            (args.out/'verification.json').write_text(json.dumps({'passed':checks and restored and wifi_restored,'checksPassed':checks,'progressRestored':restored,'wifiRestored':wifi_restored,'device':args.device,'records':records},ensure_ascii=False,indent=2)+'\n')
    cli('app','launch',package)
print('P06 native integration PASS; original progress and Wi-Fi restored',flush=True)
