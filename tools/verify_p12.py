"""P12 independent native KNN lesson, blind transfers, votes, text explanations and saved parameters."""
import argparse
import json
from pathlib import Path
import time

from verify_a00_t05 import SpatialDriver, action, run_emulator_course
from verify_p09 import PACKAGE
from verify_p10 import expect_players

TITLE = '距离与 KNN'
CONTROLS = '实验控制正文'


class LessonDriver(SpatialDriver):
    """Resolve exact visible labels so prose, headings and the Stage behind a window never receive a tap."""
    def click(self,text,scroll=False,role='Button'):
        direction='scroll_forward'
        for attempt in range(12):
            q=self.query()
            nodes=[n for n in q['controls'] if n.get('name')==text and
                   (role is None or n.get('role')==role) and
                   any(a.get('key')=='click' for a in n.get('actions',[]))]
            if len(nodes)==1:
                ok,result=self.act(text,role=role,node=nodes[0])
                assert ok,result
                time.sleep(.18)
                return
            if not nodes and scroll and attempt>0:
                owners=[n for n in q['controls'] if n['role']=='ScrollView' and scroll in n['name']]
                if len(owners)==1:
                    owner=owners[0]
                    actions={a['key']:a for a in owner.get('actions',[])}
                    if direction not in actions:
                        direction='scroll_backward' if direction=='scroll_forward' else 'scroll_forward'
                    if direction in actions:
                        outcome=self.cli('interact','act','--package',PACKAGE,'--node',owner['node'],
                            '--action-id',str(actions[direction]['id']),'--refresh','never','--format','json')
                        assert json.loads(outcome.stdout).get('performed')
            time.sleep(.22)
        raise AssertionError(('No unique operable control',text,role,scroll))


def choose(d, answer):
    d.click(answer, scroll=CONTROLS)
    d.click('检查', scroll=CONTROLS)
    d.expect('本次检查正确')


def next_step(d, title):
    d.click_after_transition('下一步')
    d.expect(title)


def walkthrough(d):
    d.expect('投影与PCA  ·  开始探索')
    d.expect('显式非线性特征映射  ·  开始探索')
    d.expect(TITLE+'  ·  开始探索')
    d.picture('hub-three-topics')
    d.click_after_transition(TITLE+'  ·  开始探索')
    d.expect('1 / 6 · 开始观察')
    d.expect('先到「实验控制')
    d.click('讲解与目录')
    d.expect('关闭讲解')
    assert not any('朗读' in n for n in d.names())
    expect_players(d,d.shell('pidof',PACKAGE).stdout.strip(),1)
    d.click('关闭讲解')
    d.click_after_transition('实验控制')
    choose(d,'A1，预测 A 类')
    d.click('关闭控制')
    d.expect('A 类 1 票 · B 类 0 票 · 预测 A')
    next_step(d,'2 / 6 · 读懂距离排序')
    d.click('距离排序')
    d.expect('1  A1  距离 0.75  入选')
    d.click('2  B1  距离 1.00  候选',scroll='距离排序正文')
    d.expect('查看 B1')
    d.click('关闭距离排序')
    next_step(d,'3 / 6 · 改变邻居数')
    d.click('实验控制')
    d.click('参数',role=None)
    d.click('K=3',scroll=CONTROLS)
    d.expect('A 类 1 票 · B 类 2 票 · 预测 B')
    d.click('自检',role=None)
    choose(d,'B1 和 B2 加入，B 类占两票')
    d.click('关闭控制')
    d.picture('neighbors-vote')
    next_step(d,'4 / 6 · 改变度量尺度')
    d.click('实验控制')
    d.click('参数',role=None)
    d.click('尺度 ×0.50',scroll=CONTROLS)
    d.expect('A 类 3 票 · B 类 0 票 · 预测 A')
    d.click('自检',role=None)
    choose(d,'A2、A3 的加权距离变短，进入前三')
    d.click('关闭控制')
    action(d,'learning.sample.3','click')
    d.expect('当前查看 A3')
    d.picture('neighbors-scale')
    before = d.saved()['lessons']['DISTANCE']
    assert before['parameters']['k']==3 and before['parameters']['xScale']==.5
    d.stop()
    d.launch()
    d.click_after_transition('继续上次探索')
    d.expect('4 / 6 · 改变度量尺度')
    assert d.saved()['lessons']['DISTANCE']==before
    next_step(d,'5 / 6 · 换一组数据')
    d.expect('先到「实验控制')
    d.click('距离排序')
    d.expect('提交前按编号查看训练信标')
    assert not any('入选信标' in name for name in d.names())
    d.click('关闭距离排序')
    d.click('实验控制')
    choose(d,'B2、A1、A3 入选，预测 A 类')
    d.click('关闭控制')
    d.expect('A 类 2 票 · B 类 1 票 · 预测 A')
    d.picture('neighbors-transfer')
    next_step(d,'6 / 6 · 回顾与自由探索')
    progress=d.saved()['lessons']['DISTANCE']
    assert len(progress['visited'])==6 and len(progress['exercises'])==4
    assert all(p['solved'] and p['independentCorrect'] for p in progress['exercises'].values())
    assert not d.saved()['clues']
    d.records.append({'allSixSteps':True,'allFourIndependent':True,'resumedWeightedVote':True})


if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--device',required=True)
    parser.add_argument('--out',required=True,type=Path)
    args=parser.parse_args()
    run_emulator_course(LessonDriver(args.device,args.out),'p12-knn',walkthrough)
