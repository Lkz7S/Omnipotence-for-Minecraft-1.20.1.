package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

public class FlamingPickaxeItem extends PickaxeItem {
   public FlamingPickaxeItem() {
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
            return 8.0F;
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
      }, 1, -3.0F, new Properties());
   }
}
