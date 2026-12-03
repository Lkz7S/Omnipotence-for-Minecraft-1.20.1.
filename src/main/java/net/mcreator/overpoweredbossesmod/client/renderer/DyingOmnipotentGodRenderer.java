package net.mcreator.overpoweredbossesmod.client.renderer;

import net.mcreator.overpoweredbossesmod.client.model.ModelDyingOmnipotent;
import net.mcreator.overpoweredbossesmod.entity.DyingOmnipotentGodEntity;
import net.mcreator.overpoweredbossesmod.procedures.AlwaysProcedure;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

public class DyingOmnipotentGodRenderer extends MobRenderer<DyingOmnipotentGodEntity, ModelDyingOmnipotent<DyingOmnipotentGodEntity>> {
   public DyingOmnipotentGodRenderer(Context context) {
      super(context, new ModelDyingOmnipotent(context.bakeLayer(ModelDyingOmnipotent.LAYER_LOCATION)), 0.5F);
      this.addLayer(new EyesLayer<DyingOmnipotentGodEntity, ModelDyingOmnipotent<DyingOmnipotentGodEntity>>(this) {
         @Override
         public RenderType renderType() {
            return RenderType.eyes(new ResourceLocation("the_strongest:textures/entities/dyingomnipotent.png"));
         }
      });
   }

   @Override
   public ResourceLocation getTextureLocation(DyingOmnipotentGodEntity entity) {
      return new ResourceLocation("the_strongest:textures/entities/dyingomnipotent.png");
   }

   @Override
   protected boolean isShaking(DyingOmnipotentGodEntity _ent) {
      Level world = _ent.level();
      double x = _ent.getX();
      double y = _ent.getY();
      double z = _ent.getZ();
      return AlwaysProcedure.execute();
   }
}
