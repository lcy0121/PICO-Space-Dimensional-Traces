#!/usr/bin/env python3
"""Original seeded samples and independent NumPy/LAPACK PCA references (development only).

Run with the already-installed NumPy 2.5.3 environment; no Python ships with the app.
The TSV contains data, population covariance, descending eigenvalues, and a 2D subspace projector.
"""
from pathlib import Path
import argparse
import numpy as np

parser = argparse.ArgumentParser()
parser.add_argument('--out', type=Path, default=Path(__file__).resolve().parents[1] / 'core/src/test/resources/pca-reference.tsv')
args = parser.parse_args()
rng = np.random.Generator(np.random.PCG64(20261110))
rows = [f'# Original samples; NumPy {np.__version__}; seed=20261110; eigh uses LAPACK, not Kotlin Jacobi.',
        '# name|points(x,y,z;...)|covariance(xx,xy,xz,yy,yz,zz)|eigenvalues(descending)|projector(row major)']
fmt = lambda values: ','.join(format(float(v), '.17g') for v in values)
for i in range(36):
    points = rng.integers(-12, 13, size=(13 + i % 7, 3)).astype(float)
    rotation, _ = np.linalg.qr(rng.normal(size=(3, 3)))
    scale = [1.0, 1e-6, 1e6][i % 3]
    points = (points @ rotation) * scale + np.array([2., -1., 3.])
    q = points - points.mean(axis=0)
    cov = q.T @ q / len(points)
    values, vectors = np.linalg.eigh(cov)
    order = np.argsort(values)[::-1]
    values, vectors = values[order], vectors[:, order]
    projector = vectors[:, :2] @ vectors[:, :2].T
    rows.append('|'.join([f'case_{i:02}', ';'.join(fmt(p) for p in points),
        fmt(cov[[0,0,0,1,1,2], [0,1,2,1,2,2]]), fmt(values), fmt(projector.ravel())]))
args.out.write_text('\n'.join(rows)+'\n')
print(f'{len(rows)-2} NumPy {np.__version__} references -> {args.out}')
