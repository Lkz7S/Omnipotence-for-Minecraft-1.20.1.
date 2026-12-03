package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelfinaldragon;
import net.mcreator.overpoweredbossesmod.entity.FinalDragonEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class FinalDragonRenderer extends MobRenderer<FinalDragonEntity, Modelfinaldragon<FinalDragonEntity>> {
   public FinalDragonRenderer(Context context) {
      super(context, new Modelfinaldragon(context.bakeLayer(Modelfinaldragon.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<FinalDragonEntity, Modelfinaldragon<FinalDragonEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/ender_dragon_skin_1.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(FinalDragonEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/ender_dragon_skin_1.png");
   }
}
