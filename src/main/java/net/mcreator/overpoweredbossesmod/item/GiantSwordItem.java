package net.mcreator.overpoweredbossesmod.item;

import java.util.List;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTabs;
import net.mcreator.overpoweredbossesmod.procedures.GiantSwordEntitySwingsItemProcedure;
import net.mcreator.overpoweredbossesmod.procedures.GiantSwordLivingEntityIsHitWithToolProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;

public class GiantSwordItem extends SwordItem {
   public GiantSwordItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return Integer.MAX_VALUE;
         }

         @Override
         public float getSpeed() {
            return 240.0F;
         }

         @Override
         public float getAttackDamageBonus() {
            return 2.1474836E9F;
         }

         @Override
         public int getLevel() {
            return Integer.MAX_VALUE;
         }

         @Override
         public int getEnchantmentValue() {
            return Integer.MAX_VALUE;
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.TRANSCENDENT_SHARD.get())});
         }
      }, 3, 6.0F, new Properties().fireResistant());
   }

   @Override
   public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
      GiantSwordLivingEntityIsHitWithToolProcedure.execute(entity, sourceentity);
      return retval;
   }

   @Override
   public boolean hasCraftingRemainingItem(ItemStack stack) {
      return true;
   }

   @Override
   public ItemStack getCraftingRemainingItem(ItemStack itemstack) {
      return new ItemStack(this);
   }

   @Override
   public boolean isRepairable(ItemStack itemstack) {
      return false;
   }

   @Override
   public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, world, list, flag);
      list.add(Component.literal("+30064771058 Damage at 5000+ XP Levels"));
      list.add(Component.literal("+500 Block range at 5000+ XP Levels"));
      list.add(Component.literal("+70000 damage to all entities in 500 block range at 5000+ levels"));
      list.add(
         Component.literal(
            "The Giant Sword is one of the largest swords in all of creation. Created by the strongest mortal to ever live, this sword was created to counter the Colossals, a species full of gigantic creatures. The Giant Sword counters these giants with its size."
         )
      );
   }

   @Override
   public boolean onEntitySwing(ItemStack itemstack, LivingEntity entity) {
      boolean retval = super.onEntitySwing(itemstack, entity);
      GiantSwordEntitySwingsItemProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
      return retval;
   }
}
