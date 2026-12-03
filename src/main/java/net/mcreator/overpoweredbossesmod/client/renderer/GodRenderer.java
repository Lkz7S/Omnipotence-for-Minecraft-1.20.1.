package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelgod;
import net.mcreator.overpoweredbossesmod.entity.GodEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class GodRenderer extends MobRenderer<GodEntity, Modelgod<GodEntity>> {
   public GodRenderer(Context context) {
      super(context, new Modelgod(context.bakeLayer(Modelgod.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<GodEntity, Modelgod<GodEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/the_ultimate_god.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(GodEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/the_ultimate_god.png");
   }
}
