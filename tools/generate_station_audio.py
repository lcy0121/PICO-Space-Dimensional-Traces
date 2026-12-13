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


def ambient():
    rate=24000
    seconds=12
    pcm=bytearray()
    for i in range(rate*seconds):
        t=i/rate
        # Integer cycles per loop, slowly beating mechanical resonances.
        value=sum(gain*math.sin(math.tau*f*t+depth*math.sin(math.tau*t/seconds))
                  for f,gain,depth in [(55,.19,.36),(82.5,.08,.15),(110,.06,.54),(166,.025,.82)])
        pcm.extend(struct.pack("<h",round(32767*value)))
    encode("station",rate,pcm)


def spoken_text(text):
    """Expand notation for the Mandarin voice without changing the on-screen lesson."""
    for symbol, words in (
        ("z = t(x² + y²)", "z 等于 t 乘以 x 的平方与 y 的平方之和"),
        ("（PCA）", ""), ("PCA", "主成分分析"), ("（KNN）", "，简称 K N N，"),
        ("重构均方误差 MSE", "重构均方误差，简称 M S E"), ("MSE", "均方误差"),
        ("XY", "X Y"), ("XZ", "X Z"), ("≥", "大于等于"), ("=", "等于"),
        ("×", "乘以"), ("−", "负"), ("0.85", "零点八五"), ("0.5", "零点五"),
        ("(", "，"), (")", ""), (", ", "，"), ("「", ""), ("」", ""),
    ):
        text = text.replace(symbol, words)
    return text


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
            text=spoken_text(step["text"])
            pcm.clear()
            data=text.encode()+b"\0"
            if lib.espeak_Synth(data,len(data),0,1,0,1,None,None)!=0 or not pcm:
                raise RuntimeError(step["id"])
            encode(step["id"],rate,pcm)
    lib.espeak_Terminate()


if __name__=="__main__":
    OUT.mkdir(exist_ok=True)
    ambient()
    narration()
