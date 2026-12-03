package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelhellish_blaze;
import net.mcreator.overpoweredbossesmod.entity.HellishBlazeEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class HellishBlazeRenderer extends MobRenderer<HellishBlazeEntity, Modelhellish_blaze<HellishBlazeEntity>> {
   public HellishBlazeRenderer(Context context) {
      super(context, new Modelhellish_blaze(context.bakeLayer(Modelhellish_blaze.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<HellishBlazeEntity, Modelhellish_blaze<HellishBlazeEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/blaze_skin.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(HellishBlazeEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/blaze_skin.png");
   }
}
