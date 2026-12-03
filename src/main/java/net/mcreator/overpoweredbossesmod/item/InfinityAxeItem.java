package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTabs;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

public class InfinityAxeItem extends AxeItem {
   public InfinityAxeItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return 0;
         }

         @Override
         public float getSpeed() {
            return 128000.0F;
         }

         @Override
         public float getAttackDamageBonus() {
            return 2.0E7F;
         }

         @Override
         public int getLevel() {
            return 128000;
         }

         @Override
         public int getEnchantmentValue() {
            return 128000;
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.TRANSCENDENT_SHARD.get())});
         }
      }, 1.0F, 6.0F, new Properties().fireResistant());
   }
}
