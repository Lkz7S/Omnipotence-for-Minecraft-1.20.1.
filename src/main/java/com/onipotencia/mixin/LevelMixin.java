package com.onipotencia.mixin;

import com.onipotencia.Axiomas;
import com.onipotencia.Mundos;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 10ª dimensão (o mundo inteiro dela, no servidor e no cliente): Level#getBlockState só devolve o bloco se os axiomas
 * deixarem que ele exista; senão é ar (não aparece, não se mira, não segura o que estava apoiado nele).
 * A água e a lava também somem se não existirem. No cliente, o céu não anda em linha reta (tempo não linear).
 *
 * Os blocos de verdade continuam guardados: quando o axioma é revogado, eles voltam.
 */
@Mixin(Level.class)
public abstract class LevelMixin {
    @Unique
    private boolean onipotencia$filtrar() {
        Level eu = (Level) (Object) this;
        if (!Axiomas.temExistencia() || !Mundos.ehDez(eu)) return false;
        return eu.isClientSide() ? Axiomas.escrevendoCliente == 0 : Axiomas.escrevendoServidor == 0;
    }

    @Inject(method = "getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;",
            at = @At("RETURN"), cancellable = true, require = 0)
    private void onipotencia$existe(BlockPos pos, CallbackInfoReturnable<BlockState> cir) {
        BlockState s = cir.getReturnValue();
        if (s == null || s.isAir() || !onipotencia$filtrar()) return;
        if (!Axiomas.existe(s)) cir.setReturnValue(Blocks.AIR.defaultBlockState());
    }

    @Inject(method = "getFluidState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/material/FluidState;",
            at = @At("RETURN"), cancellable = true, require = 0)
    private void onipotencia$liquidoExiste(BlockPos pos, CallbackInfoReturnable<FluidState> cir) {
        FluidState f = cir.getReturnValue();
        if (f == null || f.isEmpty() || !onipotencia$filtrar()) return;
        if (!Axiomas.existe(f.createLegacyBlock())) cir.setReturnValue(Fluids.EMPTY.defaultFluidState());
    }

    @Inject(method = "getDayTime()J", at = @At("RETURN"), cancellable = true, require = 0)
    private void onipotencia$tempoTorto(CallbackInfoReturnable<Long> cir) {
        if (!Axiomas.tempoTortoNoCliente || !((Level) (Object) this).isClientSide()) return;
        cir.setReturnValue(Axiomas.tempoTorto(cir.getReturnValue(), ((Level) (Object) this).getGameTime()));
    }

    /** Tempo parado: as máquinas, fornalhas, funis... também param (nos dois lados, como na 1.21.1). */
    @Inject(method = "tickBlockEntities()V", at = @At("HEAD"), cancellable = true, require = 0)
    private void onipotencia$maquinasParadas(CallbackInfo ci) {
        if (((Level) (Object) this).isClientSide() ? com.onipotencia.Relogio.congeladoCliente : com.onipotencia.Relogio.congelado()) ci.cancel();
    }

    /** Enquanto o próprio jogo troca um bloco, ele precisa ver o bloco de verdade. */
    @Inject(method = "setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z",
            at = @At("HEAD"), require = 0)
    private void onipotencia$escreverInicio(BlockPos pos, BlockState s, int flags, int recursao, CallbackInfoReturnable<Boolean> cir) {
        if (!Mundos.ehDez((Level) (Object) this)) return;
        if (((Level) (Object) this).isClientSide()) Axiomas.escrevendoCliente++;
        else Axiomas.escrevendoServidor++;
    }

    @Inject(method = "setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z",
            at = @At("RETURN"), require = 0)
    private void onipotencia$escreverFim(BlockPos pos, BlockState s, int flags, int recursao, CallbackInfoReturnable<Boolean> cir) {
        if (!Mundos.ehDez((Level) (Object) this)) return;
        if (((Level) (Object) this).isClientSide()) {
            if (Axiomas.escrevendoCliente > 0) Axiomas.escrevendoCliente--;
        } else if (Axiomas.escrevendoServidor > 0) Axiomas.escrevendoServidor--;
    }
}
