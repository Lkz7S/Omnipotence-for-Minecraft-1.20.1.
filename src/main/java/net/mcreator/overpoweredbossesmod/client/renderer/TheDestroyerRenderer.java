package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelthedestroyer;
import net.mcreator.overpoweredbossesmod.entity.TheDestroyerEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TheDestroyerRenderer extends MobRenderer<TheDestroyerEntity, Modelthedestroyer<TheDestroyerEntity>> {
   public TheDestroyerRenderer(Context context) {
      super(context, new Modelthedestroyer(context.bakeLayer(Modelthedestroyer.LAYER_LOCATION)), 0.5F);
      this.addLayer(new EyesLayer<TheDestroyerEntity, Modelthedestroyer<TheDestroyerEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/670194b4b3e2c84238196b529bf5820afd7d961d.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheDestroyerEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/670194b4b3e2c84238196b529bf5820afd7d961d.png");
   }
}
