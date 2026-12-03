package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelirongolem;
import net.mcreator.overpoweredbossesmod.entity.EnderGolemEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class EnderGolemRenderer extends MobRenderer<EnderGolemEntity, Modelirongolem<EnderGolemEntity>> {
   public EnderGolemRenderer(Context context) {
      super(context, new Modelirongolem(context.bakeLayer(Modelirongolem.LAYER_LOCATION)), 13.0F);
      this.addLayer(new EyesLayer<EnderGolemEntity, Modelirongolem<EnderGolemEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/ender_golem.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(EnderGolemEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/ender_golem.png");
   }
}
