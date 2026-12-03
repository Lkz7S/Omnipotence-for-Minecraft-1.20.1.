package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelhuge_endermite;
import net.mcreator.overpoweredbossesmod.entity.HugeEndermiteEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class HugeEndermiteRenderer extends MobRenderer<HugeEndermiteEntity, Modelhuge_endermite<HugeEndermiteEntity>> {
   public HugeEndermiteRenderer(Context context) {
      super(context, new Modelhuge_endermite(context.bakeLayer(Modelhuge_endermite.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(HugeEndermiteEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/endermite.png");
   }
}
