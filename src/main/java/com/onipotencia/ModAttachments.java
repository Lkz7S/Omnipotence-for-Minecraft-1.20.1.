package com.onipotencia;

import com.mojang.serialization.Codec;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Os dados que o mod guarda em cada entidade (o estado do Onipotente, a força, a regeneração, as dimensões de 4D a 11D...).
 *
 * Na versão 1.21.1 isso são os "attachments" do NeoForge; no Forge 1.20.1 é uma capacidade (capability) presa em toda
 * entidade, salva no NBT dela, com o mesmo jeito de usar: dado(e, TIPO), definir(e, TIPO, valor), tem(e, TIPO). Os que
 * sobrevivem à morte são copiados para o corpo novo do jogador.
 */
public final class ModAttachments {
    private ModAttachments() {}

    /** Um tipo de dado: o nome no NBT, o valor padrão, como salvar e se passa para o corpo novo ao morrer. */
    public static final class Tipo<T> implements Supplier<Tipo<T>> {
        final String nome;
        final Supplier<T> padrao;
        final Codec<T> codec;
        final boolean copiarNaMorte;

        Tipo(String nome, Supplier<T> padrao, Codec<T> codec, boolean copiarNaMorte) {
            this.nome = nome;
            this.padrao = padrao;
            this.codec = codec;
            this.copiarNaMorte = copiarNaMorte;
        }

        /** Para o código escrito para a 1.21.1 (TIPO.get()). */
        @Override
        public Tipo<T> get() {
            return this;
        }
    }

    private static final List<Tipo<?>> TODOS = new ArrayList<>();

    private static <T> Tipo<T> tipo(String nome, Supplier<T> padrao, Codec<T> codec, boolean copiarNaMorte) {
        Tipo<T> t = new Tipo<>(nome, padrao, codec, copiarNaMorte);
        TODOS.add(t);
        return t;
    }

    public static final Tipo<EstadoOnipotente> ESTADO = tipo("estado", () -> EstadoOnipotente.MORTAL, EstadoOnipotente.CODEC, true);
    /** Dano do próprio golpe (0 = normal). */
    public static final Tipo<Double> FORCA = tipo("forca", () -> 0.0, Codec.DOUBLE, true);
    /** Nível da força: 0 finito, 1 ∞, 2 transfinito, 3 Infinito Absoluto. */
    public static final Tipo<Integer> FORCA_NIVEL = tipo("forca_nivel", () -> 0, Codec.INT, true);
    /** A força exatamente como foi pedida ("" = mostrar o número). */
    public static final Tipo<String> FORCA_TEXTO = tipo("forca_texto", () -> "", Codec.STRING, true);
    /** Regeneração própria: corações por segundo (0 = desligada, ∞ = vida sempre cheia). */
    public static final Tipo<Double> REGENERACAO = tipo("regeneracao", () -> 0.0, Codec.DOUBLE, true);
    /** A regeneração exatamente como foi pedida. */
    public static final Tipo<String> REGENERACAO_TEXTO = tipo("regeneracao_texto", () -> "", Codec.STRING, true);
    /** Velocidade pedida em m/s (-1 = a normal do jogo). */
    public static final Tipo<Double> VELOCIDADE = tipo("velocidade", () -> -1.0, Codec.DOUBLE, true);
    /** 0 = número, 1 = velocidade infinita, 2 = imensurável. */
    public static final Tipo<Integer> VELOCIDADE_NIVEL = tipo("velocidade_nivel", () -> 0, Codec.INT, true);
    public static final Tipo<String> VELOCIDADE_TEXTO = tipo("velocidade_texto", () -> "", Codec.STRING, true);
    /** O que esta criatura transcendeu (bits de Transcendencia). */
    public static final Tipo<Integer> LEIS = tipo("leis", () -> 0, Codec.INT, true);
    /** Quanto já se adaptou a cada tipo de ataque (0 a 1; 1 = transcendido). */
    public static final Tipo<CompoundTag> ADAPTACOES = tipo("adaptacoes", CompoundTag::new, CompoundTag.CODEC, true);

    // ---- Dimensões espaciais acima da 3ª (4D a 11D) ----
    /** 4ª dimensão: o eixo W. */
    public static final Tipo<Double> W = tipo("w", () -> 0.0, Codec.DOUBLE, false);
    /** 5ª dimensão: o eixo V. */
    public static final Tipo<Double> V = tipo("v", () -> 0.0, Codec.DOUBLE, false);
    /** 6ª dimensão: a fase no círculo minúsculo (radianos). */
    public static final Tipo<Double> FASE = tipo("fase", () -> 0.0, Codec.DOUBLE, false);
    /** 7ª dimensão: profundidade na esfera minúscula. */
    public static final Tipo<Integer> PROFUNDIDADE = tipo("profundidade", () -> 0, Codec.INT, false);
    /** 8ª dimensão: vendo as representações. */
    public static final Tipo<Boolean> VISAO8 = tipo("visao8", () -> false, Codec.BOOL, false);
    /** 9ª dimensão: na superposição de todas as possibilidades. */
    public static final Tipo<Boolean> SUPERPOSTO = tipo("superposto", () -> false, Codec.BOOL, false);
    /** 10ª dimensão: sob os axiomas. */
    public static final Tipo<Boolean> DEZ = tipo("dez", () -> false, Codec.BOOL, false);
    /** 11ª dimensão: fora do mundo, observando. */
    public static final Tipo<Boolean> ONZE = tipo("onze", () -> false, Codec.BOOL, false);
    /** Quantas dimensões o corpo tem (3 = um ser comum). */
    public static final Tipo<Integer> POSTO = tipo("posto", () -> 3, Codec.INT, true);

    /** Raio da cratera que cada clique abre (0 = nenhuma). */
    public static final Tipo<Double> DESTRUICAO = tipo("destruicao", () -> 0.0, Codec.DOUBLE, true);
    /** Empurrão (knockback) do próprio golpe (0 = normal). */
    public static final Tipo<Double> EMPURRAO = tipo("empurrao", () -> 0.0, Codec.DOUBLE, true);
    /** Se a consciência do jogador está no corpo poderoso. */
    public static final Tipo<Boolean> NO_PODEROSO = tipo("no_poderoso", () -> false, Codec.BOOL, true);

    // =====================================================================
    // A capacidade (onde os dados ficam)
    // =====================================================================

    public static final class Dados {
        final Map<Tipo<?>, Object> mapa = new HashMap<>();
    }

    public static final Capability<Dados> DADOS = CapabilityManager.get(new CapabilityToken<>() {});
    private static final ResourceLocation CHAVE = new ResourceLocation(Onipotencia.MODID, "dados");

    private static Optional<Dados> dados(Entity e) {
        return e == null ? Optional.empty() : e.getCapability(DADOS).resolve();
    }

    @SuppressWarnings("unchecked")
    public static <T> T dado(Entity e, Tipo<T> t) {
        Optional<Dados> d = dados(e);
        if (d.isEmpty()) return t.padrao.get();
        Object v = d.get().mapa.get(t);
        return v == null ? t.padrao.get() : (T) v;
    }

    public static <T> void definir(Entity e, Tipo<T> t, T valor) {
        dados(e).ifPresent(d -> d.mapa.put(t, valor));
    }

    public static boolean tem(Entity e, Tipo<?> t) {
        return dados(e).map(d -> d.mapa.containsKey(t)).orElse(false);
    }

    public static void remover(Entity e, Tipo<?> t) {
        dados(e).ifPresent(d -> d.mapa.remove(t));
    }

    public static EstadoOnipotente get(Player player) {
        return dado(player, ESTADO);
    }

    public static void set(Player player, EstadoOnipotente estado) {
        definir(player, ESTADO, estado);
    }

    // ---- salvar e ler (NBT) ----

    @SuppressWarnings("unchecked")
    private static <T> void salvar(CompoundTag tag, Tipo<T> t, Object valor) {
        t.codec.encodeStart(NbtOps.INSTANCE, (T) valor).result().ifPresent(n -> tag.put(t.nome, n));
    }

    private static <T> void ler(CompoundTag tag, Tipo<T> t, Dados d) {
        if (!tag.contains(t.nome)) return;
        Tag n = tag.get(t.nome);
        t.codec.parse(NbtOps.INSTANCE, n).result().ifPresent(v -> d.mapa.put(t, v));
    }

    private static final class Provedor implements ICapabilitySerializable<CompoundTag> {
        final Dados dados = new Dados();
        final LazyOptional<Dados> opcional = LazyOptional.of(() -> dados);

        @Override
        public <C> LazyOptional<C> getCapability(Capability<C> cap, Direction lado) {
            return cap == DADOS ? opcional.cast() : LazyOptional.empty();
        }

        @Override
        public CompoundTag serializeNBT() {
            CompoundTag tag = new CompoundTag();
            for (Map.Entry<Tipo<?>, Object> e : dados.mapa.entrySet()) salvar(tag, e.getKey(), e.getValue());
            return tag;
        }

        @Override
        public void deserializeNBT(CompoundTag tag) {
            dados.mapa.clear();
            for (Tipo<?> t : TODOS) ler(tag, t, dados);
        }
    }

    // ---- eventos ----

    /** Barramento do mod: registra a capacidade. */
    public static void registrar(RegisterCapabilitiesEvent event) {
        event.register(Dados.class);
    }

    @SubscribeEvent
    public static void aoCriarEntidade(AttachCapabilitiesEvent<Entity> event) {
        event.addCapability(CHAVE, new Provedor());
    }

    /** O corpo novo (depois de morrer ou de voltar do End) leva os dados do velho. */
    @SubscribeEvent
    public static void aoClonar(PlayerEvent.Clone event) {
        Player velho = event.getOriginal();
        velho.reviveCaps();
        try {
            Optional<Dados> de = dados(velho), para = dados(event.getEntity());
            if (de.isPresent() && para.isPresent()) {
                for (Map.Entry<Tipo<?>, Object> e : de.get().mapa.entrySet()) {
                    if (!event.isWasDeath() || e.getKey().copiarNaMorte) para.get().mapa.put(e.getKey(), e.getValue());
                }
            }
        } finally {
            velho.invalidateCaps();
        }
    }
}
