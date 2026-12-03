package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.level.LevelAccessor;

public class GodOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 5000, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 3, false, false));
         }

         if (Math.random() < 0.01 && world instanceof ServerLevel _level) {
            Entity entityToSpawn = new WitherBoss(EntityType.WITHER, _level);
            entityToSpawn.moveTo(x + 30.0, y + 30.0, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
            if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
               _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }

            world.addFreshEntity(entityToSpawn);
         }

         BiomeDestructionProcedure.execute(world, x, y, z);
      }
   }
}
