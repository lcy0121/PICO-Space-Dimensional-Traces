"""Exercise the learning windows and check the three lessons at their actual emulator sizes."""
import argparse
import json
from pathlib import Path
import re
import time

from verify_a00_t05 import SpatialDriver, run_emulator_course


def window_nodes(driver, anchor):
    snapshot = driver.query()
    anchors = [n for n in snapshot['controls'] if n['name'] == anchor and n['role'] == 'Button']
    assert len(anchors) == 1, (anchor, anchors)
    return [n for group in ('controls', 'content') for n in snapshot[group]
            if n.get('window') == anchors[0]['window']]


def page_number(nodes):
    labels = [n['name'] for n in nodes if re.fullmatch(r'\d+ / \d+', n['name'])]
    assert len(labels) == 1, labels
    return tuple(map(int, labels[0].split(' / ')))


def turn(driver, anchor, forward=True):
    nodes = window_nodes(driver, anchor)
    page, total = page_number(nodes)
    label = '正文下页' if forward else '正文上页'
    button, = [n for n in nodes if n['name'] == label and n['role'] == 'Button']
    ok, result = driver.act(label, node=button)
    assert ok, result
    expected = (page + (1 if forward else -1), total)
    for _ in range(5):
        if page_number(window_nodes(driver, anchor)) == expected:
            driver.records.append({'windowAnchor':anchor, 'page':expected})
            return
        time.sleep(.2)
    raise AssertionError((anchor, expected))


def last_page(driver, anchor):
    current, total = page_number(window_nodes(driver, anchor))
    assert 1 <= current < total <= 20
    for _ in range(total - current):
        turn(driver, anchor)


def check_data(driver, topic):
    anchor = '关闭' + topic + '数据'
    driver.click(topic + '数据')
    driver.expect(anchor)
    # First-step fixtures: centred (u,v) for the box and original (x,y) for the rings.
    initial, selected = (('u  -3.000   v  -2.000', 'u  3.000   v  2.000') if topic == '投影'
                         else ('x  1.000   y  0.000', 'x  0.000   y  -3.000'))
    driver.expect('样本 1')
    driver.expect(initial)
    driver.click('查看8')
    driver.expect('样本 8')
    driver.expect(selected)
    driver.expect('样本8 · 原坐标')
    last_page(driver, anchor)
    driver.picture(topic + '-details-last')
    turn(driver, anchor, forward=False)
    driver.click('展开全部样本')
    driver.expect('收起全部样本')
    # Check all sample rows even if wrapping on a particular ROM needs more than one page.
    rows = set()
    for _ in range(20):
        nodes = window_nodes(driver, anchor)
        for n in nodes:
            match = re.match(r'(?:样本)?([1-8])：', n['name'])
            if match:
                rows.add(int(match[1]))
        if not any(n['name'] == '正文下页' for n in nodes):
            break
        page, total = page_number(nodes)
        if page == total:
            break
        turn(driver, anchor)
    assert rows == set(range(1, 9)), rows
    driver.picture(topic + '-all-samples')
    driver.click('收起全部样本')
    driver.expect('展开全部样本')
    driver.click(anchor)


def walkthrough(d):
    catalog_path = Path(__file__).resolve().parents[1] / 'app/src/main/assets/content/lessons.json'
    lessons = {lesson['id']: lesson for lesson in json.loads(catalog_path.read_text())['lessons']}
    d.click('设置与进度')
    d.expect('关闭设置')
    d.click('清空全部进度')
    d.expect('确认清空全部')
    d.picture('settings-confirm')
    d.click('取消清空')
    d.click('关闭设置')
    d.click('中枢档案')
    d.fragment('原样本能省掉吗')
    d.click('配对提示'); d.click('配对提示')
    d.expect('提示 2/2')
    d.picture('archive-hints')
    d.click('直接查看')
    d.expect('来源：曾直接查看')
    d.click('关闭档案')

    for topic, title in [('投影','投影与 PCA'), ('映射','特征映射')]:
        d.click(title+'  ·  接班核对')
        d.expect('1 / ')
        if topic == '投影':
            d.expect('投影与重构')
            d.expect('实心圆是原样本，空心方框是重构，十字是中心，细线是残差')
            d.expect('二维记录')
        else:
            d.expect('特征映射')
            d.expect('高度  z = t(x² + y²)')
            d.expect('原空间')
        d.picture(topic+'-summary')
        check_data(d, topic)
        if topic == '投影':
            d.click('实验控制')
            d.click('向右看')
            d.expect('观察角度 15.00° / 0.00°')
            d.click('向右看')
            d.click('俯视')
            d.expect('观察角度 30.00° / -10.00°')
            d.click('关闭控制')
            d.expect('u  3.000   v  2.000')
            d.picture('projection-oblique')
            d.click('实验控制')
            d.click('重置观察')
            d.expect('观察角度 0.00° / 0.00°')
            d.click('关闭控制')
        d.click('讲解与目录')
        d.expect('关闭讲解')
        has_pages = any(n['name']=='正文下页' for n in window_nodes(d,'关闭讲解'))
        if has_pages:
            last_page(d,'关闭讲解')
        tail = '10. 翻到投影的背面（可选）' if topic=='投影' else '7. 翻到映射的背面（可选）'
        d.expect(tail)
        d.picture(topic+'-directory-last')
        d.click(tail)
        lesson_key = 'PROJECTION' if topic == '投影' else 'MAPPING'
        assert d.saved()['lessons'][lesson_key]['stepId'].endswith('.optional_annotation')
        d.click('讲解与目录')
        d.expect('关闭讲解')
        nodes = window_nodes(d, '关闭讲解')
        if any(n['name'] == '正文下页' for n in nodes):
            assert page_number(nodes)[0] == 1, 'New step should open at the start of its explanation'
        second_step = '2. 一处，两份记录' if topic == '投影' else '2. 第三个数从哪来'
        d.click(second_step, scroll='讲解正文')
        d.expect(lessons[lesson_key]['steps'][1]['text'])
        d.picture(topic+'-step-two-reading')
        d.click('实验控制')
        d.expect('关闭控制')
        d.click('查看依据',scroll='实验控制正文')
        d.click('核对判断',scroll='实验控制正文')
        exercises = d.saved()['lessons'][lesson_key]['exercises'].values()
        assert any(e['attempts'] > 0 and e['explanationViewed'] for e in exercises)
        d.picture(topic+'-exercise-feedback')
        d.click('观察',role=None)
        d.expect('向左看')
        # Switch auxiliary windows directly from the still-visible Stage menu.
        d.click('设置')
        d.expect('关闭设置')
        for _ in range(8):
            if '关闭控制' not in d.names():
                break
            time.sleep(.2)
        d.absent('关闭控制')
        d.click('关闭设置')
        d.click('返回中枢')
    d.expect('回到上次记录')
    distance = lessons['DISTANCE']
    d.click_after_transition(distance['title']+'  ·  接班核对')
    for index, step in enumerate(distance['steps']):
        if index:
            d.click_after_transition('下一步')
        d.expect(step['text'])
        if step['id']=='distance.ranking':
            d.picture('knn-ranking-summary')
            d.click_after_transition('距离排序')
            d.expect('1  A1  距离 0.75  入选')
            d.click('2  B1  距离 1.00  候选',scroll='距离排序正文')
            d.expect('查看 B1')
            d.picture('knn-ranking-window')
            d.click('关闭距离排序')
    d.click('返回中枢')
    d.expect('回到上次记录')


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--device', required=True)
    parser.add_argument('--out', required=True, type=Path)
    args = parser.parse_args()
    run_emulator_course(SpatialDriver(args.device, args.out), 'p10-panel-layout', walkthrough)
