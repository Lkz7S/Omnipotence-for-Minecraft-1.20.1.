package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class StairwayToHeavenFinalFormOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        Entity _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "kill @a");
        }
        if (world instanceof Level _level && !_level.isClientSide()) {
            _level.explode(null, x, y + 1.0, z, 5.0f, Level.ExplosionInteraction.TNT);
        }
    }
}

