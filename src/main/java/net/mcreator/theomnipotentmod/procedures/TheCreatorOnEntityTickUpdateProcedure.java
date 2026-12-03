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

public class TheCreatorOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        Entity entity = world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)9999.0, (double)9999.0, (double)9999.0), e -> true).stream().sorted(new Object(){

            Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
            }
        }.compareDistOf(x, y, z)).findFirst().orElse(null);
        if (entity instanceof LivingEntity) {
            LivingEntity _entity = (LivingEntity)entity;
            _entity.addEffect(new MobEffectInstance((MobEffect)TheOmnipotentModModMobEffects.THE_CREATOR_EFFECT.get(), 60, 255, false, false));
        }
    }
}

