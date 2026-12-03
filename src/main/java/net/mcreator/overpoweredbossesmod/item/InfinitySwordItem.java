package net.mcreator.overpoweredbossesmod.item;

import java.util.List;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTabs;
import net.mcreator.overpoweredbossesmod.procedures.InfinitySwordLivingEntityIsHitWithToolProcedure;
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

public class InfinitySwordItem extends SwordItem {
   public InfinitySwordItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return 0;
         }

         @Override
         public float getSpeed() {
            return 2.1474836E9F;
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
      }, 3, 96.0F, new Properties().fireResistant());
   }

   @Override
   public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
      InfinitySwordLivingEntityIsHitWithToolProcedure.execute(entity);
      return retval;
   }

   @Override
   public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, world, list, flag);
      list.add(Component.literal("+1000000 Out of world damage"));
      list.add(Component.literal("+Wither 5000 30 sec"));
      list.add(Component.literal("+Poison 5000 30 sec"));
      list.add(
         Component.literal(
            "The first infinity weapon in all of existence, the Infinity Sword was created to defeat the God-Tier bosses. It was created by a legendary mortal, known across the omniverse to be the strongest mortal to ever live. Even the omnipotent beings feared this being, as he would find the one way to reach the peak of power."
         )
      );
   }
}
