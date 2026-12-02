package com.onipotencia.mixin;

import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/** O limite máximo de um atributo (para tirar os limites do jogo). */
@Mixin(RangedAttribute.class)
public interface RangedAttributeAcesso {
    @Mutable
    @Accessor("maxValue")
    void onipotencia$definirMaximo(double valor);
}
