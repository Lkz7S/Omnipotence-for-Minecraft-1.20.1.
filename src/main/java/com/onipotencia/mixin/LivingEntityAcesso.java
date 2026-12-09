package com.onipotencia.mixin;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** A chave da vida nos dados sincronizados (no Forge 1.20.1 os nomes mudam no jogo: reflexão pelo nome não acha). */
@Mixin(LivingEntity.class)
public interface LivingEntityAcesso {
    @Accessor("DATA_HEALTH_ID")
    static EntityDataAccessor<Float> onipotencia$chaveVida() {
        throw new AssertionError();
    }
}
