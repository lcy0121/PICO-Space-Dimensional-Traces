"""Durable private originals for development-emulator regression; never packaged in the APK."""
import hashlib
import json
import os
from pathlib import Path
import tempfile


class ProgressBackup:
    def __init__(self, path):
        self.path=Path(path)

    @staticmethod
    def _write(path, data):
        with path.open('wb') as stream:
            stream.write(data)
            stream.flush()
            os.fsync(stream.fileno())

    def _manifest(self, value):
        temporary=self.path/'manifest.new'
        self._write(temporary,(json.dumps(value,indent=2)+'\n').encode())
        os.replace(temporary,self.path/'manifest.json')
        descriptor=os.open(self.path,os.O_RDONLY)
        try:
            os.fsync(descriptor)
        finally:
            os.close(descriptor)

    @classmethod
    def capture(cls, parent, originals):
        parent=Path(parent);parent.mkdir(parents=True,exist_ok=True)
        backup=cls(tempfile.mkdtemp(prefix='original-progress-',dir=parent))
        entries={}
        for name,data in originals.items():
            if Path(name).name!=name or name in ('manifest.json','manifest.new'):
                raise ValueError('Invalid backup filename')
            entries[name]=None if data is None else hashlib.sha256(data).hexdigest()
            if data is not None:
                cls._write(backup.path/name,data)
        backup._manifest({'schemaVersion':1,'restored':False,'entries':entries})
        if backup.load()!=originals:
            raise ValueError('Original backup verification failed; device must remain untouched')
        return backup

    def load(self):
        manifest=json.loads((self.path/'manifest.json').read_text())
        if manifest.get('schemaVersion')!=1:
            raise ValueError('Unsupported backup manifest')
        originals={}
        for name,digest in manifest['entries'].items():
            if Path(name).name!=name or name in ('manifest.json','manifest.new'):
                raise ValueError('Invalid backup filename')
            data=None if digest is None else (self.path/name).read_bytes()
            if data is not None and hashlib.sha256(data).hexdigest()!=digest:
                raise ValueError('Backup checksum mismatch; no device files cleared')
            originals[name]=data
        return originals

    def restore(self, clear, install, read):
        originals=self.load()  # Verify the whole durable set before deleting any test file.
        clear()
        for name,data in originals.items():
            if data is not None:
                install(name,self.path/name)
        for name,data in originals.items():
            if read(name)!=data:
                raise ValueError('Original restoration mismatch; durable backup retained')
        manifest=json.loads((self.path/'manifest.json').read_text())
        manifest['restored']=True
        self._manifest(manifest)
        # Retain the complete set even after success, including the absence manifest.
