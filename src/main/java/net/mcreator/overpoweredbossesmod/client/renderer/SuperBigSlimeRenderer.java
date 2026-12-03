package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelsuperbigslime;
import net.mcreator.overpoweredbossesmod.entity.SuperBigSlimeEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class SuperBigSlimeRenderer extends MobRenderer<SuperBigSlimeEntity, Modelsuperbigslime<SuperBigSlimeEntity>> {
   public SuperBigSlimeRenderer(Context context) {
      super(context, new Modelsuperbigslime(context.bakeLayer(Modelsuperbigslime.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(SuperBigSlimeEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/slime_minecraft.png");
   }
}
