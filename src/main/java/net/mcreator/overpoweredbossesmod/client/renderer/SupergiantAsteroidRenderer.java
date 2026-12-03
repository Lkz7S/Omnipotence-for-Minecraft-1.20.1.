package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelsupergiant_asteroid;
import net.mcreator.overpoweredbossesmod.entity.SupergiantAsteroidEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class SupergiantAsteroidRenderer extends MobRenderer<SupergiantAsteroidEntity, Modelsupergiant_asteroid<SupergiantAsteroidEntity>> {
   public SupergiantAsteroidRenderer(Context context) {
      super(context, new Modelsupergiant_asteroid(context.bakeLayer(Modelsupergiant_asteroid.LAYER_LOCATION)), 0.5F);
   }

   @Override
   public ResourceLocation getTextureLocation(SupergiantAsteroidEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/asteroid.png");
   }
}
