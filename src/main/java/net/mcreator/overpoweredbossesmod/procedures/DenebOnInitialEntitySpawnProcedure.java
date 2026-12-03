package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public class DenebOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world, double x, double z, Entity entity) {
      if (entity != null) {
         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 999999, 255, false, false));
         }

         if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 999999, 1000000, false, false));
         }

         entity.teleportTo(x, 200.0, z);
         if (entity instanceof ServerPlayer _serverPlayer) {
            _serverPlayer.connection.teleport(x, 200.0, z, entity.getYRot(), entity.getXRot());
         }

         TheStrongestModVariables.MapVariables.get(world).DoesExistDeneb = true;
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
         TheStrongestModVariables.WorldVariables.get(world).DenebHP = 400.0;
         TheStrongestModVariables.WorldVariables.get(world).syncData(world);
         entity.getPersistentData().putBoolean("nbt_hp_extension", true);
         entity.getPersistentData().putDouble("nbt_hp_amount", 3.0);
         entity.getPersistentData().putDouble("nbt_hp_digits", 24.0);
         entity.getPersistentData().putDouble("nbt_hp_level", 3.0);
      }
   }
}
