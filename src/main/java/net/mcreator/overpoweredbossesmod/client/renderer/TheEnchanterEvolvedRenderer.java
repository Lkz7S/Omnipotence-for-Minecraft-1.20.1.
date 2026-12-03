package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelsuperbigslime;
import net.mcreator.overpoweredbossesmod.entity.TheEnchanterEvolvedEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class TheEnchanterEvolvedRenderer extends MobRenderer<TheEnchanterEvolvedEntity, Modelsuperbigslime<TheEnchanterEvolvedEntity>> {
   public TheEnchanterEvolvedRenderer(Context context) {
      super(context, new Modelsuperbigslime(context.bakeLayer(Modelsuperbigslime.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(TheEnchanterEvolvedEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/the_enchanter.png");
   }
}
