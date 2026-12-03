package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class OmnipotentArmorHelmetTickEventProcedure {
   public static void execute(Entity entity, ItemStack itemstack) {
      if (entity != null) {
         itemstack.setDamageValue(0);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 60, 255, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 60, 255, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.removeEffect(MobEffects.WITHER);
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.removeEffect(MobEffects.POISON);
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.removeEffect(MobEffects.HUNGER);
         }
      }
   }
}
