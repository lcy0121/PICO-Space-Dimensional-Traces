import tempfile
from pathlib import Path
import unittest
from progress_backup import ProgressBackup


class DurableBackupTest(unittest.TestCase):
    def test_fresh_process_can_recover_present_and_absent_originals(self):
        with tempfile.TemporaryDirectory() as root:
            originals={'progress.json':b'original progress','progress.json.bak':None,'progress.json.recovery':b'older abnormal bytes'}
            backup=ProgressBackup.capture(root,originals)
            self.assertEqual(originals,ProgressBackup(backup.path).load())
            self.assertTrue((backup.path/'manifest.json').exists())

    def test_failed_second_install_keeps_every_original_available(self):
        with tempfile.TemporaryDirectory() as root:
            originals={'progress.json':b'first','progress.json.recovery':b'second'}
            backup=ProgressBackup.capture(root,originals)
            def install(name,path):
                if name=='progress.json.recovery':
                    raise OSError('injected transfer failure')
            with self.assertRaises(OSError):
                backup.restore(lambda:None,install,lambda name:None)
            self.assertEqual(originals,ProgressBackup(backup.path).load())
            self.assertTrue(all((backup.path/n).exists() for n in originals))

    def test_corrupt_backup_aborts_before_clearing_device_files(self):
        with tempfile.TemporaryDirectory() as root:
            backup=ProgressBackup.capture(root,{'progress.json':b'original'})
            (backup.path/'progress.json').write_bytes(b'damaged')
            cleared=[]
            with self.assertRaises(ValueError):
                backup.restore(lambda:cleared.append(True),lambda *_:None,lambda _:None)
            self.assertEqual([],cleared)


if __name__=='__main__':
    unittest.main()
