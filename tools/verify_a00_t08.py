"""Exercise the three native instruments and their cues on a PICO development emulator."""
import argparse
from pathlib import Path
import shlex
import time

from verify_p09 import PACKAGE, run_emulator_course
from verify_p12 import CONTROLS, TITLE, LessonDriver, choose, next_step


def walkthrough(d):
    tag = 'log.tag.A08Trace'
    previous = d.shell('getprop', tag).stdout.strip()
    try:
        d.shell('setprop', tag, 'D')
        assert d.shell('getprop', tag).stdout.strip() == 'D'
        check_instruments(d)
    finally:
        d.shell('setprop', tag, shlex.quote(previous))
        assert d.shell('getprop', tag).stdout.strip() == previous


def check_instruments(d):
    def events():
        return d.shell('logcat', '-d', '--pid', pid, '-s', 'A08Trace:D', 'P10Audio:I').stdout

    d.click_after_transition('投影与PCA  ·  开始探索')
    next_step(d, '2 / 10 · 同一个落点')
    pid = d.shell('pidof', PACKAGE).stdout.strip()
    assert d.saved()['settings']['reducedMotion']
    assert 'start projection.' not in events()
    d.picture('projection-static')
    d.click('设置')
    d.click('减少动态开关', role=None)
    assert not d.saved()['settings']['reducedMotion']
    d.click('关闭设置')
    time.sleep(.4)
    assert 'settled projection.overlap' in events(), 'No completed projection trace after enabling motion'
    d.click('返回中枢')

    d.click_after_transition('显式非线性特征映射  ·  开始探索')
    next_step(d, '2 / 7 · 改变特征表示')
    d.click('实验控制')
    d.click('对照', role=None)
    d.click('t=1.000', scroll=CONTROLS)
    d.click('关闭控制')
    d.expect('符合目标 8/8')
    d.expect('抬升高度 1.000')
    d.picture('mapping-lift')
    d.click('返回中枢')

    d.click_after_transition(TITLE + '  ·  开始探索')
    d.expect('先到「实验控制')
    assert 'start distance.entry' not in events()
    d.click('实验控制')
    d.click('B1，预测 B 类', scroll=CONTROLS)
    d.click('检查', scroll=CONTROLS)
    d.click('重试', scroll=CONTROLS)
    choose(d, 'A1，预测 A 类')
    d.click('关闭控制')
    next_step(d, '2 / 6 · 读懂距离排序')
    next_step(d, '3 / 6 · 改变邻居数')
    d.click('实验控制')
    d.click('参数', role=None)
    d.click('K=3', scroll=CONTROLS)
    d.click('关闭控制')
    d.expect('A 类 1 票 · B 类 2 票 · 预测 B')
    next_step(d, '4 / 6 · 改变度量尺度')
    d.expect('A 类 1 票 · B 类 2 票 · 预测 B')
    d.picture('knn-vote')
    d.click('实验控制')
    d.click('参数', role=None)
    d.click('尺度 ×0.50', scroll=CONTROLS)
    d.click('关闭控制')
    d.expect('A 类 3 票 · B 类 0 票 · 预测 A')
    d.expect('A2、A3 入选，B1、B2 退出')
    d.picture('knn-scale')
    log = events()
    (d.out/'feedback.log').write_text(log)
    for event in ('settled projection.overlap', 'settled mapping.lift', 'start distance.vote legs=3',
                  'settled distance.scale', 'playing signal level=', 'playing signal_confirm level=',
                  'playing signal_review level='):
        assert event in log, event

    d.click('设置')
    d.click('减少动态开关', role=None)
    d.click('声音开关', role=None)
    settings = d.saved()['settings']
    assert settings['reducedMotion'] and not settings['audioEnabled']
    d.click('关闭设置')
    before = events()
    next_step(d, '5 / 6 · 换一组数据')
    d.expect('先到「实验控制')
    time.sleep(.4)
    assert events() == before, 'Unexpected tracer or new playback in silent, reduced-motion mode'
    d.stop()
    d.launch()
    d.click_after_transition('继续上次探索')
    d.expect('5 / 6')
    d.expect('先到「实验控制')
    d.records.append({'nativeTraces': ['projection', 'mapping', 'distance'],
                      'blindEntryAndTransfer': True, 'quietReducedMotion': True,
                      'navigationConfirmReview': True, 'restart': True})


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--device', required=True)
    parser.add_argument('--out', required=True, type=Path)
    args = parser.parse_args()
    run_emulator_course(LessonDriver(args.device, args.out), 'a00-t08', walkthrough)
