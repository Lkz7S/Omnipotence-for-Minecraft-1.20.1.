package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelelemental_god;
import net.mcreator.overpoweredbossesmod.entity.TheElementalEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TheElementalRenderer extends MobRenderer<TheElementalEntity, Modelelemental_god<TheElementalEntity>> {
   public TheElementalRenderer(Context context) {
      super(context, new Modelelemental_god(context.bakeLayer(Modelelemental_god.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<TheElementalEntity, Modelelemental_god<TheElementalEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/elemental_god_new.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheElementalEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/elemental_god_new.png");
   }
}
