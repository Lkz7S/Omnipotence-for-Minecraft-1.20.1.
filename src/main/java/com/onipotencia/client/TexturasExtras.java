package com.onipotencia.client;

import com.mojang.blaze3d.platform.NativeImage;
import com.onipotencia.Onipotencia;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.io.InputStream;

/**
 * Peles feitas na hora a partir das texturas do próprio jogo (nada copiado para o mod):
 * - o Steve Cósmico (o Steve virado em espaço: camisa de nebulosa ciano, calça índigo, pele lavanda, estrelas, olhos acesos)
 *   e o relevo dele para a camada 3D;
 * - o Herobrine normal (o Steve com os olhos brancos) e a camada só dos olhos, que brilha;
 * - a Galinha Cósmica (penas de nebulosa com estrelas, crista magenta, bico dourado, olhos acesos);
 * - a Galinha Corrompida (vermelho-escuro e preto, olhos vermelhos acesos).
 * Se algo der errado, usa as texturas normais.
 */
final class TexturasExtras {
    static final ResourceLocation STEVE = new ResourceLocation("textures/entity/player/wide/steve.png");
    static final ResourceLocation GALINHA = new ResourceLocation("textures/entity/chicken.png");
    static final ResourceLocation STEVE_COSMICO = rl("steve_cosmico"), HEROBRINE = rl("herobrine"), HEROBRINE_OLHOS = rl("herobrine_olhos"),
            GALINHA_COSMICA = rl("galinha_cosmica"), GALINHA_CORROMPIDA = rl("galinha_corrompida"), CORROMPIDA_OLHOS = rl("galinha_corrompida_olhos");
    private static boolean feito, ok;
    private static int[][] relevoSteve;
    private static Voxels3D voxelsSteve;

    private TexturasExtras() {}

    private static ResourceLocation rl(String n) {
        return new ResourceLocation(Onipotencia.MODID, "dinamica/" + n);
    }

    static ResourceLocation steveCosmico() { garantir(); return ok ? STEVE_COSMICO : STEVE; }
    static ResourceLocation herobrine() { garantir(); return ok ? HEROBRINE : STEVE; }
    static ResourceLocation herobrineOlhos() { garantir(); return ok ? HEROBRINE_OLHOS : null; }
    static ResourceLocation galinhaCosmica() { garantir(); return ok ? GALINHA_COSMICA : GALINHA; }
    static ResourceLocation galinhaCorrompida() { garantir(); return ok ? GALINHA_CORROMPIDA : GALINHA; }
    static ResourceLocation corrompidaOlhos() { garantir(); return ok ? CORROMPIDA_OLHOS : null; }

    static Voxels3D voxelsSteve() {
        garantir();
        if (voxelsSteve == null && relevoSteve != null) voxelsSteve = Voxels3D.de(relevoSteve);
        return voxelsSteve;
    }

    private static void garantir() {
        if (feito) return;
        feito = true;
        try {
            NativeImage steve = ler(STEVE);
            NativeImage cosmico = copia(steve);
            relevoSteve = new int[64][64];
            steveCosmico(cosmico, relevoSteve);
            registrar(STEVE_COSMICO, cosmico);
            NativeImage hero = copia(steve);
            NativeImage olhos = new NativeImage(steve.getWidth(), steve.getHeight(), true);
            int[][] olho = {{9, 12}, {10, 12}, {13, 12}, {14, 12}};
            for (int[] p : olho) {
                hero.setPixelRGBA(p[0], p[1], 0xFFFFFFFF);
                olhos.setPixelRGBA(p[0], p[1], 0xFFFFFFFF);
            }
            registrar(HEROBRINE, hero);
            registrar(HEROBRINE_OLHOS, olhos);
            steve.close();

            NativeImage galinha = ler(GALINHA);
            NativeImage gc = copia(galinha), gr = copia(galinha);
            NativeImage gro = new NativeImage(galinha.getWidth(), galinha.getHeight(), true);
            galinhas(galinha, gc, gr, gro);
            registrar(GALINHA_COSMICA, gc);
            registrar(GALINHA_CORROMPIDA, gr);
            registrar(CORROMPIDA_OLHOS, gro);
            galinha.close();
            ok = true;
        } catch (Exception ex) {
            com.mojang.logging.LogUtils.getLogger().warn("[Onipotência] Peles cósmicas: usando as normais ({})", ex.toString());
        }
    }

    private static NativeImage ler(ResourceLocation rl) throws Exception {
        try (InputStream in = Minecraft.getInstance().getResourceManager().open(rl)) {
            return NativeImage.read(in);
        }
    }

    private static NativeImage copia(NativeImage a) {
        NativeImage b = new NativeImage(a.getWidth(), a.getHeight(), true);
        b.copyFrom(a);
        return b;
    }

    private static void registrar(ResourceLocation rl, NativeImage img) {
        Minecraft.getInstance().getTextureManager().register(rl, new DynamicTexture(img));
    }

    private static int sorte(int x, int y, int j) {
        long h = (x * 73856093L) ^ (y * 19349663L) ^ (j * 83492791L);
        h = (h ^ (h >>> 13)) * 0x5bd1e995L;
        return (int) Math.floorMod(h ^ (h >>> 15), 1000L);
    }

    /** {h (0-360), s, v} */
    private static float[] hsv(int r, int g, int b) {
        float max = Math.max(r, Math.max(g, b)) / 255.0F, min = Math.min(r, Math.min(g, b)) / 255.0F, d = max - min;
        float h = 0;
        if (d > 1.0E-4F) {
            float rf = r / 255.0F, gf = g / 255.0F, bf = b / 255.0F;
            if (max == rf) h = 60 * (((gf - bf) / d) % 6);
            else if (max == gf) h = 60 * ((bf - rf) / d + 2);
            else h = 60 * ((rf - gf) / d + 4);
            if (h < 0) h += 360;
        }
        return new float[]{h, max <= 0 ? 0 : d / max, max};
    }

    private static int[] grad(float t, int[] a, int[] b) {
        t = Mth.clamp(t, 0, 1);
        return new int[]{(int) Mth.lerp(t, a[0], b[0]), (int) Mth.lerp(t, a[1], b[1]), (int) Mth.lerp(t, a[2], b[2])};
    }

    private static int abgr(int a, int[] c) {
        return (a << 24) | (Mth.clamp(c[2], 0, 255) << 16) | (Mth.clamp(c[1], 0, 255) << 8) | Mth.clamp(c[0], 0, 255);
    }

    private static void steveCosmico(NativeImage img, int[][] relevo) {
        for (int y = 0; y < img.getHeight(); y++) {
            for (int x = 0; x < img.getWidth(); x++) {
                int c = img.getPixelRGBA(x, y);
                int a = (c >>> 24) & 255;
                if (a == 0) continue;
                int r = c & 255, g = (c >> 8) & 255, b = (c >> 16) & 255;
                float[] k = hsv(r, g, b);
                float neb = 0.5F + 0.5F * Mth.sin(x * 0.37F + y * 0.21F) * Mth.cos(x * 0.13F - y * 0.29F);
                int s = sorte(x, y, 7);
                int[] cor;
                boolean olho = y == 12 && x >= 8 && x < 16;
                if (k[2] > 0.85F && k[1] < 0.2F) cor = new int[]{245, 248, 255};
                else if (olho) cor = new int[]{120, 240, 255};
                else if (k[0] >= 150 && k[0] < 205 && k[1] > 0.25F) cor = grad(k[2], new int[]{10, 40, 75}, new int[]{100, 235, 255});
                else if (k[0] >= 205 && k[0] < 280 && k[1] > 0.25F) cor = grad(k[2], new int[]{12, 10, 52}, new int[]{115, 100, 245});
                else if (k[0] >= 10 && k[0] < 50 && k[2] > 0.45F) cor = grad(k[2], new int[]{110, 80, 170}, new int[]{235, 205, 255});
                else cor = grad(k[2] * 1.5F, new int[]{14, 8, 32}, new int[]{80, 45, 125});
                cor = grad(neb * 0.3F, cor, new int[]{200, 80, 230});
                if (!olho && k[2] < 0.7F && s < 30) cor = new int[]{240, 240, 255};
                else if (!olho && k[2] < 0.7F && s < 40) cor = new int[]{150, 230, 255};
                img.setPixelRGBA(x, y, abgr(a, cor));
                if (x < 64 && y < 64) relevo[y][x] = (int) Mth.clamp((0.3F * cor[0] + 0.59F * cor[1] + 0.11F * cor[2]) * 1.2F, 0, 255);
            }
        }
    }

    private static void galinhas(NativeImage orig, NativeImage cosmica, NativeImage corrompida, NativeImage olhosCorr) {
        for (int y = 0; y < orig.getHeight(); y++) {
            for (int x = 0; x < orig.getWidth(); x++) {
                int c = orig.getPixelRGBA(x, y);
                int a = (c >>> 24) & 255;
                if (a == 0) continue;
                int r = c & 255, g = (c >> 8) & 255, b = (c >> 16) & 255;
                float[] k = hsv(r, g, b);
                float neb = 0.5F + 0.5F * Mth.sin(x * 0.5F + y * 0.31F) * Mth.cos(x * 0.19F - y * 0.43F);
                int s = sorte(x, y, 11);
                int[] cc, cr;
                if (k[2] < 0.22F) { // olhos
                    cc = new int[]{235, 245, 255};
                    cr = new int[]{255, 40, 40};
                    olhosCorr.setPixelRGBA(x, y, abgr(255, cr));
                } else if ((k[0] < 20 || k[0] > 335) && k[1] > 0.45F) { // crista
                    cc = new int[]{255, 70, 210};
                    cr = new int[]{255, 25, 25};
                } else if (k[0] >= 25 && k[0] < 65 && k[1] > 0.4F) { // bico e pés
                    cc = new int[]{255, 205, 90};
                    cr = new int[]{150, 55, 10};
                } else { // penas
                    cc = grad(neb, new int[]{150, 120, 255}, new int[]{255, 185, 235});
                    cc = grad(1 - k[2], cc, new int[]{60, 40, 140});
                    if (s < 45) cc = new int[]{255, 255, 255};
                    else if (s < 62) cc = new int[]{140, 230, 255};
                    cr = grad(neb, new int[]{70, 4, 10}, new int[]{18, 0, 2});
                    if (s < 25) cr = new int[]{200, 20, 20};
                    else if (s < 50) cr = new int[]{5, 5, 5};
                }
                cosmica.setPixelRGBA(x, y, abgr(a, cc));
                corrompida.setPixelRGBA(x, y, abgr(a, cr));
            }
        }
    }
}
