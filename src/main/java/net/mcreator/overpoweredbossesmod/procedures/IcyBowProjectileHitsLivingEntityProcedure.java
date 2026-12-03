package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class IcyBowProjectileHitsLivingEntityProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         IcyBowWhileProjectileFlyingTickProcedure.execute(world, x, y, z);
         IcyBowProjectileHitsBlockProcedure.execute(world, x, y, z);
         IcySwordLivingEntityIsHitWithToolProcedure.execute(entity);
      }
   }
}
