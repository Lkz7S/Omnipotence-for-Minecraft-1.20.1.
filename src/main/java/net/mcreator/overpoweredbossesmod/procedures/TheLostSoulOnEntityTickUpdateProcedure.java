package net.mcreator.overpoweredbossesmod.procedures;

import java.util.Comparator;
import java.util.stream.Collectors;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class TheLostSoulOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      VillageDestructionProcedure.execute(world, x, y, z);
      if (world instanceof ServerLevel _level) {
         _level.sendParticles(ParticleTypes.END_ROD, x, y, z, 4, 3.0, 3.0, 3.0, 2.0);
      }

      Vec3 _center = new Vec3(x, y, z);

      for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(15.0), e -> true)
         .stream()
         .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
         .collect(Collectors.toList())) {
         entityiterator.hurt(entityiterator.damageSources().generic(), 1.0F);
      }
   }
}
