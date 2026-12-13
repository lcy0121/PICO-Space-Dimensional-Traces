"""Offline observatory, lesson display and audio lifecycle on the development PICO emulator."""
import argparse
import json
from pathlib import Path
import re
import time

from verify_a00_t05 import SpatialDriver, run_emulator_course
from verify_p09 import PACKAGE


def expect_players(d, pid, count):
    for _ in range(10):
        dump=d.shell('dumpsys','audio').stdout
        rows=[line.strip() for line in dump.splitlines()
              if 'AudioPlaybackConfiguration piid:' in line and f'/{pid} state:started' in line]
        if len(rows)==count:
            d.records.append({'startedPlayers':rows,'expected':count})
            return
        time.sleep(.15)
    raise AssertionError((count,rows))


def walkthrough(d):
    airplane=d.shell('settings','get','global','airplane_mode_on').stdout.strip()
    assert airplane in ('0','1')
    try:
        if airplane=='0': d.shell('cmd','connectivity','airplane-mode','enable')
        assert d.shell('settings','get','global','airplane_mode_on').stdout.strip()=='1'
        offline_course(d)
    finally:
        if airplane=='0': d.shell('cmd','connectivity','airplane-mode','disable')
        assert d.shell('settings','get','global','airplane_mode_on').stdout.strip()==airplane
        d.records.append({'airplaneModeRestored':True})


def verify_art(d, pid):
    expected = {path.stem for path in Path('app/src/main/assets/models').glob('*.glb')}
    assert {"console_chassis","optical_chamber","coordinate_comparator","legend_optics","legend_register"} <= expected
    assert len(expected) == 11
    for _ in range(20):
        log = d.shell('logcat','-d','--pid',pid,'-s','P10:I').stdout
        if 'art-dress-done' in log:
            break
        time.sleep(.5)
    (d.out/'art-load.txt').write_text(log)
    assert 'art-dress-done' in log and 'failed id=' not in log, log
    assert set(re.findall(r'art-loaded id=([a-z_]+)',log)) == expected, log


def confirm_home(d):
    package = 'com.picoxr.systemui'
    for _ in range(8):
        tree = json.loads(d.shell('uiautomator spatial snapshot --package '+package).stdout)
        nodes = tree.get('nodes',[])
        if any(n.get('text') == '返回主界面' for n in nodes):
            break
        time.sleep(.25)
    by_id = {n['id']:n for n in nodes}
    label, = [n for n in nodes if n.get('text') == '确定']
    owner = label
    while not owner.get('clickable'):
        owner = by_id[owner['parentNodeId']]
    assert owner['visibleToUser'] and any(a['id']==16 for a in owner['actions'])
    result = json.loads(d.cli('interact','act','--package',package,'--node',owner['id'],
                              '--action-id','16','--refresh','never','--compact').stdout)
    assert result.get('performed'), result
    d.records.append({'confirmedHome':True})


def offline_course(d):
    pid=d.shell('pidof',PACKAGE).stdout.strip()
    assert re.fullmatch(r'\d+',pid)
    expect_players(d,pid,1)
    verify_art(d, pid)
    d.picture('hub')
    d.click_after_transition('投影与 PCA  ·  接班核对')
    d.expect('1 / 10 · 清点来访的样本')
    d.picture('projection')
    d.click('播放讲解')
    expect_players(d,pid,2)
    d.expect('暂停讲解')
    d.click('暂停讲解')
    expect_players(d,pid,1)
    log=d.shell('logcat','-d','--pid',pid,'-s','P10Audio:I').stdout
    (d.out/'mix.txt').write_text(log)
    targets=re.findall(r'music target=([0-9.]+)',log)
    assert targets[-2:]==['0.07','0.25'],targets
    d.click('讲解与目录')
    d.click_after_transition('继续播放')
    expect_players(d,pid,2)
    d.click('从头播放')
    expect_players(d,pid,2)
    d.click('停止讲解')
    expect_players(d,pid,1)
    d.click('播放本步')
    expect_players(d,pid,2)
    d.click('2. 一处，两份记录',scroll='讲解正文')
    d.expect('2 / 10 · 一处，两份记录')
    expect_players(d,pid,1)
    d.click('设置')
    assert d.saved()['settings']['reducedMotion']
    d.expect('背景音乐开关')
    d.picture('music-settings')
    assert d.saved()['settings']['musicEnabled'] is True
    assert not d.saved()['settings']['autoNarrate']
    d.click('调低讲解',scroll='设置正文')
    assert d.saved()['settings']['levels']==[1,2,2]
    d.click('调高讲解',scroll='设置正文')
    d.click('调高音乐',scroll='设置正文')
    assert d.saved()['settings']['levels']==[2,2,3]
    d.click('背景音乐开关',role=None)
    expect_players(d,pid,0)
    assert d.saved()['settings']['musicEnabled'] is False
    assert d.saved()['settings']['levels']==[2,2,3]
    d.click('调低反馈音',scroll='设置正文')
    assert d.saved()['settings']['levels']==[2,1,3]
    d.stop()
    d.launch()
    pid=d.shell('pidof',PACKAGE).stdout.strip()
    expect_players(d,pid,0)
    d.click_after_transition('回到上次记录')
    d.expect('2 / 10 · 一处，两份记录')
    d.click('设置')
    d.expect('音乐  50%')
    d.expect('反馈音  25%')
    expect_players(d,pid,0)
    d.click('背景音乐开关',role=None)
    expect_players(d,pid,1)
    d.click('调低音乐')
    d.click('调低音乐')
    expect_players(d,pid,0)
    assert d.saved()['settings']['levels'][0]==0
    d.click('调高音乐')
    expect_players(d,pid,1)
    d.click('自动讲解开关',role=None,scroll='设置正文')
    assert d.saved()['settings']['autoNarrate']
    d.click('声音开关',role=None,scroll='设置正文')
    assert d.saved()['settings']['audioEnabled'] is False
    expect_players(d,pid,0)
    d.click('关闭设置')
    d.click('讲解与目录')
    d.expect('讲解静音')
    d.expect('每个样本都沿着垂直于平面的方向投过去')
    d.picture('silent-explanation')
    d.click('关闭讲解')
    d.click('设置')
    d.click('声音开关',role=None)
    d.click('关闭设置')
    expect_players(d,pid,1)
    # Suspend the entire app, then verify its own audio resumes upon foreground launch.
    d.shell('input','keyevent','KEYCODE_HOME')
    confirm_home(d)
    expect_players(d,pid,0)
    d.cli('app','launch',PACKAGE)
    pid=d.shell('pidof',PACKAGE).stdout.strip()
    expect_players(d,pid,1)
    if any('返回中枢' in name for name in d.names()): d.click('返回中枢',scroll='投影与 PCA')
    d.expect('交班笔记')
    d.click_after_transition('特征映射  ·  接班核对')
    expect_players(d,pid,2)
    d.expect('暂停讲解')
    d.click('讲解与目录')
    d.click('3. 让两圈错开',scroll='讲解正文')
    d.expect('3 / 7 · 让两圈错开')
    expect_players(d,pid,2)
    d.click('暂停讲解')
    expect_players(d,pid,1)
    d.click('实验控制')
    d.click('对照',role=None)
    d.click('t=1.000',scroll='实验控制正文')
    d.click('h=-1.000',scroll='实验控制正文')
    d.expect('没有等值边界；所有位置均判为正类。')
    assert d.saved()['lessons']['MAPPING']['parameters']['height'] == -1
    d.click('h=4.000',scroll='实验控制正文')
    d.expect('预测正类 4 / 负类 4 · 符合目标 8/8')
    d.click('关闭控制')
    d.picture('mapping')
    d.click('返回中枢',scroll='特征映射')
    d.expect('回到上次记录')
    d.picture('returning-hub')
    d.click('设置与进度')
    d.expect('关闭设置')
    d.click('关闭设置')
    d.click('退出应用'); d.click('离开学习空间')
    expect_players(d,pid,0)


def check_narration(d):
    """Exercise each real step transition. A stopped music track or stale speech fails the sweep."""
    lessons=json.loads(Path('app/src/main/assets/content/lessons.json').read_text())['lessons']
    pid=d.shell('pidof',PACKAGE).stdout.strip()
    d.click_after_transition('设置与进度')
    d.click('自动讲解开关',role=None,scroll='设置正文')
    assert d.saved()['settings']['autoNarrate']
    d.click('关闭设置')
    for lesson in lessons:
        d.click_after_transition(lesson['title']+'  ·  接班核对')
        for i,step in enumerate(lesson['steps']):
            if i:
                d.click_after_transition('下一步')
            d.expect(step['title'])
            d.expect('暂停讲解')
            expect_players(d,pid,2)
            log=d.shell('logcat','-d','--pid',pid,'-s','P10Audio:I').stdout
            voices=re.findall(r'playing ([a-z]+[.][a-z_]+) gain=0.75',log)
            assert voices[-1:]==[step['id']],(step['id'],voices)
            d.records.append({'nowPlaying':step['id']})
            if step['id']=='projection.entry':
                # Let one take finish naturally. Music should remain up without restarting.
                for _ in range(40):
                    if '播放讲解' in d.names():
                        break
                    time.sleep(.5)
                d.expect('播放讲解')
                expect_players(d,pid,1)
                finished=d.shell('logcat','-d','--pid',pid,'-s','P10Audio:I').stdout
                assert 'music target=0.25' in finished and finished.count('playing station ')==1
        d.click_after_transition('返回中枢')
        d.expect('交班笔记')
        expect_players(d,pid,1)
    log=d.shell('logcat','-d','--pid',pid,'-s','P10Audio:I').stdout
    (d.out/'voices.txt').write_text(log)
    assert 'Cannot play' not in log and 'Cannot open' not in log
    assert log.count('playing station ')==1, 'Music restarted between lessons'


if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--device',required=True)
    parser.add_argument('--out',type=Path,required=True)
    parser.add_argument('--all-steps',action='store_true',help='Check every automatic voice clip on a debug build')
    args=parser.parse_args()
    driver=SpatialDriver(args.device,args.out)
    if args.all_steps:
        run_emulator_course(driver,'p14-narration',check_narration)
    else:
        run_emulator_course(driver,'p10-observatory-audio',walkthrough)
