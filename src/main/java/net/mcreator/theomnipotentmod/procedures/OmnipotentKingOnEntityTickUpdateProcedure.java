package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class OmnipotentKingOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        if (world instanceof Level _level && !_level.isClientSide()) {
            _level.explode(null, x + 3.0, y + 1.0, z + 3.0, 3.0f, Level.ExplosionInteraction.TNT);
        }
    }
}

