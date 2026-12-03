package net.mcreator.theomnipotentmod.client.renderer;

import net.mcreator.theomnipotentmod.entity.TheDestroyerEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;

public class TheDestroyerRenderer
extends HumanoidMobRenderer<TheDestroyerEntity, HumanoidModel<TheDestroyerEntity>> {
    public TheDestroyerRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
        this.addLayer((RenderLayer)new HumanoidArmorLayer((RenderLayerParent)this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
    }

    @Override
    public ResourceLocation getTextureLocation(TheDestroyerEntity entity) {
        return new ResourceLocation("the_omnipotent_mod:textures/entities/77743c1e38f18bae2e08641e6d0e17614a38662b98c486f30d12932c9bb262dd.png");
    }
}

