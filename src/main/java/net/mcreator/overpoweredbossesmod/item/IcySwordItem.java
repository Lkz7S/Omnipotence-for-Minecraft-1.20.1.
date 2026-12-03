package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.procedures.IcyPickaxeBlockDestroyedWithToolProcedure;
import net.mcreator.overpoweredbossesmod.procedures.IcySwordLivingEntityIsHitWithToolProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class IcySwordItem extends SwordItem {
   public IcySwordItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return 1741;
         }

         @Override
         public float getSpeed() {
            return 14.0F;
         }

         @Override
         public float getAttackDamageBonus() {
            return 22.0F;
         }

         @Override
         public int getLevel() {
            return 8;
         }

         @Override
         public int getEnchantmentValue() {
            return 56;
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.ULTRA_ICE.get())});
         }
      }, 3, -3.0F, new Properties());
   }

   @Override
   public boolean mineBlock(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
      boolean retval = super.mineBlock(itemstack, world, blockstate, pos, entity);
      IcyPickaxeBlockDestroyedWithToolProcedure.execute(world, (double)pos.getX(), (double)pos.getY(), (double)pos.getZ());
      return retval;
   }

   @Override
   public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
      IcySwordLivingEntityIsHitWithToolProcedure.execute(entity);
      return retval;
   }
}
