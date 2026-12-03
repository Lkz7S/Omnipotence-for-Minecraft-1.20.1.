package net.mcreator.overpoweredbossesmod.item;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class LegendsGreatswordItem extends SwordItem {
   public LegendsGreatswordItem() {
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
            return 127998.0F;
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
            return Ingredient.EMPTY;
         }
      }, 3, 96.0F, new Properties().fireResistant());
   }

   @Override
   public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, world, list, flag);
      list.add(Component.literal("As you hold this blade"));
      list.add(
         Component.literal(
            "you begin to feel a strange feeling that you've never felt before. \"I can fufill your dream.\" you hear. Whispers. Could it be from this sword? You don't know. But whatever it is"
         )
      );
      list.add(Component.literal("it makes you feel... Different."));
   }

   @OnlyIn(Dist.CLIENT)
   @Override
   public boolean isFoil(ItemStack itemstack) {
      return true;
   }
}
