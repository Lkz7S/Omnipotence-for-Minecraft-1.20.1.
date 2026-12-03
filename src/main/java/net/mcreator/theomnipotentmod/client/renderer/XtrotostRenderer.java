package net.mcreator.theomnipotentmod.client.renderer;

import net.mcreator.theomnipotentmod.client.model.ModelXtrotost;
import net.mcreator.theomnipotentmod.entity.XtrotostEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;

public class XtrotostRenderer
extends MobRenderer<XtrotostEntity, ModelXtrotost<XtrotostEntity>> {
    public XtrotostRenderer(EntityRendererProvider.Context context) {
        super(context, new ModelXtrotost(context.bakeLayer(ModelXtrotost.LAYER_LOCATION)), 1.0f);
        this.addLayer((RenderLayer)new EyesLayer<XtrotostEntity, ModelXtrotost<XtrotostEntity>>((RenderLayerParent)this){

            @Override
            public RenderType renderType() {
                return RenderType.eyes((ResourceLocation)new ResourceLocation("the_omnipotent_mod:textures/entities/xtrotost_texture.png"));
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(XtrotostEntity entity) {
        return new ResourceLocation("the_omnipotent_mod:textures/entities/xtrotost_texture.png");
    }
}

