package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelcustom_model;
import net.mcreator.overpoweredbossesmod.entity.RedBeastEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class RedBeastRenderer extends MobRenderer<RedBeastEntity, Modelcustom_model<RedBeastEntity>> {
   public RedBeastRenderer(Context context) {
      super(context, new Modelcustom_model(context.bakeLayer(Modelcustom_model.LAYER_LOCATION)), 0.5F);
   }

   @Override
   public ResourceLocation getTextureLocation(RedBeastEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/redbeast.png");
   }
}
