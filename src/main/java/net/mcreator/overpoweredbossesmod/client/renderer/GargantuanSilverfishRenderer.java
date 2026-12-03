package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelgargantuan_silverfish;
import net.mcreator.overpoweredbossesmod.entity.GargantuanSilverfishEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class GargantuanSilverfishRenderer extends MobRenderer<GargantuanSilverfishEntity, Modelgargantuan_silverfish<GargantuanSilverfishEntity>> {
   public GargantuanSilverfishRenderer(Context context) {
      super(context, new Modelgargantuan_silverfish(context.bakeLayer(Modelgargantuan_silverfish.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(GargantuanSilverfishEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/silverfish.png");
   }
}
