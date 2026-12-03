package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;

public class LightningElementalOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (world instanceof ServerLevel _level) {
         LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
         entityToSpawn.moveTo(
            Vec3.atBottomCenterOf(
               BlockPos.containing(
                  x + (double)Mth.nextInt(RandomSource.create(), -50, 50),
                  y + (double)Mth.nextInt(RandomSource.create(), -50, 50),
                  z + (double)Mth.nextInt(RandomSource.create(), -50, 50)
               )
            )
         );
         entityToSpawn.setVisualOnly(false);
         _level.addFreshEntity(entityToSpawn);
      }
   }
}
