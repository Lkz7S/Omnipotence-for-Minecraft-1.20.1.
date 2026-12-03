package net.mcreator.theomnipotentmod.procedures;

import javax.annotation.Nullable;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModItems;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class GreenTeaImmortalProcedure {
    @SubscribeEvent
    public static void onEntityDeath(LivingDeathEvent event) {
        if (event != null && event.getEntity() != null) {
            GreenTeaImmortalProcedure.execute((Event)event, event.getEntity());
        }
    }

    public static void execute(Entity entity) {
        GreenTeaImmortalProcedure.execute(null, entity);
    }

    private static void execute(@Nullable Event event, Entity entity) {
        if (entity == null) {
            return;
        }
        if ((entity instanceof LivingEntity _livEnt && null != _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.GREEN_TEA.get() && entity instanceof Player && event != null && event.isCancelable()) {
            event.setCanceled(true);
        }
    }
}

