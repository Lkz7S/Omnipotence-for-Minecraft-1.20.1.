package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelsuper_blaze;
import net.mcreator.overpoweredbossesmod.entity.UltraSoulBlazeEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class UltraSoulBlazeRenderer extends MobRenderer<UltraSoulBlazeEntity, Modelsuper_blaze<UltraSoulBlazeEntity>> {
   public UltraSoulBlazeRenderer(Context context) {
      super(context, new Modelsuper_blaze(context.bakeLayer(Modelsuper_blaze.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<UltraSoulBlazeEntity, Modelsuper_blaze<UltraSoulBlazeEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/soul_super_blaze.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(UltraSoulBlazeEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/soul_super_blaze.png");
   }
}
