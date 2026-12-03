package net.mcreator.theomnipotentmod.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.mcreator.theomnipotentmod.entity.TranscendentBowEntity;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModItems;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModTabs;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class TranscendentBowItem
extends Item {
    public TranscendentBowItem() {
        super(new Item.Properties().stacksTo(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
        entity.startUsingItem(hand);
        return new InteractionResultHolder(InteractionResult.SUCCESS, (Object)entity.getItemInHand(hand));
    }

    @Override
    public UseAnim getUseAnimation(ItemStack itemstack) {
        return UseAnim.BOW;
    }

    @Override
    public int getUseDuration(ItemStack itemstack) {
        return 72000;
    }

    @OnlyIn(value=Dist.CLIENT)
    @Override
    public boolean isFoil(ItemStack itemstack) {
        return true;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        if (slot == EquipmentSlot.MAINHAND) {
            ImmutableMultimap.Builder builder = ImmutableMultimap.builder();
            builder.putAll(super.getDefaultAttributeModifiers(slot));
            builder.put((Object)Attributes.ATTACK_DAMAGE, (Object)new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Ranged item modifier", 127998.0, AttributeModifier.Operation.ADDITION));
            builder.put((Object)Attributes.ATTACK_SPEED, (Object)new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Ranged item modifier", -2.4, AttributeModifier.Operation.ADDITION));
            return builder.build();
        }
        return super.getDefaultAttributeModifiers(slot);
    }

    @Override
    public void onUseTick(Level nivelDoUso, LivingEntity entityLiving, ItemStack itemstack, int count) {
        Level world = entityLiving.level();
        if (!world.isClientSide() && entityLiving instanceof ServerPlayer) {
            ServerPlayer entity = (ServerPlayer)entityLiving;
            double x = entity.getX();
            double y = entity.getY();
            double z = entity.getZ();
            ItemStack stack = ProjectileWeaponItem.getHeldProjectile((LivingEntity)entity, e -> e.getItem() == TheOmnipotentModModItems.TRANSCENDENT_ARROW.get());
            if (stack == ItemStack.EMPTY) {
                for (int i = 0; i < entity.getInventory().items.size(); ++i) {
                    ItemStack teststack = (ItemStack)entity.getInventory().items.get(i);
                    if (teststack == null || teststack.getItem() != TheOmnipotentModModItems.TRANSCENDENT_ARROW.get()) continue;
                    stack = teststack;
                    break;
                }
            }
            if (entity.getAbilities().instabuild || stack != ItemStack.EMPTY) {
                TranscendentBowEntity entityarrow = TranscendentBowEntity.shoot(world, (LivingEntity)entity, world.getRandom(), 100.0f, 10000.0, 500);
                itemstack.hurtAndBreak(1, (LivingEntity)entity, e -> e.broadcastBreakEvent(entity.getUsedItemHand()));
                if (entity.getAbilities().instabuild) {
                    entityarrow.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
                } else if (new ItemStack((ItemLike)TheOmnipotentModModItems.TRANSCENDENT_ARROW.get()).isDamageableItem()) {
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
            entity.releaseUsingItem();
        }
    }
}

