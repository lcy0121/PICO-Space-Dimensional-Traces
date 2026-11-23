"""Export edited P10 Blender masters. Run with Blender --background --python this_file."""
from pathlib import Path
from tempfile import TemporaryDirectory

import bpy
from mathutils import Matrix

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "art/p10"
MODELS = ROOT / "app/src/main/assets/models"
ASSETS = ("console_chassis", "monolith", "plinth", "observatory")


def export(name, destination):
    bpy.ops.wm.open_mainfile(filepath=str(SOURCE / f"{name}.blend"))
    # Keep smaller props in one draw. The environment retains its independent index spaces.
    parts = [obj for obj in bpy.context.scene.objects
             if obj.type in {'MESH', 'CURVE', 'FONT', 'SURFACE'} and not obj.hide_render]
    if not parts:
        raise ValueError(f"{name} has no renderable geometry")
    bpy.ops.object.select_all(action='DESELECT')
    for obj in parts:
        obj.select_set(True)
    bpy.context.view_layer.objects.active = parts[0]
    bpy.ops.object.convert(target='MESH')  # Apply each part's modifiers before joining.
    if name != "observatory":
        if len(parts) > 1:
            bpy.ops.object.join()
        mesh = bpy.context.view_layer.objects.active
        mesh.data.transform(mesh.matrix_world)
        mesh.matrix_world = Matrix.Identity(4)
        mesh.name = name
    result = bpy.ops.export_scene.gltf(
        filepath=str(destination / f"{name}.glb"), export_format='GLB', use_selection=True,
        export_yup=True, export_animations=False, export_cameras=False, export_lights=False,
        export_extras=False,
    )
    if 'FINISHED' not in result:
        raise RuntimeError(f"Blender cancelled the export of {name}")


if __name__ == "__main__":
    with TemporaryDirectory(prefix=".p10-export-", dir=ROOT) as scratch:
        staging = Path(scratch)
        for asset in ASSETS:
            export(asset, staging)
        for asset in ASSETS:
            filename = f"{asset}.glb"
            (staging / filename).replace(MODELS / filename)
