#!/usr/bin/env python3
"""P07 native course walkthrough. Requires the matching debug + androidTest APKs.

Reuses P06's emulator-only durable backup and restoration; operates native accessibility controls.
Elapsed times describe automated development checks, never learner study time.
"""
import base64
import hashlib
import json
from pathlib import Path
import runpy
import struct
import sys
import time
from native_state_log import NativeStateLog


def wait_panel_absent(d, text, timeout=15):
    deadline=time.monotonic()+timeout
    while time.monotonic()<deadline:
        visible=[n for n in d.nodes() if n.get('layer-id')]
        labels={n.get('text') for n in visible}
        if text not in labels and labels.intersection({'返回中枢','交班笔记'}):
            d.records.append({'nativeWindowClosed':True,'control':text})
            return
        time.sleep(.3)
    raise AssertionError('Native window did not disappear while product remained visible: '+text)


def close_panel(d, text, layer):
    d.choose(text,layer)
    wait_panel_absent(d,text)


def run_course(d, smoke=False):
    started=time.monotonic()
    evidence=NativeStateLog(d,"P07",d.args.out/"projection-native-state.txt")
    def mark(step):
        d.records.append({'courseStep':step,'automatedElapsedSeconds':round(time.monotonic()-started,3)})
    def picture(name):
        # A closed root can disappear before the native compositor's fade finishes.
        # Root absence is checked separately; allow the observed transition to settle for capture.
        time.sleep(3)
        evidence.capture(name)
        d.capture(name)
        data=(d.args.out/(name+'.png')).read_bytes()
        assert data[:8]==b'\x89PNG\r\n\x1a\n','Not a PNG'
        width,height=struct.unpack('>II',data[16:24]);assert width>0 and height>0
        d.records.append({'screenshot':name,'width':width,'height':height})
    def primary(): return d.wait_find('返回中枢')[0].get('layer-id')
    def control(tab):
        d.choose('实验控制',primary());layer=d.wait_find('关闭控制')[0].get('layer-id')
        # A selected native tab has no redundant accessibility click action.
        if not (tab=='自检' and d.find('核对判断',layer)):
            d.choose(tab,layer)
        return layer
    def close(layer): close_panel(d,'关闭控制',layer)
    def next_step(title):
        d.choose('下一步',primary());d.expect(title);mark(title)
    def progress(key): return d.saved()['lessons']['PROJECTION']['exercises'].get(key,{})
    def parameters(): return d.saved()['lessons']['PROJECTION']['parameters']
    d.expect('交班笔记')
    if not smoke:
        d.click('设置与进度');settings=d.wait_find('关闭设置')[0].get('layer-id')
        audio=[n for n in d.nodes() if n.get('content-desc')=='声音开关' and n.get('layer-id')==settings]
        assert len(audio)==1;d.tap_node(audio[0]);assert not d.saved()['settings']['audioEnabled']
        d.choose('关闭设置',settings)
    d.click('投影与 PCA  ·  接班核对');d.expect('1 / 10 · 清点来访的样本')
    d.expect('8个原始样本 / 4个不同投影位置');d.expect('2个样本同一落点')
    mark('entry');picture('entry-native-comparison')
    if smoke:
        d.click('投影数据');layer=d.wait_find('关闭投影数据')[0].get('layer-id')
        d.expect('中心 μ = (2.000, -1.000, 3.000)')
        snapshot=d.saved()
        for index,coordinates in [(2,'(-1.000, -3.000, 4.000)'),(1,'(-1.000, -3.000, 2.000)'),(8,'(5.000, 1.000, 4.000)'),(1,'(-1.000, -3.000, 2.000)')]:
            d.choose('查看'+str(index),layer)
            d.expect('样本'+str(index)+' · 原坐标 x = '+coordinates)
            assert d.saved()==snapshot,'Inspection must not change saved mathematical state'
        picture('data-native-window')
        close_panel(d,'关闭投影数据',layer)
        d.choose('讲解与目录',primary());info=d.wait_find('关闭讲解')[0].get('layer-id')
        d.choose('6. 上一班选了哪一面',info);d.expect('6 / 10 · 上一班选了哪一面')
        wait_panel_absent(d,'关闭讲解')
        d.expect('保留 71.43% · 重构 MSE 4.000')
        layer=control('对照');d.choose('查看 PCA 结果',layer);close(layer)
        d.expect('PCA 参考 · 8个原始样本');d.expect('返回手动结果后再核对');picture('pca-reference-unoccluded')
        layer=control('对照');d.choose('返回手动结果',layer);close(layer)
        d.choose('返回中枢',primary());d.expect('交班笔记')
        for name in ['关闭控制','关闭投影数据','关闭讲解']: wait_panel_absent(d,name)
        return
    next_step('2 / 10 · 一处，两份记录')
    layer=control('自检')
    d.choose('样本1',layer);d.choose('样本3',layer);d.choose('它们只在垂直于平面的方向上不同，投影后这项差别消失了',layer)
    assert progress('projection.overlap_pair')['attempts']==0
    d.choose('核对判断',layer);d.expect('二维位置还不相同')
    assert not progress('projection.overlap_pair')['solved']
    d.choose('重新选择',layer);d.choose('提示',layer)
    d.choose('样本1',layer);d.choose('样本2',layer);d.choose('它们只在垂直于平面的方向上不同，投影后这项差别消失了',layer)
    d.choose('核对判断',layer);d.expect('清点表补齐了。以后记得把样本数和落点数分两栏写。')
    e=progress('projection.overlap_pair');assert e['solved'] and e['hintsUsed']==1 and not e['independentCorrect']
    close(layer)
    next_step('3 / 10 · 先对准原点')
    d.expect('中心 μ = (2.000, -1.000, 3.000)');d.expect('MSE 0.000')
    d.click('投影数据');data=d.wait_find('关闭投影数据')[0].get('layer-id')
    d.expect('原坐标 x = (4.000, -1.000, 3.000)');d.expect('中心化 q = x − μ = (2.000, 0.000, 0.000)')
    snapshot=d.saved();d.choose('查看2',data);d.expect('原坐标 x = (0.000, -1.000, 3.000)')
    assert d.saved()==snapshot,'Inspecting a sample must not save a new mathematical state'
    picture('mean-plane-data');close_panel(d,'关闭投影数据',data)
    next_step('4 / 10 · 能补回那一格吗')
    d.expect('重构 (-1.000, -3.000, 3.000)');picture('reconstruction-native')
    layer=control('自检');d.choose('原样本的位置一定是 (−1, −3, 3)',layer);d.choose('核对判断',layer)
    d.expect('把样本 1 和 2 都放回表里。它们能共用一个原坐标吗？');d.choose('查看依据',layer)
    d.choose('平面上的重构点是 (−1, −3, 3)',layer);d.choose('核对判断',layer);d.expect('这一栏可以补。平面之外的差别还得查原始记录。')
    e=progress('projection.reconstruction');assert e['solved'] and e['afterExplanationCorrect'] and not e['independentCorrect']
    close(layer)
    next_step('5 / 10 · 差的一格要入账')
    d.expect('保留 92.86% · 重构 MSE 1.000');d.expect('总方差 14.000');picture('metrics-native')
    next_step('6 / 10 · 上一班选了哪一面')
    d.expect('保留 71.43% · 重构 MSE 4.000')
    manual=parameters();layer=control('对照');d.choose('查看 PCA 结果',layer)
    d.expect('PCA 参考 · 8个原始样本');d.expect('返回手动结果后再核对')
    assert parameters()==manual,'PCA preview overwrote the manual plane'
    assert progress('projection.retain_variance')['explanationViewed']
    close(layer);picture('pca-reference-native')
    layer=control('自检');assert progress('projection.retain_variance')['attempts']==0
    d.choose('返回手动结果',layer);d.expect('保留 71.43% · 重构 MSE 4.000')
    assert parameters()==manual
    d.choose('对照',layer);d.choose('斜向对照',layer)
    d.expect('保留 85.14% · 重构 MSE 2.080')
    evidence.capture('tilt-comparison')
    d.choose('自检',layer);d.choose('让投影后的点尽可能保留原来的分散程度',layer);d.choose('核对判断',layer)
    d.expect('目标至少 92.00%');assert not progress('projection.retain_variance')['solved']
    d.choose('参数',layer);d.choose('XY平面',layer);d.choose('平面偏航 +',layer)
    d.choose('自检',layer);d.choose('核对判断',layer);d.expect('近似解已达到本题目标')
    e=progress('projection.retain_variance');assert e['solved'] and e['afterExplanationCorrect'] and not e['independentCorrect']
    close(layer)
    next_step('7 / 10 · 沿用昨天的星号')
    d.expect('4个原始样本 / 3个不同投影位置');d.expect('保留 80.00% · 重构 MSE 0.500')
    layer=control('自检');d.choose('这批样本的 y 都是 2，保留 x 和 z 就够了',layer);d.choose('核对判断',layer)
    d.expect('目标不超过 1.00%');assert not progress('projection.transfer_plane')['solved']
    d.choose('参数',layer);d.choose('XZ平面',layer)
    d.expect('保留 100.00% · 重构 MSE 0.000')
    before=d.saved();d.choose('观察',layer);d.choose('向右看',layer);d.expect('观察角度 15.00° / 0.00°')
    assert d.saved()==before,'Observation changed saved results or answers'
    d.choose('重置观察',layer);d.choose('自检',layer);d.choose('核对判断',layer);d.expect('新数据通过了误差检查。星号有了适用条件。')
    e=progress('projection.transfer_plane');assert e['solved'] and e['independentCorrect']
    close(layer);picture('transfer-native')
    next_step('8 / 10 · 给星号补个条件')
    d.reveal('本专题自检完成',primary());d.expect('本专题自检完成');picture('completion-native')
    assert all(progress(key)['solved'] for key in ['projection.overlap_pair','projection.reconstruction','projection.retain_variance','projection.transfer_plane'])
    assert not d.saved()['clues'],'Core flow must not require optional archive/puzzle'
    snapshot=d.saved();d.stop_app();d.launch_app();d.click('回到上次记录');d.expect('8 / 10 · 给星号补个条件')
    assert d.saved()['lessons']==snapshot['lessons']
    d.choose('讲解与目录',primary());info=d.wait_find('关闭讲解')[0].get('layer-id')
    d.choose('9. 空白还是满分（可选）',info);d.expect('9 / 10 · 空白还是满分')
    d.expect('保留 不适用 · 重构 MSE 0.000');d.expect('所有经过样本点的平面都能精确重构')
    picture('zero-variance-native')
    layer=control('自检');d.choose('填「不适用」，这次的分母为零',layer);d.choose('核对判断',layer);d.expect('零误差照填，比例也注明了无法计算的原因。');close(layer)
    d.choose('返回中枢',primary());d.click('特征映射  ·  接班核对');d.expect('1 / 7 · 一把直尺的极限')
    picture('mapping-regression-no-projection-board');d.choose('返回中枢',primary())
    d.click('投影与 PCA  ·  继续核对');d.expect('9 / 10 · 空白还是满分')
    assert not d.saved()['settings']['audioEnabled']
    log=evidence.capture('course-end')
    for expected in ['points=8 landings=4','points=8 landings=8','preview=true','points=4 landings=3','points=4 landings=1']:
        assert expected in log,'Missing native geometry evidence: '+expected
    mark('mainline-and-regressions-complete')
    d.records.append({'courseWalkthroughSeconds':round(time.monotonic()-started,3),'timingScope':'automated native development walkthrough including CLI overhead; not learner study time'})
    (d.args.out/'course-progress.json').write_text(json.dumps(d.saved(),ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__':
    arguments=sys.argv[1:]
    smoke='--smoke' in arguments
    if smoke: arguments.remove('--smoke')
    sys.argv=[str(Path(__file__).with_name('verify_p06.py')),*arguments,'--all-panels','--accessibility-input','--projection-course',*(['--course-smoke'] if smoke else [])]
    runpy.run_path(sys.argv[0],run_name='__main__')
