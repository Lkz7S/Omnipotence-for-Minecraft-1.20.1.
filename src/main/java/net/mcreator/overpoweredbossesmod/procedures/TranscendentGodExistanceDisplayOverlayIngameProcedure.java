package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.world.level.LevelAccessor;

public class TranscendentGodExistanceDisplayOverlayIngameProcedure {
   public static boolean execute(LevelAccessor world) {
      return TheStrongestModVariables.MapVariables.get(world).DoesExistTranscendentGod;
   }
}
