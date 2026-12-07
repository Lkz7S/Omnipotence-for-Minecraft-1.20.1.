"""Tira o céu do modelo (mesma regra de antes, agora na malha inteira) e reduz os triângulos sem estragar a textura.

A redução usa o "quadric edge collapse with texture" do MeshLab: ele junta arestas pesando a geometria E as
coordenadas de textura, e mantém as costuras do atlas. Saída: dec_<N>k.npz com P (posições), F (triângulos)
e UVC (UV de cada canto do triângulo).
"""
import os
import re
import sys

import numpy as np
from scipy.sparse import coo_matrix
from scipy.sparse.csgraph import connected_components

d = np.load("malha.npz")
P, F, UV = d["P"], d["F"].astype(np.int64), d["UV"]
print("original: vértices", len(P), "triângulos", len(F))

# solda: a mesma posição vira o mesmo vértice (o glTF duplica vértices nas costuras da textura)
Pu, inv = np.unique(P, axis=0, return_inverse=True)
inv = inv.ravel()
FP, FT = inv[F], F
print("posições únicas", len(Pu))

# o céu (o fundo da imagem que veio junto no modelo)
x, y, z = Pu[:, 0], Pu[:, 1], Pu[:, 2]
ceu = (z < -0.5) | ((x < -0.5) & (z < -0.28) & (y < 0.22))
tc = ceu[FP].sum(1) >= 2
FP, FT = FP[~tc], FT[~tc]
deg = (FP[:, 0] == FP[:, 1]) | (FP[:, 1] == FP[:, 2]) | (FP[:, 0] == FP[:, 2])
FP, FT = FP[~deg], FT[~deg]

# pedaços soltos pequenos (restos do céu)
n = len(Pu)
e = np.concatenate([FP[:, [0, 1]], FP[:, [1, 2]], FP[:, [2, 0]]])
nc, lab = connected_components(coo_matrix((np.ones(len(e)), (e[:, 0], e[:, 1])), shape=(n, n)), directed=False)
tl = lab[FP[:, 0]]
cont = np.bincount(tl, minlength=nc)
ok = cont[tl] >= 0.01 * len(FP)
FP, FT = FP[ok], FT[ok]
print("sem o céu:", len(FP), "triângulos, componentes grandes", int((cont >= 0.01 * len(FP)).sum()))

up, FPn = np.unique(FP, return_inverse=True)
Pn, FPn = Pu[up], FPn.reshape(-1, 3)
ut, FTn = np.unique(FT, return_inverse=True)
UVn, FTn = UV[ut], FTn.reshape(-1, 3)
print("UV v médio (entrada):", float(UVn[FTn][:, :, 1].mean()))

with open("base.mtl", "w") as f:
    f.write("newmtl m\nKd 1 1 1\nmap_Kd albedo.png\n")
with open("base.obj", "w") as f:
    f.write("mtllib base.mtl\nusemtl m\n")
    np.savetxt(f, Pn, fmt="v %.7f %.7f %.7f")
    np.savetxt(f, UVn, fmt="vt %.7f %.7f")
    np.savetxt(f, np.stack([FPn + 1, FTn + 1], 2).reshape(-1, 6), fmt="f %d/%d %d/%d %d/%d")
print("base.obj:", os.path.getsize("base.obj") // 1_000_000, "MB")
if os.environ.get("SO_PREPARAR"):
    sys.exit(0)

import pymeshlab  # noqa: E402


def ler_obj(caminho):
    v, vt, fv, ft = [], [], [], []
    for linha in open(caminho):
        if linha.startswith("v "):
            v.append([float(a) for a in linha.split()[1:4]])
        elif linha.startswith("vt "):
            vt.append([float(a) for a in linha.split()[1:3]])
        elif linha.startswith("f "):
            cs = linha.split()[1:]
            fv.append([int(c.split("/")[0]) - 1 for c in cs])
            ft.append([int(c.split("/")[1]) - 1 for c in cs])
    vt = np.array(vt, np.float32)
    return np.array(v, np.float32), np.array(fv, np.int32), vt[np.array(ft)]


for alvo in [int(a) for a in sys.argv[1:]] or [60000, 90000]:
    ms = pymeshlab.MeshSet()
    ms.load_new_mesh("base.obj")
    m = ms.current_mesh()
    print("carregado:", m.vertex_number(), "vértices", m.face_number(), "triângulos, UV por canto:", m.has_wedge_tex_coord())
    ms.meshing_decimation_quadric_edge_collapse_with_texture(
        targetfacenum=alvo, qualitythr=0.5, extratcoordw=1.0, preserveboundary=True, boundaryweight=1.0,
        optimalplacement=True, preservenormal=True, planarquadric=False)
    m = ms.current_mesh()
    print("reduzido:", m.vertex_number(), "vértices", m.face_number(), "triângulos")
    ms.save_current_mesh("saida.obj", save_wedge_texcoord=True, save_vertex_color=False, save_vertex_normal=False)
    V, Fm, UVC = ler_obj("saida.obj")
    print("UV v médio (saída):", float(UVC[:, :, 1].mean()))
    np.savez_compressed("dec_%dk.npz" % (alvo // 1000), P=V, F=Fm, UVC=UVC)
