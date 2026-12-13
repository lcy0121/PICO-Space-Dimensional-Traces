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
    d.click('核对判断', scroll=CONTROLS)
    # The caller supplies an independent answer. Verify the matching per-question receipt.
    catalog = Path(__file__).resolve().parents[1] / 'app/src/main/assets/content/exercises.json'
    exercises = json.loads(catalog.read_text())['exercises']
    success, = [e['success'] for e in exercises if any(c['text'] == answer for c in e['choices'])]
    d.expect(success)


def next_step(d, title):
    d.click_after_transition('下一步')
    d.expect(title)


def walkthrough(d):
    d.expect('投影与 PCA  ·  接班核对')
    d.expect('特征映射  ·  接班核对')
    d.expect(TITLE+'  ·  接班核对')
    d.picture('hub-three-topics')
    d.click_after_transition(TITLE+'  ·  接班核对')
    d.expect('1 / 6 · 先查最近的一颗')
    d.expect('先到「实验控制')
    d.click('讲解与目录')
    d.expect('关闭讲解')
    d.click('播放本步')
    expect_players(d,d.shell('pidof',PACKAGE).stdout.strip(),2)
    d.click('停止讲解')
    expect_players(d,d.shell('pidof',PACKAGE).stdout.strip(),1)
    d.click('关闭讲解')
    d.click_after_transition('实验控制')
    choose(d,'A1，给 A 类一票')
    d.click('关闭控制')
    d.expect('A 类 1 票 · B 类 0 票 · 预测 A')
    next_step(d,'2 / 6 · 把近写成数字')
    d.click('距离排序')
    d.expect('1  A1  距离 0.75  入选')
    d.click('2  B1  距离 1.00  候选',scroll='距离排序正文')
    d.expect('查看 B1')
    d.click('关闭距离排序')
    next_step(d,'3 / 6 · 多了两张票')
    d.click('实验控制')
    d.click('参数',role=None)
    d.click('K=3',scroll=CONTROLS)
    d.expect('A 类 1 票 · B 类 2 票 · 预测 B')
    d.click('自检',role=None)
    choose(d,'改判 B，B1 和 B2 一起拿了两票')
    d.click('关闭控制')
    d.picture('neighbors-vote')
    next_step(d,'4 / 6 · 谁换了尺子')
    d.click('实验控制')
    d.click('参数',role=None)
    d.click('尺度 ×0.50',scroll=CONTROLS)
    d.expect('A 类 3 票 · B 类 0 票 · 预测 A')
    d.click('自检',role=None)
    choose(d,'A2 和 A3 按新尺度排进前三，替下了 B1 和 B2')
    d.click('关闭控制')
    action(d,'learning.sample.3','click')
    d.expect('当前查看 A3')
    d.picture('neighbors-scale')
    before = d.saved()['lessons']['DISTANCE']
    assert before['parameters']['k']==3 and before['parameters']['xScale']==.5
    d.stop()
    d.launch()
    d.click_after_transition('回到上次记录')
    d.expect('4 / 6 · 谁换了尺子')
    assert d.saved()['lessons']['DISTANCE']==before
    next_step(d,'5 / 6 · 空着的预测栏')
    d.expect('先到「实验控制')
    d.click('距离排序')
    d.expect('提交前按编号查看训练信标')
    assert not any('入选信标' in name for name in d.names())
    d.click('关闭距离排序')
    d.click('实验控制')
    choose(d,'B2、A1、A3 入选，A 类两票')
    d.click('关闭控制')
    d.expect('A 类 2 票 · B 类 1 票 · 预测 A')
    d.picture('neighbors-transfer')
    next_step(d,'6 / 6 · 补上那句省略的话')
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
