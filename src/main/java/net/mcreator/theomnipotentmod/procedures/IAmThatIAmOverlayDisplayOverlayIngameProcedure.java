package net.mcreator.theomnipotentmod.procedures;

import net.mcreator.theomnipotentmod.init.TheOmnipotentModModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class IAmThatIAmOverlayDisplayOverlayIngameProcedure {
    public static boolean execute(Entity entity) {
        LivingEntity _livEnt;
        if (entity == null) {
            return false;
        }
        return entity instanceof LivingEntity && null != (_livEnt = (LivingEntity)entity) ? _livEnt.hasEffect((MobEffect)TheOmnipotentModModMobEffects.I_AM_THAT_I_AM_EFFECT.get()) : false;
    }
}

