package net.mcreator.theomnipotentmod.client.renderer;

import net.mcreator.theomnipotentmod.entity.Hacker3Entity;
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

public class Hacker3Renderer
extends HumanoidMobRenderer<Hacker3Entity, HumanoidModel<Hacker3Entity>> {
    public Hacker3Renderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER)), 0.0f);
        this.addLayer((RenderLayer)new HumanoidArmorLayer((RenderLayerParent)this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager()));
        this.addLayer((RenderLayer)new EyesLayer<Hacker3Entity, HumanoidModel<Hacker3Entity>>((RenderLayerParent)this){

            @Override
            public RenderType renderType() {
                return RenderType.eyes((ResourceLocation)new ResourceLocation("the_omnipotent_mod:textures/entities/screenshot_2025-03-02_112823.png"));
            }
        });
    }

    @Override
    public ResourceLocation getTextureLocation(Hacker3Entity entity) {
        return new ResourceLocation("the_omnipotent_mod:textures/entities/screenshot_2025-03-02_112823.png");
    }
}

