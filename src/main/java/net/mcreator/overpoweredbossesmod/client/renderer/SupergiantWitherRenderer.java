package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.ModelsupergiantWither;
import net.mcreator.overpoweredbossesmod.entity.SupergiantWitherEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class SupergiantWitherRenderer extends MobRenderer<SupergiantWitherEntity, ModelsupergiantWither<SupergiantWitherEntity>> {
   public SupergiantWitherRenderer(Context context) {
      super(context, new ModelsupergiantWither(context.bakeLayer(ModelsupergiantWither.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<SupergiantWitherEntity, ModelsupergiantWither<SupergiantWitherEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/wither.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(SupergiantWitherEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/wither.png");
   }
}
