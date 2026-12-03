package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class TheElementalOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         Vec3 _center = new Vec3(x, y, z);

         for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(50.0), e -> true)
            .stream()
            .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
            .collect(Collectors.toList())) {
            if (entity != entityiterator && entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 3, false, false));
            }
         }

         world.getLevelData().setRaining(true);
         if (world instanceof ServerLevel _level) {
            LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
            entityToSpawn.moveTo(
               Vec3.atBottomCenterOf(BlockPos.containing(x + (double)Mth.nextInt(RandomSource.create(), -50, 50), y, z + (double)Mth.nextInt(RandomSource.create(), -50, 50)))
            );
            entityToSpawn.setVisualOnly(false);
            _level.addFreshEntity(entityToSpawn);
         }

         if (Math.random() < 0.01 && world instanceof Level _level && !_level.isClientSide()) {
            _level.explode(null, x, y, z, 7.0F, Level.ExplosionInteraction.TNT);
         }
      }
   }
}
