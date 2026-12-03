package net.mcreator.theomnipotentmod.procedures;

import javax.annotation.Nullable;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class NaviemSwordWhenInMainHandProcedure {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            NaviemSwordWhenInMainHandProcedure.execute((Event)event, (Entity)event.player);
        }
    }

    public static void execute(Entity entity) {
        NaviemSwordWhenInMainHandProcedure.execute(null, entity);
    }

    private static void execute(@Nullable Event event, Entity entity) {
        LivingEntity _livEnt;
        if (entity == null) {
            return;
        }
        if (((entity instanceof LivingEntity _mao ? _mao.getMainHandItem() : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.NAVIEM_SWORD.get() || (entity instanceof LivingEntity _peito ? _peito.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_CHESTPLATE.get()) && entity instanceof Player _player) {
            _player.getAbilities().mayfly = true;
            _player.onUpdateAbilities();
        }
        if ((entity instanceof LivingEntity && null != (_livEnt = (LivingEntity)entity) ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.NAVIEM_SWORD.get()) {
            LivingEntity _entity;
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 60, 10000, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 25, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.HEAL, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 60, 15, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.SATURATION, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.LUCK, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 60, 255, false, false));
            }
        }
        if ((entity instanceof LivingEntity && null != (_livEnt = (LivingEntity)entity) ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.NAVIEM_SWORD.get()) {
            Entity _ent = entity;
            if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "kill @e");
            }
        }
    }
}

