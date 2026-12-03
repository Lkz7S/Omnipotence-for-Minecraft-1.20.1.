package com.onipotencia;

import com.onipotencia.client.ClientSetup;
import com.onipotencia.network.Rede;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(Onipotencia.MODID)
public class Onipotencia {
    public static final String MODID = "onipotencia";
    public static final String VERSAO = "1.23";

    public Onipotencia() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        modEventBus.addListener(ModAttachments::registrar);
        MinecraftForge.EVENT_BUS.register(ModAttachments.class);
        Mundos.GERADORES.register(modEventBus);
        ModBlocks.BLOCOS.register(modEventBus);
        ModEntities.ENTIDADES.register(modEventBus);
        modEventBus.addListener(ModEntities::atributos);
        Atributos.registrar(modEventBus);
        SoltarBlocos.registrar(modEventBus);
        MinecraftForge.EVENT_BUS.register(Atributos.class);
        MinecraftForge.EVENT_BUS.register(Poderes.class);
        MinecraftForge.EVENT_BUS.register(Relogio.class);
        MinecraftForge.EVENT_BUS.register(Gravidade.class);
        Rede.registrar();

        // Eventos do jogo
        MinecraftForge.EVENT_BUS.register(OnipotenciaEvents.class);
        MinecraftForge.EVENT_BUS.register(TempoParado.class);
        MinecraftForge.EVENT_BUS.register(Maldicoes.class);
        MinecraftForge.EVENT_BUS.register(Existencia.class);
        MinecraftForge.EVENT_BUS.register(Dimensoes.class);
        MinecraftForge.EVENT_BUS.register(Comportamentos.class);
        MinecraftForge.EVENT_BUS.register(Controle.class);
        MinecraftForge.EVENT_BUS.register(Corpos.class);
        MinecraftForge.EVENT_BUS.register(Portais.class);
        MinecraftForge.EVENT_BUS.register(Encantos.class);
        MinecraftForge.EVENT_BUS.register(Catastrofes.class);
        MinecraftForge.EVENT_BUS.register(Apocalipse.class);
        MinecraftForge.EVENT_BUS.register(Blindagem.class);
        MinecraftForge.EVENT_BUS.register(Aniquilacao.class);
        MinecraftForge.EVENT_BUS.register(Regeneracao.class);
        MinecraftForge.EVENT_BUS.register(Meteoros.class);
        MinecraftForge.EVENT_BUS.register(Telecinese.class);
        MinecraftForge.EVENT_BUS.register(Transcendencia.class);
        MinecraftForge.EVENT_BUS.register(Hiperespaco.class);
        MinecraftForge.EVENT_BUS.register(Leis.class);
        MinecraftForge.EVENT_BUS.register(Transmutacao.class);
        MinecraftForge.EVENT_BUS.register(Axiomas.class);
        MinecraftForge.EVENT_BUS.register(Onze.class);
        MinecraftForge.EVENT_BUS.register(Versoes.class);
        MinecraftForge.EVENT_BUS.register(Mundos.class);
        MinecraftForge.EVENT_BUS.register(Planos.class);
        MinecraftForge.EVENT_BUS.register(Azathoth.class);
        MinecraftForge.EVENT_BUS.register(AzathothControle.class);
        MinecraftForge.EVENT_BUS.register(Fim.class);
        MinecraftForge.EVENT_BUS.register(Unico.class);
        MinecraftForge.EVENT_BUS.register(Raios.class);
        MinecraftForge.EVENT_BUS.register(Reconstrucao.class);
        MinecraftForge.EVENT_BUS.register(RaioX.class);
        MinecraftForge.EVENT_BUS.register(Metamorfose.class);

        // Tira o limite de 2048 do dano (e de armadura)
        Limites.elevar();

        // Só no cliente: tecla do Infinito, alcance longo, tela roxa do tempo parado, descrição do dano
        if (FMLEnvironment.dist.isClient()) {
            ClientSetup.init(modEventBus);
        }
    }
}
