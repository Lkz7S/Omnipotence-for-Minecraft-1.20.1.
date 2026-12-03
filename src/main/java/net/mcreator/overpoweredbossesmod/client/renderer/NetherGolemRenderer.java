package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelirongolem;
import net.mcreator.overpoweredbossesmod.entity.NetherGolemEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;

public class NetherGolemRenderer extends MobRenderer<NetherGolemEntity, Modelirongolem<NetherGolemEntity>> {
   public NetherGolemRenderer(Context context) {
      super(context, new Modelirongolem(context.bakeLayer(Modelirongolem.LAYER_LOCATION)), 13.0F);
   }

   @Override
   public ResourceLocation getTextureLocation(NetherGolemEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/nether_golem.png");
   }
}
