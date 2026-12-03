package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

public class AbyssalPickaxeItem extends PickaxeItem {
   public AbyssalPickaxeItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return 0;
         }

         @Override
         public float getSpeed() {
            return 24000.0F;
         }

         @Override
         public float getAttackDamageBonus() {
            return 1998.0F;
         }

         @Override
         public int getLevel() {
            return 150;
         }

         @Override
         public int getEnchantmentValue() {
            return 140;
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.ABYSSAL.get())});
         }
      }, 1, -2.0F, new Properties());
   }
}
