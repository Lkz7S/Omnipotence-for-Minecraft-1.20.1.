package net.mcreator.theomnipotentmod.procedures;

import java.util.Comparator;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class TheOmnipotentKingOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        Entity entity2;
        if (entity == null) {
            return;
        }
        Entity _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "kill @a");
        }
        _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "gamemode adventure @a");
        }
        if ((entity2 = (Entity)world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)999999.0, (double)999999.0, (double)999999.0), e -> true).stream().sorted(new Object(){

            Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
            }
        }.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof LivingEntity) {
            LivingEntity _entity = (LivingEntity)entity2;
            _entity.addEffect(new MobEffectInstance((MobEffect)TheOmnipotentModModMobEffects.THE_OMNIPOTENT_GOD_EFFECT.get(), 60, 255, false, false));
        }
    }
}

