package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelworld_ender;
import net.mcreator.overpoweredbossesmod.entity.TheWorldEnderEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TheWorldEnderRenderer extends MobRenderer<TheWorldEnderEntity, Modelworld_ender<TheWorldEnderEntity>> {
   public TheWorldEnderRenderer(Context context) {
      super(context, new Modelworld_ender(context.bakeLayer(Modelworld_ender.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<TheWorldEnderEntity, Modelworld_ender<TheWorldEnderEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/world_ender.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheWorldEnderEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/world_ender.png");
   }
}
