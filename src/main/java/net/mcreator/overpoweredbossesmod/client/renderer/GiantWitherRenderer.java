package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.ModelgiantWither;
import net.mcreator.overpoweredbossesmod.entity.GiantWitherEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class GiantWitherRenderer extends MobRenderer<GiantWitherEntity, ModelgiantWither<GiantWitherEntity>> {
   public GiantWitherRenderer(Context context) {
      super(context, new ModelgiantWither(context.bakeLayer(ModelgiantWither.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<GiantWitherEntity, ModelgiantWither<GiantWitherEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/wither.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(GiantWitherEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/wither.png");
   }
}
