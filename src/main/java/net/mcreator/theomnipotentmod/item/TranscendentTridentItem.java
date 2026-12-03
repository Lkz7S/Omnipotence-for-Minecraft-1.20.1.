package net.mcreator.theomnipotentmod.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.mcreator.theomnipotentmod.entity.TranscendentTridentEntity;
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
import net.minecraft.world.level.block.Blocks;

public class TranscendentTridentItem
extends Item {
    public TranscendentTridentItem() {
        super(new Item.Properties().durability(100));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
        entity.startUsingItem(hand);
        return new InteractionResultHolder(InteractionResult.SUCCESS, (Object)entity.getItemInHand(hand));
    }

    @Override
    public UseAnim getUseAnimation(ItemStack itemstack) {
        return UseAnim.SPEAR;
    }

    @Override
    public int getUseDuration(ItemStack itemstack) {
        return 72000;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot equipmentSlot) {
        if (equipmentSlot == EquipmentSlot.MAINHAND) {
            ImmutableMultimap.Builder builder = ImmutableMultimap.builder();
            builder.putAll(super.getDefaultAttributeModifiers(equipmentSlot));
            builder.put((Object)Attributes.ATTACK_DAMAGE, (Object)new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Tool modifier", Double.POSITIVE_INFINITY, AttributeModifier.Operation.ADDITION));
            builder.put((Object)Attributes.ATTACK_SPEED, (Object)new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", 1.6, AttributeModifier.Operation.ADDITION));
            return builder.build();
        }
        return super.getDefaultAttributeModifiers(equipmentSlot);
    }

    @Override
    public void onUseTick(Level nivelDoUso, LivingEntity entityLiving, ItemStack itemstack, int count) {
        Level world = entityLiving.level();
        if (!world.isClientSide() && entityLiving instanceof ServerPlayer) {
            ServerPlayer entity = (ServerPlayer)entityLiving;
            double x = entity.getX();
            double y = entity.getY();
            double z = entity.getZ();
            ItemStack stack = ProjectileWeaponItem.getHeldProjectile((LivingEntity)entity, e -> e.getItem() == Blocks.COMMAND_BLOCK.asItem());
            if (stack == ItemStack.EMPTY) {
                for (int i = 0; i < entity.getInventory().items.size(); ++i) {
                    ItemStack teststack = (ItemStack)entity.getInventory().items.get(i);
                    if (teststack == null || teststack.getItem() != Blocks.COMMAND_BLOCK.asItem()) continue;
                    stack = teststack;
                    break;
                }
            }
            if (entity.getAbilities().instabuild || stack != ItemStack.EMPTY) {
                TranscendentTridentEntity entityarrow = TranscendentTridentEntity.shoot(world, (LivingEntity)entity, world.getRandom(), 100.0f, 10000.0, 500);
                itemstack.hurtAndBreak(1, (LivingEntity)entity, e -> e.broadcastBreakEvent(entity.getUsedItemHand()));
                if (entity.getAbilities().instabuild) {
                    entityarrow.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
                } else if (new ItemStack((ItemLike)Blocks.COMMAND_BLOCK).isDamageableItem()) {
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

