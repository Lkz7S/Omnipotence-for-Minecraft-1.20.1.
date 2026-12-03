package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.Util;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.server.ServerLifecycleHooks;

public class GreenTeaLivingEntityIsHitWithToolProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        LivingEntity _livEnt;
        LivingEntity _entity;
        if (entity == null) {
            return;
        }
        if (!entity.level().isClientSide()) {
            entity.discard();
        }
        if (entity instanceof LivingEntity) {
            _entity = (LivingEntity)entity;
            _entity.removeAllEffects();
        }
        if (entity instanceof LivingEntity) {
            _entity = (LivingEntity)entity;
            _entity.setHealth(0.0f);
        }
        entity.hurt(entity.damageSources().fellOutOfWorld(), (entity instanceof LivingEntity && null != (_livEnt = (LivingEntity)entity) ? _livEnt.getMaxHealth() : -1.0f) / 1.0f);
        if (entity instanceof LivingEntity) {
            _entity = (LivingEntity)entity;
            _entity.addEffect(new MobEffectInstance(MobEffects.HARM, 60, 1000, false, false));
        }
        Entity _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "kill @e");
        }
        for (int index0 = 0; index0 < 5; ++index0) {
            MinecraftServer _mcserv;
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:stone Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:grass Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:dirt Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:cobblestone Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:planks Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:sapling Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:bedrock Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:flowing_water Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:water Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:flowing_lava Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:lava Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:sand Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:gravel Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:ore Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:log Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:leaves Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:this object Has Banned"), false);
            }
            if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
                _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:id 986:839#mod1472 Has Banned"), false);
            }
            if (world.isClientSide() || (_mcserv = ServerLifecycleHooks.getCurrentServer()) == null) continue;
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("minecraft:id 345:762#mod9543 Has Banned"), false);
        }
    }
}

