package net.mcreator.overpoweredbossesmod.item;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;

public class SuperPickaxeItem extends PickaxeItem {
   public SuperPickaxeItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return 1000;
         }

         @Override
         public float getSpeed() {
            return 23.0F;
         }

         @Override
         public float getAttackDamageBonus() {
            return 2.0F;
         }

         @Override
         public int getLevel() {
            return 19;
         }

         @Override
         public int getEnchantmentValue() {
            return 100;
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack(Blocks.NETHERITE_BLOCK), new ItemStack(Items.NETHER_STAR)});
         }
      }, 1, -3.0F, new Properties().fireResistant());
   }
}
