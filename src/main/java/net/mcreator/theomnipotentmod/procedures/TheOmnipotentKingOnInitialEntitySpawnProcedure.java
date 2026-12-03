package net.mcreator.theomnipotentmod.procedures;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import java.util.Comparator;
import net.minecraft.Util;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.server.ServerLifecycleHooks;

public class TheOmnipotentKingOnInitialEntitySpawnProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        Entity entity;
        MinecraftServer _mcserv;
        if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("You're a fucking idiot for sending me here. Almost all life in this universe will perish because of you, you idiot."), false);
        }
        if ((entity = (Entity)world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)9999.0, (double)9999.0, (double)9999.0), e -> true).stream().sorted(new Object(){

            Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
            }
        }.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof LivingEntity) {
            LivingEntity _entity = (LivingEntity)entity;
            _entity.hurt(new DamageSource(_entity.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("the_omnipotent_mod", "i_am_omnipotent_god")))), 1.0E7f);
        }
    }
}

