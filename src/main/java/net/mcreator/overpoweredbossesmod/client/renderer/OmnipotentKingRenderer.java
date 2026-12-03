package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelnether_god;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentKingEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class OmnipotentKingRenderer extends MobRenderer<OmnipotentKingEntity, Modelnether_god<OmnipotentKingEntity>> {
   public OmnipotentKingRenderer(Context context) {
      super(context, new Modelnether_god(context.bakeLayer(Modelnether_god.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<OmnipotentKingEntity, Modelnether_god<OmnipotentKingEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/omnipotent_king_new.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(OmnipotentKingEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/omnipotent_king_new.png");
   }
}
