package net.mcreator.overpoweredbossesmod.procedures;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class OmniGodEntityIsHurtProcedure {
   public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
      if (entity != null && sourceentity != null) {
         if (TheStrongestModVariables.WorldVariables.get(world).OmnipotentHeart > 0.0) {
            if (entity instanceof LivingEntity _entity) {
               _entity.setHealth(2.1474836E9F);
            }
         } else if (0.001 > TheStrongestModVariables.MapVariables.get(world).OmniGodHP) {
            if (entity instanceof LivingEntity _entity) {
               _entity.setHealth(0.0F);
            }
         } else if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()
            == TheStrongestModItems.PARADEISOS.get()) {
            TheStrongestModVariables.MapVariables.get(world).OmniGodHP = TheStrongestModVariables.MapVariables.get(world).OmniGodHP
               - 1.0 / Math.pow(10.0, 1.215742192E9);
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         }
      }
   }
}
