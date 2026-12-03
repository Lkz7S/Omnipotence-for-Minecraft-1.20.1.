package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModBlocks;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

public class CosmicSwordItem extends SwordItem {
   public CosmicSwordItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return 6280;
         }

         @Override
         public float getSpeed() {
            return 24.0F;
         }

         @Override
         public float getAttackDamageBonus() {
            return 58.0F;
         }

         @Override
         public int getLevel() {
            return 20;
         }

         @Override
         public int getEnchantmentValue() {
            return 140;
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModBlocks.STAR_CLUSTER.get())});
         }
      }, 3, -3.0F, new Properties());
   }
}
