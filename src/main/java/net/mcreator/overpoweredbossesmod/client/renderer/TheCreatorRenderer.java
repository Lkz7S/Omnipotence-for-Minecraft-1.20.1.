package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelcreator;
import net.mcreator.overpoweredbossesmod.entity.TheCreatorEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class TheCreatorRenderer extends MobRenderer<TheCreatorEntity, Modelcreator<TheCreatorEntity>> {
   public TheCreatorRenderer(Context context) {
      super(context, new Modelcreator(context.bakeLayer(Modelcreator.LAYER_LOCATION)), 0.5F);
      this.addLayer(new EyesLayer<TheCreatorEntity, Modelcreator<TheCreatorEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/creatornew.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(TheCreatorEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/creatornew.png");
   }
}
