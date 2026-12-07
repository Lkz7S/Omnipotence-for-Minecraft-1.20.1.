package com.onipotencia.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.onipotencia.entity.EfeitoCosmico;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.List;

/** O desenho de cada efeito dos chefes cósmicos (EfeitoCosmico): luz, sombra e matéria de verdade, não só partículas. */
public class EfeitoCosmicoRenderer extends EntityRenderer<EfeitoCosmico> {
    public EfeitoCosmicoRenderer(EntityRendererProvider.Context contexto) {
        super(contexto);
    }

    @Override
    public ResourceLocation getTextureLocation(EfeitoCosmico e) {
        return TextureAtlas.LOCATION_BLOCKS;
    }

    @Override
    public boolean shouldRender(EfeitoCosmico e, Frustum frustum, double x, double y, double z) {
        return e.shouldRenderAtSqrDistance(e.distanceToSqr(x, y, z)) && frustum.isVisible(e.getBoundingBoxForCulling());
    }

    @Override
    public void render(EfeitoCosmico e, float yaw, float pt, PoseStack ps, MultiBufferSource buf, int luz) {
        float tempo = (e.tickCount + pt) / 20.0F;
        Vec3 camera = this.entityRenderDispatcher.camera.getPosition();
        double ex = Mth.lerp(pt, e.xo, e.getX()), ey = Mth.lerp(pt, e.yo, e.getY()), ez = Mth.lerp(pt, e.zo, e.getZ());
        Vector3f cam = new Vector3f((float) (camera.x - ex), (float) (camera.y - ey), (float) (camera.z - ez));
        Matrix4f m = ps.last().pose();
        float r = e.raio();
        int[] cor = rgb(e.cor());
        switch (e.tipo()) {
            case EfeitoCosmico.METEORO -> MeteoroRenderer.desenhar(this.entityRenderDispatcher, e, r, e.dir(), e.cor() == 1, pt, ps, buf);
            case EfeitoCosmico.BURACO_NEGRO -> BuracoNegroRenderer.desenhar(this.entityRenderDispatcher, e, r, e.forca(), pt, ps, buf);
            case EfeitoCosmico.FEIXE -> feixe(e, ps, buf, r, cor, tempo);
            case EfeitoCosmico.CASCA -> {
                VertexConsumer b = buf.getBuffer(TiposDesenho.BRILHO);
                int a = (int) Mth.clamp(255 * e.forca(), 0, 255);
                EstrelaRenderer.casca(m, b, r, cor, a, cam);
                EstrelaRenderer.casca(m, b, r * 0.86F, new int[]{255, 255, 255}, a / 3, cam);
                anelHorizontal(m, b, r, Math.max(1.5F, r * 0.12F), -e.comp(), cor, a);
            }
            case EfeitoCosmico.ESTRELA -> {
                int[] centro = {255, 248, 235};
                EstrelaRenderer.superficie(m, buf.getBuffer(TiposDesenho.SOLIDO), r, tempo, cam, centro, cor);
                ps.pushPose();
                ps.mulPose(this.entityRenderDispatcher.cameraOrientation());
                EstrelaRenderer.coroa(ps.last().pose(), buf.getBuffer(TiposDesenho.BRILHO), r, tempo, cor, 0.6F + e.forca());
                ps.popPose();
            }
            case EfeitoCosmico.CONSTELACAO -> constelacao(e, ps, buf, tempo);
            case EfeitoCosmico.PORTAL -> portal(e, ps, buf, r, cor, tempo);
            case EfeitoCosmico.NEBULOSA -> nebulosa(e, ps, buf, r, tempo);
            case EfeitoCosmico.ESPINHO -> espinho(e, ps, buf, r, e.comp(), cor);
            case EfeitoCosmico.SONICO -> sonico(e, ps, buf, r, e.comp(), cor, tempo);
            default -> {
            }
        }
    }

    // =====================================================================

    /** O feixe: núcleo branco, a cor em volta, anéis que correm por ele e o clarão na saída e no impacto. */
    private void feixe(EfeitoCosmico e, PoseStack ps, MultiBufferSource buf, float r, int[] cor, float tempo) {
        Vec3 d = e.dir();
        float comp = e.comp();
        if (comp <= 0.1F || d.lengthSqr() < 1.0E-6) return;
        Vector3f eixo = new Vector3f((float) d.x, (float) d.y, (float) d.z).normalize();
        VertexConsumer b = buf.getBuffer(TiposDesenho.BRILHO);
        Matrix4f m = ps.last().pose();
        float f = Mth.clamp(e.forca(), 0, 1);
        float pulso = 1.0F + 0.12F * Mth.sin(tempo * 40.0F);
        cilindro(m, b, new Vector3f(), eixo, comp, r * 0.32F * pulso, new int[]{255, 255, 255, (int) (235 * f)}, new int[]{255, 255, 255, (int) (200 * f)}, 16);
        cilindro(m, b, new Vector3f(), eixo, comp, r * 0.65F * pulso, new int[]{cor[0], cor[1], cor[2], (int) (150 * f)}, new int[]{cor[0], cor[1], cor[2], (int) (110 * f)}, 16);
        cilindro(m, b, new Vector3f(), eixo, comp, r * 1.1F, new int[]{cor[0], cor[1], cor[2], (int) (55 * f)}, new int[]{cor[0], cor[1], cor[2], (int) (30 * f)}, 16);
        // anéis correndo
        for (float s = (tempo * 30.0F) % 3.0F; s < comp; s += 3.0F) {
            Vector3f c = new Vector3f(eixo).mul(s);
            cilindro(m, b, c, eixo, 0.5F, r * 1.35F, new int[]{cor[0], cor[1], cor[2], (int) (70 * f)}, new int[]{cor[0], cor[1], cor[2], 0}, 16);
        }
        // clarões
        flare(ps, b, new Vector3f(), r * 2.2F, cor, f);
        flare(ps, b, new Vector3f(eixo).mul(comp), r * 3.0F, cor, f);
    }

    private void flare(PoseStack ps, VertexConsumer b, Vector3f onde, float raio, int[] cor, float f) {
        ps.pushPose();
        ps.translate(onde.x, onde.y, onde.z);
        ps.mulPose(this.entityRenderDispatcher.cameraOrientation());
        Matrix4f m = ps.last().pose();
        int fatias = 24;
        for (int j = 0; j < fatias; j++) {
            float f0 = Mth.TWO_PI * j / fatias, f1 = Mth.TWO_PI * (j + 1) / fatias;
            EstrelaRenderer.quadAnel(m, b, 0, raio, raio, f0, f1, new int[]{255, 255, 255, (int) (230 * f)}, new int[]{cor[0], cor[1], cor[2], 0});
        }
        // raios em cruz
        float l = raio * 2.6F, w = raio * 0.06F;
        quadPlano(m, b, -l, -w, l, w, new int[]{255, 255, 255, (int) (150 * f)});
        quadPlano(m, b, -w, -l, w, l, new int[]{255, 255, 255, (int) (150 * f)});
        ps.popPose();
    }

    /** As estrelas (cruzes de luz) e as linhas entre elas; acesas, as linhas engrossam e brilham. */
    private void constelacao(EfeitoCosmico e, PoseStack ps, MultiBufferSource buf, float tempo) {
        List<Vec3> pts = e.pontos();
        int vis = Math.min(pts.size(), e.visiveis());
        if (vis <= 0) return;
        float f = Mth.clamp(e.forca(), 0, 1);
        VertexConsumer b = buf.getBuffer(TiposDesenho.BRILHO);
        Matrix4f m = ps.last().pose();
        int linhas = e.fechado() && vis == pts.size() ? vis : vis - 1;
        for (int i = 0; i < linhas; i++) {
            Vec3 a = pts.get(i), c = pts.get((i + 1) % pts.size());
            Vector3f va = new Vector3f((float) a.x, (float) a.y, (float) a.z);
            Vector3f d = new Vector3f((float) (c.x - a.x), (float) (c.y - a.y), (float) (c.z - a.z));
            float comp = d.length();
            if (comp < 1.0E-3F) continue;
            d.normalize();
            float g = 0.05F + 0.16F * f;
            cilindro(m, b, va, d, comp, g, new int[]{220, 235, 255, (int) (140 + 115 * f)}, new int[]{220, 235, 255, (int) (140 + 115 * f)}, 8);
            cilindro(m, b, va, d, comp, g * 4, new int[]{120, 160, 255, (int) (25 + 70 * f)}, new int[]{120, 160, 255, (int) (25 + 70 * f)}, 8);
        }
        for (int i = 0; i < vis; i++) {
            Vec3 p = pts.get(i);
            float brilho = 0.6F + 0.4F * Mth.sin(tempo * 6.0F + i * 1.7F);
            flare(ps, b, new Vector3f((float) p.x, (float) p.y, (float) p.z), 0.45F + 0.5F * f, new int[]{170, 200, 255}, Mth.clamp(0.6F * brilho + 0.4F * f, 0, 1));
        }
    }

    /** O buraco de minhoca: um disco escuro, braços em espiral girando e a borda acesa, virado para "dir". */
    private void portal(EfeitoCosmico e, PoseStack ps, MultiBufferSource buf, float r, int[] cor, float tempo) {
        Vec3 d = e.dir();
        float f = Mth.clamp(e.forca(), 0, 1);
        if (f <= 0.01F) return;
        ps.pushPose();
        Vector3f n = new Vector3f((float) d.x, (float) d.y, (float) d.z);
        if (n.lengthSquared() < 1.0E-6F) n.set(0, 0, 1);
        ps.mulPose(new Quaternionf().rotationTo(new Vector3f(0, 0, 1), n.normalize()));
        ps.mulPose(new Quaternionf().rotationZ(tempo * 2.5F));
        Matrix4f m = ps.last().pose();
        float R = r * f;
        int fatias = 48;
        VertexConsumer escuro = buf.getBuffer(TiposDesenho.ESCURO);
        for (int j = 0; j < fatias; j++) {
            float f0 = Mth.TWO_PI * j / fatias, f1 = Mth.TWO_PI * (j + 1) / fatias;
            EstrelaRenderer.quadAnel(m, escuro, 0, R * 0.85F, R * 0.85F, f0, f1, new int[]{0, 0, 0, 245}, new int[]{20, 0, 40, 200});
        }
        VertexConsumer b = buf.getBuffer(TiposDesenho.BRILHO);
        for (int j = 0; j < fatias; j++) {
            float f0 = Mth.TWO_PI * j / fatias, f1 = Mth.TWO_PI * (j + 1) / fatias;
            EstrelaRenderer.quadAnel(m, b, R * 0.8F, R * 1.15F, R * 1.15F, f0, f1, new int[]{255, 230, 255, 230}, new int[]{cor[0], cor[1], cor[2], 0});
            EstrelaRenderer.quadAnel(m, b, R * 0.8F, R * 0.6F, R * 0.6F, f0, f1, new int[]{cor[0], cor[1], cor[2], 160}, new int[]{cor[0], cor[1], cor[2], 0});
        }
        // braços em espiral
        for (int braco = 0; braco < 4; braco++) {
            float a0 = braco * Mth.HALF_PI;
            for (int k = 0; k < 16; k++) {
                float s0 = k / 16.0F, s1 = (k + 1) / 16.0F;
                float t0 = a0 + s0 * 4.0F, t1 = a0 + s1 * 4.0F;
                float w0 = R * 0.06F * (1 + s0 * 2), w1 = R * 0.06F * (1 + s1 * 2);
                float x0 = Mth.cos(t0) * R * s0 * 0.85F, y0 = Mth.sin(t0) * R * s0 * 0.85F;
                float x1 = Mth.cos(t1) * R * s1 * 0.85F, y1 = Mth.sin(t1) * R * s1 * 0.85F;
                int a = (int) (200 * (1 - s0 * 0.5F));
                b.vertex(m, x0 - Mth.sin(t0) * w0, y0 + Mth.cos(t0) * w0, 0.01F).color(cor[0], cor[1], cor[2], a).endVertex();
                b.vertex(m, x1 - Mth.sin(t1) * w1, y1 + Mth.cos(t1) * w1, 0.01F).color(cor[0], cor[1], cor[2], a).endVertex();
                b.vertex(m, x1 + Mth.sin(t1) * w1, y1 - Mth.cos(t1) * w1, 0.01F).color(255, 255, 255, a / 2).endVertex();
                b.vertex(m, x0 + Mth.sin(t0) * w0, y0 - Mth.cos(t0) * w0, 0.01F).color(255, 255, 255, a / 2).endVertex();
            }
        }
        ps.popPose();
    }

    /** A nebulosa: muitas manchas de luz coloridas e suaves, girando devagar. */
    private void nebulosa(EfeitoCosmico e, PoseStack ps, MultiBufferSource buf, float r, float tempo) {
        float f = Mth.clamp(e.forca(), 0, 1);
        if (f <= 0.01F) return;
        RandomSource rnd = RandomSource.create(e.getId() * 31L);
        int[][] cores = {{150, 60, 255}, {60, 110, 255}, {255, 90, 210}, {90, 220, 255}, {200, 160, 255}};
        VertexConsumer b = buf.getBuffer(TiposDesenho.BRILHO);
        for (int i = 0; i < 26; i++) {
            float ang = rnd.nextFloat() * Mth.TWO_PI + tempo * (0.05F + rnd.nextFloat() * 0.1F);
            float dist = r * (0.15F + rnd.nextFloat() * 0.75F);
            float y = (rnd.nextFloat() - 0.5F) * r * 0.9F;
            float tam = r * (0.25F + rnd.nextFloat() * 0.35F);
            int[] c = cores[rnd.nextInt(cores.length)];
            ps.pushPose();
            ps.translate(Mth.cos(ang) * dist, y, Mth.sin(ang) * dist);
            ps.mulPose(this.entityRenderDispatcher.cameraOrientation());
            Matrix4f m = ps.last().pose();
            int fatias = 20;
            for (int j = 0; j < fatias; j++) {
                float f0 = Mth.TWO_PI * j / fatias, f1 = Mth.TWO_PI * (j + 1) / fatias;
                EstrelaRenderer.quadAnel(m, b, 0, tam, tam, f0, f1, new int[]{c[0], c[1], c[2], (int) (60 * f)}, new int[]{c[0], c[1], c[2], 0});
            }
            ps.popPose();
        }
    }

    /** Um espinho de sculk saindo do chão: corpo escuro sombreado e a ponta acesa. */
    private void espinho(EfeitoCosmico e, PoseStack ps, MultiBufferSource buf, float r, float altura, int[] cor) {
        if (altura <= 0.05F) return;
        Vec3 d = e.dir();
        Vector3f eixo = d.lengthSqr() < 1.0E-6 ? new Vector3f(0, 1, 0) : new Vector3f((float) d.x, (float) d.y, (float) d.z).normalize();
        Matrix4f m = ps.last().pose();
        Vector3f ref = Math.abs(eixo.y) > 0.9F ? new Vector3f(1, 0, 0) : new Vector3f(0, 1, 0);
        Vector3f u = new Vector3f(eixo).cross(ref).normalize(), w = new Vector3f(eixo).cross(u).normalize();
        Vector3f ponta = new Vector3f(eixo).mul(altura);
        VertexConsumer s = buf.getBuffer(TiposDesenho.SOLIDO);
        int lados = 10;
        Vector3f luz = new Vector3f(0.4F, 1.0F, 0.3F).normalize();
        for (int j = 0; j < lados; j++) {
            float f0 = Mth.TWO_PI * j / lados, f1 = Mth.TWO_PI * (j + 1) / lados;
            Vector3f a = new Vector3f(u).mul(r * Mth.cos(f0)).add(new Vector3f(w).mul(r * Mth.sin(f0)));
            Vector3f c = new Vector3f(u).mul(r * Mth.cos(f1)).add(new Vector3f(w).mul(r * Mth.sin(f1)));
            Vector3f n = new Vector3f(a).add(c).normalize();
            float sombra = 0.35F + 0.65F * Math.max(0, n.dot(luz));
            int cr = (int) (12 * sombra + 5), cg = (int) (55 * sombra + 10), cb = (int) (65 * sombra + 12);
            s.vertex(m, a.x, a.y, a.z).color(cr, cg, cb, 255).endVertex();
            s.vertex(m, c.x, c.y, c.z).color(cr, cg, cb, 255).endVertex();
            s.vertex(m, ponta.x, ponta.y, ponta.z).color(cr / 2 + 30, cg / 2 + 90, cb / 2 + 100, 255).endVertex();
            s.vertex(m, ponta.x, ponta.y, ponta.z).color(cr / 2 + 30, cg / 2 + 90, cb / 2 + 100, 255).endVertex();
        }
        VertexConsumer b = buf.getBuffer(TiposDesenho.BRILHO);
        Vector3f meio = new Vector3f(eixo).mul(altura * 0.55F);
        cilindroCone(m, b, meio, eixo, altura * 0.47F, r * 0.62F, new int[]{cor[0], cor[1], cor[2], 40}, new int[]{255, 255, 255, 220}, lados);
    }

    /** O estrondo sônico gigante: anéis ciano ao longo do caminho, abrindo, e um fio de luz no meio. */
    private void sonico(EfeitoCosmico e, PoseStack ps, MultiBufferSource buf, float r, float comp, int[] cor, float tempo) {
        Vec3 d = e.dir();
        if (comp <= 0.1F || d.lengthSqr() < 1.0E-6) return;
        float f = Mth.clamp(e.forca(), 0, 1);
        Vector3f eixo = new Vector3f((float) d.x, (float) d.y, (float) d.z).normalize();
        VertexConsumer b = buf.getBuffer(TiposDesenho.BRILHO);
        Matrix4f m = ps.last().pose();
        cilindro(m, b, new Vector3f(), eixo, comp, r * 0.18F, new int[]{200, 255, 255, (int) (160 * f)}, new int[]{200, 255, 255, (int) (90 * f)}, 12);
        float passo = Math.max(2.0F, r * 0.9F);
        ps.pushPose();
        ps.mulPose(new Quaternionf().rotationTo(new Vector3f(0, 0, 1), eixo));
        Matrix4f q = ps.last().pose();
        int k = 0;
        for (float s = passo * 0.5F; s < comp; s += passo, k++) {
            float onda = (s / comp * 2.0F + tempo * 2.5F) % 1.0F;
            float R = r * (0.55F + 0.45F * onda);
            int a = (int) (200 * f * (1 - onda * 0.6F));
            int fatias = 28;
            for (int j = 0; j < fatias; j++) {
                float f0 = Mth.TWO_PI * j / fatias, f1 = Mth.TWO_PI * (j + 1) / fatias;
                anelEm(q, b, s, R * 0.82F, R, f0, f1, new int[]{cor[0], cor[1], cor[2], a}, new int[]{200, 255, 255, a / 3});
            }
        }
        ps.popPose();
    }

    // =====================================================================
    // Geometria
    // =====================================================================

    static int[] rgb(int c) {
        return new int[]{(c >> 16) & 255, (c >> 8) & 255, c & 255};
    }

    /** Cilindro ao longo de "eixo", a partir de "a"; cores no começo e no fim (com alfa). */
    static void cilindro(Matrix4f m, VertexConsumer vc, Vector3f a, Vector3f eixo, float comp, float raio, int[] c0, int[] c1, int lados) {
        Vector3f ref = Math.abs(eixo.y) > 0.9F ? new Vector3f(1, 0, 0) : new Vector3f(0, 1, 0);
        Vector3f u = new Vector3f(eixo).cross(ref).normalize(), w = new Vector3f(eixo).cross(u).normalize();
        Vector3f fim = new Vector3f(eixo).mul(comp).add(a);
        for (int j = 0; j < lados; j++) {
            float f0 = Mth.TWO_PI * j / lados, f1 = Mth.TWO_PI * (j + 1) / lados;
            Vector3f o0 = new Vector3f(u).mul(raio * Mth.cos(f0)).add(new Vector3f(w).mul(raio * Mth.sin(f0)));
            Vector3f o1 = new Vector3f(u).mul(raio * Mth.cos(f1)).add(new Vector3f(w).mul(raio * Mth.sin(f1)));
            vc.vertex(m, a.x + o0.x, a.y + o0.y, a.z + o0.z).color(c0[0], c0[1], c0[2], c0[3]).endVertex();
            vc.vertex(m, a.x + o1.x, a.y + o1.y, a.z + o1.z).color(c0[0], c0[1], c0[2], c0[3]).endVertex();
            vc.vertex(m, fim.x + o1.x, fim.y + o1.y, fim.z + o1.z).color(c1[0], c1[1], c1[2], c1[3]).endVertex();
            vc.vertex(m, fim.x + o0.x, fim.y + o0.y, fim.z + o0.z).color(c1[0], c1[1], c1[2], c1[3]).endVertex();
        }
    }

    /** Um cone (de "a" até a ponta) com cores na base e na ponta. */
    static void cilindroCone(Matrix4f m, VertexConsumer vc, Vector3f a, Vector3f eixo, float comp, float raio, int[] c0, int[] c1, int lados) {
        Vector3f ref = Math.abs(eixo.y) > 0.9F ? new Vector3f(1, 0, 0) : new Vector3f(0, 1, 0);
        Vector3f u = new Vector3f(eixo).cross(ref).normalize(), w = new Vector3f(eixo).cross(u).normalize();
        Vector3f fim = new Vector3f(eixo).mul(comp).add(a);
        for (int j = 0; j < lados; j++) {
            float f0 = Mth.TWO_PI * j / lados, f1 = Mth.TWO_PI * (j + 1) / lados;
            Vector3f o0 = new Vector3f(u).mul(raio * Mth.cos(f0)).add(new Vector3f(w).mul(raio * Mth.sin(f0)));
            Vector3f o1 = new Vector3f(u).mul(raio * Mth.cos(f1)).add(new Vector3f(w).mul(raio * Mth.sin(f1)));
            vc.vertex(m, a.x + o0.x, a.y + o0.y, a.z + o0.z).color(c0[0], c0[1], c0[2], c0[3]).endVertex();
            vc.vertex(m, a.x + o1.x, a.y + o1.y, a.z + o1.z).color(c0[0], c0[1], c0[2], c0[3]).endVertex();
            vc.vertex(m, fim.x, fim.y, fim.z).color(c1[0], c1[1], c1[2], c1[3]).endVertex();
            vc.vertex(m, fim.x, fim.y, fim.z).color(c1[0], c1[1], c1[2], c1[3]).endVertex();
        }
    }

    /** Anel horizontal (a onda no chão), em y. */
    static void anelHorizontal(Matrix4f m, VertexConsumer vc, float r, float largura, float y, int[] cor, int alfa) {
        int fatias = 96;
        float r0 = Math.max(0, r - largura);
        for (int j = 0; j < fatias; j++) {
            float f0 = Mth.TWO_PI * j / fatias, f1 = Mth.TWO_PI * (j + 1) / fatias;
            vc.vertex(m, r0 * Mth.cos(f0), y, r0 * Mth.sin(f0)).color(cor[0], cor[1], cor[2], 0).endVertex();
            vc.vertex(m, r * Mth.cos(f0), y, r * Mth.sin(f0)).color(255, 255, 255, alfa).endVertex();
            vc.vertex(m, r * Mth.cos(f1), y, r * Mth.sin(f1)).color(255, 255, 255, alfa).endVertex();
            vc.vertex(m, r0 * Mth.cos(f1), y, r0 * Mth.sin(f1)).color(cor[0], cor[1], cor[2], 0).endVertex();
            float r2 = r + largura * 0.5F;
            vc.vertex(m, r * Mth.cos(f0), y, r * Mth.sin(f0)).color(cor[0], cor[1], cor[2], alfa / 2).endVertex();
            vc.vertex(m, r2 * Mth.cos(f0), y, r2 * Mth.sin(f0)).color(cor[0], cor[1], cor[2], 0).endVertex();
            vc.vertex(m, r2 * Mth.cos(f1), y, r2 * Mth.sin(f1)).color(cor[0], cor[1], cor[2], 0).endVertex();
            vc.vertex(m, r * Mth.cos(f1), y, r * Mth.sin(f1)).color(cor[0], cor[1], cor[2], alfa / 2).endVertex();
        }
    }

    /** Pedaço de anel no plano XY, na altura z. */
    private static void anelEm(Matrix4f m, VertexConsumer vc, float z, float r0, float r1, float f0, float f1, int[] dentro, int[] fora) {
        vc.vertex(m, r0 * Mth.cos(f0), r0 * Mth.sin(f0), z).color(dentro[0], dentro[1], dentro[2], dentro[3]).endVertex();
        vc.vertex(m, r1 * Mth.cos(f0), r1 * Mth.sin(f0), z).color(fora[0], fora[1], fora[2], fora[3]).endVertex();
        vc.vertex(m, r1 * Mth.cos(f1), r1 * Mth.sin(f1), z).color(fora[0], fora[1], fora[2], fora[3]).endVertex();
        vc.vertex(m, r0 * Mth.cos(f1), r0 * Mth.sin(f1), z).color(dentro[0], dentro[1], dentro[2], dentro[3]).endVertex();
    }

    private static void quadPlano(Matrix4f m, VertexConsumer vc, float x0, float y0, float x1, float y1, int[] c) {
        vc.vertex(m, x0, y0, 0).color(c[0], c[1], c[2], c[3]).endVertex();
        vc.vertex(m, x1, y0, 0).color(c[0], c[1], c[2], c[3]).endVertex();
        vc.vertex(m, x1, y1, 0).color(c[0], c[1], c[2], c[3]).endVertex();
        vc.vertex(m, x0, y1, 0).color(c[0], c[1], c[2], c[3]).endVertex();
    }
}
