"""Prévia das peles cósmicas em alta (Steve Cósmico e Notch Cósmico): as texturas saem do mesmo código Java do mod
(PeleCosmica), a do Steve a partir da textura do Steve do jogo; depois, o corpo em 3D com a camada de voxels."""
import sys
import numpy as np
from PIL import Image, ImageFilter

def carregar(png, rel):
    t = np.asarray(Image.open(png).convert("RGBA")).astype(np.float64)
    r = np.asarray(Image.open(rel).convert("L")).astype(np.float64)
    return t, r

def rot(e, a):
    c, s = np.cos(a), np.sin(a)
    return {"x": np.array([[1, 0, 0], [0, c, -s], [0, s, c]]), "y": np.array([[c, 0, s], [0, 1, 0], [-s, 0, c]]), "z": np.array([[c, -s, 0], [s, c, 0], [0, 0, 1]])}[e]

def faces(u, v, x, y, z, w, h, d):
    x0, y0, z0, x1, y1, z1 = x, y, z, x + w, y + h, z + d
    P = lambda *p: np.array(p, float)
    v43, v20, v21, v22 = P(x0, y0, z0), P(x1, y0, z0), P(x1, y1, z0), P(x0, y1, z0)
    v23, v24, v25, v26 = P(x0, y0, z1), P(x1, y0, z1), P(x1, y1, z1), P(x0, y1, z1)
    u27, u28, u29, u30, u31, u32 = u, u + d, u + d + w, u + d + w + w, u + d + w + d, u + d + w + d + w
    v33, v34, v35 = v, v + d, v + d + h
    return [([v24, v23, v43, v20], u28, v33, u29, v34, (0, -1, 0)), ([v21, v22, v26, v25], u29, v34, u30, v33, (0, 1, 0)),
            ([v43, v23, v26, v22], u27, v34, u28, v35, (-1, 0, 0)), ([v20, v43, v22, v21], u28, v34, u29, v35, (0, 0, -1)),
            ([v24, v20, v21, v25], u29, v34, u31, v35, (1, 0, 0)), ([v23, v24, v25, v26], u31, v34, u32, v35, (0, 0, 1))]

def bil(A, B, C, D, a, b): return A * (1 - a) * (1 - b) + B * a * (1 - b) + C * (1 - a) * b + D * a * b

def quads(box, rel=None):
    out = []
    for vs, u1, v1, u2, v2, n in faces(*box):
        n = np.array(n, float); A, B, C, D = vs[1], vs[0], vs[2], vs[3]
        if rel is None:
            out.append(([A, B, D, C], [(u1, v1), (u2, v1), (u2, v2), (u1, v2)], n, 0)); continue
        nu, nv = int(round(abs(u2 - u1))), int(round(abs(v2 - v1)))
        for j in range(nv):
            for i in range(nu):
                uc, vc = u1 + (i + 0.5) / nu * (u2 - u1), v1 + (j + 0.5) / nv * (v2 - v1)
                r = rel[min(63, int(vc)), min(63, int(uc))]; dd = 0.22 + 0.95 * r / 255
                a0, a1, b0, b1 = i / nu, (i + 1) / nu, j / nv, (j + 1) / nv
                p = [bil(A, B, C, D, a, b) for a, b in ((a0, b0), (a1, b0), (a1, b1), (a0, b1))]
                uv = [(u1 + a * (u2 - u1), v1 + b * (v2 - v1)) for a, b in ((a0, b0), (a1, b0), (a1, b1), (a0, b1))]
                out.append(([q + n * (0.02 + dd) for q in p], uv, n, r))
                for s, e in ((0, 1), (1, 2), (2, 3), (3, 0)):
                    meio = (p[s] + p[e]) / 2 - bil(A, B, C, D, (a0 + a1) / 2, (b0 + b1) / 2)
                    out.append(([p[s] + n * 0.02, p[e] + n * 0.02, p[e] + n * (0.02 + dd), p[s] + n * (0.02 + dd)], [uv[s], uv[e], uv[e], uv[s]], meio / (np.linalg.norm(meio) + 1e-9), r * 0.5))
    return out

def render(pecas, textura, W, H, yaw, pitch, escala, centro_y, brilho_min=999):
    TH, TW = textura.shape[:2]
    img = np.zeros((H, W, 3)); zb = np.full((H, W), np.inf); glow = np.zeros((H, W, 3))
    V = rot("x", np.radians(pitch)) @ rot("y", np.radians(yaw)); luz = np.array([0.35, 0.8, 0.5]); luz /= np.linalg.norm(luz)
    for qs, piv, (rx, ry, rz) in pecas:
        R = rot("z", rz) @ rot("y", ry) @ rot("x", rx)
        for q4, uvs, n, r in qs:
            P = np.array([R @ q + piv for q in q4]) * np.array([1, -1, -1]); N = (R @ n) * np.array([1, -1, -1])
            Q = P @ V.T; sx = W / 2 + Q[:, 0] * escala; sy = H / 2 - (Q[:, 1] - centro_y) * escala; sz = -Q[:, 2]
            sombra = 0.55 + 0.45 * max(0.0, N @ luz)
            for t in ((0, 1, 2), (0, 2, 3)):
                t = list(t); xs, ys, zs = sx[t], sy[t], sz[t]; uv = np.array([uvs[k] for k in t])
                area = (xs[1] - xs[0]) * (ys[2] - ys[0]) - (xs[2] - xs[0]) * (ys[1] - ys[0])
                if abs(area) < 1e-9: continue
                x0, x1 = int(max(0, xs.min())), int(min(W - 1, xs.max() + 1)); y0, y1 = int(max(0, ys.min())), int(min(H - 1, ys.max() + 1))
                if x1 < x0 or y1 < y0: continue
                gx, gy = np.meshgrid(np.arange(x0, x1 + 1) + 0.5, np.arange(y0, y1 + 1) + 0.5)
                w0 = ((xs[1] - gx) * (ys[2] - gy) - (xs[2] - gx) * (ys[1] - gy)) / area; w1 = ((xs[2] - gx) * (ys[0] - gy) - (xs[0] - gx) * (ys[2] - gy)) / area; w2 = 1 - w0 - w1
                m = (w0 >= -1e-6) & (w1 >= -1e-6) & (w2 >= -1e-6)
                z = w0 * zs[0] + w1 * zs[1] + w2 * zs[2]; sub = zb[y0:y1 + 1, x0:x1 + 1]; m &= z < sub
                if not m.any(): continue
                u = (w0 * uv[0, 0] + w1 * uv[1, 0] + w2 * uv[2, 0]) / 64 * TW; v = (w0 * uv[0, 1] + w1 * uv[1, 1] + w2 * uv[2, 1]) / (TH if TH == 32 else 64) * TH
                if TH == 32: v = (w0 * uv[0, 1] + w1 * uv[1, 1] + w2 * uv[2, 1])
                tx = np.clip(u.astype(int), 0, TW - 1); ty = np.clip(v.astype(int), 0, TH - 1)
                m &= textura[ty, tx, 3] > 10
                if not m.any(): continue
                cor = textura[ty, tx, :3]; sub[m] = z[m]; img[y0:y1 + 1, x0:x1 + 1][m] = (cor * sombra)[m]
                if r >= brilho_min: glow[y0:y1 + 1, x0:x1 + 1][m] = (cor * 0.7)[m]
    fundo = np.zeros((H, W, 3)) + np.array([6, 4, 16]); rng = np.random.default_rng(3)
    for _ in range(int(W * H / 1500)):
        fundo[rng.integers(0, H), rng.integers(0, W)] = rng.integers(120, 255)
    halo = np.asarray(Image.fromarray(np.clip(glow * 1.5, 0, 255).astype(np.uint8)).filter(ImageFilter.GaussianBlur(7))).astype(float)
    return np.clip(np.where((zb < np.inf)[..., None], img + glow * 0.4, fundo) + halo * 0.8, 0, 255).astype(np.uint8)


def corpo(rel):
    return [(quads((0, 0, -4, -8, -4, 8, 8, 8), rel), (0, 0, 0), (0.1, 0.2, 0)), (quads((16, 16, -4, 0, -2, 8, 12, 4), rel), (0, 0, 0), (0, 0, 0)),
            (quads((40, 16, -3, -2, -2, 4, 12, 4), rel), (-5, 2, 0), (-0.5, 0, 0.35)), (quads((32, 48, -1, -2, -2, 4, 12, 4), rel), (5, 2, 0), (-0.5, 0, -0.35)),
            (quads((0, 16, -2, 0, -2, 4, 12, 4), rel), (-1.9, 12, 0), (0.15, 0, 0.05)), (quads((16, 48, -2, 0, -2, 4, 12, 4), rel), (1.9, 12, 0), (-0.1, 0, -0.05))]

linhas = []
for nome, limiar in (("steve", 205), ("notch", 150)):
    tex, rel = carregar(f"{nome}_cosmico_hd.png", f"{nome}_rel.png")
    c = corpo(rel)
    a = render(c, tex, 520, 720, -28, 6, 16.0, -6, limiar); b = render(c, tex, 520, 720, 160, 6, 16.0, -6, limiar)
    plano = np.asarray(Image.open(f"{nome}_cosmico_hd.png").convert("RGBA").resize((720, 720), Image.LANCZOS)).astype(np.float64)
    fundo = np.zeros((720, 720, 3)) + 18
    al = plano[..., 3:4] / 255.0
    plano = (plano[..., :3] * al + fundo * (1 - al)).astype(np.uint8)
    linhas.append(np.concatenate([a, b, plano], 1))
Image.fromarray(np.concatenate(linhas, 0)).save("peles_previa.png")
print("ok")
