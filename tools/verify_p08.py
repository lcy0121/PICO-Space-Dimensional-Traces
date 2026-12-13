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
        already=(tab=='自检' and d.find('核对判断',layer)) or (tab=='对照' and d.find('表示与边界',layer))
        if not already:d.choose(tab,layer)
        return layer
    def close(layer): close_panel(d,'关闭控制',layer)
    def next_step(title):d.choose('下一步',primary());d.expect(title)
    def progress(key):return d.saved()['lessons']['MAPPING']['exercises'].get(key,{})
    def set_value(layer,label,expected):
        d.choose(label,layer);d.expect(expected);evidence.capture(label)
    d.expect('交班笔记')
    d.click('设置与进度');settings=d.wait_find('关闭设置')[0].get('layer-id')
    audio=[n for n in d.nodes() if n.get('content-desc')=='声音开关' and n.get('layer-id')==settings]
    assert len(audio)==1;d.tap_node(audio[0]);assert not d.saved()['settings']['audioEnabled']
    d.choose('关闭设置',settings)
    d.click('特征映射  ·  接班核对');d.expect('1 / 7 · 一把直尺的极限')
    d.expect('预测正类 0 / 负类 8 · 符合目标 4/8');d.expect('没有等值边界；所有位置均判为负类。')
    assert d.saved()['lessons']['PROJECTION']['visited']==[],'Mapping must work before PCA'
    picture('mapping-entry-original-space')
    d.click('映射数据');data=d.wait_find('关闭映射数据')[0].get('layer-id')
    snapshot=d.saved();d.choose('查看8',data);d.expect('样本8 · 原坐标 (0.000, -3.000)')
    d.expect('映射坐标 (0.000, -3.000, 0.000)');assert d.saved()==snapshot
    d.choose('查看1',data);d.expect('样本1 · 原坐标 (1.000, 0.000)');assert d.saved()==snapshot
    close_panel(d,'关闭映射数据',data)
    next_step('2 / 7 · 第三个数从哪来')
    layer=control('对照')
    set_value(layer,'t=0.500','显式映射 t = 0.500');d.expect('原空间边界 r = 2.828')
    close(layer);picture('mapping-intermediate')
    layer=control('对照');set_value(layer,'t=1.000','显式映射 t = 1.000');d.expect('原空间边界 r = 2.000')
    d.choose('自检',layer);d.choose('z = t(x + y)²',layer);d.choose('核对判断',layer);d.expect('在轴上的样本可能碰巧算对。用 (1, 1) 试一试两条公式。')
    d.choose('重新选择',layer);d.choose('提示',layer);d.choose('z = t(x² + y²)',layer);d.choose('核对判断',layer);d.expect('第三列有了来历。要把 x 和 y 分别平方。')
    assert progress('mapping.representation')['solved'] and progress('mapping.representation')['hintsUsed']==1 and not progress('mapping.representation')['independentCorrect']
    close(layer)
    if smoke:
        d.choose('返回中枢',primary());d.expect('交班笔记');return
    next_step('3 / 7 · 让两圈错开')
    layer=control('对照');set_value(layer,'t=0.000','显式映射 t = 0.000')
    d.choose('自检',layer);d.choose('两圈半径不同，抬起来后能在高度上分开',layer);d.choose('核对判断',layer);d.expect('当前仍有4个样本与目标不同')
    assert not progress('mapping.separate')['solved']
    d.choose('对照',layer);set_value(layer,'h=0.000','等值集合为整个原空间')
    set_value(layer,'t=1.000','等值边界退化为原点')
    set_value(layer,'h=-1.000','没有等值边界；所有位置均判为正类。')
    set_value(layer,'h=4.000','预测正类 4 / 负类 4 · 符合目标 8/8')
    before=d.saved();d.choose('观察',layer);d.choose('向右看',layer);d.expect('观察角度 15.00° / 0.00°');assert d.saved()==before
    d.choose('重置观察',layer);d.choose('自检',layer);d.choose('查看依据',layer);d.choose('核对判断',layer);d.expect('前半句成立，后半句被你用这张平面推翻了。')
    assert progress('mapping.separate')['afterExplanationCorrect'] and not progress('mapping.separate')['independentCorrect']
    close(layer);picture('mapping-separated-circle')
    layer=control('对照');set_value(layer,'t=0.500','原空间边界 r = 2.828')
    d.choose('参数',layer);d.choose('重置实验',layer);d.expect('显式映射 t = 0.000 · 平面 h = 4.000');close(layer)
    next_step('4 / 7 · 压在线上那一点')
    d.expect('探针（原空间十字、映射空间亮球）');d.expect('高度 2.000，预测正类')
    layer=control('自检');d.choose('补负类，刚好相等还不算越过平面',layer);d.choose('核对判断',layer);d.expect('规则里写的是「达到」，再看一次等号。')
    d.choose('补正类，边界也算在正类里',layer);d.choose('核对判断',layer);d.expect('这张标签补好了。等号让边界也有明确归属。');close(layer);picture('mapping-boundary-probe')
    next_step('5 / 7 · 旧刻度失效了')
    d.expect('预测正类 0 / 负类 4 · 符合目标 2/4')
    layer=control('对照')
    d.choose('自检',layer);d.choose('从新数据算出两圈高度，再选高于内圈且不超过外圈的 h',layer);d.choose('核对判断',layer);d.expect('当前仍有2个样本与目标不同')
    d.choose('对照',layer);set_value(layer,'h=1.000','预测正类 2 / 负类 2 · 符合目标 4/4')
    d.choose('自检',layer);d.choose('核对判断',layer);d.expect('这条选法经得住换一批数据再试。');assert progress('mapping.transfer')['independentCorrect'];close(layer)
    picture('mapping-transfer')
    next_step('6 / 7 · 留下一条选法')
    d.reveal('本专题自检完成',primary());d.expect('本专题自检完成');picture('mapping-completion')
    assert all(progress(k)['solved'] for k in ['mapping.representation','mapping.separate','mapping.boundary','mapping.transfer'])
    assert not d.saved()['clues']
    snapshot=d.saved();d.stop_app();d.launch_app();d.click('回到上次记录');d.expect('6 / 7 · 留下一条选法')
    assert d.saved()['lessons']==snapshot['lessons']
    d.choose('返回中枢',primary());d.click('投影与 PCA  ·  接班核对');d.expect('8个原始样本 / 4个不同投影位置')
    assert not d.find('映射数据'),'Mapping attachment leaked into projection';picture('projection-regression')
    d.choose('返回中枢',primary());d.click('特征映射  ·  继续核对');d.expect('6 / 7 · 留下一条选法')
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
