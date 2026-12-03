package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import java.util.Comparator;
import java.util.stream.Collectors;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class GravitationalOrbRightclickedProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, ItemStack itemstack) {
      if (itemstack.hurt(1, RandomSource.create(), null)) {
         itemstack.shrink(1);
         itemstack.setDamageValue(0);
      }

      Vec3 _center = new Vec3(x, y, z);

      for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(5000.0), e -> true)
         .stream()
         .sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
         .collect(Collectors.toList())) {
         entityiterator.teleportTo(x, y, z);
         if (entityiterator instanceof ServerPlayer _serverPlayer) {
            _serverPlayer.connection.teleport(x, y, z, entityiterator.getYRot(), entityiterator.getXRot());
         }
      }
   }
}
