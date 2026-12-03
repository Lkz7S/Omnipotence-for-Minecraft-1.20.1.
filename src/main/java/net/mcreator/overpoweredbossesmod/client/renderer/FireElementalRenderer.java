package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelbig_player;
import net.mcreator.overpoweredbossesmod.entity.FireElementalEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class FireElementalRenderer extends MobRenderer<FireElementalEntity, Modelbig_player<FireElementalEntity>> {
   public FireElementalRenderer(Context context) {
      super(context, new Modelbig_player(context.bakeLayer(Modelbig_player.LAYER_LOCATION)), 3.0F);
      this.addLayer(new EyesLayer<FireElementalEntity, Modelbig_player<FireElementalEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/thefiredemigod.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(FireElementalEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/thefiredemigod.png");
   }
}
