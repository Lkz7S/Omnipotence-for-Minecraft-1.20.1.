package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.entity.TheDimensionalGuardEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;

public class TheDimensionalGuardRenderer extends HumanoidMobRenderer<TheDimensionalGuardEntity, HumanoidModel<TheDimensionalGuardEntity>> {
   public TheDimensionalGuardRenderer(Context context) {
      super(context, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER)), 5.0F);
      this.addLayer(
         new HumanoidArmorLayer(this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager())
      );
      this.addLayer(new EyesLayer<TheDimensionalGuardEntity, HumanoidModel<TheDimensionalGuardEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/dimensional_god_proper.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheDimensionalGuardEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/dimensional_god_proper.png");
   }
}
