package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.util.RandomSource;
import net.mcreator.overpoweredbossesmod.entity.AncientGuardianEntity;
import net.mcreator.overpoweredbossesmod.entity.WitherGodEntity;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;

public class SealOfUnimaginablePowerLivingEntityIsHitWithItemProcedure {
   public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
      if (entity != null) {
         if (entity instanceof AncientGuardianEntity) {
            if (itemstack.hurt(1, RandomSource.create(), null)) {
               itemstack.shrink(1);
               itemstack.setDamageValue(0);
            }

            TheStrongestModVariables.MapVariables.get(world).DoesExistAncientGuardian = false;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         } else if (entity instanceof WitherGodEntity) {
            if (itemstack.hurt(1, RandomSource.create(), null)) {
               itemstack.shrink(1);
               itemstack.setDamageValue(0);
            }

            TheStrongestModVariables.MapVariables.get(world).DoesExistWitherGod = false;
            TheStrongestModVariables.MapVariables.get(world).syncData(world);
         }
      }
   }
}
