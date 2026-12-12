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


class MaterialBindingTest(unittest.TestCase):
    def test_texture_coordinates_have_matching_uv_sets(self):
        # Blender can emit texCoord=-1 if the joined active mesh lacks
        # a render UV layer. Spatial SDK then rejects the entire GLB.
        for asset in MODELS.glob('*.glb'):
            with self.subTest(model=asset.stem):
                scene, _ = load(asset.stem)
                for mesh in scene['meshes']:
                    for primitive in mesh['primitives']:
                        if 'material' not in primitive:
                            continue
                        material = scene['materials'][primitive['material']]
                        attributes = primitive['attributes']
                        count = scene['accessors'][attributes['POSITION']]['count']
                        for layer in (material, material.get('pbrMetallicRoughness', {})):
                            for key, slot in layer.items():
                                if not key.endswith('Texture'):
                                    continue
                                coord = slot.get('texCoord', 0)
                                self.assertIs(type(coord), int)
                                self.assertGreaterEqual(coord, 0, material['name'])
                                self.assertIn(f'TEXCOORD_{coord}', attributes)
                                uv = scene['accessors'][attributes[f'TEXCOORD_{coord}']]
                                self.assertEqual(('VEC2', count), (uv['type'], uv['count']))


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


class ChartInstrumentTest(unittest.TestCase):
    def test_parts_fit_their_sightlines_and_leave_the_plot_exposed(self):
        # Same enclosing volumes as LessonStageLayoutTest and the existing hub markers.
        limits = {
            'optical_chamber': ((-1.49, -1.405, -.23), (1.49, 1.405, .028)),
            'legend_optics': ((-.615, -.133, -.055), (.585, .133, -.005)),
            'legend_register': ((-.79, -.123, -.055), (.79, .123, -.005)),
            'coordinate_comparator': ((-.980, -.94, -.17), (.980, .94, .022)),
            **{name: ((-.102, 0, -.102), (.102, .26, .102)) for name in
               ('marker_projection', 'marker_mapping', 'marker_distance')},
        }
        for name, (lower, upper) in limits.items():
            with self.subTest(name=name):
                gltf, binary = load(name)
                node, = gltf['nodes']
                self.assertFalse({'matrix', 'translation', 'scale', 'rotation'} & node.keys())
                self.assertTrue(all('bufferView' in image for image in gltf['images']))
                for primitive in gltf['meshes'][node['mesh']]['primitives']:
                    acc = gltf['accessors'][primitive['attributes']['POSITION']]
                    self.assertTrue(all(lo <= a <= b <= hi for lo, a, b, hi in
                                        zip(lower, acc['min'], acc['max'], upper)))
                    if name != 'coordinate_comparator':
                        continue
                    view = gltf['bufferViews'][acc['bufferView']]
                    offset = view.get('byteOffset', 0) + acc.get('byteOffset', 0)
                    stride = view.get('byteStride', 12)
                    points = [struct.unpack_from('<3f', binary, offset + i*stride)
                              for i in range(acc['count'])]
                    ix = gltf['accessors'][primitive['indices']]
                    index_view = gltf['bufferViews'][ix['bufferView']]
                    start = index_view.get('byteOffset', 0) + ix.get('byteOffset', 0)
                    self.assertEqual(5123, ix['componentType'])
                    for i in range(0, ix['count'], 3):
                        tri = struct.unpack_from('<3H', binary, start + 2*i)
                        xs, ys, zs = zip(*(points[j] for j in tri))
                        if min(xs) < .78 and max(xs) > -.78 and min(ys) < .78 and max(ys) > -.78:
                            self.assertLess(max(zs), -.002, 'Housing crosses the live data grid')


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
