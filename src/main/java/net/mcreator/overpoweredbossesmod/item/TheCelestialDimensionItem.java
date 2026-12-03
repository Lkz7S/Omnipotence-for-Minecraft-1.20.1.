package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.block.TheCelestialDimensionPortalBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class TheCelestialDimensionItem extends Item {
   public TheCelestialDimensionItem() {
      super(new Properties().durability(64));
   }

   @Override
   public InteractionResult useOn(UseOnContext context) {
      Player entity = context.getPlayer();
      BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
      ItemStack itemstack = context.getItemInHand();
      Level world = context.getLevel();
      if (!entity.mayUseItemAt(pos, context.getClickedFace(), itemstack)) {
         return InteractionResult.FAIL;
      } else {
         int x = pos.getX();
         int y = pos.getY();
         int z = pos.getZ();
         boolean success = false;
         if (world.isEmptyBlock(pos)) {
            TheCelestialDimensionPortalBlock.portalSpawn(world, pos);
            itemstack.hurtAndBreak(1, entity, c -> c.broadcastBreakEvent(context.getHand()));
            success = true;
         }

         return success ? InteractionResult.SUCCESS : InteractionResult.FAIL;
      }
   }
}
