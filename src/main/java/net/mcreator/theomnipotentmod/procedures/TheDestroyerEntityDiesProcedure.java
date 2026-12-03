package net.mcreator.theomnipotentmod.procedures;

import javax.annotation.Nullable;
import net.mcreator.theomnipotentmod.entity.TheDestroyerEntity;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class TheDestroyerEntityDiesProcedure {
    @SubscribeEvent
    public static void onEntityDeath(LivingDeathEvent event) {
        if (event != null && event.getEntity() != null) {
            TheDestroyerEntityDiesProcedure.execute((Event)event, event.getEntity());
        }
    }

    public static void execute(Entity entity) {
        TheDestroyerEntityDiesProcedure.execute(null, entity);
    }

    private static void execute(@Nullable Event event, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof TheDestroyerEntity) {
            if (event != null && event.isCancelable()) {
                event.setCanceled(true);
            }
            Entity _ent = entity;
            if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "kill @a");
            }
        }
    }
}

