"""Render the Mandarin narration locally with MLX Audio and a downloaded CustomVoice model.

Use a separate output directory. Compare the takes with the lesson text before adopting them.
"""
import argparse
import json
from pathlib import Path
import re
import subprocess
from tempfile import TemporaryDirectory

LESSONS = Path(__file__).resolve().parents[1] / 'app/src/main/assets/content/lessons.json'
MODEL = "Qwen3-TTS-12Hz-1.7B-CustomVoice-4bit"
DIRECTION = ("用自然流畅的普通话讲一堂科学课。成熟温暖的男中音，语速正常，像和身边的学生交谈，"
             "语气平和，吐字清晰，连贯自然，轻声换气。")
SEEDS = {
    'distance.ranking': 103, 'projection.debrief': 103, 'projection.optional_zero': 103,
    'distance.scale': 136, 'distance.debrief': 29, 'distance.entry': 123, 'mapping.separate': 136, 'mapping.boundary': 103, 'distance.transfer': 103,
}


def spoken(text):
    """Pronunciation only. Preserve the author's wording, notation and punctuation on screen."""
    for symbol, phrase in (
        ("(2, −1, 3)", "二、负一、三"), ("(2, 0, 0)", "二、零、零"),
        ("(2, 0)", "横坐标二、纵坐标零"), ("(0, −0.85)", "横坐标零、纵坐标负零点八五"),
        ("z = t(x² + y²)", "Z 等于 T，乘以 X 的平方与 Y 的平方之和"),
        ("K 近邻法（KNN）", "K 近邻法，也叫 K N N，"),
        ("主成分分析（PCA）", "主成分分析，也就是 P C A，"),
        ("重构均方误差 MSE", "重构均方误差，简称 M S E"), ("MSE", "均方误差"),
        ("PCA", "P C A"), ("XY", "X Y"), ("XZ", "X Z"), ("≥", "大于等于号"), ("=", "等于"),
        ("小记号「", "小记号，"), ("0.5」", "零点五"), ("×", "乘以"), ("0.5", "零点五"), ("14", "十四"), ("13", "十三"),
        ("1", "一"), ("3", "三"), ("4", "四"), ("5", "五"),
        ("「", "“"), ("」", "”"),
    ):
        text = text.replace(symbol, phrase)
    text = re.sub(r'\b[thxy]\b', lambda m: m.group().upper(), text)
    text = re.sub(r'\s*([，。？、])', r'\1', text)
    return re.sub(r'，+', '，', re.sub(r'(?<![A-Z]) | (?![A-Z])', '', text))


def script():
    lessons = json.loads(LESSONS.read_text(encoding="utf-8"))["lessons"]
    return {s["id"]: spoken(s["text"]) for lesson in lessons for s in lesson["steps"]}


def encode(wav, destination):
    ff = ['ffmpeg', '-v', 'error', '-nostdin', '-y', '-i', str(wav)]
    # Measure the entire utterance; use one gain for it to preserve natural emphasis and breaths.
    stats = subprocess.run(['ffmpeg', '-hide_banner', '-nostats', '-i', str(wav), '-af',
                            'highpass=f=55,loudnorm=I=-19:TP=-2:LRA=8:print_format=json',
                            '-f', 'null', '-'], capture_output=True, text=True, check=True).stderr
    info = json.loads(stats[stats.rindex('{'):stats.rindex('}') + 1])
    gain = min(-19 - float(info['input_i']), -2 - float(info['input_tp']))
    # Lower pitch and pace together by one semitone, without stretching consonants.
    filters = f'highpass=f=55,volume={gain:.3f}dB,asetrate=22656,aresample=24000,afade=t=in:d=0.008,apad=pad_dur=0.2'
    subprocess.run(ff + ['-af', filters, '-ac', '1', '-ar', '24000', '-c:a', 'aac',
                         '-b:a', '80k', '-movflags', '+faststart', str(destination)], check=True)


def master(take, destination):
    """Match the accepted takes. Limit only isolated peaks with 4x oversampling."""
    stats = subprocess.run(['ffmpeg', '-hide_banner', '-nostats', '-i', str(take),
                            '-af', 'loudnorm=print_format=json', '-f', 'null', '-'],
                           capture_output=True, text=True, check=True).stderr
    info = json.loads(stats[stats.rindex('{'):stats.rindex('}') + 1])
    gain = -21 - float(info['input_i'])
    filters = (f'aresample=96000,volume={gain:.3f}dB,'
               'alimiter=limit=0.69:attack=5:release=60:level=0:latency=1,aresample=24000')
    subprocess.run(['ffmpeg', '-v', 'error', '-nostdin', '-y', '-i', str(take),
                    '-af', filters, '-ac', '1', '-ar', '24000', '-c:a', 'aac', '-b:a', '96k',
                    '-movflags', '+faststart', str(destination)], check=True)


def main():
    import mlx.core as mx
    import numpy as np
    import soundfile as sf
    from mlx_audio.tts.utils import load_model

    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--model', type=Path, required=True, help=f'Local {MODEL} checkpoint')
    parser.add_argument('--out', type=Path, required=True)
    parser.add_argument('--seed', type=int)
    parser.add_argument('steps', nargs='*')
    args = parser.parse_args()
    texts = script()
    if not args.model.is_dir() or not set(args.steps) <= texts.keys():
        parser.error('Expected a local model directory and known lesson steps')
    args.out.mkdir(exist_ok=True, parents=True)
    model = load_model(str(args.model.resolve()))
    rejected = []
    with TemporaryDirectory() as temp:
        for key in args.steps or texts:
            seed = args.seed if args.seed is not None else SEEDS.get(key, 42)
            mx.random.seed(seed)
            print('Rendering', key, seed, texts[key], flush=True)
            # Keep a short, explicit break between the formula and the action that follows.
            text = texts[key]
            parts = [text]
            if key in ('mapping.separate', 'distance.scale', 'distance.debrief'):
                parts = re.findall(r'[^。]+。?', text)
            chunks = []
            for i, part in enumerate(parts):
                print('Phrase', part, flush=True)
                take, = model.generate(text=part, voice='dylan', lang_code='chinese',
                                       instruct=DIRECTION, temperature=.64, top_p=.90, max_tokens=480)
                if take.sample_rate != 24000:
                    raise ValueError('Expected 24 kHz speech')
                if i:
                    chunks.append(np.zeros(4800, dtype=np.float32))
                chunks.append(np.asarray(take.audio))
                print('Seconds', len(chunks[-1]) / 24000, flush=True)
            audio = np.concatenate(chunks)
            duration = len(audio) / 24000
            if not 5 < duration < 37:
                rejected.append((key, duration))
                print('Rejected', key, duration, flush=True)
                mx.clear_cache()
                continue
            wav = Path(temp)/'take.wav'
            sf.write(wav, audio, 24000, subtype='FLOAT')
            preview = Path(temp)/'preview.m4a'
            encode(wav, preview)
            master(preview, args.out / (key + '.m4a'))
            print('Complete', key, round(duration, 2), flush=True)
            mx.clear_cache()
    if rejected:
        raise ValueError(f'Record again with another seed: {rejected}')


if __name__ == '__main__':
    main()
