package com.onipotencia.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.onipotencia.Onipotencia;
import com.onipotencia.entity.EntidadeCosmica;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** A Entidade Cósmica: a skin de galáxia, com o dobro do tamanho de um jogador, sempre acesa e brilhando por cima. */
public class EntidadeCosmicaRenderer extends HumanoidMobRenderer<EntidadeCosmica, ModeloCosmico> {
    static final ResourceLocation SKIN = new ResourceLocation(Onipotencia.MODID, "textures/entity/entidade_cosmica.png");

    public EntidadeCosmicaRenderer(EntityRendererProvider.Context contexto) {
        super(contexto, new ModeloCosmico(contexto.bakeLayer(ModelLayers.PLAYER)), 0.9F);
        this.addLayer(new Brilho(this));
    }

    @Override
    public ResourceLocation getTextureLocation(EntidadeCosmica e) {
        return SKIN;
    }

    @Override
    protected void scale(EntidadeCosmica e, PoseStack pose, float pt) {
        float s = EntidadeCosmica.ESCALA;
        pose.scale(s, s, s);
    }

    @Override
    protected int getBlockLightLevel(EntidadeCosmica e, BlockPos pos) {
        return 15; // ela é a própria luz
    }

    /** O brilho por cima (as estrelas e a galáxia acendem; mais forte quando ela conjura e nas fases finais). */
    static class Brilho extends RenderLayer<EntidadeCosmica, ModeloCosmico> {
        Brilho(RenderLayerParent<EntidadeCosmica, ModeloCosmico> pai) {
            super(pai);
        }

        @Override
        public void render(PoseStack pose, MultiBufferSource buf, int luz, EntidadeCosmica e, float passo, float quanto, float pt,
                           float idade, float yaw, float pitch) {
            float k = 0.45F + 0.2F * Mth.sin(idade * 0.12F) + 0.1F * (e.faseVista() - 1);
            if (e.acao() != EntidadeCosmica.NADA) k += 0.25F;
            k = Mth.clamp(k, 0.0F, 1.0F);
            VertexConsumer vc = buf.getBuffer(RenderType.eyes(SKIN));
            this.getParentModel().renderToBuffer(pose, vc, 15728640, OverlayTexture.NO_OVERLAY, k, k, k, 1.0F);
        }
    }
}
