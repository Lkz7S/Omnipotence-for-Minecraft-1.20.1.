"""Tira a compressão Draco do kraken.glb e salva a malha crua (posições, normais, UV, triângulos) + as texturas."""
import io
import json
import struct

import DracoPy
import numpy as np
from PIL import Image

d = open("kraken.glb", "rb").read()
off = 12
ch = []
while off < len(d):
    ln, tp = struct.unpack_from("<II", d, off)
    ch.append((off + 8, ln))
    off += 8 + ln
js = json.loads(d[ch[0][0]:ch[0][0] + ch[0][1]])
base = ch[1][0]


def vista(i):
    bv = js["bufferViews"][i]
    o = base + bv.get("byteOffset", 0)
    return d[o:o + bv["byteLength"]]


pr = js["meshes"][0]["primitives"][0]
dr = pr["extensions"]["KHR_draco_mesh_compression"]
m = DracoPy.decode(vista(dr["bufferView"]))
P = np.asarray(m.points, dtype=np.float32).reshape(-1, 3)
F = np.asarray(m.faces, dtype=np.uint32).reshape(-1, 3)
N = np.asarray(m.normals, dtype=np.float32).reshape(-1, 3) if m.normals is not None and len(m.normals) else np.zeros((0, 3), np.float32)
UV = np.asarray(m.tex_coord, dtype=np.float32).reshape(-1, 2) if m.tex_coord is not None and len(m.tex_coord) else np.zeros((0, 2), np.float32)
print("pontos", P.shape, "faces", F.shape, "normais", N.shape, "uv", UV.shape)
print("min", P.min(0), "max", P.max(0))
np.savez_compressed("malha.npz", P=P, F=F, N=N, UV=UV)
for img in js["images"]:
    im = Image.open(io.BytesIO(vista(img["bufferView"])))
    print(img["name"], im.size, im.mode)
    im.convert("RGB").save(img["name"] + ".png")
