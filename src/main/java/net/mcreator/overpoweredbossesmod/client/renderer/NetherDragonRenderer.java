package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelskygoddragon;
import net.mcreator.overpoweredbossesmod.entity.NetherDragonEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class NetherDragonRenderer extends MobRenderer<NetherDragonEntity, Modelskygoddragon<NetherDragonEntity>> {
   public NetherDragonRenderer(Context context) {
      super(context, new Modelskygoddragon(context.bakeLayer(Modelskygoddragon.LAYER_LOCATION)), 5.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(NetherDragonEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/nether_dragon.png");
   }
}
