package com.onipotencia;

import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.onipotencia.block.PortalBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCOS = DeferredRegister.create(ForgeRegistries.BLOCKS, Onipotencia.MODID);

    /** Superfície do portal onipotente (não tem item: só o Infinito cria). */
    public static final RegistryObject<PortalBlock> PORTAL = BLOCOS.register("portal",
            () -> new PortalBlock(BlockBehaviour.Properties.of()
                    .noCollission()
                    .noOcclusion()
                    .strength(-1.0F, 3600000.0F)
                    .lightLevel(estado -> 12)
                    .sound(SoundType.GLASS)
                    .noLootTable()
                    .pushReaction(PushReaction.BLOCK)));

    private ModBlocks() {}
}
