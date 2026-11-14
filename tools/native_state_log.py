"""Persist native-state checkpoints before an emulator log ring can evict them."""


class NativeStateLog:
    def __init__(self,driver,tag,path):
        self.driver=driver
        self.tag=tag
        self.path=path
        self.snapshots=[]
        self.path.write_text('')

    def capture(self,checkpoint):
        pid=self.driver.shell('pidof',self.driver.package).stdout.strip()
        assert pid.isdecimal() and int(pid)>0,'Cannot bind native evidence to one live product PID: '+repr(pid)
        log=self.driver.shell('logcat','-d','--pid',pid,'-s',self.tag+':I','*:S').stdout
        self.snapshots.append('--- '+checkpoint+' pid='+pid+' ---\n'+log+'\n')
        combined=''.join(self.snapshots)
        self.path.write_text(combined)
        return combined
