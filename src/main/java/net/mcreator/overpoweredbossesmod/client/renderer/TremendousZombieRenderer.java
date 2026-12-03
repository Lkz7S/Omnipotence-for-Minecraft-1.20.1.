package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modeltremendous_zombie;
import net.mcreator.overpoweredbossesmod.entity.TremendousZombieEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class TremendousZombieRenderer extends MobRenderer<TremendousZombieEntity, Modeltremendous_zombie<TremendousZombieEntity>> {
   public TremendousZombieRenderer(Context context) {
      super(context, new Modeltremendous_zombie(context.bakeLayer(Modeltremendous_zombie.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(TremendousZombieEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/skin_zombie.png");
   }
}
