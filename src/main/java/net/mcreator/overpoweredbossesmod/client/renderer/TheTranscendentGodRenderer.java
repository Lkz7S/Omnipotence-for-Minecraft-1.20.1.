package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modeltranscendent_god;
import net.mcreator.overpoweredbossesmod.entity.TheTranscendentGodEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TheTranscendentGodRenderer extends MobRenderer<TheTranscendentGodEntity, Modeltranscendent_god<TheTranscendentGodEntity>> {
   public TheTranscendentGodRenderer(Context context) {
      super(context, new Modeltranscendent_god(context.bakeLayer(Modeltranscendent_god.LAYER_LOCATION)), 1.0F);
      this.addLayer(new EyesLayer<TheTranscendentGodEntity, Modeltranscendent_god<TheTranscendentGodEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/transcendent_god.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheTranscendentGodEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/transcendent_god.png");
   }
}
