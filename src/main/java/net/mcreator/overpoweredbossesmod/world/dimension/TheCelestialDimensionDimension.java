package net.mcreator.overpoweredbossesmod.world.dimension;

import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.client.renderer.DimensionSpecialEffects.SkyType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Na 1.20 os blocos que as cavernas podem cortar vêm da tag overworld_carver_replaceables (data/minecraft/tags). */
public class TheCelestialDimensionDimension {
   @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
   public static class Fixers {
      @SubscribeEvent
      public static void registerDimensionSpecialEffects(RegisterDimensionSpecialEffectsEvent event) {
         DimensionSpecialEffects customEffect = new DimensionSpecialEffects(Float.NaN, true, SkyType.NONE, false, false) {
            @Override
            public Vec3 getBrightnessDependentFogColor(Vec3 color, float sunHeight) {
               return new Vec3(1.0, 1.0, 0.8);
            }

            @Override
            public boolean isFoggyAt(int x, int y) {
               return false;
            }
         };
         event.register(new ResourceLocation("the_strongest:the_celestial_dimension"), customEffect);
      }
   }
}
