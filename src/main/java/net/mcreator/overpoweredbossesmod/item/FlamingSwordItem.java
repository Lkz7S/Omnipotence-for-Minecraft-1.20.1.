package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.procedures.FlamingSwordLivingEntityIsHitWithToolProcedure;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

public class FlamingSwordItem extends SwordItem {
   public FlamingSwordItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return 2380;
         }

         @Override
         public float getSpeed() {
            return 16.0F;
         }

         @Override
         public float getAttackDamageBonus() {
            return 28.0F;
         }

         @Override
         public int getLevel() {
            return 10;
         }

         @Override
         public int getEnchantmentValue() {
            return 70;
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.ULTRA_FLAMES.get())});
         }
      }, 3, -3.0F, new Properties());
   }

   @Override
   public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
      FlamingSwordLivingEntityIsHitWithToolProcedure.execute(entity);
      return retval;
   }
}
