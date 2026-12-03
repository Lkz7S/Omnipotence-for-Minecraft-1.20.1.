package net.mcreator.overpoweredbossesmod.item;

import java.util.List;
import net.mcreator.overpoweredbossesmod.entity.FlamingBowEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow.Pickup;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class FlamingBowItem extends Item {
   public FlamingBowItem() {
      super(new Properties().stacksTo(1));
   }

   @Override
   public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
      entity.startUsingItem(hand);
      return new InteractionResultHolder(InteractionResult.SUCCESS, entity.getItemInHand(hand));
   }

   @Override
   public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, world, list, flag);
      list.add(Component.literal("Created from magical flames"));
      list.add(Component.literal("this bow requires no arrow."));
   }

   @Override
   public UseAnim getUseAnimation(ItemStack itemstack) {
      return UseAnim.BOW;
   }

   @Override
   public int getUseDuration(ItemStack itemstack) {
      return 72000;
   }

   @OnlyIn(Dist.CLIENT)
   @Override
   public boolean isFoil(ItemStack itemstack) {
      return true;
   }

   @Override
   public void releaseUsing(ItemStack itemstack, Level world, LivingEntity entityLiving, int timeLeft) {
      if (!world.isClientSide() && entityLiving instanceof ServerPlayer entity) {
         double x = entity.getX();
         double y = entity.getY();
         double z = entity.getZ();
         FlamingBowEntity entityarrow = FlamingBowEntity.shoot(world, entity, world.getRandom(), 2.0F, 15.0, 5);
         itemstack.hurtAndBreak(1, entity, e -> e.broadcastBreakEvent(entity.getUsedItemHand()));
         entityarrow.pickup = Pickup.DISALLOWED;
      }
   }
}
