package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelstorm_creeper;
import net.mcreator.overpoweredbossesmod.entity.StormCreeperEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class StormCreeperRenderer extends MobRenderer<StormCreeperEntity, Modelstorm_creeper<StormCreeperEntity>> {
   public StormCreeperRenderer(Context context) {
      super(context, new Modelstorm_creeper(context.bakeLayer(Modelstorm_creeper.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<StormCreeperEntity, Modelstorm_creeper<StormCreeperEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/creeper_skin.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(StormCreeperEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/creeper_skin.png");
   }
}
