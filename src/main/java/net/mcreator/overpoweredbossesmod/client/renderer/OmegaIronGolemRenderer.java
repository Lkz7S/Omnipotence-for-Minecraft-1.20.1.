package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelomegagolem;
import net.mcreator.overpoweredbossesmod.entity.OmegaIronGolemEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class OmegaIronGolemRenderer extends MobRenderer<OmegaIronGolemEntity, Modelomegagolem<OmegaIronGolemEntity>> {
   public OmegaIronGolemRenderer(Context context) {
      super(context, new Modelomegagolem(context.bakeLayer(Modelomegagolem.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(OmegaIronGolemEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/iron_golem.png");
   }
}
