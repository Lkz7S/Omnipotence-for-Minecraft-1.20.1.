package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelgiant_asteroid;
import net.mcreator.overpoweredbossesmod.entity.GiantAsteroidEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class GiantAsteroidRenderer extends MobRenderer<GiantAsteroidEntity, Modelgiant_asteroid<GiantAsteroidEntity>> {
   public GiantAsteroidRenderer(Context context) {
      super(context, new Modelgiant_asteroid(context.bakeLayer(Modelgiant_asteroid.LAYER_LOCATION)), 0.5F);
   }

   @Override
   public ResourceLocation getTextureLocation(GiantAsteroidEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/asteroid.png");
   }
}
