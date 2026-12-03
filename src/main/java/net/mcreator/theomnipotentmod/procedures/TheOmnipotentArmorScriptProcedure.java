package net.mcreator.theomnipotentmod.procedures;

import javax.annotation.Nullable;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class TheOmnipotentArmorScriptProcedure {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            TheOmnipotentArmorScriptProcedure.execute((Event)event, event.player.getX(), event.player.getY(), event.player.getZ(), (Entity)event.player);
        }
    }

    public static void execute(double x, double y, double z, Entity entity) {
        TheOmnipotentArmorScriptProcedure.execute(null, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, double x, double y, double z, Entity entity) {
        LivingEntity _entGetArmor;
        Entity _ent;
        LivingEntity _entGetArmor2;
        LivingEntity _entGetArmor3;
        LivingEntity _entGetArmor4;
        LivingEntity _entGetArmor5;
        if (entity == null) {
            return;
        }
        if (((entity instanceof LivingEntity _mao1 ? _mao1.getMainHandItem() : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.NAVIEM_SWORD.get() || (entity instanceof LivingEntity _peito ? _peito.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_CHESTPLATE.get() || (entity instanceof LivingEntity _mao2 ? _mao2.getMainHandItem() : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.GREEN_TEA.get()) && !new Object(){

            public boolean checkGamemode(Entity _ent) {
                if (_ent instanceof ServerPlayer _serverPlayer) {
                    return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.CREATIVE;
                }
                if (_ent.level().isClientSide() && _ent instanceof Player) {
                    Player _player = (Player)_ent;
                    return Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.CREATIVE;
                }
                return false;
            }
        }.checkGamemode(entity) && entity instanceof Player) {
            Player _player = (Player)entity;
            _player.getAbilities().mayfly = true;
            _player.onUpdateAbilities();
        }
        if ((entity instanceof LivingEntity && null != (_entGetArmor4 = (LivingEntity)entity) ? _entGetArmor4.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_HELMET.get() && (entity instanceof LivingEntity && null != (_entGetArmor5 = (LivingEntity)entity) ? _entGetArmor5.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_CHESTPLATE.get() && (entity instanceof LivingEntity && null != (_entGetArmor3 = (LivingEntity)entity) ? _entGetArmor3.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_LEGGINGS.get() && (entity instanceof LivingEntity && null != (_entGetArmor2 = (LivingEntity)entity) ? _entGetArmor2.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_BOOTS.get()) {
            LivingEntity _entity;
            _ent = entity;
            if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "gamerule doImmediateRespawn true");
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 60, 85, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.HEAL, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 255, false, false));
            }
            if (entity instanceof LivingEntity) {
                _entity = (LivingEntity)entity;
                _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 30, false, false));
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
        } else {
            _ent = entity;
            if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "gamerule doImmediateRespawn false");
            }
        }
        if ((entity instanceof LivingEntity && null != (_entGetArmor4 = (LivingEntity)entity) ? _entGetArmor4.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_HELMET.get() && (entity instanceof LivingEntity && null != (_entGetArmor5 = (LivingEntity)entity) ? _entGetArmor5.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_CHESTPLATE.get() && (entity instanceof LivingEntity && null != (_entGetArmor3 = (LivingEntity)entity) ? _entGetArmor3.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_LEGGINGS.get() && (entity instanceof LivingEntity && null != (_entGetArmor2 = (LivingEntity)entity) ? _entGetArmor2.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_BOOTS.get() && y < -64.0 || (entity instanceof LivingEntity && null != (_entGetArmor = (LivingEntity)entity) ? _entGetArmor.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.BOUNDLESS_CHESTPLATE.get() && y < -64.0) {
            Entity _ent2 = entity;
            _ent2.teleportTo(x, -60.0, z);
            if (_ent2 instanceof ServerPlayer _serverPlayer) {
                _serverPlayer.connection.teleport(x, -60.0, z, _ent2.getYRot(), _ent2.getXRot());
            }
        }
        if ((entity instanceof LivingEntity && null != (_entGetArmor4 = (LivingEntity)entity) ? _entGetArmor4.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_HELMET.get() && (entity instanceof LivingEntity && null != (_entGetArmor5 = (LivingEntity)entity) ? _entGetArmor5.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_CHESTPLATE.get() && (entity instanceof LivingEntity && null != (_entGetArmor3 = (LivingEntity)entity) ? _entGetArmor3.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_LEGGINGS.get() && (entity instanceof LivingEntity && null != (_entGetArmor2 = (LivingEntity)entity) ? _entGetArmor2.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.THE_OMNIPOTENT_BOOTS.get()) {
            LivingEntity _livEnt;
            float f = entity instanceof LivingEntity && null != (_livEnt = (LivingEntity)entity) ? _livEnt.getHealth() : -1.0f;
            if (f < 1.0f && entity instanceof LivingEntity) {
                LivingEntity _entity = (LivingEntity)entity;
                _entity.setHealth(20.0f);
            }
        }
    }
}

