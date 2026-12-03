package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;

public class IcyBowWhileProjectileFlyingTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (world instanceof ServerLevel _level) {
         _level.sendParticles(ParticleTypes.SNOWFLAKE, x, y, z, 5, 3.0, 3.0, 3.0, 1.0);
      }
   }
}
