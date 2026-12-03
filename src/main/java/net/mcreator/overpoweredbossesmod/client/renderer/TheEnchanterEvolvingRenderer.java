package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelgiantslime;
import net.mcreator.overpoweredbossesmod.entity.TheEnchanterEvolvingEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class TheEnchanterEvolvingRenderer extends MobRenderer<TheEnchanterEvolvingEntity, Modelgiantslime<TheEnchanterEvolvingEntity>> {
   public TheEnchanterEvolvingRenderer(Context context) {
      super(context, new Modelgiantslime(context.bakeLayer(Modelgiantslime.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(TheEnchanterEvolvingEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/the_enchanter.png");
   }
}
