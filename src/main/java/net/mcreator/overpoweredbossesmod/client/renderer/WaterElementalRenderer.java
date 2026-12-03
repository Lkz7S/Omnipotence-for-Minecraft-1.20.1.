package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelbig_player;
import net.mcreator.overpoweredbossesmod.entity.WaterElementalEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class WaterElementalRenderer extends MobRenderer<WaterElementalEntity, Modelbig_player<WaterElementalEntity>> {
   public WaterElementalRenderer(Context context) {
      super(context, new Modelbig_player(context.bakeLayer(Modelbig_player.LAYER_LOCATION)), 3.0F);
      this.addLayer(new EyesLayer<WaterElementalEntity, Modelbig_player<WaterElementalEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/waterdemigod.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(WaterElementalEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/waterdemigod.png");
   }
}
