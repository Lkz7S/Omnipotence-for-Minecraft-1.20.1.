package net.mcreator.theomnipotentmod.procedures;

import javax.annotation.Nullable;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModItems;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class ImmortalArmor2Procedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingAttackEvent event) {
        if (event != null && event.getEntity() != null) {
            ImmortalArmor2Procedure.execute((Event)event, event.getEntity());
        }
    }

    public static void execute(Entity entity) {
        ImmortalArmor2Procedure.execute(null, entity);
    }

    private static void execute(@Nullable Event event, Entity entity) {
        if (entity == null) {
            return;
        }
        if (((entity instanceof LivingEntity _entGetArmor && null != _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_HELMET.get() && (entity instanceof LivingEntity _entGetArmor && null != _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_CHESTPLATE.get() && (entity instanceof LivingEntity _entGetArmor && null != _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_LEGGINGS.get() && (entity instanceof LivingEntity _entGetArmor && null != _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_BOOTS.get() || (entity instanceof LivingEntity _entGetArmor && null != _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.BOUNDLESS_HELMET.get() && (entity instanceof LivingEntity _entGetArmor && null != _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.BOUNDLESS_CHESTPLATE.get() && (entity instanceof LivingEntity _entGetArmor && null != _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.BOUNDLESS_LEGGINGS.get() && (entity instanceof LivingEntity _entGetArmor && null != _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.BOUNDLESS_BOOTS.get()) && entity instanceof Player) {
            if (event != null && event.isCancelable()) {
                event.setCanceled(true);
            }
            if (entity instanceof LivingEntity _entity) {
                _entity.setHealth(20.0f);
            }
        }
    }
}

