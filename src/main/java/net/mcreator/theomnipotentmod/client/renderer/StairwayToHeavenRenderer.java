package net.mcreator.theomnipotentmod.client.renderer;

import net.mcreator.theomnipotentmod.entity.StairwayToHeavenEntity;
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

public class StairwayToHeavenRenderer
extends HumanoidMobRenderer<StairwayToHeavenEntity, HumanoidModel<StairwayToHeavenEntity>> {
    public StairwayToHeavenRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
        this.addLayer((RenderLayer)new HumanoidArmorLayer((RenderLayerParent)this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
        this.addLayer((RenderLayer)new EyesLayer<StairwayToHeavenEntity, HumanoidModel<StairwayToHeavenEntity>>((RenderLayerParent)this){

            @Override
            public RenderType renderType() {
                return RenderType.eyes((ResourceLocation)new ResourceLocation("the_omnipotent_mod:textures/entities/white.png"));
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(StairwayToHeavenEntity entity) {
        return new ResourceLocation("the_omnipotent_mod:textures/entities/white.png");
    }
}

