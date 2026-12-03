package net.mcreator.overpoweredbossesmod.procedures;

import java.util.HashMap;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class AbsorptionCommandExecutedProcedure {
   public static void execute(Entity entity, HashMap cmdparams) {
      if (entity != null && cmdparams != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1000, (int)(new Object() {
               double convert(String s) {
                  try {
                     return Double.parseDouble(s.trim());
                  } catch (Exception var3) {
                     return 0.0;
                  }
               }
            }).convert(cmdparams.containsKey("0") ? cmdparams.get("0").toString() : ""), false, false));
         }
      }
   }
}
