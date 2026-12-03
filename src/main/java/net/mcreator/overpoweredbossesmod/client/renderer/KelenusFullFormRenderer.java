package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelthe_beast_three;
import net.mcreator.overpoweredbossesmod.entity.KelenusFullFormEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class KelenusFullFormRenderer extends MobRenderer<KelenusFullFormEntity, Modelthe_beast_three<KelenusFullFormEntity>> {
   public KelenusFullFormRenderer(Context context) {
      super(context, new Modelthe_beast_three(context.bakeLayer(Modelthe_beast_three.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<KelenusFullFormEntity, Modelthe_beast_three<KelenusFullFormEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/thebeaststage2.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(KelenusFullFormEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/thebeaststage2.png");
   }
}
