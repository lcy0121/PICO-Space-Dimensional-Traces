"""Read-only opaque-panel damage guard for the fixed-camera emulator acceptance path."""
import json
import os
from pathlib import Path
import subprocess


def sample_surface(path,baseline=None):
    java=str(Path(os.environ['JAVA_HOME'])/'bin/java') if os.environ.get('JAVA_HOME') else 'java'
    source=Path(__file__).with_name('PanelSurfaceProbe.java')
    reference = [baseline['color'], *map(str, baseline['headerBounds'])] if baseline else []
    result=subprocess.run([java,str(source),str(path),*reference],capture_output=True,text=True,timeout=30)
    if result.returncode:raise RuntimeError('Host JDK image probe failed: '+result.stderr)
    return json.loads(result.stdout)


def assert_surface(baseline,current):
    assert baseline['width']==current['width'] and baseline['height']==current['height'],'FOV dimensions changed; no visual equivalence claimed'
    area=baseline['width']*baseline['height']
    assert baseline['pixels']>=area*.08,'No complete opaque archive surface in the baseline FOV'
    assert baseline['color']==current['color'],'Surface colors must be sampled against the same baseline'
    assert current['pixels']>=baseline['pixels']*.6,'Opaque archive surface lost during partial redraw'
    assert baseline['headerPixels']>=150,'No readable fixed header pixels in baseline'
    assert current['headerPixels']>=baseline['headerPixels']*.5,'Fixed header pixels lost despite a retained surface'
