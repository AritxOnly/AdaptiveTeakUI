import unittest
from generate_lucide_catalog import generate, inventories, paths, properties


class LucideCatalogTest(unittest.TestCase):
    def test_exports_match_locked_packages_and_committed_sources(self):
        sources = dict(properties())
        shapes = set()
        for _, data in inventories():
            shapes.update(data['icons'])
        self.assertEqual(len(shapes), 5384)
        self.assertEqual(sum(expr.startswith('vector(') for expr in sources.values()), len(shapes))
        generate(check=True)

    def test_ellipse_and_duotone_references(self):
        self.assertEqual(paths('<ellipse cx="12" cy="12" rx="5" ry="3"/>'),
                         ['Fill M7.0,12.0 a5.0,3.0 0 1,0 10.0,0 a5.0,3.0 0 1,0 -10.0,0 Z'])
        for family, data in inventories():
            if family == 'lucide-extended':
                layers = paths(data['icons']['file-music-duotone']['body'])
                self.assertEqual(len(layers), 7)
                self.assertTrue(layers[2].startswith('Duotone '))
                self.assertEqual(layers[4], layers[5])
