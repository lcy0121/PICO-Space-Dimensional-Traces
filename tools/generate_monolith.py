"""Bake the obsidian slab, its surface maps and its socket. Dimensions are in metres."""
import json
from math import cos, exp, radians, sin, sqrt
from pathlib import Path
import random
import struct
import zlib

from generate_instruments import Casting, DARK, GRAPHITE, IRON

OUT = Path(__file__).resolve().parents[1] / "app/src/main/assets/models"
HALF_SIZE = (.441, 1.13, .116)
BEVEL = .014
YAW = radians(-10)


def png(width, height, scanlines):
    def chunk(kind, data):
        checksum = zlib.crc32(kind + data)
        return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", checksum)

    header = struct.pack(">IIBBBBB", width, height, 8, 2, 0, 0, 0)
    return (b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", header)
            + chunk(b"IDAT", zlib.compress(scanlines, 9)) + chunk(b"IEND", b""))


def finish():
    """Oblique station reflections and mineral flow, repeated deterministically on each face."""
    width, height = 256, 512
    noise = random.Random(451)
    albedo, roughness_metallic, reflected_light = maps = [bytearray() for _ in range(3)]
    for row in range(height):
        for scanlines in maps:
            scanlines.append(0)  # PNG filter: None
        for col in range(width):
            u, v = (col + .5) / width, 1 - (row + .5) / height
            beam = v - .82 + .37 * u
            sweep = exp(-(beam / .12) ** 2)
            fillet = exp(-((beam - .065) / .010) ** 2)
            horizon = exp(-((v - .29 - .16 * u) / .035) ** 2)
            flow = sin(20 * u + 5 * sin(6 * v) + 12 * v) + .4 * sin(40 * u - 9 * v)
            grain = noise.uniform(-1.6, 1.6)
            field = 14 + 9*v + 8*(1-u) + 19*sweep + 8*fillet + 4*horizon + 2*flow + grain
            rgb = (field * .94 + 6*sweep, field + 2*sweep, field * 1.12)
            albedo.extend(round(channel) for channel in rgb)
            roughness_metallic.extend((255, round(66 + 18*(1-sweep) + 5*flow + grain), 42))
            reflected_light.extend(round(channel * .82) for channel in rgb)
    return [png(width, height, scanlines) for scanlines in maps]


def rounded_slab():
    """Project six face grids onto a rounded box and preserve the tangent normals at the seams."""
    positions, normals, texcoords, indices = [], [], [], []

    def rotate(vector):
        x, y, z = vector
        return x*cos(YAW) + z*sin(YAW), y, -x*sin(YAW) + z*cos(YAW)

    def samples(axis):
        extent = HALF_SIZE[axis]
        return [-extent, -extent + .32*BEVEL, -extent + .66*BEVEL, -extent + BEVEL,
                extent - BEVEL, extent - .66*BEVEL, extent - .32*BEVEL, extent]

    for axis in range(3):
        across, up = (axis + 1) % 3, (axis + 2) % 3
        columns, rows = samples(across), samples(up)
        for sign in (-1, 1):
            start = len(positions)
            for row in rows:
                for col in columns:
                    point = [0.] * 3
                    point[axis], point[across], point[up] = sign * HALF_SIZE[axis], col, row
                    core = [max(-h + BEVEL, min(h - BEVEL, p)) for h, p in zip(HALF_SIZE, point)]
                    delta = [p - c for p, c in zip(point, core)]
                    length = sqrt(sum(d*d for d in delta))
                    normal = [d / length for d in delta]
                    positions.append(rotate([c + BEVEL*n for c, n in zip(core, normal)]))
                    normals.append(rotate(normal))
                    u_axis = 2 if axis == 0 else 0
                    v_axis = 2 if axis == 1 else 1
                    u = (point[u_axis] / HALF_SIZE[u_axis] + 1) / 2
                    v = (point[v_axis] / HALF_SIZE[v_axis] + 1) / 2
                    texcoords.append((u, 1-v))
            for row in range(len(rows) - 1):
                for col in range(len(columns) - 1):
                    a = start + row * len(columns) + col
                    b = a + len(columns)
                    indices.extend((a, a+1, b+1, a, b+1, b) if sign == 1
                                   else (a, b+1, a+1, a, b, b+1))
    return positions, normals, texcoords, indices


def stone():
    positions, normals, texcoords, indices = rounded_slab()
    buffer = bytearray()
    views, accessors = [], []

    def section(data):
        buffer.extend(bytes(-len(buffer) % 4))
        views.append(dict(buffer=0, byteOffset=len(buffer), byteLength=len(data)))
        buffer.extend(data)
        return len(views) - 1

    def stream(items, fmt, kind, component, **fields):
        view = section(b"".join(struct.pack("<" + fmt, *item) for item in items))
        accessors.append(dict(bufferView=view, count=len(items), type=kind,
                              componentType=component, **fields))
        return len(accessors) - 1

    axes = list(zip(*positions))
    attributes = {
        "POSITION": stream(positions, "fff", "VEC3", 5126, min=list(map(min, axes)), max=list(map(max, axes))),
        "NORMAL": stream(normals, "fff", "VEC3", 5126),
        "TEXCOORD_0": stream(texcoords, "ff", "VEC2", 5126),
    }
    faces = stream([(i,) for i in indices], "H", "SCALAR", 5123)
    images = [dict(bufferView=section(image), mimeType="image/png") for image in finish()]
    buffer.extend(bytes(-len(buffer) % 4))
    material = dict(name="Polished volcanic glass", pbrMetallicRoughness=dict(
        baseColorTexture=dict(index=0), metallicRoughnessTexture=dict(index=1),
        metallicFactor=1, roughnessFactor=1), emissiveTexture=dict(index=2), emissiveFactor=[.75]*3)
    primitive = dict(attributes=attributes, indices=faces, material=0)
    document = dict(asset=dict(version="2.0"), scene=0, scenes=[dict(nodes=[0])], nodes=[dict(mesh=0)],
                    meshes=[dict(primitives=[primitive])], materials=[material],
                    textures=[dict(source=i) for i in range(len(images))], images=images,
                    accessors=accessors, bufferViews=views, buffers=[dict(byteLength=len(buffer))])
    metadata = json.dumps(document, separators=(",", ":")).encode()
    metadata += b" " * (-len(metadata) % 4)
    header = struct.pack("<4sIIII", b"glTF", 2, 28 + len(metadata) + len(buffer), len(metadata), 0x4e4f534a)
    (OUT / "monolith.glb").write_bytes(header + metadata + struct.pack("<II", len(buffer), 0x004e4942) + buffer)


def pedestal():
    # Build up along local Z, then turn the assembled casting into the station's Y-up frame.
    casting = Casting()
    casting.plate(0, 0, 1.13, .62, -.025, .067, GRAPHITE, .115, .018)
    casting.plate(0, 0, 1.09, .58, -.016, .062, (158, 134, 99), .014, .005)
    casting.plate(0, 0, 1.08, .57, .018, .062, IRON, .034, .012)
    casting.plate(0, 0, .99, .48, .031, .049, DARK, .012, .004)
    casting.plate(0, 0, .81, .19, .090, .029, (48, 48, 52), .061, .009)
    casting.points = [(x, z, -y) for x, y, z in casting.points]
    casting.save("plinth")


if __name__ == "__main__":
    stone()
    pedestal()
