package net.mcreator.theomnipotentmod.procedures;

import javax.annotation.Nullable;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class TranscendentArmorScriptProcedure {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            TranscendentArmorScriptProcedure.execute((Event)event, (Entity)event.player);
        }
    }

    public static void execute(Entity entity) {
        TranscendentArmorScriptProcedure.execute(null, entity);
    }

    private static void execute(@Nullable Event event, Entity entity) {
        LivingEntity _entGetArmor;
        LivingEntity _entGetArmor2;
        LivingEntity _entGetArmor3;
        LivingEntity _entGetArmor4;
        if (entity == null) {
            return;
        }
        if ((entity instanceof LivingEntity && null != (_entGetArmor4 = (LivingEntity)entity) ? _entGetArmor4.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.TRANSCENDENT_HELMET.get() && (entity instanceof LivingEntity && null != (_entGetArmor3 = (LivingEntity)entity) ? _entGetArmor3.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.TRANSCENDENT_CHESTPLATE.get() && (entity instanceof LivingEntity && null != (_entGetArmor2 = (LivingEntity)entity) ? _entGetArmor2.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.TRANSCENDENT_LEGGINGS.get() && (entity instanceof LivingEntity && null != (_entGetArmor = (LivingEntity)entity) ? _entGetArmor.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.TRANSCENDENT_BOOTS.get()) {
            LivingEntity _entity;
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 10));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 255));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.HEAL, 60, 255));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 255));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60, 255));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 60, 50));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 60, 255));
            }
        }
    }
}

