package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class GiantDragonFireballProjectileHitsLivingEntityProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         TranscendentBowProjectileHitsBlockProcedure.execute(world, x, y, z);

         for (int index0 = 0; index0 < 100; index0++) {
            entity.hurt(entity.damageSources().generic(), 2.1474836E9F);
         }
      }
   }
}
