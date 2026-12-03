package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelbig_player;
import net.mcreator.overpoweredbossesmod.entity.LightningElementalEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class LightningElementalRenderer extends MobRenderer<LightningElementalEntity, Modelbig_player<LightningElementalEntity>> {
   public LightningElementalRenderer(Context context) {
      super(context, new Modelbig_player(context.bakeLayer(Modelbig_player.LAYER_LOCATION)), 3.0F);
      this.addLayer(new EyesLayer<LightningElementalEntity, Modelbig_player<LightningElementalEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/lightningdemigod.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(LightningElementalEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/lightningdemigod.png");
   }
}
