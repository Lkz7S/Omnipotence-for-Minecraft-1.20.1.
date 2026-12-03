package net.mcreator.theomnipotentmod.item;

import java.util.List;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModTabs;
import net.mcreator.theomnipotentmod.procedures.NaviemSwordLivingEntityIsHitWithToolProcedure;
import net.mcreator.theomnipotentmod.procedures.NaviemSwordWhenInMainHandProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;

public class NaviemSwordItem
extends TieredItem {
    public NaviemSwordItem() {
        super(new Tier(){

            @Override
            public int getUses() {
                return 0;
            }

            @Override
            public float getSpeed() {
                return 1.0f;
            }

            @Override
            public float getAttackDamageBonus() {
                return 127998.0f;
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
        }, new Item.Properties().fireResistant());
    }

    @Override
    public boolean isCorrectToolForDrops(BlockState blockstate) {
        int tier = 128000;
        if (tier < 3 && blockstate.is(BlockTags.NEEDS_DIAMOND_TOOL)) {
            return false;
        }
        if (tier < 2 && blockstate.is(BlockTags.NEEDS_IRON_TOOL)) {
            return false;
        }
        return tier < 1 && blockstate.is(BlockTags.NEEDS_STONE_TOOL) ? false : blockstate.is(BlockTags.MINEABLE_WITH_AXE) || blockstate.is(BlockTags.MINEABLE_WITH_HOE) || blockstate.is(BlockTags.MINEABLE_WITH_PICKAXE) || blockstate.is(BlockTags.MINEABLE_WITH_SHOVEL);
    }

    @Override
    public boolean canPerformAction(ItemStack stack, ToolAction toolAction) {
        return ToolActions.DEFAULT_AXE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_HOE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_SHOVEL_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_PICKAXE_ACTIONS.contains(toolAction) || ToolActions.DEFAULT_SWORD_ACTIONS.contains(toolAction);
    }

    @Override
    public float getDestroySpeed(ItemStack itemstack, BlockState blockstate) {
        return 128000.0f;
    }

    @Override
    public boolean mineBlock(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
        itemstack.hurtAndBreak(1, entity, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        return true;
    }

    @Override
    public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
        itemstack.hurtAndBreak(2, entity, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
        NaviemSwordLivingEntityIsHitWithToolProcedure.execute((Entity)entity);
        return true;
    }

    @Override
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, world, list, flag);
        list.add((Component)Component.literal("\u00a7c\u00a7l+DESTROY EVERYTHING EVEN THE CREATOR \u00a7b\u00a7l\n+Despawn every entity \u00a7e\u00a7l\n+The destructive power penetrates to the 26th dimension \u00a7a\u00a7l\n+Creatures destroyed by this sword will not be able to reach reality \u00a71\u00a7k\n+dshfadfkjgfjhsgashjkbfdhjvfkadhfgahkfdhsgfshfshjdgskhjdafsdskhjgadshjgafhgshfgdshfjadsdshjfdsfasfshgfajhgfshgfaghfdgdfsdfsd \u00a7c\u00a7m\u00a7l\nI SEE YOU \u00a77\nWhen in Main Hand: \u00a72\n TREE(3) Attack Damage \n TREE(3) Attack Speed"));
    }

    @Override
    public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(itemstack, world, entity, slot, selected);
        if (selected) {
            NaviemSwordWhenInMainHandProcedure.execute(entity);
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    @Override
    public boolean isFoil(ItemStack itemstack) {
        return true;
    }
}

