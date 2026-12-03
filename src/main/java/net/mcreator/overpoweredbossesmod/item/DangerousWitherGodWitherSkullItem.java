package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.entity.DangerousWitherGodWitherSkullEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow.Pickup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;

public class DangerousWitherGodWitherSkullItem extends Item {
   public DangerousWitherGodWitherSkullItem() {
      super(new Properties().stacksTo(1));
   }

   @Override
   public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
      entity.startUsingItem(hand);
      return new InteractionResultHolder(InteractionResult.SUCCESS, entity.getItemInHand(hand));
   }

   @Override
   public UseAnim getUseAnimation(ItemStack itemstack) {
      return UseAnim.BOW;
   }

   @Override
   public int getUseDuration(ItemStack itemstack) {
      return 72000;
   }

   @Override
   public void releaseUsing(ItemStack itemstack, Level world, LivingEntity entityLiving, int timeLeft) {
      if (!world.isClientSide() && entityLiving instanceof ServerPlayer entity) {
         double x = entity.getX();
         double y = entity.getY();
         double z = entity.getZ();
         DangerousWitherGodWitherSkullEntity entityarrow = DangerousWitherGodWitherSkullEntity.shoot(world, entity, world.getRandom(), 10.0F, 10000.0, 50);
         itemstack.hurtAndBreak(1, entity, e -> e.broadcastBreakEvent(entity.getUsedItemHand()));
         entityarrow.pickup = Pickup.DISALLOWED;
      }
   }
}
