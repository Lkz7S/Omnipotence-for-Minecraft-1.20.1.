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
    public static final String VERSAO = "1.31";

    public Onipotencia() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        modEventBus.addListener(ModAttachments::registrar);
        Vigia.registrar(ModAttachments.class);
        Mundos.GERADORES.register(modEventBus);
        ModBlocks.BLOCOS.register(modEventBus);
        ModEntities.ENTIDADES.register(modEventBus);
        modEventBus.addListener(ModEntities::atributos);
        Atributos.registrar(modEventBus);
        SoltarBlocos.registrar(modEventBus);
        Vigia.registrar(Atributos.class);
        Vigia.registrar(Poderes.class);
        Vigia.registrar(Relogio.class);
        Vigia.registrar(Gravidade.class);
        Rede.registrar();

        // Eventos do jogo
        Vigia.registrar(OnipotenciaEvents.class);
        Vigia.registrar(TempoParado.class);
        Vigia.registrar(Maldicoes.class);
        Vigia.registrar(Existencia.class);
        Vigia.registrar(Dimensoes.class);
        Vigia.registrar(Comportamentos.class);
        Vigia.registrar(Controle.class);
        Vigia.registrar(Corpos.class);
        Vigia.registrar(Portais.class);
        Vigia.registrar(Encantos.class);
        Vigia.registrar(Catastrofes.class);
        Vigia.registrar(Apocalipse.class);
        Vigia.registrar(Blindagem.class);
        Vigia.registrar(Aniquilacao.class);
        Vigia.registrar(Regeneracao.class);
        Vigia.registrar(Meteoros.class);
        Vigia.registrar(Telecinese.class);
        Vigia.registrar(Transcendencia.class);
        Vigia.registrar(Hiperespaco.class);
        Vigia.registrar(Leis.class);
        Vigia.registrar(Transmutacao.class);
        Vigia.registrar(Axiomas.class);
        Vigia.registrar(Onze.class);
        Vigia.registrar(Versoes.class);
        Vigia.registrar(Mundos.class);
        Vigia.registrar(Planos.class);
        Vigia.registrar(Azathoth.class);
        Vigia.registrar(AzathothControle.class);
        Vigia.registrar(Fim.class);
        Vigia.registrar(Unico.class);
        Vigia.registrar(Raios.class);
        Vigia.registrar(Reconstrucao.class);
        Vigia.registrar(RaioX.class);
        Vigia.registrar(Metamorfose.class);
        Vigia.registrar(ServidorTranscendido.class);
        Vigia.registrar(Desejos.ComandoProprio.class);
        Vigia.registrar(MorteContinua.class);
        Vigia.registrar(EventosCosmicos.class);
        Vigia.registrar(Abismo.class);

        // Tira o limite de 2048 do dano (e de armadura)
        Limites.elevar();

        // Só no cliente: tecla do Infinito, alcance longo, tela roxa do tempo parado, descrição do dano
        if (FMLEnvironment.dist.isClient()) {
            ClientSetup.init(modEventBus);
        }
    }
}
