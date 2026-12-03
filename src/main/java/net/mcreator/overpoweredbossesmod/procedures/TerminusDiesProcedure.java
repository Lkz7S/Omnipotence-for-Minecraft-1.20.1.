package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.entity.TerminusEntity;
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

public class TerminusDiesProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
      if (entity != null) {
         if (TheStrongestModVariables.MapVariables.get(world).DoesTerminusExist) {
            if (world instanceof ServerLevel _level) {
               Entity entityToSpawn = new TerminusEntity((EntityType<TerminusEntity>)TheStrongestModEntities.TERMINUS.get(), _level);
               entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
               if ((Object) entityToSpawn instanceof Mob _mobToSpawn) {
                  _mobToSpawn.finalizeSpawn(_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
               }

               world.addFreshEntity(entityToSpawn);
            }
         } else if (TheStrongestModVariables.MapVariables.get(world).TerminusLives > 0.0) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<TERMINUS> Not bad, mortal. You're only making me closer to freeing myself."), false);
               }
            }

            TheStrongestModVariables.MapVariables.get(world).TerminusLives--;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         } else {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList()
                     .broadcastSystemMessage(
                        Component.literal("<TERMINUS> IMPOSSIBLE!!! HOW COULD A MORTAL, LIKE YOU... BUT... IT DOESN'T MATTER."), false);
               }
            }

            TheEndOfTerminusProcedure.execute(world, x, y, z, entity);
         }
      }
   }
}
