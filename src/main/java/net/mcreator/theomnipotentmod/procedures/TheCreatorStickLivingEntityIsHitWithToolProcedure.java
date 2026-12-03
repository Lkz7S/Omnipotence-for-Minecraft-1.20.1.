package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class TheCreatorStickLivingEntityIsHitWithToolProcedure {
    public static void execute(Entity entity) {
        LivingEntity _livEnt;
        LivingEntity _livEnt2;
        if (entity == null) {
            return;
        }
        if ((entity instanceof LivingEntity && null != (_livEnt2 = (LivingEntity)entity) ? _livEnt2.getMaxHealth() : -1.0f) == (entity instanceof LivingEntity && null != (_livEnt = (LivingEntity)entity) ? _livEnt.getMaxHealth() : -1.0f)) {
            LivingEntity _livEnt3;
            if (entity instanceof LivingEntity _entity) {
                _entity.setHealth(0.0f);
            }
            entity.hurt(entity.damageSources().fellOutOfWorld(), (entity instanceof LivingEntity && null != (_livEnt3 = (LivingEntity)entity) ? _livEnt3.getMaxHealth() : -1.0f) / 1.0f);
            if (!entity.level().isClientSide()) {
                entity.discard();
            }
        }
    }
}

