package net.mcreator.overpoweredbossesmod.item;

import java.util.List;
import net.mcreator.overpoweredbossesmod.procedures.SealOfUnimaginablePowerLivingEntityIsHitWithItemProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class SealOfUnimaginablePowerItem extends Item {
   public SealOfUnimaginablePowerItem() {
      super(new Properties().durability(3).fireResistant().rarity(Rarity.EPIC));
   }

   @Override
   public UseAnim getUseAnimation(ItemStack itemstack) {
      return UseAnim.EAT;
   }

   @OnlyIn(Dist.CLIENT)
   @Override
   public boolean isFoil(ItemStack itemstack) {
      return true;
   }

   @Override
   public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, world, list, flag);
      list.add(Component.literal("Seal omnipotent-level creature's powers and lives"));
      list.add(Component.literal("to make them one step closer to being mortal."));
   }

   @Override
   public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
      SealOfUnimaginablePowerLivingEntityIsHitWithItemProcedure.execute(entity.level(), entity, itemstack);
      return retval;
   }
}
