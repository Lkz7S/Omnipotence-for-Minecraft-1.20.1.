package net.mcreator.overpoweredbossesmod.item;

import net.mcreator.overpoweredbossesmod.entity.TranscendentBowEntity;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTabs;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow.Pickup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class TranscendentBowItem extends Item {
   public TranscendentBowItem() {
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
         ItemStack stack = ProjectileWeaponItem.getHeldProjectile(entity, e -> e.getItem() == TheStrongestModItems.TRANSCENDENT_ARROW.get());
         if (stack == ItemStack.EMPTY) {
            for (int i = 0; i < entity.getInventory().items.size(); i++) {
               ItemStack teststack = (ItemStack)entity.getInventory().items.get(i);
               if (teststack != null && teststack.getItem() == TheStrongestModItems.TRANSCENDENT_ARROW.get()) {
                  stack = teststack;
                  break;
               }
            }
         }

         if (entity.getAbilities().instabuild || stack != ItemStack.EMPTY) {
            TranscendentBowEntity entityarrow = TranscendentBowEntity.shoot(world, entity, world.getRandom(), 3.0F, 5000.0, 10);
            itemstack.hurtAndBreak(1, entity, e -> e.broadcastBreakEvent(entity.getUsedItemHand()));
            if (entity.getAbilities().instabuild) {
               entityarrow.pickup = Pickup.CREATIVE_ONLY;
            } else if (new ItemStack((ItemLike)TheStrongestModItems.TRANSCENDENT_ARROW.get()).isDamageableItem()) {
               if (stack.hurt(1, world.getRandom(), entity)) {
                  stack.shrink(1);
                  stack.setDamageValue(0);
                  if (stack.isEmpty()) {
                     entity.getInventory().removeItem(stack);
                  }
               }
            } else {
               stack.shrink(1);
               if (stack.isEmpty()) {
                  entity.getInventory().removeItem(stack);
               }
            }
         }
      }
   }
}
