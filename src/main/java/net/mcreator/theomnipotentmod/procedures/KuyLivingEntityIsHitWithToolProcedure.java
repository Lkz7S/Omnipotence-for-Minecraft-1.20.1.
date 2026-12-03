package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class KuyLivingEntityIsHitWithToolProcedure {
    public static void execute(double x, double z, Entity entity) {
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
        Entity _ent = entity;
        _ent.teleportTo(x, -250.0, z);
        if (_ent instanceof ServerPlayer _serverPlayer) {
            _serverPlayer.connection.teleport(x, -250.0, z, _ent.getYRot(), _ent.getXRot());
        }
        if (entity instanceof LivingEntity) {
            _entity = (LivingEntity)entity;
            _entity.addEffect(new MobEffectInstance(MobEffects.HARM, 60, 1000));
        }
        entity.hurt(entity.damageSources().fellOutOfWorld(), (entity instanceof LivingEntity && null != (_livEnt = (LivingEntity)entity) ? _livEnt.getMaxHealth() : -1.0f) / 1.0f);
    }
}

