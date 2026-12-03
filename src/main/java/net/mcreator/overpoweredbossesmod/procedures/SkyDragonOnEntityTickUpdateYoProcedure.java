package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public class SkyDragonOnEntityTickUpdateYoProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (world instanceof ServerLevel _level) {
            _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 5, 10.0, 10.0, 10.0, 1.0);
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1, false, false));
         }
      }
   }
}
