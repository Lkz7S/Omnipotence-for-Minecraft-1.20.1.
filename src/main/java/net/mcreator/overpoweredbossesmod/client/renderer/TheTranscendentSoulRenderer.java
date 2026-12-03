package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.entity.TheTranscendentSoulEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;

public class TheTranscendentSoulRenderer extends HumanoidMobRenderer<TheTranscendentSoulEntity, HumanoidModel<TheTranscendentSoulEntity>> {
   public TheTranscendentSoulRenderer(Context context) {
      super(context, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER)), 0.5F);
      this.addLayer(
         new HumanoidArmorLayer(this, new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR)), new HumanoidModel(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)), context.getModelManager())
      );
      this.addLayer(new EyesLayer<TheTranscendentSoulEntity, HumanoidModel<TheTranscendentSoulEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/af1aa16996a191e14533c039d4bb0b892932d09f.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheTranscendentSoulEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/af1aa16996a191e14533c039d4bb0b892932d09f.png");
   }
}
