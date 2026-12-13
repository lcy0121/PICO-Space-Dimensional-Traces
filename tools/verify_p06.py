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
from types import SimpleNamespace
from progress_backup import ProgressBackup
from native_layers import assign_layers,new_product_anr

parser=argparse.ArgumentParser(description=__doc__)
parser.add_argument('--device',required=True)
parser.add_argument('--out',type=Path,required=True)
parser.add_argument('--all-panels',action='store_true',help='Read all native roots with the self-targeted P07 test probe')
parser.add_argument('--accessibility-input',action='store_true',help='Use public Android accessibility actions; verify actual UI/state changes separately')
parser.add_argument('--course-smoke',action='store_true',help='Short native course smoke with the selected course')
cases=parser.add_mutually_exclusive_group()
cases.add_argument('--protected-exit-only',action='store_true',help='Only verify future-version no-write exit and restoration')
cases.add_argument('--layout-only',action='store_true',help='Capture the three native control sections and restore originals')
cases.add_argument('--mapping-course',action='store_true',help='P08 native feature mapping course')
cases.add_argument('--projection-course',action='store_true',help='P07 native course; normally invoked through verify_p07.py')
args=parser.parse_args()
if args.accessibility_input and not args.all_panels:
    parser.error('--accessibility-input requires --all-panels')
if args.course_smoke and not (args.projection_course or args.mapping_course):
    parser.error('--course-smoke requires a native course mode')
if (args.projection_course or args.mapping_course) and not (args.all_panels and args.accessibility_input):
    parser.error('Native course requires all-panel reading and verified native accessibility input')
if not args.device.startswith('emulator-'):
    raise SystemExit('Development emulator only.')
args.out.mkdir(parents=True,exist_ok=True)
package='com.lcy.spatiallearning'
records=[]
(args.out/'verification.json').write_text(json.dumps({'passed':False,'status':'preparing'})+'\n')
progress_files=['progress.json','progress.json.bak','progress.json.new','progress.json.recovery','progress.json.recovery.bak','progress.json.recovery.new']

def cli(*parts,allow_failure=False):
    result=subprocess.run(['pico-cli',*parts,'--device',args.device],capture_output=True,text=True,timeout=60)
    if result.returncode and not allow_failure:
        raise RuntimeError(result.stdout+result.stderr)
    return result

def shell(*parts,**kwargs):
    return cli('shell',*parts,**kwargs)

def stop_app():
    cli('app','stop',package)
    time.sleep(1.0)  # The emulator releases its Full Space lease asynchronously.

def launch_app():
    for attempt in range(3):
        result=cli('app','launch',package,allow_failure=True)
        records.append({'launchAttempt':attempt+1,'code':result.returncode,'output':result.stdout+result.stderr})
        if result.returncode==0:
            if args.all_panels:
                started=time.monotonic()
                while time.monotonic()-started<30:
                    if any('交班笔记' in n.get('text','') for n in nodes()):
                        records.append({'nativeHubReadySeconds':round(time.monotonic()-started,3)})
                        return
                    time.sleep(.4)
                raise RuntimeError('Native hub did not become accessible within 30s; no UI launch success claimed')
            return
        crash=shell('logcat','-b','crash','-d','-t','80').stdout
        system=shell('logcat','-d','-t','150','-s','ActivityTaskManager:V','*:S').stdout
        if ('did not create a running process' not in result.stderr+result.stdout
                or "current full space don't allow start fullscreen" not in system
                or crash.strip()):
            raise RuntimeError(result.stdout+result.stderr)
        records.append({'emulatorLeaseRetry':True,'system':system})
        time.sleep(2.0)
    raise RuntimeError('Emulator Full Space lease still blocks launch; no launch success claimed')

def nodes():
    raw = None
    if args.all_panels:
        dump=shell('am','instrument','-w',package+'.test/com.lcy.spatiallearning.P07HierarchyProbe').stdout
        match=re.search(r'INSTRUMENTATION_RESULT: hierarchy=(.*)',dump)
        if not match and 'No product accessibility roots found' in dump:
            records.append({'nativeProbe':'not-ready:no-product-roots'})
            return []  # Stage surfaces may not be registered immediately after a successful launch.
        if not match or 'INSTRUMENTATION_RESULT: result=PASS:' not in dump:
            raise RuntimeError('Read-only native probe failed: '+dump[-2500:])
        raw=base64.b64decode(match[1],validate=True).decode('utf-8')
    for _ in range(0 if args.all_panels else 4):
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
    tree=ET.fromstring(raw)
    if args.all_panels:
        records.extend(assign_layers(list(tree),shell('dumpsys','window','windows').stdout,package,shell('dumpsys','input').stdout))
        (args.out/'native-hierarchy.xml').write_text(raw)
    walk(tree)
    result=list(found.values())
    app_nodes=[n for n in result if n.get('package')==package]
    if not args.all_panels and app_nodes and not any(n.get('layer-id') for n in app_nodes):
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
    if args.accessibility_input:
        label=n.get('text') or n.get('content-desc')
        assert label and n.get('root-width') and n.get('root-height'),'Native action has no observed selector'
        label64=base64.b64encode(label.encode()).decode()
        result=shell('am','instrument','-w','-e','action','click','-e','width',n.get('root-width'),'-e','height',n.get('root-height'),'-e','label64',label64,package+'.test/com.lcy.spatiallearning.P07HierarchyProbe').stdout
        assert 'INSTRUMENTATION_RESULT: action=click:true' in result,result[-2000:]
        records.append({'nativeAccessibilityClick':label,'observedRoot':[n.get('root-width'),n.get('root-height')]})
        time.sleep(.3)
        return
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
    if args.accessibility_input:
        result=shell('am','instrument','-w','-e','action','forward' if up else 'backward','-e','width',views[0].get('root-width'),'-e','height',views[0].get('root-height'),package+'.test/com.lcy.spatiallearning.P07HierarchyProbe').stdout
        assert 'INSTRUMENTATION_RESULT: action=' in result,result[-2000:]
        records.append({'nativeAccessibilityScroll':'forward' if up else 'backward','accepted':':true' in result})
        time.sleep(.5);return
    x1,y1,x2,y2=map(int,re.findall(r'\d+',views[0].get('bounds')))
    height=y2-y1
    start=y1+int(height*(.82 if up else .25));end=y1+int(height*(.25 if up else .82))
    x=x1+int((x2-x1)*.82)  # Inside content, away from the system window resize hit region.
    shell('input','swipe',str(x),str(start),str(x),str(end),'700','--layerid',layer)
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
checks=restored=wifi_restored=app_restored=False
wifi=shell('settings','get','global','wifi_on').stdout.strip()
if wifi not in ('0','1'):
    raise SystemExit(f'Unrecognized Wi-Fi state {wifi}; no changes made')
stop_app()
available=set(shell('run-as',package,'ls','files').stdout.split())
for name in progress_files:
    result=shell('run-as',package,'base64','files/'+name,allow_failure=True)
    if result.returncode and name in available:
        raise RuntimeError(f'Cannot back up existing {name}; original files preserved, test not started')
    original[name]=base64.b64decode(''.join(result.stdout.split()),validate=True) if result.returncode==0 else None
backup=ProgressBackup.capture(args.out,original)
records.append({'originalBackup':str(backup.path)})
try:
    if args.all_panels:
        original_anr=shell('dumpsys','activity','lastanr').stdout
        (args.out/'pre-existing-anr.txt').write_text(original_anr)
        (args.out/'pre-existing-crash.txt').write_text(shell('logcat','-b','crash','-d').stdout)
        shell('logcat','-b','crash','-c')
    reset_test_progress()
    shell('svc','wifi','disable')
    assert shell('settings','get','global','wifi_on').stdout.strip()=='0'
    launch_app()
    if args.mapping_course:
        from verify_p08 import run_course
        run_course(SimpleNamespace(**globals()),args.course_smoke)
    elif args.projection_course:
        from verify_p07 import run_course
        run_course(SimpleNamespace(**globals()),args.course_smoke)
    elif args.layout_only:
        expect('交班笔记');capture('hub')
        click('投影与 PCA  ·  接班核对');expect('1 / 10 · 清点来访的样本')
        click('讲解与目录');info=wait_find('关闭讲解')[0].get('layer-id')
        choose('6. 上一班选了哪一面',info);expect('6 / 10 · 上一班选了哪一面')
        click('实验控制');layer=wait_find('关闭控制')[0].get('layer-id')
        for tab,visible,name in [('观察','观察角度 0.00° / 0.00°','observe'),('参数','平面偏航','parameters'),('自检','核对判断','self-check')]:
            click(tab,layer);expect(visible)
            time.sleep(1.0);capture(name)
        choose('关闭控制',layer);click('返回中枢');expect('交班笔记')
    elif not args.protected_exit_only:
        expect('交班笔记');capture('hub')
        click('特征映射  ·  接班核对')
        expect('1 / 7 · 一把直尺的极限')
        primary_button=wait_find('实验控制')[0]
        primary_layer=click('实验控制');expect('观察角度 0.00° / 0.00°')
        layer=wait_find('关闭控制')[0].get('layer-id')
        assert len(find('关闭控制'))==1,'Duplicate control window'
        before=saved();click('向右看',layer);expect('观察角度 15.00° / 0.00°')
        assert saved()==before,'Observation must not write experiment progress'
        click('关闭控制',layer);click('下一步');expect('2 / 7 · 第三个数从哪来')
        click('实验控制');layer=wait_find('关闭控制')[0].get('layer-id')
        click('参数',layer)
        choose('抬升 t +',layer)
        assert abs(saved()['lessons']['MAPPING']['parameters']['amount']-.1)<1e-8
        choose('关闭控制',layer);click('返回中枢')
        assert not find('关闭控制'),'Context window leaked on return to hub'
        click('投影与 PCA  ·  接班核对');expect('1 / 10 · 清点来访的样本')
        click('讲解与目录');expect('讲解与目录')
        info=wait_find('关闭讲解')[0].get('layer-id')
        choose('6. 上一班选了哪一面',info);expect('6 / 10 · 上一班选了哪一面')
        assert not find('关闭讲解'),'Old explanation window was not closed'
        click('实验控制');layer=wait_find('关闭控制')[0].get('layer-id')
        click('参数',layer)
        choose('XY平面',layer)
        choose('平面偏航 +',layer)
        before=saved();assert before['lessons']['PROJECTION']['parameters']['u']!=[1.,0.,0.]
        click('观察',layer)
        choose('向右看',layer);assert saved()==before
        choose('重置观察',layer);assert saved()==before
        click('参数',layer)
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
        choose('重置实验',layer)
        assert abs(saved()['lessons']['PROJECTION']['parameters']['v'][2]-1.0)<1e-10
        choose('关闭控制',layer)
        click('讲解与目录');info=wait_find('关闭讲解')[0].get('layer-id')
        choose('2. 一处，两份记录',info);expect('2 / 10 · 一处，两份记录')
        click('实验控制');layer=wait_find('关闭控制')[0].get('layer-id')
        choose('样本1',layer);choose('样本2',layer);choose('它们只在垂直于平面的方向上不同，投影后这项差别消失了',layer)
        selected=saved()['lessons']['PROJECTION']['exercises']['projection.overlap_pair']
        assert selected['selectedSamples']==[0,1] and selected['attempts']==0
        assert selected['answer']=='lost','The native tap must select the intended answer before Check'
        choose('核对判断',layer);expect('清点表补齐了。以后记得把样本数和落点数分两栏写。')
        assert saved()['lessons']['PROJECTION']['exercises']['projection.overlap_pair']['independentCorrect']
        choose('关闭控制',layer);click('返回中枢')
        click('特征映射  ·  继续核对');expect('2 / 7 · 第三个数从哪来')
        assert abs(saved()['lessons']['MAPPING']['parameters']['amount']-.1)<1e-8
        for _ in range(2): click('下一步')
        expect('4 / 7 · 压在线上那一点');capture('mapping')
        click('实验控制');layer=wait_find('关闭控制')[0].get('layer-id')
        choose('补正类，边界也算在正类里',layer);choose('核对判断',layer);expect('这张标签补好了。等号让边界也有明确归属。')
        choose('关闭控制',layer);click('设置')
        settings=wait_find('关闭设置')[0].get('layer-id')
        switches=[n for n in nodes() if n.get('content-desc') in ('减少动态开关','声音开关') and n.get('layer-id')==settings]
        assert len(switches)==2,f'Switch semantics missing: {[(n.get("class"),n.get("text")) for n in nodes() if n.get("layer-id")==settings]}'
        for n in switches: tap_node(n)
        time.sleep(.4);assert saved()['settings']=={'audioEnabled':False,'reducedMotion':False}
        choose('清空全部进度',settings);expect('清空全部学习进度');choose('取消清空',settings)
        assert saved()['lessons']['MAPPING']['stepId']=='mapping.boundary'
        choose('关闭设置',settings)
        snapshot=saved();stop_app();launch_app()
        expect('交班笔记');click('回到上次记录');expect('4 / 7 · 压在线上那一点')
        assert saved()['lessons']==snapshot['lessons']
        click('实验控制');click('观察');expect('观察角度 0.00° / 0.00°');click('关闭控制')
        click('返回中枢');click('设置与进度');settings=wait_find('关闭设置')[0].get('layer-id')
        choose('清空全部进度',settings);choose('确认清空全部',settings)
        assert saved()['lastLesson'] is None and not saved()['clues']
        for p in saved()['lessons'].values(): assert not p['exercises'] and not p['visited']
        capture('settings-cleared');choose('关闭设置',settings)
        click('退出应用');expect('离开学习空间');click('继续留在这里');expect('交班笔记')
        click('退出应用');click('离开学习空间');time.sleep(.5)
        launch_app();expect('交班笔记')
    if not args.layout_only and not args.course_smoke:
        stop_app()
        future=b'{"schemaVersion":99,"sentinel":"p06-exit-probe"}'
        future_file=args.out/'future-probe.json';future_file.write_bytes(future)
        cli('files','push',str(future_file.resolve()),'/data/local/tmp/dt-p06-restore')
        shell('run-as',package,'cp','/data/local/tmp/dt-p06-restore','files/progress.json')
        launch_app();expect('存档版本 99 无法读取')
        hub=wait_find('维迹')[0].get('layer-id')
        choose('退出应用',hub);expect('已保留原始存档')
        click('离开学习空间')
        transport=shell('run-as',package,'cat','files/progress.json').stdout
        actual=base64.b64decode(''.join(shell('run-as',package,'base64','files/progress.json').stdout.split()),validate=True)
        records.append({'futureTextTransport':repr(transport),'exactBytesUnchanged':actual==future})
        assert actual==future
        records.append({'protectedVersionExit':True,'originalUnchanged':True})
    if args.all_panels:
        current_anr=shell('dumpsys','activity','lastanr').stdout
        (args.out/'anr.txt').write_text(current_anr)
        assert not new_product_anr(original_anr,current_anr,package),'New product ANR recorded during native checks'
    crash=shell('logcat','-b','crash','-d','-t','80').stdout
    (args.out/'crash.txt').write_text(crash)
    assert not crash.strip(),'Crash buffer is not empty'
    log=shell('logcat','-d','-s','P06:I','*:S').stdout
    (args.out/'native-state.txt').write_text(log)
    assert 'owner=1 capacity=8' in log and 'samples=8' in log,'Native owner/state application evidence missing'
    checks=True
except BaseException:
    # Preserve the failing UI before restoration/normal launch replaces the last hierarchy.
    current=args.out/'native-hierarchy.xml'
    if current.exists(): (args.out/'failure-hierarchy.xml').write_bytes(current.read_bytes())
    try: capture('failure-native')
    except Exception as failure: records.append({'failureCaptureError':str(failure)})
    try: (args.out/'failure-crash.txt').write_text(shell('logcat','-b','crash','-d').stdout)
    except Exception as failure: records.append({'failureCrashReadError':str(failure)})
    raise
finally:
    try:
        stop_app()
        def install_original(name,path):
            cli('files','push',str(path.resolve()),'/data/local/tmp/dt-p06-restore')
            shell('run-as',package,'cp','/data/local/tmp/dt-p06-restore','files/'+name)
        def read_original(name):
            actual=shell('run-as',package,'base64','files/'+name,allow_failure=True)
            if actual.returncode:
                if name in shell('run-as',package,'ls','files').stdout.split():
                    raise RuntimeError('Restored original cannot be read; durable backup retained')
                return None
            return base64.b64decode(''.join(actual.stdout.split()),validate=True)
        backup.restore(reset_test_progress,install_original,read_original)
        shell('rm','-f','/data/local/tmp/dt-p06-restore','/data/local/tmp/dt-p06-verification.xml')
        restored=True
    finally:
        try:
            shell('svc','wifi','enable' if wifi=='1' else 'disable')
            assert shell('settings','get','global','wifi_on').stdout.strip()==wifi
            wifi_restored=True
        finally:
            try:
                if restored and wifi_restored:
                    launch_app()
                    if args.all_panels:
                        restored_anr=shell('dumpsys','activity','lastanr').stdout
                        (args.out/'restored-anr.txt').write_text(restored_anr)
                        assert not new_product_anr(original_anr,restored_anr,package),'New product ANR during restoration'
                    app_restored=True
            finally:
                (args.out/'verification.json').write_text(json.dumps({
                    'passed':checks and restored and wifi_restored and app_restored,
                    'case':('mapping-smoke' if args.course_smoke else 'mapping-course') if args.mapping_course else ('projection-smoke' if args.course_smoke else 'projection-course') if args.projection_course else 'layout' if args.layout_only else 'protected-exit' if args.protected_exit_only else 'full',
                    'checksPassed':checks,'progressRestored':restored,'wifiRestored':wifi_restored,
                    'appRestored':app_restored,'backupPath':str(backup.path),'device':args.device,
                    'records':records},ensure_ascii=False,indent=2)+'\n')
print(('P08' if args.mapping_course else 'P07' if args.projection_course else 'P06')+' native integration PASS; original progress and Wi-Fi restored',flush=True)
