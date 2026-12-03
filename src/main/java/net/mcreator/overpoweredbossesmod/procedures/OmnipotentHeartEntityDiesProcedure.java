package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.entity.OmnipotentHeartEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.server.ServerLifecycleHooks;

public class OmnipotentHeartEntityDiesProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart > 0.01) {
         if (world instanceof ServerLevel _level) {
            Entity entityToSpawn = new OmnipotentHeartEntity((EntityType<OmnipotentHeartEntity>)TheStrongestModEntities.OMNIPOTENT_HEART.get(), _level);
            entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
            if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
               _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            }

            world.addFreshEntity(entityToSpawn);
         }

         if (!world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal(
                        "<Omnipotent God> My core cannot be destroyed that easily. Easy as that. I only felt a few nonillion or so damage from that attack. Absolutely nothing to me, mortal."
                     ), false);
            }
         }
      }
   }
}
