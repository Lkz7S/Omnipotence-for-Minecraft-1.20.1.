package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;

public class TheTranscendentSoulEntityIsHurtProcedure {
   public static void execute(Entity sourceentity) {
      if (sourceentity != null) {
         sourceentity.clearFire();
         sourceentity.hurt(sourceentity.damageSources().generic(), 2.1474836E9F);
         sourceentity.hurt(sourceentity.damageSources().inFire(), 2.1474836E9F);
         sourceentity.hurt(sourceentity.damageSources().lightningBolt(), 2.1474836E9F);
         sourceentity.hurt(sourceentity.damageSources().onFire(), 2.1474836E9F);
         sourceentity.hurt(sourceentity.damageSources().lava(), 2.1474836E9F);
         sourceentity.hurt(sourceentity.damageSources().fellOutOfWorld(), 2.1474836E9F);
         sourceentity.clearFire();
         if (!sourceentity.level().isClientSide()) {
            sourceentity.discard();
         }
      }
   }
}
