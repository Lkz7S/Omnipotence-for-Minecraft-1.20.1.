package net.mcreator.theomnipotentmod.client.renderer;

import net.mcreator.theomnipotentmod.entity.TheStrongestEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;

public class TheStrongestRenderer
extends HumanoidMobRenderer<TheStrongestEntity, HumanoidModel<TheStrongestEntity>> {
    public TheStrongestRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
        this.addLayer((RenderLayer)new HumanoidArmorLayer((RenderLayerParent)this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
        this.addLayer((RenderLayer)new EyesLayer<TheStrongestEntity, HumanoidModel<TheStrongestEntity>>((RenderLayerParent)this){

            @Override
            public RenderType renderType() {
                return RenderType.eyes((ResourceLocation)new ResourceLocation("the_omnipotent_mod:textures/entities/f4e9da7222fbf5672127ad2410c3c98296b1308d22c15fc99286712c823870e3.png"));
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(TheStrongestEntity entity) {
        return new ResourceLocation("the_omnipotent_mod:textures/entities/f4e9da7222fbf5672127ad2410c3c98296b1308d22c15fc99286712c823870e3.png");
    }
}

