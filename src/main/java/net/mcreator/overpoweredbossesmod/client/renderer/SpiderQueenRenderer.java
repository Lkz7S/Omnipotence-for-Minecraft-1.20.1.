package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelspiderqueen;
import net.mcreator.overpoweredbossesmod.entity.SpiderQueenEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class SpiderQueenRenderer extends MobRenderer<SpiderQueenEntity, Modelspiderqueen<SpiderQueenEntity>> {
   public SpiderQueenRenderer(Context context) {
      super(context, new Modelspiderqueen(context.bakeLayer(Modelspiderqueen.LAYER_LOCATION)), 2.0F);
      this.addLayer(new EyesLayer<SpiderQueenEntity, Modelspiderqueen<SpiderQueenEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/spider.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(SpiderQueenEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/spider.png");
   }
}
