package net.mcreator.theomnipotentmod.procedures;

import java.util.Comparator;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class ErrorOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        Entity entity2;
        if (entity == null) {
            return;
        }
        Entity _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "clear @a");
        }
        if ((entity2 = (Entity)world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)99.0, (double)99.0, (double)99.0), e -> true).stream().sorted(new Object(){

            Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
            }
        }.compareDistOf(x, y, z)).findFirst().orElse(null)) instanceof LivingEntity) {
            LivingEntity _entity = (LivingEntity)entity2;
            _entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 255, false, false));
        }
        _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "kill @a");
        }
    }
}

