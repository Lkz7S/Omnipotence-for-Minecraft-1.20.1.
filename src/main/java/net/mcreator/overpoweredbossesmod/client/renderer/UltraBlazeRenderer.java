package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelsuper_blaze;
import net.mcreator.overpoweredbossesmod.entity.UltraBlazeEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class UltraBlazeRenderer extends MobRenderer<UltraBlazeEntity, Modelsuper_blaze<UltraBlazeEntity>> {
   public UltraBlazeRenderer(Context context) {
      super(context, new Modelsuper_blaze(context.bakeLayer(Modelsuper_blaze.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<UltraBlazeEntity, Modelsuper_blaze<UltraBlazeEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/super_blaze.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(UltraBlazeEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/super_blaze.png");
   }
}
