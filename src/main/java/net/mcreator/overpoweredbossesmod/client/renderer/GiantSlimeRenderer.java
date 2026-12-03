package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelgiantslime;
import net.mcreator.overpoweredbossesmod.entity.GiantSlimeEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class GiantSlimeRenderer extends MobRenderer<GiantSlimeEntity, Modelgiantslime<GiantSlimeEntity>> {
   public GiantSlimeRenderer(Context context) {
      super(context, new Modelgiantslime(context.bakeLayer(Modelgiantslime.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(GiantSlimeEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/slime_minecraft.png");
   }
}
