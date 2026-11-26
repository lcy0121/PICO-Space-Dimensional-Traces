#!/usr/bin/env python3
"""P05 storage regression on an explicitly selected development emulator.

Build/install app + androidTest APKs first. The probe only mutates its own
filesDir/p05-storage-probe directory; production progress.json is untouched.
"""
import argparse
import json
import subprocess
from pathlib import Path

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument('--device', required=True)
parser.add_argument('--out', type=Path, required=True)
args = parser.parse_args()
args.out.mkdir(parents=True, exist_ok=True)
records = []
package = 'com.lcy.spatiallearning'


def run(*command, allow_failure=False):
    result = subprocess.run(['pico-cli', *command], capture_output=True, text=True, timeout=60)
    records.append({'command': list(command), 'code': result.returncode,
                    'output': result.stdout + result.stderr})
    if result.returncode and not allow_failure:
        raise RuntimeError(records[-1])
    return result


def shell(*command, **kwargs):
    return run('shell', '--device', args.device, *command, **kwargs)


def probe(mode):
    result = shell('am', 'instrument', '-w', '-e', 'mode', mode,
                   package + '.test/' + package + '.P05StorageProbe')
    if f'PASS:{mode}' not in result.stdout or 'INSTRUMENTATION_CODE: -1' not in result.stdout:
        raise RuntimeError(f'Probe {mode} failed: {result.stdout}')


# Refuse hardware: this helper toggles emulator Wi-Fi and force-stops the app.
if not args.device.startswith('emulator-'):
    raise SystemExit('This verification helper is limited to a development emulator.')
wifi = shell('settings', 'get', 'global', 'wifi_on').stdout.strip()
if wifi not in ('0', '1', '2', '3'):
    raise SystemExit(f'Unknown Wi-Fi state, no settings changed: {wifi}')
checks_passed = cleanup_passed = wifi_restored = False
try:
    shell('svc', 'wifi', 'disable')
    assert shell('settings', 'get', 'global', 'wifi_on').stdout.strip() == '0'
    probe('seed')
    run('app', 'stop', package, '--device', args.device)
    assert shell('pidof', package, allow_failure=True).returncode != 0
    run('app', 'launch', package, '--device', args.device)
    probe('verify')
    probe('prepare-interruption')
    run('app', 'stop', package, '--device', args.device)
    probe('verify-interruption')
    probe('abnormal')
    probe('migrate-knn')
    checks_passed = True
finally:
    try:
        probe('cleanup')
        cleanup_passed = True
    finally:
        try:
            shell('svc', 'wifi', 'enable' if wifi in ('1', '2') else 'disable')
            restored = shell('settings', 'get', 'global', 'wifi_on').stdout.strip()
            assert (restored in ('1', '2')) == (wifi in ('1', '2'))
            wifi_restored = True
        finally:
            (args.out / 'storage.json').write_text(json.dumps(
                {'passed': checks_passed and cleanup_passed and wifi_restored,
                 'checksPassed': checks_passed, 'cleanupPassed': cleanup_passed,
                 'wifiRestored': wifi_restored, 'device': args.device, 'wifiOriginal': wifi,
                 'scope': 'PICO Emulator Android storage; no hardware or course UI claim',
                 'records': records}, ensure_ascii=False, indent=2) + '\n')
print(f'P05 storage PASS; Wi-Fi restored; evidence: {args.out / "storage.json"}')
