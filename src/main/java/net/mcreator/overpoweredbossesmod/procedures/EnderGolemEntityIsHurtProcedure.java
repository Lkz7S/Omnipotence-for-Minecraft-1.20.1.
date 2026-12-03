package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class EnderGolemEntityIsHurtProcedure {
   public static void execute(Entity sourceentity) {
      if (sourceentity != null) {
         sourceentity.setDeltaMovement(new Vec3(0.0, 1.0, 0.0));
      }
   }
}
