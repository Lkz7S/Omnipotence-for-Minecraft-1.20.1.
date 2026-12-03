package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelgiant_enderman;
import net.mcreator.overpoweredbossesmod.entity.MonumentalEndermanEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class MonumentalEndermanRenderer extends MobRenderer<MonumentalEndermanEntity, Modelgiant_enderman<MonumentalEndermanEntity>> {
   public MonumentalEndermanRenderer(Context context) {
      super(context, new Modelgiant_enderman(context.bakeLayer(Modelgiant_enderman.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<MonumentalEndermanEntity, Modelgiant_enderman<MonumentalEndermanEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/enderman.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(MonumentalEndermanEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/enderman.png");
   }
}
