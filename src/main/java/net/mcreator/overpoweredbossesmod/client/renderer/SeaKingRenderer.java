package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelsea_king;
import net.mcreator.overpoweredbossesmod.entity.SeaKingEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class SeaKingRenderer extends MobRenderer<SeaKingEntity, Modelsea_king<SeaKingEntity>> {
   public SeaKingRenderer(Context context) {
      super(context, new Modelsea_king(context.bakeLayer(Modelsea_king.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(SeaKingEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/image.png");
   }
}
