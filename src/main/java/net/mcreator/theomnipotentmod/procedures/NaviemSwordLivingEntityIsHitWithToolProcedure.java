package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class NaviemSwordLivingEntityIsHitWithToolProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof LivingEntity _entity) {
            _entity.removeAllEffects();
        }
        if (!entity.level().isClientSide()) {
            entity.discard();
        }
        if (entity instanceof Player _player) {
            _player.giveExperiencePoints(-10000000);
        }
    }
}

