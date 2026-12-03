package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelwitherzilla;
import net.mcreator.overpoweredbossesmod.entity.WitherGodStageTwoEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class WitherGodStageTwoRenderer extends MobRenderer<WitherGodStageTwoEntity, Modelwitherzilla<WitherGodStageTwoEntity>> {
   public WitherGodStageTwoRenderer(Context context) {
      super(context, new Modelwitherzilla(context.bakeLayer(Modelwitherzilla.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<WitherGodStageTwoEntity, Modelwitherzilla<WitherGodStageTwoEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/withergodstage2.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(WitherGodStageTwoEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/wither.png");
   }
}
