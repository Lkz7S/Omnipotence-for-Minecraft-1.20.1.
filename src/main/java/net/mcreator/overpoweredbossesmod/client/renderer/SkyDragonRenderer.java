package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelskygoddragon;
import net.mcreator.overpoweredbossesmod.entity.SkyDragonEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class SkyDragonRenderer extends MobRenderer<SkyDragonEntity, Modelskygoddragon<SkyDragonEntity>> {
   public SkyDragonRenderer(Context context) {
      super(context, new Modelskygoddragon(context.bakeLayer(Modelskygoddragon.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(SkyDragonEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/sky_god.png");
   }
}
