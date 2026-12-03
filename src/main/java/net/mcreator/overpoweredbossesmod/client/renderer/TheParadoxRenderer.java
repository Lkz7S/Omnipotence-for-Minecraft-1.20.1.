package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelthe_paradox;
import net.mcreator.overpoweredbossesmod.entity.TheParadoxEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TheParadoxRenderer extends MobRenderer<TheParadoxEntity, Modelthe_paradox<TheParadoxEntity>> {
   public TheParadoxRenderer(Context context) {
      super(context, new Modelthe_paradox(context.bakeLayer(Modelthe_paradox.LAYER_LOCATION)), 0.5F);
      this.addLayer(new EyesLayer<TheParadoxEntity, Modelthe_paradox<TheParadoxEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/paradoxnew.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheParadoxEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/paradoxnew.png");
   }
}
