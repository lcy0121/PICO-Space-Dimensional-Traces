"""Render the original 64-second score 静轨. Development only: NumPy and FFmpeg (AAC)."""
import math
from pathlib import Path
import subprocess
from tempfile import TemporaryDirectory

import numpy as np

TRACK = Path(__file__).resolve().parents[1] / "app/src/main/assets/audio/station.m4a"
RATE = 48000
SECONDS = 64
TAU = math.tau


def score():
    # Phase, drift, envelopes and reverb all wrap on the same sample clock.
    time = np.arange(RATE * SECONDS) / RATE
    phase = TAU * time / SECONDS
    mix = np.zeros((len(time), 2))

    def tone(note, level, pan, shift, envelope=1., drift=0.):
        hz = 440 * 2 ** ((note - 69) / 12)
        angle = phase * (round(hz * SECONDS) + shift) + note * 2.39
        angle += drift * np.sin(phase * 3 + note)
        # Warm fundamental with very little energy in the speech range.
        voice = np.sin(angle) + .105 * np.sin(2 * angle + .6) + .037 * np.sin(3 * angle)
        for channel, side in enumerate((-1, 1)):
            mix[:, channel] += voice * (level * math.sqrt(1 + side * pan)) * envelope

    # Open D/A pedal, a slow shimmer above it. Keep bass centred even in headphones.
    for note, gain in [(38, .47), (45, .33), (50, .23), (57, .16), (64, .085)]:
        swell = 1 + .085 * np.sin(phase * 2 + note)
        tone(note, gain, 0., 0, swell, .35)
        if note >= 50:
            tone(note, gain * .23, -.53, -5, swell, .72)
            tone(note, gain * .23, .53, 7, swell, .57)

    # Suspensions drift over the pedal. Adjacent raised cosines sum to unity.
    for bar, chord in enumerate([(53, 60, 64), (55, 60, 62), (53, 57, 60), (52, 55, 62)]):
        distance = (time - 16 * bar + 32) % SECONDS - 32
        arc = np.cos(np.clip(distance / 16, -1, 1) * math.pi / 2) ** 2
        for i, note in enumerate(chord):
            tone(note, .16 - .025 * i, (i - 1) * .34, i - 1, arc, .75)

    # A four-note call and a displaced answer. The last overtone continues through t=0.
    for start, note, pan in [(3, 69, -.2), (10, 76, .21), (15.5, 74, .25), (23, 67, -.25),
                             (34, 69, -.13), (41.5, 72, .25), (48, 64, -.2), (58, 62, .05)]:
        age = (time - start) % SECONDS
        bell = (1 - np.exp(-age * 1.45)) ** 2 * np.exp(-age / 4.2)
        tone(note, .205, pan, 0, bell, .35)
        tone(note + 12, .042, -pan, 4, bell ** 1.25, .9)
    # Soft crossed reflections, no attacks at the loop point.
    dry = mix.copy()
    for delay, gain in [(.163, .125), (.381, .085), (.73, .067), (1.125, .042), (2.41, .023)]:
        mix += gain * np.roll(dry[:, ::-1], round(delay * RATE), axis=0)
    return (mix * (.068 / np.sqrt(np.mean(mix ** 2)))).astype('<f4')


def render(destination):
    pcm = score()
    # An AAC decoder starting cold has no previous half-window. Place the
    # cut at a quiet zero crossing for both channels and both window offsets.
    cost = np.max(np.abs(pcm), axis=1)
    cut = np.argmin(cost + np.roll(cost, 1024))
    pcm = np.roll(pcm, -cut, axis=0)
    # Encode extra complete frames from both ends for AAC's overlapping windows,
    # then copy just the interior packets. No encoder priming or padded silent tail.
    pad = 48 * 1024
    padded = np.concatenate((pcm[-pad:], pcm, pcm[:pad]))
    ffmpeg = ['ffmpeg', '-v', 'error', '-y']
    with TemporaryDirectory() as tmp:
        padded_file = Path(tmp) / 'padded.m4a'
        subprocess.run(ffmpeg + ['-f', 'f32le', '-ar', str(RATE), '-ac', '2', '-i', 'pipe:0',
                       '-c:a', 'aac', '-b:a', '160k', padded_file], input=padded.tobytes(), check=True)
        subprocess.run(ffmpeg + ['-i', padded_file, '-ss', str(pad / RATE), '-t', str(SECONDS),
                       '-c:a', 'copy', '-movflags', '+faststart', destination], check=True)


if __name__ == '__main__':
    render(TRACK)
