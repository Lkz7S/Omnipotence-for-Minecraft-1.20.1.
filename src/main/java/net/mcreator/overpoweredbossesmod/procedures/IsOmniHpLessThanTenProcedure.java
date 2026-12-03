package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.world.level.LevelAccessor;

public class IsOmniHpLessThanTenProcedure {
   public static boolean execute(LevelAccessor world) {
      return TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart < 95.0;
   }
}
