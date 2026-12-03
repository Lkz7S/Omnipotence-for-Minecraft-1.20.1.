package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.Util;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.server.ServerLifecycleHooks;

public class VillagerGodOnInitialEntitySpawnProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        MinecraftServer _mcserv;
        if (entity == null) {
            return;
        }
        Entity _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "weather thunder");
        }
        _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "kill @e");
        }
        if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("I AM THE VILLAGE GOD!!"), false);
        }
    }
}

