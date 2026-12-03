package net.mcreator.overpoweredbossesmod.procedures;

import java.util.Comparator;
import java.util.stream.Collectors;
import net.mcreator.overpoweredbossesmod.entity.KelenusFullFormEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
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

public class KelenusTwoOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 0, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(
               new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, (int)(TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth / 10.0), false, false)
            );
         }

         for (int index0 = 0; index0 < 10; index0++) {
            world.addParticle(ParticleTypes.ENCHANT, x + 10.0, y, z, 40.0, 5.0, 0.0);
            world.addParticle(ParticleTypes.ENCHANT, x - 10.0, y, z, -40.0, 5.0, 0.0);
            world.addParticle(ParticleTypes.ENCHANT, x, y, z - 10.0, 0.0, 5.0, -40.0);
            world.addParticle(ParticleTypes.ENCHANT, x, y, z + 10.0, 0.0, 5.0, 40.0);
         }

         if (world instanceof ServerLevel _level) {
            _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 20, 5.0, 5.0, 5.0, 1.0);
         }

         TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth++;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         if (TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth > 28800.0) {
            if (!entity.level().isClientSide()) {
               entity.discard();
            }

            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new KelenusFullFormEntity((EntityType<KelenusFullFormEntity>)TheStrongestModEntities.KELENUS_FULL_FORM.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         }

         StormCreeperOnEntityTickUpdateProcedure.execute(world, x, y, z, entity);
         BiomeDestructionProcedure.execute(world, x, y, z);
         Vec3 _center = new Vec3(x, y, z);

         for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(275.0), e -> true)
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
