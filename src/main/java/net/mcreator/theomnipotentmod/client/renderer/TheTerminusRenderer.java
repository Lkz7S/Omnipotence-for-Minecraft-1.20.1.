package net.mcreator.theomnipotentmod.client.renderer;

import net.mcreator.theomnipotentmod.client.model.ModelCustomModel;
import net.mcreator.theomnipotentmod.entity.TheTerminusEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;

public class TheTerminusRenderer
extends MobRenderer<TheTerminusEntity, ModelCustomModel<TheTerminusEntity>> {
    public TheTerminusRenderer(EntityRendererProvider.Context context) {
        super(context, new ModelCustomModel(context.bakeLayer(ModelCustomModel.LAYER_LOCATION)), 0.5f);
        this.addLayer((RenderLayer)new EyesLayer<TheTerminusEntity, ModelCustomModel<TheTerminusEntity>>((RenderLayerParent)this){

            @Override
            public RenderType renderType() {
                return RenderType.eyes((ResourceLocation)new ResourceLocation("the_omnipotent_mod:textures/entities/purple.png"));
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(TheTerminusEntity entity) {
        return new ResourceLocation("the_omnipotent_mod:textures/entities/purple.png");
    }
}

