package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.entity.GiantSlimeEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;

public class SupergiantSlimeEntityDiesProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (world instanceof ServerLevel _level) {
         Entity entityToSpawn = new GiantSlimeEntity((EntityType<GiantSlimeEntity>)TheStrongestModEntities.GIANT_SLIME.get(), _level);
         entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
         if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
            _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
         }

         world.addFreshEntity(entityToSpawn);
      }

      if (world instanceof ServerLevel _level) {
         Entity entityToSpawn = new GiantSlimeEntity((EntityType<GiantSlimeEntity>)TheStrongestModEntities.GIANT_SLIME.get(), _level);
         entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
         if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
            _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
         }

         world.addFreshEntity(entityToSpawn);
      }

      if (world instanceof ServerLevel _level) {
         Entity entityToSpawn = new GiantSlimeEntity((EntityType<GiantSlimeEntity>)TheStrongestModEntities.GIANT_SLIME.get(), _level);
         entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
         if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
            _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
         }

         world.addFreshEntity(entityToSpawn);
      }

      if (world instanceof ServerLevel _level) {
         Entity entityToSpawn = new GiantSlimeEntity((EntityType<GiantSlimeEntity>)TheStrongestModEntities.GIANT_SLIME.get(), _level);
         entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
         if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
            _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
         }

         world.addFreshEntity(entityToSpawn);
      }

      if (world instanceof ServerLevel _level) {
         Entity entityToSpawn = new GiantSlimeEntity((EntityType<GiantSlimeEntity>)TheStrongestModEntities.GIANT_SLIME.get(), _level);
         entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
         if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
            _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
         }

         world.addFreshEntity(entityToSpawn);
      }
   }
}
