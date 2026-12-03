package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class OmnipotentQueenOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (world instanceof Level _level && !_level.isClientSide()) {
            _level.explode(null, x + 4.0, y + 2.0, z + 4.0, 4.0f, Level.ExplosionInteraction.TNT);
        }
    }
}

