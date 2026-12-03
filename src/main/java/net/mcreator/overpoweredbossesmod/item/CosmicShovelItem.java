package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModBlocks;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

public class CosmicShovelItem extends ShovelItem {
   public CosmicShovelItem() {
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
            return 18.0F;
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
      }, 1.0F, -3.0F, new Properties());
   }
}
