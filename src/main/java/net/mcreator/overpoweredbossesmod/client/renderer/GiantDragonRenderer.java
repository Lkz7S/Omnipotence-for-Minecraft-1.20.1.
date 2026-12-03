package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelgiant_dragon;
import net.mcreator.overpoweredbossesmod.entity.GiantDragonEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class GiantDragonRenderer extends MobRenderer<GiantDragonEntity, Modelgiant_dragon<GiantDragonEntity>> {
   public GiantDragonRenderer(Context context) {
      super(context, new Modelgiant_dragon(context.bakeLayer(Modelgiant_dragon.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(GiantDragonEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/giant_dragon.png");
   }
}
