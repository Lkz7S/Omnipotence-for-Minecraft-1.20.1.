package net.mcreator.theomnipotentmod.client.renderer;

import net.mcreator.theomnipotentmod.client.model.ModelCustomModel;
import net.mcreator.theomnipotentmod.entity.GodOfStoryEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;

public class GodOfStoryRenderer
extends MobRenderer<GodOfStoryEntity, ModelCustomModel<GodOfStoryEntity>> {
    public GodOfStoryRenderer(EntityRendererProvider.Context context) {
        super(context, new ModelCustomModel(context.bakeLayer(ModelCustomModel.LAYER_LOCATION)), 1.0f);
        this.addLayer((RenderLayer)new EyesLayer<GodOfStoryEntity, ModelCustomModel<GodOfStoryEntity>>((RenderLayerParent)this){

            @Override
            public RenderType renderType() {
                return RenderType.eyes((ResourceLocation)new ResourceLocation("the_omnipotent_mod:textures/entities/hacker.png"));
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(GodOfStoryEntity entity) {
        return new ResourceLocation("the_omnipotent_mod:textures/entities/hacker.png");
    }
}

