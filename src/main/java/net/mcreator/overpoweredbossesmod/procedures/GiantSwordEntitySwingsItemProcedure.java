package net.mcreator.overpoweredbossesmod.procedures;

import java.util.Comparator;
import java.util.stream.Collectors;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class GiantSwordEntitySwingsItemProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (499 < (entity instanceof Player _plr ? _plr.experienceLevel : 0)) {
            Vec3 _center = new Vec3(x, y, z);

            for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(150.0), e -> true)
               .stream()
               .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
               .collect(Collectors.toList())) {
               if (entityiterator != entity) {
                  entityiterator.hurt(entityiterator.damageSources().generic(), 70000.0F);
               }
            }
         }
      }
   }
}
