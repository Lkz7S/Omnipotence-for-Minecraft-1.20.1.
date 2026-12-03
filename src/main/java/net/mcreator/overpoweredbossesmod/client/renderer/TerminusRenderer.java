package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelhuman;
import net.mcreator.overpoweredbossesmod.entity.TerminusEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TerminusRenderer extends MobRenderer<TerminusEntity, Modelhuman<TerminusEntity>> {
   public TerminusRenderer(Context context) {
      super(context, new Modelhuman(context.bakeLayer(Modelhuman.LAYER_LOCATION)), 0.5F);
      this.addLayer(new EyesLayer<TerminusEntity, Modelhuman<TerminusEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/terminus.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TerminusEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/terminus.png");
   }
}
