"""Validate the shipped loop, including the AAC decoder boundary, without rendering it."""
from array import array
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
        self.assertEqual({p.name for p in AUDIO.iterdir()},
                         {'station.m4a', 'signal.m4a', 'signal_confirm.m4a', 'signal_review.m4a'})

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
