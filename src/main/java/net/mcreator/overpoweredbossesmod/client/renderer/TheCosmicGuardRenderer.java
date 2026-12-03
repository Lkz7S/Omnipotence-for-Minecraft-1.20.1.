package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelgiant;
import net.mcreator.overpoweredbossesmod.entity.TheCosmicGuardEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TheCosmicGuardRenderer extends MobRenderer<TheCosmicGuardEntity, Modelgiant<TheCosmicGuardEntity>> {
   public TheCosmicGuardRenderer(Context context) {
      super(context, new Modelgiant(context.bakeLayer(Modelgiant.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<TheCosmicGuardEntity, Modelgiant<TheCosmicGuardEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/cosmicguard.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheCosmicGuardEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/cosmicguard.png");
   }
}
