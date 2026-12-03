package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.entity.Entity;

public class FlamingSwordLivingEntityIsHitWithToolProcedure {
   public static void execute(Entity entity) {
      if (entity != null) {
         entity.setSecondsOnFire(15);
      }
   }
}
