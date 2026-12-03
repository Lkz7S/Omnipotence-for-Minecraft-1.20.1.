package net.mcreator.overpoweredbossesmod.procedures;

import java.util.HashMap;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.world.level.LevelAccessor;

public class KelenusgrowthCommandExecutedProcedure {
   public static void execute(LevelAccessor world, HashMap cmdparams) {
      if (cmdparams != null) {
         TheStrongestModVariables.MapVariables.get(world).EnchanterGrowth = (new Object() {
            double convert(String s) {
               try {
                  return Double.parseDouble(s.trim());
               } catch (Exception var3) {
                  return 0.0;
               }
            }
         }).convert(cmdparams.containsKey("0") ? cmdparams.get("0").toString() : "");
         TheStrongestModVariables.MapVariables.get(world).syncData(world);
      }
   }
}
