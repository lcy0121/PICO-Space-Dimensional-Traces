#!/usr/bin/env python3
"""P08 actual native mapping-first walkthrough; restores original progress bytes and Wi-Fi.
Requires current debug + androidTest APKs. Public accessibility actions, never domain hooks.
"""
import json
from pathlib import Path
import runpy
import struct
import sys
import time
from native_state_log import NativeStateLog
from verify_p07 import close_panel,wait_panel_absent


def run_course(d,smoke=False):
    started=time.monotonic()
    evidence=NativeStateLog(d,"P08",d.args.out/"mapping-native-state.txt")
    def picture(name):
        time.sleep(3);evidence.capture(name);d.capture(name)
        data=(d.args.out/(name+'.png')).read_bytes();assert data[:8]==b'\x89PNG\r\n\x1a\n'
        w,h=struct.unpack('>II',data[16:24]);assert w>0 and h>0
        d.records.append({'screenshot':name,'width':w,'height':h})
    def primary(): return d.wait_find('返回中枢')[0].get('layer-id')
    def control(tab):
        d.choose('实验控制',primary());layer=d.wait_find('关闭控制')[0].get('layer-id')
        already=(tab=='自检' and d.find('检查',layer)) or (tab=='对照' and d.find('表示与边界',layer))
        if not already:d.choose(tab,layer)
        return layer
    def close(layer): close_panel(d,'关闭控制',layer)
    def next_step(title):d.choose('下一步',primary());d.expect(title)
    def progress(key):return d.saved()['lessons']['MAPPING']['exercises'].get(key,{})
    def set_value(layer,label,expected):
        d.choose(label,layer);d.expect(expected);evidence.capture(label)
    d.expect('从这里开始')
    d.click('设置与进度');settings=d.wait_find('关闭设置')[0].get('layer-id')
    audio=[n for n in d.nodes() if n.get('content-desc')=='声音开关' and n.get('layer-id')==settings]
    assert len(audio)==1;d.tap_node(audio[0]);assert not d.saved()['settings']['audioEnabled']
    d.choose('关闭设置',settings)
    d.click('显式非线性特征映射  ·  开始探索');d.expect('1 / 7 · 开始观察')
    d.expect('预测正类 0 / 负类 8 · 符合目标 4/8');d.expect('没有等值边界；所有位置均判为负类。')
    assert d.saved()['lessons']['PROJECTION']['visited']==[],'Mapping must work before PCA'
    picture('mapping-entry-original-space')
    d.click('映射数据');data=d.wait_find('关闭映射数据')[0].get('layer-id')
    snapshot=d.saved();d.choose('查看8',data);d.expect('样本8 · 原坐标 (0.000, -3.000)')
    d.expect('映射坐标 (0.000, -3.000, 0.000)');assert d.saved()==snapshot
    d.choose('查看1',data);d.expect('样本1 · 原坐标 (1.000, 0.000)');assert d.saved()==snapshot
    close_panel(d,'关闭映射数据',data)
    next_step('2 / 7 · 改变特征表示')
    layer=control('对照')
    set_value(layer,'t=0.500','显式映射 t = 0.500');d.expect('原空间边界 r = 2.828')
    close(layer);picture('mapping-intermediate')
    layer=control('对照');set_value(layer,'t=1.000','显式映射 t = 1.000');d.expect('原空间边界 r = 2.000')
    d.choose('自检',layer);d.choose('训练完成度',layer);d.choose('检查',layer);d.expect('高度来自新特征')
    d.choose('重试',layer);d.choose('提示',layer);d.choose('新特征x²+y²',layer);d.choose('检查',layer);d.expect('本次检查正确')
    assert progress('mapping.representation')['solved'] and progress('mapping.representation')['hintsUsed']==1 and not progress('mapping.representation')['independentCorrect']
    close(layer)
    if smoke:
        d.choose('返回中枢',primary());d.expect('从这里开始');return
    next_step('3 / 7 · 寻找分隔平面')
    layer=control('对照');set_value(layer,'t=0.000','显式映射 t = 0.000')
    d.choose('自检',layer);d.choose('不同半径产生不同高度',layer);d.choose('检查',layer);d.expect('当前仍有4个样本与目标不同')
    assert not progress('mapping.separate')['solved']
    d.choose('对照',layer);set_value(layer,'h=0.000','等值集合为整个原空间')
    set_value(layer,'t=1.000','等值边界退化为原点')
    set_value(layer,'h=-1.000','没有等值边界；所有位置均判为正类。')
    set_value(layer,'h=4.000','预测正类 4 / 负类 4 · 符合目标 8/8')
    before=d.saved();d.choose('观察',layer);d.choose('向右看',layer);d.expect('观察角度 15.00° / 0.00°');assert d.saved()==before
    d.choose('重置观察',layer);d.choose('自检',layer);d.choose('查看解释',layer);d.choose('检查',layer);d.expect('本次检查正确')
    assert progress('mapping.separate')['afterExplanationCorrect'] and not progress('mapping.separate')['independentCorrect']
    close(layer);picture('mapping-separated-circle')
    layer=control('对照');set_value(layer,'t=0.500','原空间边界 r = 2.828')
    d.choose('参数',layer);d.choose('重置实验',layer);d.expect('显式映射 t = 1.000 · 平面 h = 4.000');close(layer)
    next_step('4 / 7 · 边界上的样本')
    d.expect('原空间十字／映射亮球探针（不计入样本）');d.expect('高度 2.000，预测正类（≥含等号）')
    layer=control('自检');d.choose('负类',layer);d.choose('检查',layer);d.expect('探针高度等于平面时')
    d.choose('正类（含边界）',layer);d.choose('检查',layer);d.expect('本次检查正确');close(layer);picture('mapping-boundary-probe')
    next_step('5 / 7 · 换一组数据')
    d.expect('预测正类 2 / 负类 2 · 符合目标 4/4')
    layer=control('对照');set_value(layer,'h=4.000','预测正类 0 / 负类 4 · 符合目标 2/4')
    d.choose('自检',layer);d.choose('按当前映射高度分隔',layer);d.choose('检查',layer);d.expect('当前仍有2个样本与目标不同')
    d.choose('对照',layer);set_value(layer,'h=1.000','预测正类 2 / 负类 2 · 符合目标 4/4')
    d.choose('自检',layer);d.choose('检查',layer);d.expect('本次检查正确');assert progress('mapping.transfer')['independentCorrect'];close(layer)
    picture('mapping-transfer')
    next_step('6 / 7 · 回顾与自由探索')
    d.reveal('本专题自检完成',primary());d.expect('本专题自检完成');picture('mapping-completion')
    assert all(progress(k)['solved'] for k in ['mapping.representation','mapping.separate','mapping.boundary','mapping.transfer'])
    assert not d.saved()['clues']
    snapshot=d.saved();d.stop_app();d.launch_app();d.click('继续上次探索');d.expect('6 / 7 · 回顾与自由探索')
    assert d.saved()['lessons']==snapshot['lessons']
    d.choose('返回中枢',primary());d.click('投影与PCA  ·  开始探索');d.expect('8个原始样本 / 4个不同投影位置')
    assert not d.find('映射数据'),'Mapping attachment leaked into projection';picture('projection-regression')
    d.choose('返回中枢',primary());d.click('显式非线性特征映射  ·  继续探索');d.expect('6 / 7 · 回顾与自由探索')
    assert d.saved()['lessons']['MAPPING']==snapshot['lessons']['MAPPING']
    log=evidence.capture('course-end')
    for text in ['t=0.0','t=0.5','t=1.0','WholePlane','Circle(radius=0.0)','None(positiveEverywhere=true)','points=4']:
        assert text in log,'Missing native mapping evidence: '+text
    d.records.append({'courseWalkthroughSeconds':round(time.monotonic()-started,3),'timingScope':'automated native checks including CLI overhead; not learner study time'})
    (d.args.out/'course-progress.json').write_text(json.dumps(d.saved(),ensure_ascii=False,indent=2)+'\n')


if __name__=='__main__':
    arguments=sys.argv[1:];smoke='--smoke' in arguments
    if smoke:arguments.remove('--smoke')
    sys.argv=[str(Path(__file__).with_name('verify_p06.py')),*arguments,'--all-panels','--accessibility-input','--mapping-course',*(['--course-smoke'] if smoke else [])]
    runpy.run_path(sys.argv[0],run_name='__main__')
