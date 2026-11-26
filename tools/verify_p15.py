"""Compare a release APK with its locked Gradle artifacts, original notices and local assets."""
import argparse
import hashlib
import io
import json
from pathlib import Path
import re
from zipfile import ZipFile

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / 'app/src/main/assets'
LEGAL = ASSETS / 'legal'
NOTICE = re.compile(r'(?:^|/)(?:licen[cs]e|notice|copyright|copying)(?:$|\.|-)', re.I)


def require(condition, message):
    if not condition:
        raise ValueError(message)


def digest(data):
    return hashlib.sha256(data).hexdigest()


def notices(archive):
    return {name: archive.read(name) for name in archive.namelist()
            if not name.endswith('/') and NOTICE.search(name)}


def verify(apk, inventory):
    manifest = json.loads((LEGAL / 'dependencies.json').read_text())
    entries = {e['coordinate']: e for e in manifest['dependencies']
               if 'releaseRuntimeClasspath' in e['variants']}
    inputs = set()
    actual_native = {}
    notice_files = set()
    embedded_count = 0
    for row in inventory.read_text().splitlines():
        coord, name = row.split('\t', 1)
        entry = entries.get(coord)
        require(entry and digest(Path(name).read_bytes()) == entry['artifactSha256'], f'Unexpected artifact: {coord}')
        if coord in inputs:
            continue
        inputs.add(coord)
        require(entry['pomLicenses'] or entry.get('additionalTerms'), f'Missing license: {coord}')
        with ZipFile(name) as archive:
            found = notices(archive)
            for member in archive.namelist():
                if member.endswith('.jar'):
                    with ZipFile(io.BytesIO(archive.read(member))) as child:
                        found.update({member + '!/' + key: value for key, value in notices(child).items()})
                if member.startswith('jni/arm64-v8a/') and member.endswith('.so'):
                    target = 'lib/' + member.removeprefix('jni/')
                    require(target not in actual_native, f'Duplicate native input: {target}')
                    actual_native[target] = (coord, member, digest(archive.read(member)))
        expected = {e['origin']: e['file'] for e in entry['embeddedNotices']}
        require(found.keys() == expected.keys(), f'Embedded notices differ: {coord}')
        for origin, license_path in expected.items():
            require((LEGAL / license_path).read_bytes() == found[origin], f'Notice differs: {coord}/{origin}')
            notice_files.add(license_path)
        embedded_count += len(found)
    require(inputs == entries.keys(), 'Runtime inventory does not match dependencies.json')
    native = {n['path']: n for n in manifest['nativeLibraries']}
    require(native.keys() == actual_native.keys(), 'Unexpected native inputs')
    require((LEGAL / 'project-license.txt').read_bytes() == (ROOT / 'LICENSE').read_bytes(), 'Project license differs')
    source = {str(p.relative_to(ASSETS)): p for p in ASSETS.rglob('*') if p.is_file()}
    with ZipFile(apk) as bundle:
        paths = bundle.namelist()
        require(len(paths) == len(set(paths)), 'Duplicate APK member')
        for key, file in source.items():
            require(bundle.read('assets/' + key) == file.read_bytes(), 'Asset differs: ' + key)
        extra = {p for p in paths if p.startswith('assets/') and not p.endswith('/')
                 and p.removeprefix('assets/') not in source}
        unlisted = extra - {'assets/dexopt/baseline.prof', 'assets/dexopt/baseline.profm'}
        require(not unlisted, f'Unlisted assets: {sorted(unlisted)}')
        require({p for p in paths if p.endswith('.so')} == native.keys(), 'Unexpected packaged native libraries')
        require(not any(p.lower().endswith(('.ttf', '.otf', '.woff', '.woff2')) for p in paths), 'Unlisted packaged font')
        for key, n in native.items():
            require(actual_native[key] == (n['coordinate'], n['origin'], n['sha256']), 'Native origin differs: ' + key)
            require(digest(bundle.read(key)) == n['sha256'], 'Native bytes differ: ' + key)
            require('assets/legal/' + n['licenseFile'] in paths, 'Missing native license')
    return dict(apkSha256=digest(apk.read_bytes()), externalArtifacts=len(inputs),
                embeddedNotices=embedded_count, noticeTexts=len(notice_files), nativeLibraries=sorted(native),
                sourceAssets=len(source), generatedAssets=sorted(extra))


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--apk', type=Path, required=True)
    parser.add_argument('--runtime', type=Path, default=ROOT / 'app/build/reports/p15-notices/runtime.tsv')
    args = parser.parse_args()
    print(json.dumps(verify(args.apk, args.runtime), indent=2))
