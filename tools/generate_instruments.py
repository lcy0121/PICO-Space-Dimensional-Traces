"""Re-export the learning instruments and their nameplates from their editable P10 Blender masters."""
from pathlib import Path
import shutil
import subprocess


if __name__ == "__main__":
    blender = shutil.which("blender") or "/Applications/Blender.app/Contents/MacOS/Blender"
    exporter = Path(__file__).resolve().with_name("export_p10_blender.py")
    subprocess.run([blender, "--background", "--factory-startup", "--python-exit-code", "1",
                    "--python", str(exporter), "--", "optical_chamber", "coordinate_comparator",
                    "legend_optics", "legend_register"],
                   check=True)
