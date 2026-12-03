package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.world.level.LevelAccessor;

public class OmniElevenProcedure {
   public static boolean execute(LevelAccessor world) {
      return 0.0 < TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart
         && TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart < 86.0;
   }
}
