package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelirongolem;
import net.mcreator.overpoweredbossesmod.entity.DiamondGolemEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class DiamondGolemRenderer extends MobRenderer<DiamondGolemEntity, Modelirongolem<DiamondGolemEntity>> {
   public DiamondGolemRenderer(Context context) {
      super(context, new Modelirongolem(context.bakeLayer(Modelirongolem.LAYER_LOCATION)), 13.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(DiamondGolemEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/diamond_golem.png");
   }
}
