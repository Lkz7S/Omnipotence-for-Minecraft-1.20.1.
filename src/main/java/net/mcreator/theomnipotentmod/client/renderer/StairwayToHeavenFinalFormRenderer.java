package net.mcreator.theomnipotentmod.client.renderer;

import net.mcreator.theomnipotentmod.entity.StairwayToHeavenFinalFormEntity;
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

public class StairwayToHeavenFinalFormRenderer
extends HumanoidMobRenderer<StairwayToHeavenFinalFormEntity, HumanoidModel<StairwayToHeavenFinalFormEntity>> {
    public StairwayToHeavenFinalFormRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER)), 0.5f);
        this.addLayer((RenderLayer)new HumanoidArmorLayer((RenderLayerParent)this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
        this.addLayer((RenderLayer)new EyesLayer<StairwayToHeavenFinalFormEntity, HumanoidModel<StairwayToHeavenFinalFormEntity>>((RenderLayerParent)this){

            @Override
            public RenderType renderType() {
                return RenderType.eyes((ResourceLocation)new ResourceLocation("the_omnipotent_mod:textures/entities/white_phase_2.png"));
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(StairwayToHeavenFinalFormEntity entity) {
        return new ResourceLocation("the_omnipotent_mod:textures/entities/white_phase_2.png");
    }
}

