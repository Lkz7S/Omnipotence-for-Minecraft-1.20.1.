package net.mcreator.theomnipotentmod.procedures;

import net.mcreator.theomnipotentmod.init.TheOmnipotentModModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class TheCreatorDimensionOnPortalTickUpdateProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance((MobEffect)TheOmnipotentModModMobEffects.THE_CREATOR_EFFECT.get(), 60, 255, false, false));
        }
    }
}

