package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class OmniversalBladeToolInHandTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
      if (entity != null) {
         itemstack.getOrCreateTag().putBoolean("nbt_dmg_extension", true);
         itemstack.getOrCreateTag().putDouble("nbt_dmg_amount", 1.0);
         itemstack.getOrCreateTag().putDouble("nbt_dmg_digits", 21.0);
         itemstack.getOrCreateTag().putDouble("nbt_dmg_level", 3.0);
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 10000, false, false));
         }

         if (world instanceof ServerLevel _level) {
            _level.sendParticles(ParticleTypes.SMALL_FLAME, x, y, z, 5, 3.0, 3.0, 3.0, 1.0);
         }
      }
   }
}
