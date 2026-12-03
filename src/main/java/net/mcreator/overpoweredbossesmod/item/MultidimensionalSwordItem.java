package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModBlocks;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

public class MultidimensionalSwordItem extends SwordItem {
   public MultidimensionalSwordItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return 6280;
         }

         @Override
         public float getSpeed() {
            return 25.0F;
         }

         @Override
         public float getAttackDamageBonus() {
            return 63.0F;
         }

         @Override
         public int getLevel() {
            return 25;
         }

         @Override
         public int getEnchantmentValue() {
            return 140;
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModBlocks.MULTI_DIMENSIONAL_MATTER.get())});
         }
      }, 3, -3.0F, new Properties());
   }
}
