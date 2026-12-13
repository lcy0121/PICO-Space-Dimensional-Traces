"""Validate the shipped narration and loop without loading any speech model."""
from array import array
import hashlib
from generate_narration import script
import json
import math
from pathlib import Path
import shutil
import subprocess
import sys
import unittest

AUDIO = Path(__file__).resolve().parents[1] / 'app/src/main/assets/audio'


class ScoreTest(unittest.TestCase):
    def test_exact_offline_mix(self):
        voices = script()
        self.assertEqual(len(voices), 23)
        self.assertEqual({p.name for p in AUDIO.iterdir()},
                         {'station.m4a', 'signal.m4a', 'signal_confirm.m4a', 'signal_review.m4a'} |
                         {key + '.m4a' for key in voices})

    def test_every_recording_matches_the_reviewed_script(self):
        records = json.loads(Path(__file__).with_name('narration_manifest.json').read_text())
        self.assertEqual(set(records), set(script()))
        for key, text in script().items():
            with self.subTest(step=key):
                self.assertNotRegex(text, r'[0-9²−≥=×]')
                self.assertEqual(records[key]['script'], hashlib.sha256(text.encode()).hexdigest())
                self.assertEqual(records[key]['audio'], hashlib.sha256((AUDIO/(key+'.m4a')).read_bytes()).hexdigest())

    @unittest.skipUnless(shutil.which('ffmpeg') and shutil.which('ffprobe'), 'needs FFmpeg')
    def test_each_lesson_recording_is_decodable_mono_with_headroom(self):
        for key in script():
            with self.subTest(step=key):
                path = AUDIO / (key + '.m4a')
                stream, = json.loads(subprocess.check_output(
                    ['ffprobe', '-v', 'error', '-show_streams', '-of', 'json', path]))['streams']
                self.assertEqual(('aac', '24000', 1),
                                 (stream['codec_name'], stream['sample_rate'], stream['channels']))
                data = array('h', subprocess.check_output(
                    ['ffmpeg', '-v', 'error', '-xerror', '-i', path, '-f', 's16le', '-']))
                if sys.byteorder != 'little':
                    data.byteswap()
                self.assertTrue(5 < len(data) / 24000 < 40)
                self.assertTrue(4096 < max(max(data), -min(data)) < 32767)
                analysis = subprocess.run(
                    ['ffmpeg', '-hide_banner', '-nostats', '-i', path, '-af',
                     'loudnorm=print_format=json', '-f', 'null', '-'],
                    check=True, capture_output=True, text=True).stderr
                stats = json.loads(analysis[analysis.rindex('{'):analysis.rindex('}') + 1])
                self.assertAlmostEqual(-21, float(stats['input_i']), delta=1)
                self.assertLess(float(stats['input_tp']), -1.5)

    @unittest.skipUnless(shutil.which('ffmpeg') and shutil.which('ffprobe'), 'needs FFmpeg')
    def test_stereo_loop_has_no_padding_click_or_large_swell(self):
        path = AUDIO / 'station.m4a'
        meta = json.loads(subprocess.check_output(
            ['ffprobe', '-v', 'error', '-show_streams', '-of', 'json', path]))
        stream, = meta['streams']
        self.assertEqual(('aac', '48000', 2),
                         (stream['codec_name'], stream['sample_rate'], stream['channels']))
        samples = array('h', subprocess.check_output(
            ['ffmpeg', '-v', 'error', '-i', path, '-f', 's16le', '-']))
        if sys.byteorder != 'little':
            samples.byteswap()
        rate = 48000
        self.assertEqual(len(samples), rate * 64 * 2)
        self.assertLess(max(max(samples), -min(samples)), 16384)
        self.assertNotEqual(samples[::2], samples[1::2])
        for channel in range(2):
            self.assertLess(abs(samples[channel] - samples[channel-2]), 160)
        rms = []
        for start in range(0, len(samples), rate * 2):
            window = samples[start:start + rate * 2]
            rms.append(math.sqrt(sum(x*x for x in window) / len(window)))
        self.assertGreater(min(rms), 1000)
        self.assertLess(20 * math.log10(max(rms) / min(rms)), 5.)
