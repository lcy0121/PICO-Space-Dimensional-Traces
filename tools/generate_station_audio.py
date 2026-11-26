"""Offline asset authoring. Requires espeakng-loader 0.2.4 and ffmpeg with AAC."""
import ctypes as C
import json
import math
from pathlib import Path
import struct
import subprocess

import espeakng_loader as engine

ASSETS=Path(__file__).resolve().parents[1]/"app/src/main/assets"
OUT=ASSETS/"audio"


def encode(name, rate, pcm):
    subprocess.run(["ffmpeg","-hide_banner","-loglevel","error","-y","-f","s16le","-ar",
                    str(rate),"-ac","1","-i","pipe:0","-c:a","aac","-b:a","48k",
                    str(OUT/(name+".m4a"))],input=pcm,check=True)


def tones():
    rate=24000
    for name,seconds in (("station",12),("signal",.55)):
        pcm=bytearray()
        for i in range(round(rate*seconds)):
            t=i/rate
            if name=="station":
                # Integer cycles per loop, slowly beating mechanical resonances.
                value=sum(gain*math.sin(math.tau*f*t+depth*math.sin(math.tau*t/seconds))
                          for f,gain,depth in [(55,.19,.36),(82.5,.08,.15),(110,.06,.54),(166,.025,.82)])
            else:
                value=(math.sin(math.tau*523.25*t)+.45*math.sin(math.tau*784*t))*.32*min(1,t/.016)*math.exp(-9*t)
            pcm.extend(struct.pack("<h",round(32767*value)))
        encode(name,rate,pcm)


def narration(topic=None):
    lib=C.CDLL(engine.get_library_path())
    rate=lib.espeak_Initialize(2,0,str(Path(engine.get_data_path()).parent).encode(),0)
    if rate<=0 or lib.espeak_SetVoiceByName(b"cmn")!=0: raise RuntimeError("Mandarin voice unavailable")
    lib.espeak_SetParameter(1,155,0)
    pcm=bytearray()
    @C.CFUNCTYPE(C.c_int,C.POINTER(C.c_short),C.c_int,C.c_void_p)
    def collect(samples,count,events):
        if samples: pcm.extend(C.string_at(samples,count*2))
        return 0
    lib.espeak_SetSynthCallback(collect)
    lessons=json.loads((ASSETS/"content/lessons.json").read_text())["lessons"]
    for lesson in lessons:
        if topic is not None and lesson["id"] != topic:
            continue
        for step in lesson["steps"]:
            text=step["text"].replace("PCA","主成分分析").replace("≥","大于等于").replace("φ","特征映射")
            pcm.clear()
            data=text.encode()+b"\0"
            if lib.espeak_Synth(data,len(data),0,1,0,1,None,None)!=0 or not pcm:
                raise RuntimeError(step["id"])
            encode(step["id"],rate,pcm)
    lib.espeak_Terminate()


if __name__=="__main__":
    OUT.mkdir(exist_ok=True)
    tones()
    narration()
