package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.world.level.LevelAccessor;

public class OmnipotentHeartOnInitialEntitySpawnProcedure {
   public static void execute(LevelAccessor world) {
      TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart = 100.0;
      TheStrongestModVariables.WorldVariables.get(world).syncData(world);
   }
}
