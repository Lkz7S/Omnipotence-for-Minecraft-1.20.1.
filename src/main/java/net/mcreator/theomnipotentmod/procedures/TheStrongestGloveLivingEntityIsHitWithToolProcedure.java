package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class TheStrongestGloveLivingEntityIsHitWithToolProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt;
        LivingEntity _livEnt2;
        if (entity == null) {
            return;
        }
        if ((entity instanceof LivingEntity && null != (_livEnt2 = (LivingEntity)entity) ? _livEnt2.getMaxHealth() : -1.0f) == (entity instanceof LivingEntity && null != (_livEnt = (LivingEntity)entity) ? _livEnt.getMaxHealth() : -1.0f)) {
            if (entity instanceof LivingEntity _entity) {
                _entity.setHealth(0.0f);
            }
            if (world instanceof Level _level && !_level.isClientSide()) {
                _level.explode(null, x, y, z, 4.0f, Level.ExplosionInteraction.NONE);
            }
        }
    }
}

