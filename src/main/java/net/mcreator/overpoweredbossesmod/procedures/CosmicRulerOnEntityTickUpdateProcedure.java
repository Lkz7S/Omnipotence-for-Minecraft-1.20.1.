package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.mcreator.overpoweredbossesmod.entity.TheCosmicGuardEntity;
import net.mcreator.overpoweredbossesmod.entity.TheGalacticGuardEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;

public class CosmicRulerOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 3, false, false));
         }

         if (Math.random() < 0.01) {
            for (int index0 = 0; index0 < 4; index0++) {
               if (world instanceof ServerLevel) {
                  ServerLevel _level = (ServerLevel)world;
                  Entity entityToSpawn = new TheCosmicGuardEntity((EntityType<TheCosmicGuardEntity>)TheStrongestModEntities.THE_COSMIC_GUARD.get(), _level);
                  entityToSpawn.moveTo(
                     x + (double)Mth.nextInt(RandomSource.create(), -50, 50),
                     y,
                     z + (double)Mth.nextInt(RandomSource.create(), -50, 50),
                     world.getRandom().nextFloat() * 360.0F,
                     0.0F
                  );
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }

            for (int index1 = 0; index1 < 10; index1++) {
               if (world instanceof ServerLevel) {
                  ServerLevel _level = (ServerLevel)world;
                  Entity entityToSpawn = new TheGalacticGuardEntity(
                     (EntityType<TheGalacticGuardEntity>)TheStrongestModEntities.THE_GALACTIC_GUARD.get(), _level
                  );
                  entityToSpawn.moveTo(
                     x + (double)Mth.nextInt(RandomSource.create(), -50, 50),
                     y,
                     z + (double)Mth.nextInt(RandomSource.create(), -50, 50),
                     world.getRandom().nextFloat() * 360.0F,
                     0.0F
                  );
                  if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                     _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                  }

                  world.addFreshEntity(entityToSpawn);
               }
            }
         }
      }
   }
}
