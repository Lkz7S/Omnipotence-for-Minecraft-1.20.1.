package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.Util;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.server.ServerLifecycleHooks;

public class XtrotostOnInitialEntitySpawnProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        MinecraftServer _mcserv;
        if (entity == null) {
            return;
        }
        Entity _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "weather thunder");
        }
        if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("Now, all you creatures, look at what this guy has done. He is destroying the entire Multiverse by sending me here. Of course, this world cannot handle my power, so good luck to you all :)"), false);
        }
        if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("<Xtrotost> I am above everything, including the God of Story and the Player. Don't even think about destroying me, because that's the stupidest idea you've ever thought of."), false);
        }
    }
}

