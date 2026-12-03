package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelthe_box_entity;
import net.mcreator.overpoweredbossesmod.entity.TheBoxEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TheBoxRenderer extends MobRenderer<TheBoxEntity, Modelthe_box_entity<TheBoxEntity>> {
   public TheBoxRenderer(Context context) {
      super(context, new Modelthe_box_entity(context.bakeLayer(Modelthe_box_entity.LAYER_LOCATION)), 0.5F);
      this.addLayer(new EyesLayer<TheBoxEntity, Modelthe_box_entity<TheBoxEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/the_box_glowing_eyes.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheBoxEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/the_box.png");
   }
}
