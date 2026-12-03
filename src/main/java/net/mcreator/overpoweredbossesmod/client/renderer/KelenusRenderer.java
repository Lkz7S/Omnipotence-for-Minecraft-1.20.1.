package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelthe_beast_one;
import net.mcreator.overpoweredbossesmod.entity.KelenusEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class KelenusRenderer extends MobRenderer<KelenusEntity, Modelthe_beast_one<KelenusEntity>> {
   public KelenusRenderer(Context context) {
      super(context, new Modelthe_beast_one(context.bakeLayer(Modelthe_beast_one.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<KelenusEntity, Modelthe_beast_one<KelenusEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/thebeaststage2.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(KelenusEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/thebeaststage2.png");
   }
}
