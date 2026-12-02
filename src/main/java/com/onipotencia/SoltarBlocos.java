package com.onipotencia;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Supplier;

/**
 * O que os blocos soltam ao quebrar. A 1.21.1 tem um evento para isso (BlockDropsEvent); no Forge 1.20.1 o jeito é um
 * "modificador global de saque" (arquivos em data/forge/loot_modifiers e data/onipotencia/loot_modifiers).
 * Aqui entram a 8ª dimensão (o bloco solta o que ele representa) e a fortuna acima de 255.
 */
public class SoltarBlocos extends LootModifier {
    public static final Supplier<Codec<SoltarBlocos>> CODEC = Suppliers.memoize(
            () -> RecordCodecBuilder.create(i -> codecStart(i).apply(i, SoltarBlocos::new)));

    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> MODIFICADORES =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Onipotencia.MODID);

    static {
        MODIFICADORES.register("soltar_blocos", CODEC);
    }

    public static void registrar(IEventBus bus) {
        MODIFICADORES.register(bus);
    }

    public SoltarBlocos(LootItemCondition[] condicoes) {
        super(condicoes);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> saque, LootContext contexto) {
        BlockState estado = contexto.getParamOrNull(LootContextParams.BLOCK_STATE);
        Vec3 onde = contexto.getParamOrNull(LootContextParams.ORIGIN);
        if (estado == null || onde == null) return saque; // não é um bloco quebrado
        try {
            Leis.aoSoltar(contexto.getLevel(), estado, BlockPos.containing(onde), saque);
            ItemStack ferramenta = contexto.getParamOrNull(LootContextParams.TOOL);
            if (ferramenta != null && !ferramenta.isEmpty()) Encantos.fortuna(ferramenta, saque);
        } catch (RuntimeException ignorado) {
            // nunca atrapalhar o saque do jogo
        }
        return saque;
    }

    @Override
    public Codec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }
}
