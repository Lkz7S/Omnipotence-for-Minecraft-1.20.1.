package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelsupergiantslime;
import net.mcreator.overpoweredbossesmod.entity.HypergiantSlimeEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class HypergiantSlimeRenderer extends MobRenderer<HypergiantSlimeEntity, Modelsupergiantslime<HypergiantSlimeEntity>> {
   public HypergiantSlimeRenderer(Context context) {
      super(context, new Modelsupergiantslime(context.bakeLayer(Modelsupergiantslime.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<HypergiantSlimeEntity, Modelsupergiantslime<HypergiantSlimeEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/slime_minecraft.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(HypergiantSlimeEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/slime_minecraft.png");
   }
}
