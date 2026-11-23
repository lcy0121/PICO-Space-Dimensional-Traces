"""Write the unlit vertex-colour meshes for the optical chamber and comparator."""
import json
import struct


def write_glb(output, vertices, indices, colors):
    buf = bytearray()
    views = []
    access = []

    def align():
        buf.extend(bytes(-len(buf) % 4))

    def stream(values, fmt, kind, component, **fields):
        align()
        offset = len(buf)
        for value in values:
            buf.extend(struct.pack("<" + fmt, *value))
        views.append(dict(buffer=0, byteOffset=offset, byteLength=len(buf) - offset))
        access.append(dict(bufferView=len(views) - 1, componentType=component,
                           count=len(values), type=kind, **fields))

    # Each primitive owns its colour stream and local 16-bit indices on PICO OS 6.2.
    primitives = []
    total_vertices = 0
    for start in range(0, len(indices), 60000):
        local = {}
        faces = []
        for raw in indices[start:start + 60000]:
            item = (vertices[raw], colors[raw])
            faces.append((local.setdefault(item, len(local)),))
        pts, shades = zip(*local)
        total_vertices += len(pts)
        axes = list(zip(*pts))
        attributes = {"POSITION": len(access), "COLOR_0": len(access) + 1}
        stream(pts, "fff", "VEC3", 5126, min=list(map(min, axes)), max=list(map(max, axes)))
        stream([tuple(v / 65535 for v in rgba) for rgba in shades], "ffff", "VEC4", 5126)
        primitives.append(dict(attributes=attributes, indices=len(access), material=0))
        stream(faces, "H", "SCALAR", 5123)
    align()
    materials = [dict(doubleSided=True, extensions=dict(KHR_materials_unlit={}))]
    doc = dict(asset=dict(version="2.0"), scene=0, scenes=[dict(nodes=[0])], nodes=[dict(mesh=0)],
               meshes=[dict(primitives=primitives)], materials=materials,
               extensionsUsed=["KHR_materials_unlit"], buffers=[dict(byteLength=len(buf))],
               bufferViews=views, accessors=access)
    metadata = json.dumps(doc, separators=(",", ":")).encode()
    metadata += b" " * (-len(metadata) % 4)
    size = 28 + len(metadata) + len(buf)
    header = struct.pack("<4sIIII", b"glTF", 2, size, len(metadata), 0x4e4f534a)
    output.write_bytes(header + metadata + struct.pack("<II", len(buf), 0x004e4942) + buf)
    print(f"{total_vertices} vertices, {len(indices)//3} triangles, {size} bytes")
