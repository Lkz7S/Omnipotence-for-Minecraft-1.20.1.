package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelthe_enchanter;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentHeartEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class OmnipotentHeartRenderer extends MobRenderer<OmnipotentHeartEntity, Modelthe_enchanter<OmnipotentHeartEntity>> {
   public OmnipotentHeartRenderer(Context context) {
      super(context, new Modelthe_enchanter(context.bakeLayer(Modelthe_enchanter.LAYER_LOCATION)), 2.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(OmnipotentHeartEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/omega_ore_block.png");
   }
}
