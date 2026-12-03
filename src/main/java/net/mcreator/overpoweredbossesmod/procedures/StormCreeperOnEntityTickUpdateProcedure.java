package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;

public class StormCreeperOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 400, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 1, false, false));
         }

         if (world instanceof Level _level && !_level.isClientSide()) {
            _level.explode(
               null,
               x + (double)Mth.nextInt(RandomSource.create(), -50, 50),
               y + (double)Mth.nextInt(RandomSource.create(), -50, 50),
               z + (double)Mth.nextInt(RandomSource.create(), -50, 50),
               4.0F,
               Level.ExplosionInteraction.TNT
            );
         }

         if (world instanceof ServerLevel _level) {
            LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
            entityToSpawn.moveTo(
               Vec3.atBottomCenterOf(
                  BlockPos.containing(
                     x + (double)Mth.nextInt(RandomSource.create(), -200, 200),
                     y + (double)Mth.nextInt(RandomSource.create(), -200, 200),
                     z + (double)Mth.nextInt(RandomSource.create(), -200, 200)
                  )
               )
            );
            entityToSpawn.setVisualOnly(false);
            _level.addFreshEntity(entityToSpawn);
         }

         world.getLevelData().setRaining(true);
         if (Math.random() < 0.01) {
            for (int index0 = 0; index0 < 20; index0++) {
               if (world instanceof ServerLevel) {
                  ServerLevel _level = (ServerLevel)world;
                  Entity entityToSpawn = new Creeper(EntityType.CREEPER, _level);
                  entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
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
