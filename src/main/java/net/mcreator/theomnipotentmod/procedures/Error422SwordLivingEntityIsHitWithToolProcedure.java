package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;

public class Error422SwordLivingEntityIsHitWithToolProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        entity.hurt(entity.damageSources().fellOutOfWorld(), 1.0E7f);
    }
}

