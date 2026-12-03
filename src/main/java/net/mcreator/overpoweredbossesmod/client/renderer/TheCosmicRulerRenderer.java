package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelsupergiant;
import net.mcreator.overpoweredbossesmod.entity.TheCosmicRulerEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TheCosmicRulerRenderer extends MobRenderer<TheCosmicRulerEntity, Modelsupergiant<TheCosmicRulerEntity>> {
   public TheCosmicRulerRenderer(Context context) {
      super(context, new Modelsupergiant(context.bakeLayer(Modelsupergiant.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<TheCosmicRulerEntity, Modelsupergiant<TheCosmicRulerEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/cosmicruler.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheCosmicRulerEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/cosmicruler.png");
   }
}
