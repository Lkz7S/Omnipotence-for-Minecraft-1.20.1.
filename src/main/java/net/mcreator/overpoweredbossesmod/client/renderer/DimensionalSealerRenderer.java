package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelthe_dimensional_god;
import net.mcreator.overpoweredbossesmod.entity.DimensionalSealerEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class DimensionalSealerRenderer extends MobRenderer<DimensionalSealerEntity, Modelthe_dimensional_god<DimensionalSealerEntity>> {
   public DimensionalSealerRenderer(Context context) {
      super(context, new Modelthe_dimensional_god(context.bakeLayer(Modelthe_dimensional_god.LAYER_LOCATION)), 0.5F);
      this.addLayer(new EyesLayer<DimensionalSealerEntity, Modelthe_dimensional_god<DimensionalSealerEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/dimensional_god_proper.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(DimensionalSealerEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/dimensional_god_proper.png");
   }
}
