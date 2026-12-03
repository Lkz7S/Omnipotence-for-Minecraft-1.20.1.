package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

public class OmegaPickaxeItem extends PickaxeItem {
   public OmegaPickaxeItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return 62800;
         }

         @Override
         public float getSpeed() {
            return 240.0F;
         }

         @Override
         public float getAttackDamageBonus() {
            return 198.0F;
         }

         @Override
         public int getLevel() {
            return 82;
         }

         @Override
         public int getEnchantmentValue() {
            return 1400;
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.OMEGA.get())});
         }
      }, 1, -3.0F, new Properties());
   }
}
