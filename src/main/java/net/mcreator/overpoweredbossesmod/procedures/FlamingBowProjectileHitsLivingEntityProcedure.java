package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class FlamingBowProjectileHitsLivingEntityProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         entity.setSecondsOnFire(15);
         FlamingBowProjectileHitsBlockProcedure.execute(world, x, y, z);
      }
   }
}
