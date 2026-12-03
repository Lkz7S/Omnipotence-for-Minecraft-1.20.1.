package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelthe_beast_two;
import net.mcreator.overpoweredbossesmod.entity.KelenusTenthEyeEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class KelenusTenthEyeRenderer extends MobRenderer<KelenusTenthEyeEntity, Modelthe_beast_two<KelenusTenthEyeEntity>> {
   public KelenusTenthEyeRenderer(Context context) {
      super(context, new Modelthe_beast_two(context.bakeLayer(Modelthe_beast_two.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<KelenusTenthEyeEntity, Modelthe_beast_two<KelenusTenthEyeEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/thebeaststage2.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(KelenusTenthEyeEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/thebeaststage2.png");
   }
}
