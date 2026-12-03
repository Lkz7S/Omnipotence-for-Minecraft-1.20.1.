package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.Modelgiantguardian;
import net.mcreator.overpoweredbossesmod.entity.AncientGuardianEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;

public class AncientGuardianRenderer extends MobRenderer<AncientGuardianEntity, Modelgiantguardian<AncientGuardianEntity>> {
   public AncientGuardianRenderer(Context context) {
      super(context, new Modelgiantguardian(context.bakeLayer(Modelgiantguardian.LAYER_LOCATION)), 5.0F);
      this.addLayer(new EyesLayer<AncientGuardianEntity, Modelgiantguardian<AncientGuardianEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/dimensional_god.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(AncientGuardianEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/dimensional_god.png");
   }
}
