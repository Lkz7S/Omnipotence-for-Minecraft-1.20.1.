package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.level.LevelAccessor;

public class WaterElementalOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world) {
      world.getLevelData().setRaining(true);
   }
}
