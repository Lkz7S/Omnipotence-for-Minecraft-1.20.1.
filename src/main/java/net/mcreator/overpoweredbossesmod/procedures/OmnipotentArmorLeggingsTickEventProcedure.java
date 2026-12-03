package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class OmnipotentArmorLeggingsTickEventProcedure {
   public static void execute(Entity entity, ItemStack itemstack) {
      if (entity != null) {
         itemstack.setDamageValue(0);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 60, 255, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 60, 1, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.JUMP, 60, 10, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 10, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.removeEffect(MobEffects.HARM);
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.removeEffect(MobEffects.BAD_OMEN);
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.removeEffect(MobEffects.DIG_SLOWDOWN);
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.removeEffect(MobEffects.CONFUSION);
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.removeEffect(MobEffects.BLINDNESS);
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.removeEffect(MobEffects.UNLUCK);
         }
      }
   }
}
