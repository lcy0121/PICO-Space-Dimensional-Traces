#!/usr/bin/env python3
"""P09 native archive acceptance through public ROM Accessibility; no helper APK.
Development emulator only. Durable originals, Wi-Fi and normal app launch are restored.
"""
import argparse
import base64
import hashlib
import json
from pathlib import Path
import subprocess
import time
from progress_backup import ProgressBackup
from spatial_runtime import restore_native_state
from surface_guard import sample_surface,assert_surface
from native_layers import new_product_anr

PACKAGE='com.lcy.spatiallearning'
FILES=['progress.json','progress.json.bak','progress.json.new','progress.json.recovery','progress.json.recovery.bak','progress.json.recovery.new']

class ArchiveDriver:
    def __init__(self,device,out):
        self.device=device;self.out=out;self.records=[];self.surface=None
    def cli(self,*args,allow_failure=False):
        r=subprocess.run(['pico-cli',*args,'--device',self.device],capture_output=True,text=True,timeout=60)
        if r.returncode and not allow_failure:raise RuntimeError(r.stdout+r.stderr)
        return r
    def shell(self,*args,**kwargs):return self.cli('shell',*args,**kwargs)
    def query(self):
        result=json.loads(self.cli('interact','query','--package',PACKAGE,'--compact','--format','json').stdout)
        assert result.get('package')==PACKAGE and ('controls' in result or 'content' in result),result
        assert not result.get('truncated') and not result.get('meta',{}).get('truncated'),'Truncated public snapshot'
        (self.out/'native-snapshot.json').write_text(json.dumps(result,ensure_ascii=False,indent=2)+'\n')
        return result
    def names(self):
        d=self.query();return [n.get('name','') for group in ['controls','content'] for n in d.get(group,[])]
    def expect(self,text):
        for _ in range(5):
            if any(text in name for name in self.names()):
                self.records.append({'expect':text,'passed':True});print('PASS',text,flush=True);return
            time.sleep(.3)
        raise AssertionError('Missing native content: '+text)
    def absent(self,text):assert not any(text==n for n in self.names()),'Still present: '+text
    def act(self,text,action='click',role='Button',node=None):
        click_actions=[a for a in node.get('actions',[]) if a.get('key')=='click'] if node else []
        if node:assert len(click_actions)==1,('No unique public click action',node)
        r=self.cli('interact','act','--package',PACKAGE,*(['--node',node['node'],'--action-id',str(click_actions[0]['id'])] if node else []),'--text',text,*(['--role',role] if role else []),'--action',action,'--refresh','auto','--compact','--format','json',allow_failure=True)
        data=json.loads(r.stdout)
        # A post-action read can fail after the action already happened. Preserve that
        # fact regardless of the CLI exit code; callers verify outcome separately.
        if not data.get('performed'):
            self.records.append({'notPerformed':text,'action':action,'result':data})
            return False,data
        self.records.append({'publicAction':text,'action':action,'performed':True,'result':data});return True,data
    def click_after_transition(self,text):
        # Read-only polls while the ROM retires the old Stage attachment.
        observed=[]
        for attempt in range(10):
            nodes=[n for n in self.query().get('controls',[])
                   if n.get('role')=='Button' and n.get('name')==text]
            observed.append([n['node'] for n in nodes])
            if len(nodes)==1:
                self.records.append({'transitionButton':text,'observedNodes':observed})
                ok,result=self.act(text,node=nodes[0])
                assert ok,result
                time.sleep(.25)
                return
            if attempt<9:time.sleep(.25)
        raise AssertionError(('No unique transition button',text,observed))

    def click(self,text,scroll=False,role='Button'):
        # A performed action is never replayed. Re-resolve only after TARGET_NOT_FOUND and a real scroll.
        scroll_label='档案正文' if scroll is True else scroll
        direction='scroll_forward'
        for _ in range(10 if scroll else 1):
            # Option text also appears in each source button's current state. Bind an exact
            # current public Button before acting; never reuse node IDs across commands.
            option_names={target for _,target in PROJECTION+MAPPING}
            if text.startswith('档案记录：') or text in option_names:
                q=self.query()
                candidates=[n for n in q.get('controls',[]) if n.get('role')=='Button' and
                    (n.get('name')==text or (text.startswith('档案记录：') and n.get('name','').startswith(text+' ')))]
                assert len(candidates)<=1,('Ambiguous exact public button',text,candidates)
                if candidates:ok,data=self.act(candidates[0]['name'],node=candidates[0])
                else:ok,data=False,{'errors':[{'code':'TARGET_NOT_FOUND'}]}
            else:ok,data=self.act(text,role=role)
            if ok:time.sleep(.15);return
            codes=[x.get('code') for x in data.get('errors',[])]
            if not scroll or 'TARGET_NOT_FOUND' not in codes:raise AssertionError(data)
            q=self.query();views=[n for n in q.get('controls',[]) if n.get('role')=='ScrollView' and scroll_label in n.get('name','')]
            assert len(views)==1,('No unique native archive scroll owner',q)
            v=views[0];actions=[a for a in v.get('actions',[]) if a.get('key')==direction]
            if not actions and direction=='scroll_forward':
                direction='scroll_backward';actions=[a for a in v.get('actions',[]) if a.get('key')==direction]
            assert len(actions)==1,('No published scroll in the remaining direction',v)
            r=self.cli('interact','act','--package',PACKAGE,'--node',v['node'],'--action-id',str(actions[0]['id']),'--text',v['name'],'--action',direction,'--refresh','auto','--compact','--format','json')
            result=json.loads(r.stdout);assert result.get('performed'),result
            time.sleep(.2)
        raise AssertionError('Could not reveal '+text)
    def saved(self):return json.loads(self.shell('run-as',PACKAGE,'cat','files/progress.json').stdout)
    def read(self,name):
        r=self.shell('run-as',PACKAGE,'base64','files/'+name,allow_failure=True)
        if r.returncode:
            assert name not in self.shell('run-as',PACKAGE,'ls','files').stdout.split(),'Unreadable original'
            return None
        return base64.b64decode(''.join(r.stdout.split()),validate=True)
    def clear(self):self.shell('run-as',PACKAGE,'rm','-f',*['files/'+n for n in FILES])
    def install_file(self,name,path):
        self.cli('files','push',str(path.resolve()),'/data/local/tmp/dt-p09-restore')
        self.shell('run-as',PACKAGE,'cp','/data/local/tmp/dt-p09-restore','files/'+name)
    def stop(self):self.cli('app','stop',PACKAGE);time.sleep(1)
    def launch(self, marker='交班笔记'):
        self.cli('app','launch',PACKAGE);self.expect(marker)
    def picture(self,name):
        time.sleep(3)
        self.cli('capture','screenshot','--spatial','--size','1920x1080','--out',str((self.out/(name+'.png')).resolve()),'--replace')
        path=self.out/(name+'.png')
        assert path.read_bytes()[:8]==b'\x89PNG\r\n\x1a\n'
        if 'archive' in name:
            current=sample_surface(path,self.surface)
            if self.surface is None:self.surface=current
            assert_surface(self.surface,current)
            self.records.append({'spatialSurface':name,**current,'baselinePixels':self.surface['pixels']})
    def directory(self):self.click('档案目录');self.expect('阅读附注：原样本能省掉吗')
    def fragment(self,title):self.click('阅读附注：'+title);self.expect(title)
    def match(self,relations):
        for source,target in relations:
            self.click('档案记录：'+source,scroll=True);self.click(target,scroll=True)
        self.click('核对记录',scroll=True);self.expect('对应成立，附注已收集。')

PROJECTION=[('写下的两个数','记下平面内的落点'),('中心与两根单位轴','把落点放回三维空间'),('原样本','找出重构前后相差的那一段')]
MAPPING=[('原来的 x 和 y','标出点在原图的位置'),('新添的 t(x² + y²)','记下点被抬到多高'),('选定的 h','划出哪些位置应判正类')]

def course(d):
    # Directly enter mapping, keep all archive and mathematical work optional.
    d.click('特征映射  ·  接班核对');d.expect('1 / 7 · 一把直尺的极限')
    d.click('讲解与目录');d.expect('虚构档案 · 可选');d.click('关闭讲解')
    assert d.saved()['clues']=={} and all(not p['exercises'] for p in d.saved()['lessons'].values())
    d.click('返回中枢',scroll='特征映射');d.click('中枢档案');d.expect('已收集 0/2');d.picture('archive-directory')
    d.fragment('原样本能省掉吗');before=d.saved()
    d.click('核对记录',scroll=True);d.expect('请先对应：');assert d.saved()==before
    d.click('档案记录：写下的两个数',scroll=True);d.click('找出重构前后相差的那一段',scroll=True)
    # Complete a wrong answer before checking, so mismatch feedback has the actual row labels.
    d.click('档案记录：中心与两根单位轴',scroll=True);d.click('记下平面内的落点',scroll=True)
    d.click('档案记录：原样本',scroll=True);d.click('把落点放回三维空间',scroll=True)
    d.click('核对记录',scroll=True);d.expect('请重新比较：');assert d.saved()==before
    d.click('配对提示',scroll=True);assert d.saved()==before
    d.match(PROJECTION);first=d.saved();assert first['clues']=={'projection.annotation_01':False}
    assert first['lessons']==before['lessons']
    d.picture('projection-archive-collected')
    d.click('重新配对');d.click('核对记录',scroll=True);assert d.saved()==first
    d.directory();d.fragment('平面只调一次吗');d.match(MAPPING)
    assert d.saved()['clues']=={'projection.annotation_01':False,'mapping.annotation_01':False}
    d.directory();d.click('阅读短结尾',scroll=True);d.expect('留给下一班的空行');d.picture('archive-ending')
    d.click('关闭档案');d.absent('关闭档案')
    snapshot=d.saved();d.stop();d.launch();d.click('中枢档案');d.expect('已收集 2/2');assert d.saved()==snapshot
    d.absent('档案目录')
    d.fragment('原样本能省掉吗');d.expect('来源：匹配收集');d.click('关闭档案')
    d.click('投影与 PCA  ·  接班核对');d.click_after_transition('讲解与目录');d.click('6. 上一班选了哪一面',scroll='讲解正文');d.expect('6 / 10 · 上一班选了哪一面')
    d.click('实验控制');d.click('参数',role=None);d.click('重置实验',scroll='实验控制正文')
    d.click('关闭控制');assert d.saved()['clues']==snapshot['clues'];d.click('返回中枢',scroll='投影与 PCA')
    # Reverse collection order, using explicit viewing. Course scores remain independent.
    d.stop();d.clear();d.launch();d.click('中枢档案');d.fragment('平面只调一次吗')
    d.click('直接查看',scroll=True);d.expect('来源：曾直接查看');assert d.saved()['clues']=={'mapping.annotation_01':True}
    d.directory();d.fragment('原样本能省掉吗');d.click('配对提示',scroll=True);d.click('直接查看',scroll=True)
    d.expect('来源：曾直接查看');d.directory();d.click('阅读短结尾',scroll=True);d.expect('留给下一班的空行')
    viewed=d.saved();assert all(not p['exercises'] for p in viewed['lessons'].values())
    assert viewed['clues']=={'mapping.annotation_01':True,'projection.annotation_01':True}
    d.click('关闭档案');d.click('特征映射  ·  接班核对');d.expect('1 / 7 · 一把直尺的极限')
    assert d.saved()['clues']==viewed['clues'];d.click('中枢档案');d.click('关闭档案');d.absent('关闭档案')
    # Opening a route does not collect and entering a new step closes the archive context.
    d.click('讲解与目录');d.click('6. 留下一条选法',scroll='讲解正文');d.expect('6 / 7 · 留下一条选法')
    d.click('中枢档案',scroll='特征映射');d.expect('已收集 2/2');d.click('下一步',scroll='特征映射');d.expect('7 / 7 · 翻到映射的背面');d.absent('关闭档案')
    d.click('中枢档案',scroll='特征映射');d.expect('平面只调一次吗');d.picture('mapping-archive-direct-view')
    d.click('关闭档案');d.click('返回中枢',scroll='特征映射')
    protected_exit(d)


def protected_exit(d):
    # Future save remains byte-identical when leaving the app.
    d.stop();d.clear();future=b'{"schemaVersion":99,"sentinel":"p09-exit"}'
    path=d.out/'future-probe.json';path.write_bytes(future);d.install_file('progress.json',path)
    d.launch();d.expect('存档版本 99 无法读取');d.click('退出应用',scroll='交班笔记');d.expect('已保留原始存档');d.click('离开学习空间',scroll='离开学习空间')
    assert d.read('progress.json')==future
    d.records.append({'protectedVersionExit':True,'exactBytesUnchanged':True})

def learning_only_course(d):
    for title,steps in [
        ('特征映射',['一把直尺的极限','第三个数从哪来','让两圈错开','压在线上那一点','旧刻度失效了','留下一条选法']),
        ('投影与 PCA',['清点来访的样本','一处，两份记录','先对准原点','能补回那一格吗','差的一格要入账','上一班选了哪一面','沿用昨天的星号','给星号补个条件'])]:
        d.click(title+'  ·  接班核对')
        for i,step in enumerate(steps):
            d.expect(f'{i+1} / '+('7' if title=='特征映射' else '10')+' · '+step)
            if i<len(steps)-1:d.click('下一步')
        d.click('讲解与目录');d.expect('虚构档案 · 可选');d.click('关闭讲解')
        state=d.saved();assert state['clues']=={} and all(not p['exercises'] for p in state['lessons'].values())
        d.picture('mapping-learning-only' if title=='特征映射' else 'projection-learning-only')
        if title=='特征映射':
            d.click('中枢档案',scroll=title);d.expect('已收集 0/2')
            d.click('下一步',scroll=title);d.expect('7 / 7 · 翻到映射的背面');d.absent('关闭档案')
            d.click('中枢档案',scroll=title);d.expect('平面只调一次吗');d.click('关闭档案')
            assert d.saved()['clues']=={}
        d.click('返回中枢',scroll=title)
    d.records.append({'bothTopicsLearningWithoutCluesOrAnswers':True})

def visual_course(d):
    d.click('中枢档案');d.expect('已收集 0/2');d.picture('archive-directory')
    d.fragment('原样本能省掉吗');d.picture('archive-matching');d.click('配对提示',scroll=True);d.click('配对提示',scroll=True);d.picture('archive-two-hints')
    d.click('直接查看',scroll=True);d.expect('来源：曾直接查看');d.picture('archive-fragment')
    d.directory();d.fragment('平面只调一次吗');d.click('直接查看',scroll=True);d.expect('来源：曾直接查看')
    d.directory();d.click('阅读短结尾',scroll=True);d.expect('留给下一班的空行');d.picture('archive-ending')
    assert d.saved()['clues']=={'projection.annotation_01':True,'mapping.annotation_01':True}
    assert all(not p['exercises'] for p in d.saved()['lessons'].values())
    d.click('关闭档案');d.absent('关闭档案')
    d.records.append({'spatialCapture':True,'size':'1920x1080','publicArchiveReadingAndEnding':True})

def main():
    parser=argparse.ArgumentParser(description=__doc__);parser.add_argument('--learning-only',action='store_true');parser.add_argument('--protected-only',action='store_true');parser.add_argument('--visual-only',action='store_true');parser.add_argument('--device',required=True);parser.add_argument('--out',type=Path,required=True);args=parser.parse_args()
    if not args.device.startswith('emulator-'):raise SystemExit('Development emulator only')
    args.out.mkdir(parents=True,exist_ok=True);d=ArchiveDriver(args.device,args.out)
    case,walkthrough = (('spatial-visual',visual_course) if args.visual_only else
                        ('protected-exit',protected_exit) if args.protected_only else
                        ('learning-only',learning_only_course) if args.learning_only else ('archive-full',course))
    run_emulator_course(d,case,walkthrough)


def run_emulator_course(d,case,walkthrough,apk=None):
    if not d.device.startswith('emulator-'):raise ValueError('Development emulator only')
    d.out.mkdir(parents=True,exist_ok=True)
    result={k:False for k in ['passed','checksPassed','progressRestored','wifiRestored','appRestored']}
    if apk is None and case!='a00-t05-dormant-prototype-harness':
        apk=Path(__file__).resolve().parent.parent/'app/build/outputs/apk/debug/app-debug.apk'
    result.update(device=d.device,case=case,records=d.records)
    report=d.out/'verification.json'
    backup=None
    wifi=None
    wifi_touched=False
    anr=None
    start=time.monotonic()
    report.write_text(json.dumps(result,ensure_ascii=False)+'\n')
    try:
        if apk is not None:
            result['apkSha256']=hashlib.sha256(apk.read_bytes()).hexdigest()
        wifi=d.shell('settings','get','global','wifi_on').stdout.strip();assert wifi in ('0','1')
        installed=d.shell('pm','path',PACKAGE).stdout.strip().splitlines()
        base,=[line.removeprefix('package:') for line in installed if line.endswith('/base.apk')]
        actual=d.shell('sha256sum',base).stdout.split()[0]
        result['installedApkSha256']=actual
        assert actual==result.setdefault('apkSha256',actual),'Installed product differs from the selected acceptance APK'
        anr=d.shell('dumpsys','activity','lastanr').stdout;(d.out/'pre-existing-anr.txt').write_text(anr)
        (d.out/'pre-existing-crash.txt').write_text(d.shell('logcat','-b','crash','-d').stdout)
        d.stop();backup=ProgressBackup.capture(d.out,{n:d.read(n) for n in FILES});result['backupPath']=str(backup.path)
        d.clear()
        wifi_touched=True
        d.shell('svc','wifi','disable')
        assert d.shell('settings','get','global','wifi_on').stdout.strip()=='0'
        d.shell('logcat','-b','crash','-c')
        d.launch()
        walkthrough(d)
        current=d.shell('dumpsys','activity','lastanr').stdout;(d.out/'anr.txt').write_text(current);assert not new_product_anr(anr,current,PACKAGE)
        crash=d.shell('logcat','-b','crash','-d').stdout;(d.out/'crash.txt').write_text(crash);assert not crash.strip()
        result['checksPassed']=True
    except BaseException as e:
        result['error']=repr(e)
        try:(d.out/'failure-snapshot.json').write_text(json.dumps(d.query(),ensure_ascii=False,indent=2)+'\n')
        except Exception as other:result['snapshotError']=repr(other)
        if case in ('archive-full','protected-exit','spatial-visual','learning-only') and backup is not None:
            try:d.picture('failure-native')
            except Exception as other:result['captureError']=repr(other)
        raise
    finally:
        def restore_progress():
            if backup:
                d.stop();backup.restore(d.clear,d.install_file,d.read)
                d.shell('rm','-f','/data/local/tmp/dt-p09-restore')
            else:
                result['progressUntouched']=True
            return True
        def restore_wifi():
            if not wifi_touched:
                result['wifiUntouched']=True
                return True
            d.shell('svc','wifi','enable' if wifi=='1' else 'disable')
            return d.shell('settings','get','global','wifi_on').stdout.strip()==wifi
        def normal_launch():
            d.launch();last=d.shell('dumpsys','activity','lastanr').stdout;(d.out/'restored-anr.txt').write_text(last)
            assert anr is None or not new_product_anr(anr,last,PACKAGE)
            crash=d.shell('logcat','-b','crash','-d').stdout
            (d.out/'restored-crash.txt').write_text(crash)
            if backup is not None:assert not crash.strip()
            return True
        try:
            restore_native_state(result,restore_progress,restore_wifi,normal_launch)
        except BaseException as error:
            result['restorationError']=repr(error)
            raise
        finally:
            result['passed']=all(result[k] for k in ['checksPassed','progressRestored','wifiRestored','appRestored'])
            result['automatedElapsedSeconds']=round(time.monotonic()-start,3);report.write_text(json.dumps(result,ensure_ascii=False,indent=2)+'\n')
    print(case,'PASS; original progress, Wi-Fi and launch restored',flush=True)


if __name__=='__main__':main()
