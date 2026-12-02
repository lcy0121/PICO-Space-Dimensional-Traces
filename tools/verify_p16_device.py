"""Exercise a signed candidate with the public ROM UI on an empty, explicitly named AVD."""
import argparse
import hashlib
import json
from pathlib import Path
import re
import subprocess
import time

from native_layers import new_product_anr
from verify_p09 import PACKAGE
from verify_p10 import expect_players
from verify_p12 import CONTROLS, TITLE, LessonDriver, choose
from verify_p13 import airplane, verify_offline
from verify_p15_device import installed_digest
from verify_panel_layout import last_page, page_number, turn, window_nodes

# The display titles, expected steps and correct answers are independent test expectations.
PROJECTION = '投影与PCA'
MAPPING = '显式非线性特征映射'
STEPS = {
    PROJECTION: ('开始观察', '同一个落点', '中心与平面', '记录与重构', '保留与丢失',
                 '寻找方向', '换一组数据', '回顾与自由探索', '没有变化的样本', '可选记录附注'),
    MAPPING: ('开始观察', '改变特征表示', '寻找分隔平面', '边界上的样本', '换一组数据',
              '回顾与自由探索', '可选记录附注'),
    TITLE: ('开始观察', '读懂距离排序', '改变邻居数', '改变度量尺度', '换一组数据', '回顾与自由探索'),
}
ANSWERS = {
    PROJECTION: {2: '法向分量没有保留', 4: '平面上的重构点', 6: '保留相对中心的分散程度',
                 7: '本组y固定为2，保留x与z', 9: '不适用'},
    MAPPING: {2: '新特征x²+y²', 3: '不同半径产生不同高度', 4: '正类（含边界）', 5: '按当前映射高度分隔'},
    TITLE: {1: 'A1，预测 A 类', 3: 'B1 和 B2 加入，B 类占两票', 4: 'A2、A3 的加权距离变短，进入前三',
            5: 'B2、A1、A3 入选，预测 A 类'},
}
PRESETS = {(PROJECTION, 6): 'XY平面', (PROJECTION, 7): 'XZ平面',
           (TITLE, 3): 'K=3', (TITLE, 4): '尺度 ×0.50'}


def write_json(path, value):
    path.write_text(json.dumps(value, ensure_ascii=False, indent=2) + '\n')


def heading(topic, index):
    steps = STEPS[topic]
    return f'{index} / {len(steps)} · {steps[index - 1]}'


def check_totals(d, completed):
    d.click('设置与进度')
    last_page(d, '关闭设置')
    for topic in STEPS:
        steps, solved = (len(STEPS[topic]), len(ANSWERS[topic])) if completed else (2, 0)
        d.expect(f'{topic}：浏览 {steps} 步，通过 {solved} 道自检')
    d.click('关闭设置')


def read_review(d, index):
    marker = f'已浏览 {index} 步 · 已通过 4 道自检'
    while True:
        nodes = window_nodes(d, '返回中枢')
        if any(marker in n['name'] for n in nodes):
            d.records.append({'review': marker})
            return
        page, total = page_number(nodes)
        if not 1 <= page < total <= 20:
            raise AssertionError(('Missing review result', marker, page, total))
        turn(d, '返回中枢')


def walkthrough(d):
    for topic in STEPS:
        d.click_after_transition(topic + '  ·  开始探索')
        for index, title in enumerate(STEPS[topic], 1):
            if index > 1:
                d.click_after_transition('下一步')
            d.expect(heading(topic, index))
            if title == '回顾与自由探索':
                read_review(d, index)
                d.picture({PROJECTION: 'review-projection', MAPPING: 'review-mapping', TITLE: 'review-knn'}[topic])
            if index not in ANSWERS[topic]:
                continue
            d.click('实验控制')
            if (topic, index) == (PROJECTION, 2):
                for sample in ('样本1', '样本2'):
                    d.click(sample, scroll=CONTROLS)
            if (topic, index) in PRESETS:
                d.click('参数', role=None)
                d.click(PRESETS[topic, index], scroll=CONTROLS)
                d.click('自检', role=None)
            choose(d, ANSWERS[topic][index])
            d.click('关闭控制')
            if (topic, index) == (TITLE, 4):
                d.expect('A 类 3 票 · B 类 0 票 · 预测 A')
        d.click('返回中枢')
    check_totals(d, True)
    pid = d.shell('pidof', PACKAGE).stdout.strip()
    expect_players(d, pid, 1)
    d.click('退出应用')
    d.expect('离开学习空间？')
    d.click('离开学习空间')
    expect_players(d, pid, 0)
    for _ in range(15):
        activity = d.shell('dumpsys', 'activity', 'activities').stdout
        resumed = [line.strip() for line in activity.splitlines() if 'topResumedActivity=ActivityRecord' in line]
        if resumed and all(PACKAGE + '/' not in line for line in resumed):
            break
        time.sleep(.4)
    else:
        raise AssertionError(('Product still resumed after normal exit', resumed))
    (d.out / 'normal-exit-activities.txt').write_text(activity)
    d.records.append({'normalExitResumedActivities': resumed})
    # Cold launch after the app's normal exit reads the persisted progress again.
    d.stop()
    d.launch()
    check_totals(d, True)
    d.click_after_transition('继续上次探索')
    d.expect(heading(TITLE, 6))
    read_review(d, 6)
    return {'steps': 23, 'coreChecks': 12, 'optionalChecks': 1, 'normalExitConfirmed': True,
            'restoredAfterColdLaunch': True}


def soak(d):
    pid = d.shell('pidof', PACKAGE).stdout.strip()
    assert pid.isdigit(), pid
    started = time.monotonic()
    positions = {}
    topics = list(STEPS)
    count = 0
    with (d.out / 'samples.jsonl').open('x') as log:
        while True:
            topic = topics[count % len(topics)]
            previous = positions.get(topic, 1)
            label = '继续探索' if topic in positions else '开始探索'
            d.click_after_transition(f'{topic}  ·  {label}')
            d.expect(heading(topic, previous))
            current = 3 - previous
            d.click_after_transition('下一步' if current == 2 else '上一步')
            d.expect(heading(topic, current))
            panel = {PROJECTION: '投影数据', MAPPING: '映射数据', TITLE: '距离排序'}[topic]
            d.click(panel)
            d.expect('关闭' + panel)
            d.click('关闭' + panel)
            d.click('返回中枢')
            d.expect('继续上次探索')
            assert d.shell('pidof', PACKAGE).stdout.strip() == pid, 'Product process restarted'
            elapsed = time.monotonic() - started
            mem = d.shell('dumpsys', 'meminfo', pid).stdout
            pss = re.search(r'TOTAL PSS:\s*([\d,]+)', mem)
            assert pss, mem[-500:]
            row = {'seconds': round(elapsed, 3), 'pid': pid, 'topic': topic, 'step': current,
                   'pssKiB': int(pss[1].replace(',', ''))}
            log.write(json.dumps(row, ensure_ascii=False) + '\n')
            log.flush()
            positions[topic] = current
            count += 1
            if elapsed >= 1800:
                break
            time.sleep(min(15, 1800 - elapsed))
    assert count >= 9 and set(positions) == set(STEPS)
    check_totals(d, False)
    d.stop()
    d.launch()
    check_totals(d, False)
    d.click_after_transition('继续上次探索')
    d.expect(heading(topic, current))
    return {'seconds': round(elapsed, 3), 'cycles': count, 'pid': pid,
            'lastSteps': positions, 'progressAfterColdLaunch': True}


def record_runtime_events(d, since):
    """Keep crash/ANR events from this observation interval, even when lastanr later changes."""
    dump = d.shell('logcat', '-b', 'events', '-d', '-v', 'epoch', '-s', 'am_crash:I', 'am_anr:I').stdout
    lines = [line for line in dump.splitlines()
             if line.split() and re.fullmatch(r'\d+\.\d+', line.split()[0]) and float(line.split()[0]) >= since]
    (d.out / 'runtime-events.txt').write_text(''.join(line + '\n' for line in lines))
    product = [line for line in lines if PACKAGE in line]
    if product:
        raise AssertionError(('Product crash or ANR event', product))


def run(args):
    if not args.device.startswith('emulator-'):
        raise ValueError('Specify a dedicated emulator')
    name = subprocess.check_output(['adb', '-s', args.device, 'emu', 'avd', 'name'], text=True).splitlines()[0]
    if name != args.avd:
        raise ValueError(f'Expected {args.avd}, found {name}')
    apk_hash = hashlib.sha256(args.apk.read_bytes()).hexdigest()
    if apk_hash != args.sha256:
        raise ValueError('APK digest differs from the candidate receipt')
    args.out.mkdir(parents=True, exist_ok=False)
    d = LessonDriver(args.device, args.out)
    if 'package:' + PACKAGE in d.shell('pm', 'list', 'packages', PACKAGE).stdout.splitlines():
        raise ValueError('The dedicated AVD must start without this package')
    properties = ('ro.product.model', 'ro.build.display.id', 'ro.build.version.sdk',
                  'ro.build.version.release', 'ro.product.cpu.abi', 'ro.build.version.incremental')
    write_json(d.out / 'device.json', {key: d.shell('getprop', key).stdout.strip() for key in properties})

    def setting(key):
        return d.shell('settings', 'get', 'global', key).stdout.strip()

    wifi, flight = setting('wifi_on'), setting('airplane_mode_on')
    assert {wifi, flight} <= {'0', '1'}
    result = {'avd': name, 'device': args.device, 'case': args.case, 'apkSha256': apk_hash, 'passed': False}
    before = d.shell('dumpsys', 'activity', 'lastanr').stdout
    (d.out / 'anr-before.txt').write_text(before)
    since = int(d.shell('date', '+%s').stdout.strip())
    installed = False
    try:
        airplane(d, True)
        d.shell('svc', 'wifi', 'disable')
        verify_offline(d)
        d.cli('app', 'install', str(args.apk.resolve()))
        installed = True
        result['installedSha256'] = installed_digest(d)
        assert result['installedSha256'] == apk_hash
        d.launch()
        pid = d.shell('pidof', PACKAGE).stdout.strip()
        assert pid.isdigit()
        result.update((walkthrough if args.case == 'flow' else soak)(d))
        after = d.shell('dumpsys', 'activity', 'lastanr').stdout
        (d.out / 'anr-after.txt').write_text(after)
        assert not new_product_anr(before, after, PACKAGE), 'New application ANR'
        for app_pid in sorted({pid, d.shell('pidof', PACKAGE).stdout.strip()}):
            assert app_pid.isdigit()
            tail = d.shell('logcat', '-d', '--pid', app_pid).stdout
            (d.out / f'product-{app_pid}.log').write_text(tail)
            assert 'FATAL EXCEPTION' not in tail and 'art-load-failed' not in tail and 'art-attach-failed' not in tail
        record_runtime_events(d, since)
        verify_offline(d)
        result['checksPassed'] = True
    except BaseException as error:
        result['error'] = repr(error)
        raise
    finally:
        try:
            airplane(d, flight == '1')
            d.shell('svc', 'wifi', 'enable' if wifi == '1' else 'disable')
            result['networkRestored'] = (setting('wifi_on'), setting('airplane_mode_on')) == (wifi, flight)
            assert result['networkRestored']
            if installed:
                d.shell('pm', 'uninstall', PACKAGE)
                assert 'package:' + PACKAGE not in d.shell('pm', 'list', 'packages', PACKAGE).stdout.splitlines()
                result['testInstallRemoved'] = True
            result['passed'] = result.get('checksPassed', False)
        finally:
            result['records'] = d.records
            write_json(d.out / 'verification.json', result)


if __name__ == '__main__':
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument('--device', required=True)
    p.add_argument('--avd', required=True)
    p.add_argument('--apk', required=True, type=Path)
    p.add_argument('--sha256', required=True)
    p.add_argument('--out', required=True, type=Path)
    p.add_argument('--case', choices=('flow', 'soak'), required=True)
    run(p.parse_args())
