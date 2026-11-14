"""Checks on public ROM observations, separate from CLI's one-item-per-declaration Contract."""

def check_family(snapshot,prefix,count):
    assert not snapshot.get('partial') and not snapshot.get('truncated') and not snapshot.get('meta',{}).get('truncated'),'Truncated public snapshot'
    nodes=[n for group in ['controls','content'] for n in snapshot.get(group,[]) if n.get('semanticId','').startswith(prefix)]
    ids=[n['semanticId'] for n in nodes]
    assert len(ids)==len(set(ids)),'Duplicate pool semantic identity'
    assert set(ids)=={prefix+str(i) for i in range(1,count+1)},('Pool coverage mismatch',ids,count)
    for n in nodes:
        assert 'hidden' not in n.get('state',[]),'Hidden point is not an operable instance'
        assert n.get('name','').strip() and n.get('value','').strip(),'Missing point label or current state'
        assert any(a.get('key')=='click' for a in n.get('actions',[])),'Missing point action'
    return nodes


def check_audit(result):
    d=result['data'];s=d['snapshot'];c=d['coverage']
    assert result.get('tool_status')=='SUCCESS' and d['passed'] is True,result
    assert s['nodeCount']>0 and s['truncated'] is False,'Empty or truncated runtime audit'
    assert c['requiredComponents']>0 and c['discoveredComponents']==c['requiredComponents'],'Incomplete runtime component coverage'
    assert d['counts']['error']==0,'Runtime audit errors'


def published_action(snapshot,semantic_id,label):
    nodes=[n for group in ['controls','content'] for n in snapshot.get(group,[]) if n.get('semanticId')==semantic_id and 'hidden' not in n.get('state',[])]
    assert len(nodes)==1,('No unique visible owner',semantic_id)
    actions=[a for a in nodes[0].get('actions',[]) if a.get('label')==label or a.get('key')==label]
    assert len(actions)==1,('No unique published action',semantic_id,label)
    return nodes[0],actions[0]


def public_tree_snapshot(raw):
    """Read the bounded ROM primitive for pools larger than query's 100-result cap."""
    assert raw.get('ok') is True and raw.get('truncated') is False and raw.get('nodes'),'Failed, empty or truncated ROM tree'
    result={'package':raw.get('packageName'),'controls':[],'content':[],'partial':False}
    for node in raw['nodes']:
        if node.get('visibleToUser') is not True:continue
        sid=node.get('spatialExtraData',{}).get('pico.a11y.semantic_id')
        actions=[{'id':a['id'],'key':'click' if a['id']==16 else a.get('label',''),'label':a.get('label'),'parameters':{}} for a in node.get('actions',[])]
        item={'node':node['id'],'name':node.get('contentDescription') or node.get('text') or '',
              'actions':actions,'value':node.get('text') or '',
              'role':'Button' if node.get('clickable') else 'content'}
        if sid:item['semanticId']=sid
        result['controls' if actions else 'content'].append(item)
    return result


def restore_native_state(result,restore_progress,restore_wifi,launch):
    try:
        result['progressRestored']=restore_progress() is True
    finally:
        try:
            result['wifiRestored']=restore_wifi() is True
        finally:
            if result['progressRestored'] and result['wifiRestored']:
                result['appRestored']=launch() is True
    if not all(result[k] is True for k in ['progressRestored','wifiRestored','appRestored']):
        raise RuntimeError('Native restoration incomplete; see individual recovery flags and retained originals')
