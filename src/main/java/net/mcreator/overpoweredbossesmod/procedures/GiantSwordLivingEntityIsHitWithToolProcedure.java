package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class GiantSwordLivingEntityIsHitWithToolProcedure {
   public static void execute(Entity entity, Entity sourceentity) {
      if (entity != null && sourceentity != null) {
         if ((sourceentity instanceof Player _plr ? _plr.experienceLevel : 0) > 4999) {
            for (int index0 = 0; index0 < 14; index0++) {
               entity.hurt(entity.damageSources().generic(), 2.1474836E9F);
            }
         }
      }
   }
}
