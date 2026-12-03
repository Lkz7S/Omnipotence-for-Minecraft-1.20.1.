package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.world.level.LevelAccessor;

public class KelenusEntityDiesProcedure {
   public static void execute(LevelAccessor world) {
      TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth = 0.0;
      TheStrongestModVariables.MapVariables.get(world).syncData(world);
   }
}
