package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class StairwayToHeavenOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (world instanceof Level _level && !_level.isClientSide()) {
            _level.explode(null, x + 5.0, y + 2.5, z + 5.0, 5.0f, Level.ExplosionInteraction.TNT);
        }
    }
}

