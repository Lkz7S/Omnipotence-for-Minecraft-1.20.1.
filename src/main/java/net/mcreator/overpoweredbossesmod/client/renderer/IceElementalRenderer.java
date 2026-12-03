package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelbig_player;
import net.mcreator.overpoweredbossesmod.entity.IceElementalEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class IceElementalRenderer extends MobRenderer<IceElementalEntity, Modelbig_player<IceElementalEntity>> {
   public IceElementalRenderer(Context context) {
      super(context, new Modelbig_player(context.bakeLayer(Modelbig_player.LAYER_LOCATION)), 3.0F);
      this.addLayer(new EyesLayer<IceElementalEntity, Modelbig_player<IceElementalEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/winddemigod.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(IceElementalEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/winddemigod.png");
   }
}
