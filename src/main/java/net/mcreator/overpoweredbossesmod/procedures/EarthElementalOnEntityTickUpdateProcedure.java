package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class EarthElementalOnEntityTickUpdateProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      if (Math.random() < 0.01 && world instanceof Level _level && !_level.isClientSide()) {
         _level.explode(null, x, y, z, 6.0F, Level.ExplosionInteraction.TNT);
      }
   }
}
