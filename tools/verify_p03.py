#!/usr/bin/env python3
"""P03 emulator integration check for native planar controls using the image's layer input.

Requires this PICO image's `input tap/swipe ... --layerid ID` extension.
This does not emulate controller rays, hand gestures, or physical 3D dragging.
"""
import argparse
import json
import pathlib
import re
import subprocess
import time
import xml.etree.ElementTree as ET

parser = argparse.ArgumentParser()
parser.add_argument('--device', required=True)
parser.add_argument('--out', type=pathlib.Path, required=True)
args = parser.parse_args()
args.out.mkdir(parents=True, exist_ok=True)
records = []


def cli(*parts):
    return subprocess.check_output(['pico-cli', *parts, '--device', args.device], text=True, timeout=45)


def nodes():
    cli('shell', 'uiautomator', 'dump', '/data/local/tmp/dimensional-traces-p03.xml')
    xml = cli('shell', 'cat', '/data/local/tmp/dimensional-traces-p03.xml')
    return list(ET.fromstring(xml).iter('node'))


def expect(text):
    visible = nodes()
    if not any(text in n.get('text', '') for n in visible):
        raise AssertionError(f'Missing {text!r}; visible={[n.get("text") for n in visible if n.get("text")]}')
    records.append({'expect': text, 'result': 'PASS'})
    print(f'PASS {text}', flush=True)


def click(text):
    found = [n for n in nodes() if n.get('text') == text and n.get('layer-id')]
    if not found:
        raise AssertionError(f'No layer-addressable control: {text}')
    node = found[-1]
    x1, y1, x2, y2 = map(int, re.findall(r'\d+', node.attrib['bounds']))
    cli('shell', 'input', 'tap', str((x1+x2)//2), str((y1+y2)//2), '--layerid', node.attrib['layer-id'])
    time.sleep(.3)


def capture(name):
    # Static scene: wait only to exclude immediate transition/upload cost from this observation.
    time.sleep(2)
    cli('capture', 'screenshot', '--out', str((args.out / f'p03-{name}.png').resolve()), '--replace')
    mem = cli('shell', 'dumpsys', 'meminfo', 'com.lcy.spatiallearning')
    (args.out / f'p03-{name}-meminfo.txt').write_text(mem)
    records.append({'capture': name, 'memory': re.findall(r'TOTAL PSS:\s*\d+', mem)})
    print(f'CAPTURE {name}', flush=True)


try:
    click('32点')
    click('重置平面')
    click('重置观察')
    expect('32 个样本')
    capture('32')
    click('64点'); expect('64 个样本'); capture('64')
    click('128点'); expect('128 个样本'); capture('128')
    click('右转5°'); expect('平面 5° / 0°')
    click('向右看'); expect('平面 5° / 0°'); capture('observe')
    click('重置观察'); expect('平面 5° / 0°')
    click('重置平面'); expect('平面 0° / 0°')
    # Actual simulator-side layer swipe on the Slider's track, never the composited FOV.
    visible = nodes()
    sliders = [n for n in visible if n.get('class') == 'android.widget.SeekBar' and n.get('layer-id')]
    if not sliders:
        raise AssertionError('Slider accessibility bounds missing')
    slider = sliders[-1]
    x1, y1, x2, y2 = map(int, re.findall(r'\d+', slider.attrib['bounds']))
    cli('shell', 'input', 'swipe', str((x1+x2)//2), str((y1+y2)//2), str(x1+(x2-x1)*3//4), str((y1+y2)//2), '600', '--layerid', slider.attrib['layer-id'])
    text = [n.get('text', '') for n in nodes()]
    status = [re.fullmatch(r'128 个样本 · 平面 (-?\d+)° / (-?\d+)°', t) for t in text]
    angles = [(int(m[1]), int(m[2])) for m in status if m]
    if not angles or not all(0 < yaw <= 90 and pitch == 0 for yaw, pitch in angles):
        raise AssertionError(f'Slider drag did not produce a valid changed plane angle: {angles}')
    records.append({'sliderDrag': 'PASS', 'status': [t for t in text if '个样本 ·' in t]})
    click('重置平面'); expect('平面 0° / 0°')
    click('说明窗口'); expect('看见方向，区分观察'); capture('info')
    click('关闭说明')
    click('控制窗口'); expect('关闭本窗')
    click('右转5°'); expect('平面 5° / 0°'); capture('controls')
    click('关闭本窗')
    click('控制窗口'); expect('关闭本窗'); expect('平面 5° / 0°')
    click('关闭本窗')
    click('重置平面'); click('32点'); expect('32 个样本')
    click('减少动态：开'); expect('减少动态：关')
    click('减少动态：关'); expect('减少动态：开')
    capture('final')
    records.append({'result': 'PASS'})
finally:
    (args.out / 'p03-verification.json').write_text(json.dumps(records, ensure_ascii=False, indent=2)+'\n')
