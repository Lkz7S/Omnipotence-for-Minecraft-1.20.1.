package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;

public class SeaKingEntityIsHurtProcedure {
   public static void execute(Entity sourceentity) {
      if (sourceentity != null) {
         sourceentity.hurt(sourceentity.damageSources().generic(), 30.0F);
      }
   }
}
