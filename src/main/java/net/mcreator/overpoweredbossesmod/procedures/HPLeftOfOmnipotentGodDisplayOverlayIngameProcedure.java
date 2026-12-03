package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.entity.OmniGodEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class HPLeftOfOmnipotentGodDisplayOverlayIngameProcedure {
   public static boolean execute(LevelAccessor world, double x, double y, double z) {
      return !world.getEntitiesOfClass(OmniGodEntity.class, AABB.ofSize(new Vec3(x, y, z), 10000.0, 10000.0, 10000.0), e -> true).isEmpty();
   }
}
