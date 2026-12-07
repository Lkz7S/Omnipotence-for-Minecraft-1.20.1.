"""Prévia do Warden Cósmico: pega as texturas do Warden no jar do jogo, faz a pele cósmica (o mesmo jeito do mod,
TexturasWarden) e desenha o modelo do Warden em 48x, visto de perto do chão, com um jogador para dar a escala."""
import io
import sys
import zipfile

import numpy as np
from PIL import Image, ImageFilter

jar = zipfile.ZipFile(sys.argv[1])
def tex(n):
    return np.asarray(Image.open(io.BytesIO(jar.read("assets/minecraft/textures/entity/warden/" + n))).convert("RGBA")).astype(np.float64)

M64 = (1 << 64) - 1
def sorte(x, y, j):
    h = ((x * 73856093) ^ (y * 19349663) ^ (j * 83492791)) & M64
    h = ((h ^ (h >> 13)) * 0x5bd1e995) & M64
    v = (h ^ (h >> 15)) & M64
    if v >= 1 << 63: v -= 1 << 64
    return v % 1000

def gradiente(l):
    p = [(0.0, 4, 6, 20), (0.25, 14, 16, 58), (0.5, 38, 36, 118), (0.72, 58, 118, 205), (1.0, 150, 225, 255)]
    for i in range(len(p) - 1):
        if l <= p[i + 1][0]:
            t = (l - p[i][0]) / (p[i + 1][0] - p[i][0])
            return np.array([p[i][k] + (p[i + 1][k] - p[i][k]) * t for k in (1, 2, 3)])
    return np.array([150, 225, 255.0])

def cosmica(img, jeito):
    out = img.copy()
    H, W = img.shape[:2]
    for y in range(H):
        for x in range(W):
            r, g, b, a = img[y, x]
            if a == 0: continue
            l = (0.3 * r + 0.59 * g + 0.11 * b) / 255
            neb = 0.5 + 0.5 * np.sin(x * 0.21 + y * 0.13) * np.cos(x * 0.07 - y * 0.17)
            s = sorte(x, y, jeito)
            if jeito == 0:
                c = gradiente(l)
                c = c + (np.array([150, 45, 200]) - c) * neb * 0.35 * (1 - l)
                if l < 0.6 and s < 28: c = np.array([230, 235, 255.0])
                elif l < 0.6 and s < 36: c = np.array([200, 150, 255.0])
            elif jeito == 2:
                k = max(l, 0.6); c = np.array([255 * k, 190 * k, 255 * k])
            else:
                k = 0.55 + 0.45 * l
                c = (np.array([90, 240, 255.0]) + (np.array([205, 140, 255.0]) - np.array([90, 240, 255.0])) * neb) * k
            out[y, x, :3] = np.clip(c, 0, 255)
    return out

base = cosmica(tex("warden.png"), 0)
for nome, j, k in (("warden_bioluminescent_layer.png", 1, 0.9), ("warden_heart.png", 2, 1.0), ("warden_pulsating_spots_1.png", 3, 0.8)):
    t = cosmica(tex(nome), j)
    al = t[:, :, 3:4] / 255 * k
    base[:, :, :3] = base[:, :, :3] * (1 - al) + t[:, :, :3] * al
brilho = np.zeros_like(base[:, :, :3])
for nome, j in (("warden_bioluminescent_layer.png", 1), ("warden_heart.png", 2)):
    t = cosmica(tex(nome), j); brilho += t[:, :, :3] * (t[:, :, 3:4] / 255)
TEX = base

def rot(e, a):
    c, s = np.cos(a), np.sin(a)
    return {"x": np.array([[1, 0, 0], [0, c, -s], [0, s, c]]), "y": np.array([[c, 0, s], [0, 1, 0], [-s, 0, c]]), "z": np.array([[c, -s, 0], [s, c, 0], [0, 0, 1]])}[e]

def cubo(u, v, x, y, z, w, h, d, espelho=False):
    x0, y0, z0, x1, y1, z1 = x, y, z, x + w, y + h, z + d
    if espelho: x0, x1 = x1, x0
    P = lambda *p: np.array(p, float)
    v43, v20, v21, v22 = P(x0, y0, z0), P(x1, y0, z0), P(x1, y1, z0), P(x0, y1, z0)
    v23, v24, v25, v26 = P(x0, y0, z1), P(x1, y0, z1), P(x1, y1, z1), P(x0, y1, z1)
    u27, u28, u29, u30, u31, u32 = u, u + d, u + d + w, u + d + w + w, u + d + w + d, u + d + w + d + w
    v33, v34, v35 = v, v + d, v + d + h
    F = [([v24, v23, v43, v20], u28, v33, u29, v34), ([v21, v22, v26, v25], u29, v34, u30, v33), ([v43, v23, v26, v22], u27, v34, u28, v35),
         ([v20, v43, v22, v21], u28, v34, u29, v35), ([v24, v20, v21, v25], u29, v34, u31, v35), ([v23, v24, v25, v26], u31, v34, u32, v35)]
    out = []
    for vs, u1, va, u2, vb in F:
        out.append((np.array(vs), np.array([(u2, va), (u1, va), (u1, vb), (u2, vb)], float)))
    return out

# (nome, pai, pivô, rotação, cubos)
pecas = {
    "bone": (None, (0, 24, 0), (0, 0, 0), []),
    "body": ("bone", (0, -21, 0), (0.08, 0, 0), cubo(0, 0, -9, -13, -4, 18, 21, 11)),
    "right_ribcage": ("body", (-7, -2, -4), (0, 0, 0), cubo(90, 11, -2, -11, -0.1, 9, 21, 0)),
    "left_ribcage": ("body", (7, -2, -4), (0, 0, 0), cubo(90, 11, -7, -11, -0.1, 9, 21, 0, True)),
    "head": ("body", (0, -13, 0), (-0.25, 0, 0.04), cubo(0, 32, -8, -16, -5, 16, 16, 10)),
    "right_tendril": ("head", (-8, -12, 0), (0.3, 0, 0), cubo(52, 32, -16, -13, 0, 16, 16, 0)),
    "left_tendril": ("head", (8, -12, 0), (-0.3, 0, 0), cubo(58, 0, 0, -13, 0, 16, 16, 0)),
    "right_arm": ("body", (-13, -13, 1), (-0.5, 0, 0.12), cubo(44, 50, -4, 0, -4, 8, 28, 8)),
    "left_arm": ("body", (13, -13, 1), (-0.25, 0, -0.1), cubo(0, 58, -4, 0, -4, 8, 28, 8)),
    "right_leg": ("bone", (-5.9, -13, 0), (-0.25, 0, 0), cubo(76, 48, -3.1, 0, -3, 6, 13, 6)),
    "left_leg": ("bone", (5.9, -13, 0), (0.25, 0, 0), cubo(76, 76, -2.9, 0, -3, 6, 13, 6)),
}

def matriz(nome):
    pai, piv, (rx, ry, rz), _ = pecas[nome]
    R = rot("z", rz) @ rot("y", ry) @ rot("x", rx)
    T = np.eye(4); T[:3, :3] = R; T[:3, 3] = piv
    return T if pai is None else matriz(pai) @ T

W, H = 900, 1100
img = np.zeros((H, W, 3)); zb = np.full((H, W), np.inf); glow = np.zeros((H, W, 3))
# céu escuro com estrelas
for y in range(H):
    img[y, :] = np.array([4, 6, 18]) + np.array([10, 14, 30]) * (y / H)
rng = np.random.default_rng(5)
for _ in range(500):
    x, y = rng.integers(0, W), rng.integers(0, H // 1.3); img[y, x] = rng.integers(140, 255)
cam = np.array([30.0, 1.6, 150.0]); alvo = np.array([0.0, 62.0, 0.0])
f_ = (alvo - cam) / np.linalg.norm(alvo - cam); dir_ = np.cross(f_, [0, 1, 0]); dir_ /= np.linalg.norm(dir_); cima = np.cross(dir_, f_)
foco = H / 2 / np.tan(np.radians(37))
def proj(p):
    r = p - cam; z = r @ f_; return W / 2 + (r @ dir_) / z * foco, H / 2 - (r @ cima) / z * foco, z
ESC = 48.0 / 16.0
def tri(P, UV, tex, cor_fixa=None, luz=1.0, brilha=None):
    pts = [proj(p) for p in P]
    xs = np.array([p[0] for p in pts]); ys = np.array([p[1] for p in pts]); zs = np.array([p[2] for p in pts])
    if (zs <= 0.5).any(): return
    area = (xs[1] - xs[0]) * (ys[2] - ys[0]) - (xs[2] - xs[0]) * (ys[1] - ys[0])
    if abs(area) < 1e-9: return
    x0, x1 = int(max(0, xs.min())), int(min(W - 1, xs.max() + 1)); y0, y1 = int(max(0, ys.min())), int(min(H - 1, ys.max() + 1))
    if x1 < x0 or y1 < y0: return
    gx, gy = np.meshgrid(np.arange(x0, x1 + 1) + 0.5, np.arange(y0, y1 + 1) + 0.5)
    w0 = ((xs[1] - gx) * (ys[2] - gy) - (xs[2] - gx) * (ys[1] - gy)) / area; w1 = ((xs[2] - gx) * (ys[0] - gy) - (xs[0] - gx) * (ys[2] - gy)) / area; w2 = 1 - w0 - w1
    m = (w0 >= -1e-6) & (w1 >= -1e-6) & (w2 >= -1e-6)
    iz = w0 / zs[0] + w1 / zs[1] + w2 / zs[2]; z = 1 / iz
    sub = zb[y0:y1 + 1, x0:x1 + 1]; m &= z < sub
    if not m.any(): return
    if cor_fixa is not None:
        cor = np.broadcast_to(np.array(cor_fixa, float), gx.shape + (3,))
        sub[m] = z[m]; img[y0:y1 + 1, x0:x1 + 1][m] = cor[m]; return
    u = (w0 * UV[0, 0] / zs[0] + w1 * UV[1, 0] / zs[1] + w2 * UV[2, 0] / zs[2]) * z
    v = (w0 * UV[0, 1] / zs[0] + w1 * UV[1, 1] / zs[1] + w2 * UV[2, 1] / zs[2]) * z
    tx = np.clip(u.astype(int), 0, 127); ty = np.clip(v.astype(int), 0, 127)
    a = tex[ty, tx, 3]; m &= a > 10
    if not m.any(): return
    cor = tex[ty, tx, :3] * luz
    sub[m] = z[m]; img[y0:y1 + 1, x0:x1 + 1][m] = cor[m]
    if brilha is not None: glow[y0:y1 + 1, x0:x1 + 1][m] = brilha[ty, tx][m]
# chão
for i in range(-20, 21):
    for j in range(-20, 21):
        g = 40 + 8 * ((i + j) % 2)
        P = [np.array([i * 12, 0, j * 12]), np.array([(i + 1) * 12, 0, j * 12]), np.array([(i + 1) * 12, 0, (j + 1) * 12]), np.array([i * 12, 0, (j + 1) * 12])]
        tri([P[0], P[1], P[2]], None, None, cor_fixa=(g * 0.5, g * 0.8, g * 0.45)); tri([P[0], P[2], P[3]], None, None, cor_fixa=(g * 0.5, g * 0.8, g * 0.45))
luzdir = np.array([0.3, 0.8, 0.6]); luzdir /= np.linalg.norm(luzdir)
for nome, (_, _, _, faces) in pecas.items():
    T = matriz(nome)
    for vs, uv in faces:
        V = (np.c_[vs, np.ones(4)] @ T.T)[:, :3]
        mundo = np.stack([V[:, 0] * ESC, (24 - V[:, 1]) * ESC, -V[:, 2] * ESC], 1)
        n = np.cross(mundo[1] - mundo[0], mundo[2] - mundo[0]); nn = np.linalg.norm(n)
        luz = 0.6 + 0.4 * abs(n @ luzdir / nn) if nn > 1e-9 else 0.8
        tri(mundo[[0, 1, 2]], uv[[0, 1, 2]], TEX, luz=luz, brilha=brilho)
        tri(mundo[[0, 2, 3]], uv[[0, 2, 3]], TEX, luz=luz, brilha=brilho)
# um jogador para a escala (1,8 bloco), perto do pé
for P in ([[-26, 0, 30], [-25.4, 0, 30], [-25.4, 1.8, 30], [-26, 1.8, 30]],):
    P = [np.array(p, float) for p in P]
    tri([P[0], P[1], P[2]], None, None, cor_fixa=(240, 200, 120)); tri([P[0], P[2], P[3]], None, None, cor_fixa=(240, 200, 120))
halo = np.asarray(Image.fromarray(np.clip(glow, 0, 255).astype(np.uint8)).filter(ImageFilter.GaussianBlur(6))).astype(float)
out = np.clip(img + glow * 0.4 + halo * 0.9, 0, 255).astype(np.uint8)
Image.fromarray(out).save(sys.argv[2])
Image.fromarray(np.clip(base, 0, 255).astype(np.uint8), "RGBA").resize((512, 512), Image.NEAREST).save(sys.argv[3])
print("ok")
