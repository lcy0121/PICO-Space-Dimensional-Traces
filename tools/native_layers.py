"""Resolve native roots only from observed bounds and system window records."""
import re


def assign_layers(roots, windows, package, input_dump=None):
    records=[]
    candidates={}
    inputs={}
    if input_dump is not None:
        for line in input_dump.splitlines():
            match=re.match(r'\s*\d+: name=(.+?), id=(\d+), displayId=0,',line)
            if match and not any(flag in line for flag in ('NO_INPUT_CHANNEL','NOT_TOUCHABLE','NOT_VISIBLE')):
                inputs[match[1]]=match[2]
    for block in re.split(r'\n?  Window #\d+ ',windows)[1:]:
        if package not in block.split('\n',1)[0] or 'isVisible=true' not in block or 'mHasSurface=true' not in block:
            continue
        size=re.search(r'SpaceWindowAttributes.*?size=\[(\d+), (\d+)\]',block)
        layer=re.search(r'layerId \[(\d+)\]',block)
        if size and layer:
            value=layer[1]
            if input_dump is not None:
                name=re.match(r'Window\{(\S+) u\d+ (.+)\}:',block.split('\n',1)[0])
                value=inputs.get(name[1]+' '+name[2]) if name else None
            if value is not None: candidates.setdefault(tuple(map(int,size.groups())),set()).add(value)
    for root in roots:
        descendants=[n for n in root.iter('node') if n.get('package')==package]
        if not descendants or all(n.get('layer-id') for n in descendants):
            continue
        rect=list(map(int,re.findall(r'\d+',root.get('bounds',''))))
        assert len(rect)==4 and rect[0]==rect[1]==0,'Unknown native root bounds'
        size=(rect[2],rect[3]);layers=candidates.get(size,set())
        if len(layers)!=1:
            # Duplicate static title sizes cannot identify a touch layer. Do not guess.
            if any(n.get('clickable')=='true' or n.get('scrollable')=='true' for n in descendants):
                raise AssertionError(f'Ambiguous native input layer for {size}: {sorted(layers)}')
            continue
        layer=next(iter(layers))
        for n in descendants: n.set('layer-id',layer)
        records.append({'inputLayerSource':'dumpsys input + exact WMS window name' if input_dump is not None else 'dumpsys window windows','size':size,'layer':layer})
    return records


def new_product_anr(before, after, package):
    """Compare the latest ANR identity; unrelated running-task text is not the ANR subject."""
    def identity(value):
        return tuple(line.strip() for line in value.splitlines() if line.strip().startswith(('ANR time:','Reason:')))
    old,new=identity(before),identity(after)
    return old!=new and any(line.startswith('Reason:') and package in line for line in new)
