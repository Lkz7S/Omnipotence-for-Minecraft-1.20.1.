package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelprettygiantslime;
import net.mcreator.overpoweredbossesmod.entity.SupergiantSlimeEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class SupergiantSlimeRenderer extends MobRenderer<SupergiantSlimeEntity, Modelprettygiantslime<SupergiantSlimeEntity>> {
   public SupergiantSlimeRenderer(Context context) {
      super(context, new Modelprettygiantslime(context.bakeLayer(Modelprettygiantslime.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(SupergiantSlimeEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/slime_minecraft.png");
   }
}
