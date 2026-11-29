"""Author the three A00-T08 cues with Earshot 7a7f7c5 and FFmpeg (development only)."""
from pathlib import Path
import subprocess
import tempfile

OUTPUT = Path(__file__).resolve().parents[1] / "app/src/main/assets/audio"
CUES = (
    ("signal", "tick/key", -25, []),
    ("signal_confirm", "success/rise", -22, ["--voice", "soft_pluck", "--dur", "0.38"]),
    ("signal_review", "error/knock", -24, []),
)


def main():
    with tempfile.TemporaryDirectory() as tmp:
        for name, design, loudness, options in CUES:
            wave = Path(tmp) / (name + ".wav")
            subprocess.run(["earshot", "make", "--sound", design, "--seed", "7", "--mono",
                            "--lufs", str(loudness), *options, "-o", str(wave)], check=True)
            subprocess.run(["ffmpeg", "-nostdin", "-v", "error", "-y", "-i", str(wave),
                            "-ar", "24000", "-ac", "1", "-c:a", "aac", "-b:a", "48k",
                            str(OUTPUT / (name + ".m4a"))], check=True)


if __name__ == "__main__":
    main()
