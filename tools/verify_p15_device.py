"""Exercise the signed candidate on a named, empty PICO emulator using public UI only."""
import argparse
import hashlib
import json
from pathlib import Path
import subprocess

from verify_p09 import PACKAGE
from verify_p12 import LessonDriver, CONTROLS, TITLE, choose, next_step
from verify_p13 import airplane, verify_offline
from verify_panel_layout import last_page


def exercise(d, check_new_feedback, legacy=False):
    # --upgrade-from may still be a pre-handover build (RC1 through RC3).
    projection, mapping = ('投影与PCA', '显式非线性特征映射') if legacy else ('投影与 PCA', '特征映射')
    start = '  ·  开始探索' if legacy else '  ·  接班核对'
    resume = '  ·  继续探索' if legacy else '  ·  继续核对'
    scale = '4 / 6 · 改变度量尺度' if legacy else '4 / 6 · 谁换了尺子'

    for title in (projection, mapping, TITLE):
        d.expect(title + start)
    d.picture('hub')
    d.click_after_transition(projection + start)
    next_step(d, '2 / 10 · 同一个落点' if legacy else '2 / 10 · 一处，两份记录')
    d.picture('projection')
    d.click('投影数据')
    d.expect('关闭投影数据')
    d.click('关闭投影数据')
    d.click('返回中枢')
    d.click_after_transition(mapping + start)
    next_step(d, '2 / 7 · 改变特征表示' if legacy else '2 / 7 · 第三个数从哪来')
    d.click('实验控制')
    d.click('对照', role=None)
    d.click('t=1.000', scroll=CONTROLS)
    d.click('关闭控制')
    d.expect('符合目标 8/8')
    if check_new_feedback:
        d.expect('抬升高度 1.000')
    d.picture('mapping')
    d.click('返回中枢')
    d.click_after_transition(TITLE + start)
    d.click('实验控制')
    if legacy:
        d.click('A1，预测 A 类', scroll=CONTROLS)
        d.click('检查', scroll=CONTROLS)
        d.expect('本次检查正确')
    else:
        choose(d, 'A1，给 A 类一票')
    d.click('关闭控制')
    d.expect('A 类 1 票 · B 类 0 票 · 预测 A')
    next_step(d, '2 / 6 · 读懂距离排序' if legacy else '2 / 6 · 把近写成数字')
    next_step(d, '3 / 6 · 改变邻居数' if legacy else '3 / 6 · 多了两张票')
    d.click('实验控制')
    d.click('参数', role=None)
    d.click('K=3', scroll=CONTROLS)
    d.click('关闭控制')
    d.expect('A 类 1 票 · B 类 2 票 · 预测 B')
    next_step(d, scale)
    d.click('实验控制')
    d.click('参数', role=None)
    d.click('尺度 ×0.50', scroll=CONTROLS)
    d.click('关闭控制')
    d.expect('A 类 3 票 · B 类 0 票 · 预测 A')
    if check_new_feedback:
        d.expect('A2、A3 入选，B1、B2 退出')
    d.picture('knn')
    d.stop()
    d.launch('从这里开始' if legacy else '交班笔记')
    d.click_after_transition('继续上次探索' if legacy else '回到上次记录')
    d.expect(scale)
    d.expect('A 类 3 票 · B 类 0 票 · 预测 A')
    d.expect('已浏览 4 步 · 已通过 1 道自检')
    d.click('设置')
    d.expect('关闭设置')
    last_page(d, '关闭设置')
    d.expect('距离与 KNN：浏览 4 步，通过 1 道自检')
    d.click('关闭设置')
    d.click('返回中枢')
    for title in (projection, mapping, TITLE):
        d.expect(title + resume)


def installed_digest(d):
    paths = d.shell('pm', 'path', PACKAGE).stdout.splitlines()
    base, = [p.removeprefix('package:') for p in paths if p.endswith('/base.apk')]
    return d.shell('sha256sum', base).stdout.split()[0]


def check_upgrade(d):
    for title in ('投影与 PCA', '特征映射', TITLE):
        d.expect(title + '  ·  继续核对')
    d.click_after_transition('回到上次记录')
    d.expect('4 / 6 · 谁换了尺子')
    d.expect('A 类 3 票 · B 类 0 票 · 预测 A')
    d.expect('A2、A3 入选，B1、B2 退出')
    d.expect('已浏览 4 步 · 已通过 1 道自检')
    d.picture('upgraded-knn')
    d.click('设置')
    last_page(d, '关闭设置')
    for text in ('投影与 PCA：浏览 2 步，通过 0 道自检', '特征映射：浏览 2 步，通过 0 道自检',
                 '距离与 KNN：浏览 4 步，通过 1 道自检'):
        d.expect(text)
    d.click('关闭设置')


def verify(device, avd, apk, out, upgrade_from=None, check_new_feedback=False):
    if not device.startswith('emulator-'):
        raise ValueError('A dedicated emulator is required')
    actual = subprocess.check_output(['adb', '-s', device, 'emu', 'avd', 'name'], text=True).splitlines()[0]
    if actual != avd:
        raise ValueError(f'Expected AVD {avd}, found {actual}')
    out.mkdir(parents=True, exist_ok=False)
    d = LessonDriver(device, out)
    if 'package:' + PACKAGE in d.shell('pm', 'list', 'packages', PACKAGE).stdout.splitlines():
        raise ValueError('Use an empty dedicated AVD; existing installs are preserved')
    wifi = d.shell('settings', 'get', 'global', 'wifi_on').stdout.strip()
    flight = d.shell('settings', 'get', 'global', 'airplane_mode_on').stdout.strip()
    if wifi not in ('0', '1') or flight not in ('0', '1'):
        raise ValueError('Unknown initial network state')
    sha = hashlib.sha256(apk.read_bytes()).hexdigest()
    result = dict(passed=False, avd=avd, device=device, apkSha256=sha, networkRestored=False)
    try:
        airplane(d, True)
        d.shell('svc', 'wifi', 'disable')
        verify_offline(d)
        if upgrade_from:
            previous_sha = hashlib.sha256(upgrade_from.read_bytes()).hexdigest()
            if previous_sha == sha:
                raise ValueError('Upgrade needs two different APKs')
            d.cli('app', 'install', str(upgrade_from.resolve()))
            if installed_digest(d) != previous_sha:
                raise ValueError('Installed source of upgrade differs from the supplied APK')
            result['upgradeFromSha256'] = previous_sha
            d.launch('环轨观测站')
            legacy = any('从这里开始' in name for name in d.names())
            exercise(d, check_new_feedback=False, legacy=legacy)
            d.stop()
            d.cli('app', 'install', str(apk.resolve()), '--replace')
        else:
            d.cli('app', 'install', str(apk.resolve()))
        result['installedSha256'] = installed_digest(d)
        if result['installedSha256'] != sha:
            raise ValueError('Installed APK does not match candidate')
        d.launch()
        if upgrade_from:
            check_upgrade(d)
            result['progressPreservedOnUpgrade'] = True
        else:
            exercise(d, check_new_feedback=check_new_feedback)
        verify_offline(d)
        result['checksPassed'] = True
    except Exception as e:
        result['error'] = str(e)
        raise
    finally:
        try:
            airplane(d, flight == '1')
            d.shell('svc', 'wifi', 'enable' if wifi == '1' else 'disable')
            final_wifi = d.shell('settings', 'get', 'global', 'wifi_on').stdout.strip()
            final_flight = d.shell('settings', 'get', 'global', 'airplane_mode_on').stdout.strip()
            result['networkRestored'] = (final_wifi, final_flight) == (wifi, flight)
            if not result['networkRestored']:
                raise RuntimeError('Could not restore emulator network settings')
            result['passed'] = result.get('checksPassed', False)
        finally:
            result['records'] = d.records
            (out / 'verification.json').write_text(json.dumps(result, ensure_ascii=False, indent=2) + '\n')


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--device', required=True)
    parser.add_argument('--avd', required=True)
    parser.add_argument('--apk', type=Path, required=True)
    parser.add_argument('--out', type=Path, required=True)
    parser.add_argument('--upgrade-from', type=Path, help='Install this older candidate, create progress, then upgrade')
    parser.add_argument('--check-instrument-feedback', action='store_true', help='Check the three-course improvements in RC2')
    args = parser.parse_args()
    verify(args.device, args.avd, args.apk, args.out, args.upgrade_from, args.check_instrument_feedback)
