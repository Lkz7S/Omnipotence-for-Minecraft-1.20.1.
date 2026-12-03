package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.entity.TheEnchanterEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class FinalKelenusOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 0, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(
               new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, (int)(TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth / 5.0), false, false)
            );
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(
               new MobEffectInstance(MobEffects.ABSORPTION, 60, (int)(TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth * 10.0), false, false)
            );
         }

         if (world instanceof ServerLevel _level) {
            _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 20, 5.0, 5.0, 5.0, 1.0);
         }

         TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth++;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         if (TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth % 16000.0 == 0.0 && world instanceof ServerLevel _level) {
            Entity entityToSpawn = new TheEnchanterEntity((EntityType<TheEnchanterEntity>)TheStrongestModEntities.THE_ENCHANTER.get(), _level);
            entityToSpawn.moveTo(
               x + (double)Mth.nextInt(RandomSource.create(), -100, 100),
               y + (double)Mth.nextInt(RandomSource.create(), -100, 100),
               z + (double)Mth.nextInt(RandomSource.create(), -100, 100),
               world.getRandom().nextFloat() * 360.0F,
               0.0F
            );
            if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
               _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }

            world.addFreshEntity(entityToSpawn);
         }

         ExplosionsEverywhereProcedure.execute(world, x, y, z);
         StormCreeperOnEntityTickUpdateProcedure.execute(world, x, y, z, entity);
         Vec3 _center = new Vec3(x, y, z);

         for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(300.0), e -> true)
            .stream()
            .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
            .collect(Collectors.toList())) {
            if (entity != entityiterator) {
               entityiterator.hurt(entityiterator.damageSources().generic(), 10.0F);
               TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth++;
               TheStrongestModVariables.MapVariables.get(world).syncData(world);
            }
         }
      }
   }
}
