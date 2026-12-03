package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelthe_enchanter;
import net.mcreator.overpoweredbossesmod.entity.TheEnchanterEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class TheEnchanterRenderer extends MobRenderer<TheEnchanterEntity, Modelthe_enchanter<TheEnchanterEntity>> {
   public TheEnchanterRenderer(Context context) {
      super(context, new Modelthe_enchanter(context.bakeLayer(Modelthe_enchanter.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(TheEnchanterEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/the_enchanter.png");
   }
}
