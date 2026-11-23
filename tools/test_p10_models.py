"""Check the layout and loader constraints on the actual shipped instrument and environment."""
import json
from pathlib import Path
import struct
import unittest

MODELS = Path(__file__).resolve().parents[1] / 'app/src/main/assets/models'


def load(name):
    data = (MODELS / (name + '.glb')).read_bytes()
    meta_length = struct.unpack_from('<I', data, 12)[0]
    return json.loads(data[20:20 + meta_length]), memoryview(data)[28 + meta_length:]


class EnvironmentTest(unittest.TestCase):
    def test_offline_textures_and_local_indices(self):
        gltf, binary = load('observatory')
        self.assertTrue(gltf['images'])
        for image in gltf['images']:
            self.assertNotIn('uri', image)
            view = gltf['bufferViews'][image['bufferView']]
            start = view.get('byteOffset', 0)
            self.assertLessEqual(start + view['byteLength'], len(binary))
            header = bytes(binary[start:start + 8])
            self.assertTrue(header.startswith((b'\x89PNG', b'\xff\xd8\xff')))
        for mesh in gltf['meshes']:
            for primitive in mesh['primitives']:
                index = gltf['accessors'][primitive['indices']]
                position = gltf['accessors'][primitive['attributes']['POSITION']]
                self.assertEqual(5123, index['componentType'], mesh['name'])
                view = gltf['bufferViews'][index['bufferView']]
                start = view.get('byteOffset', 0) + index.get('byteOffset', 0)
                indices = struct.iter_unpack('<H', binary[start:start + 2 * index['count']])
                self.assertLess(max(value for value, in indices), position['count'], mesh['name'])


class ConsoleFitTest(unittest.TestCase):
    def test_export_fits_housing_and_keeps_screen_clear(self):
        gltf, binary = load('console_chassis')
        node, = gltf['nodes']
        self.assertFalse({'matrix', 'translation', 'scale', 'rotation'} & node.keys())
        primitive, = gltf['meshes'][node['mesh']]['primitives']

        def read(accessor_id, fmt, component_type):
            accessor = gltf['accessors'][accessor_id]
            self.assertEqual(accessor['componentType'], component_type)
            view = gltf['bufferViews'][accessor['bufferView']]
            start = view.get('byteOffset', 0) + accessor.get('byteOffset', 0)
            stride = view.get('byteStride', struct.calcsize(fmt))
            return [struct.unpack_from(fmt, binary, start + i * stride)
                    for i in range(accessor['count'])]

        positions = read(primitive['attributes']['POSITION'], '<3f', 5126)
        indices = [entry[0] for entry in read(primitive['indices'], '<H', 5123)]
        # LessonStageLayoutTest exercises this box from nine eye positions.
        for x, y, z in positions:
            self.assertTrue(-.760 <= x <= .970 and -.650 <= y <= .650 and -.210 <= z <= .060)
        # The main attachment lies at z=0. Even a large triangle with all corners
        # outside the display can occlude buttons, so inspect the triangle's entire box.
        for n in range(0, len(indices), 3):
            xs, ys, zs = zip(*(positions[i] for i in indices[n:n + 3]))
            if max(xs) >= -.68 and min(xs) <= .68 and max(ys) >= -.55 and min(ys) <= .55:
                self.assertLess(max(zs), 0, f'Triangle {n // 3} crosses the display')
