package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.procedures.IcyHoeRightclickedOnBlockProcedure;
import net.mcreator.overpoweredbossesmod.procedures.IcyPickaxeBlockDestroyedWithToolProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class IcyHoeItem extends HoeItem {
   public IcyHoeItem() {
      super(new Tier() {
         @Override
         public int getUses() {
            return 1741;
         }

         @Override
         public float getSpeed() {
            return 14.0F;
         }

         @Override
         public float getAttackDamageBonus() {
            return 6.0F;
         }

         @Override
         public int getLevel() {
            return 8;
         }

         @Override
         public int getEnchantmentValue() {
            return 56;
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.ULTRA_ICE.get())});
         }
      }, 0, -3.0F, new Properties());
   }

   @Override
   public boolean mineBlock(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
      boolean retval = super.mineBlock(itemstack, world, blockstate, pos, entity);
      IcyPickaxeBlockDestroyedWithToolProcedure.execute(world, (double)pos.getX(), (double)pos.getY(), (double)pos.getZ());
      return retval;
   }

   @Override
   public InteractionResult useOn(UseOnContext context) {
      super.useOn(context);
      IcyHoeRightclickedOnBlockProcedure.execute(
         context.getLevel(), (double)context.getClickedPos().getX(), (double)context.getClickedPos().getY(), (double)context.getClickedPos().getZ()
      );
      return InteractionResult.SUCCESS;
   }
}
