package net.mcreator.theomnipotentmod.procedures;

import net.mcreator.theomnipotentmod.init.TheOmnipotentModModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class KuyInmainHandProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        if ((entity instanceof LivingEntity _livEnt && null != _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == TheOmnipotentModModItems.KUY.get() && entity instanceof Player) {
            Player _player = (Player)entity;
            if (!_player.level().isClientSide()) {
                _player.displayClientMessage((Component)Component.literal("\u00a7c\u00a7kdfsdfsjkfhsdjfhsdjfdhsgfjdsgfhjfgsdhfdgsfhdsgfdskhjfgdsfjhkdsgfdsjhkfgdkfh"), true);
            }
        }
    }
}

