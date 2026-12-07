package com.onipotencia;

import com.mojang.logging.LogUtils;
import com.onipotencia.network.ApagadasPayload;
import com.onipotencia.network.Rede;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A morte contínua: quando o onipotente morre de novo e de novo para a mesma coisa (ou morre logo depois de voltar,
 * várias vezes seguidas), o Yog-Sothoth tira ele do laço (ver Abismo) e apaga a causa do destino dele.
 *
 * Contar:
 * - toda morte de verdade (o evento de morte chegou até o fim sem ninguém cancelar);
 * - morte sem evento (a vida foi zerada direto e o jogador teve que renascer);
 * - tela de morte aberta à força por código de outro mod enquanto o jogador está vivo (o cliente avisa).
 * O laço fecha com 3 mortes seguidas, cada uma até 20 s depois de voltar à vida, ou com a mesma causa 3 vezes em 3 min.
 *
 * Apagar: a causa vira uma marca guardada no jogador (sobrevive à morte e a sair do mundo):
 * - "dano:tipo|atacante" (o tipo de dano e quem causou);
 * - "codigo:classe" (a classe de outro mod que estava matando: a linha de código). Qualquer dano, morte, vida zerada
 *   ou tela de morte que passe por essa classe deixa de valer para o onipotente.
 */
public final class MorteContinua {
    private MorteContinua() {}

    private static final Logger LOGGER = LogUtils.getLogger();
    static final String CHAVE = "onipotencia_apagadas";
    private static final long RAPIDA = 20L * 20L;   // morrer de novo até 20 s depois de voltar
    private static final long JANELA = 180L * 20L;  // a mesma causa 3 vezes em 3 minutos
    private static final int VEZES = 3;

    /** Uma morte: quando, o dano, a classe de outro mod que matou (ou null) e como o Yog-Sothoth descreve. */
    public record Morte(long tique, String dano, String codigo, Component descricao) {
        String chave() {
            return codigo != null ? "codigo:" + codigo : "dano:" + dano;
        }
    }

    /** O que foi apagado numa chamada: as marcas e as descrições (para a fala). */
    public record Apagamento(int mortes, List<Component> causas, List<String> linhas, List<String> marcas) {}

    private static final class Ciclo {
        final List<Morte> mortes = new ArrayList<>();
        long referencia = Long.MIN_VALUE / 4; // última morte ou última volta à vida
        int seguidas = 0;
        final List<Morte> seguidasLista = new ArrayList<>();
        boolean morto = false;                // morte contada, esperando renascer
        long ultimaContada = Long.MIN_VALUE / 4;
        Morte semEvento;                      // capturada no Clone, quando a morte não teve evento
    }

    private static final Map<UUID, Ciclo> CICLOS = new HashMap<>();
    private static final Map<UUID, Set<String>> APAGADAS = new ConcurrentHashMap<>();

    // =====================================================================
    // Quem conta
    // =====================================================================

    private static boolean onipotente(Player p) {
        try {
            return ModAttachments.get(p).onipotente();
        } catch (Throwable t) {
            return false;
        }
    }

    private static long agora(ServerPlayer sp) {
        return sp.server != null ? sp.server.getTickCount() : sp.tickCount;
    }

    private static Ciclo ciclo(ServerPlayer sp) {
        return CICLOS.computeIfAbsent(sp.getUUID(), k -> new Ciclo());
    }

    // =====================================================================
    // Contar as mortes
    // =====================================================================

    /** Morte de verdade: ninguém cancelou o evento. */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void aoMorrer(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer sp) || !onipotente(sp)) return;
        Ciclo c = ciclo(sp);
        long t = agora(sp);
        if (c.morto && t - c.ultimaContada < 40) return; // a mesma morte avisada duas vezes
        c.morto = true;
        contar(sp, c, morte(t, event.getSource(), quemChamou()));
    }

    /** Antes de virar o corpo novo: se a morte não teve evento, a causa é o último dano que ele levou. */
    @SubscribeEvent
    public static void aoClonar(PlayerEvent.Clone event) {
        if (!event.isWasDeath() || !(event.getOriginal() instanceof ServerPlayer velho) || !onipotente(velho)) return;
        Ciclo c = ciclo(velho);
        if (!c.morto) c.semEvento = morte(agora(velho), velho.getLastDamageSource(), null);
    }

    @SubscribeEvent
    public static void aoVoltar(PlayerEvent.PlayerRespawnEvent event) {
        if (event.isEndConquered() || !(event.getEntity() instanceof ServerPlayer sp) || !onipotente(sp)) return;
        Ciclo c = ciclo(sp);
        if (!c.morto) {
            Morte m = c.semEvento != null ? c.semEvento : morte(agora(sp), null, null);
            contar(sp, c, new Morte(agora(sp), m.dano(), m.codigo(), m.descricao()));
        }
        c.morto = false;
        c.semEvento = null;
        c.referencia = agora(sp);
    }

    /** O cliente avisou: uma tela de morte foi aberta (ou segue aberta) à força por outro mod, com o jogador vivo. */
    public static void telaForcada(ServerPlayer sp, String quem) {
        if (quem == null || quem.isBlank() || quem.length() > 512 || !onipotente(sp)) return;
        if (sp.isDeadOrDying()) return; // morte de verdade: os eventos já contam
        Ciclo c = ciclo(sp);
        long t = agora(sp);
        if (t - c.ultimaContada < 100) return; // a mesma tela
        if (apagadas(sp).contains("codigo:" + quem)) return;
        contar(sp, c, new Morte(t, "tela", quem, Component.translatable("onipotencia.yog.causa_tela")));
    }

    private static void contar(ServerPlayer sp, Ciclo c, Morte m) {
        if (Abismo.ocupado(sp)) return;
        long t = m.tique();
        c.ultimaContada = t;
        if (c.seguidas > 0 && t - c.referencia <= RAPIDA) {
            c.seguidas++;
        } else {
            c.seguidas = 1;
            c.seguidasLista.clear();
        }
        c.seguidasLista.add(m);
        c.referencia = t;
        c.mortes.add(m);
        c.mortes.removeIf(x -> t - x.tique() > JANELA);

        List<Morte> laco = null;
        if (c.seguidas >= VEZES) {
            laco = new ArrayList<>(c.seguidasLista);
        } else {
            Map<String, List<Morte>> porCausa = new LinkedHashMap<>();
            for (Morte x : c.mortes) porCausa.computeIfAbsent(x.chave(), k -> new ArrayList<>()).add(x);
            for (List<Morte> l : porCausa.values()) {
                if (l.size() >= VEZES) {
                    laco = l;
                    break;
                }
            }
        }
        if (laco == null) return;
        LOGGER.info("[Onipotência] Morte contínua de {}: {} mortes ({}).", sp.getGameProfile().getName(), laco.size(), laco.get(0).chave());
        c.seguidas = 0;
        c.seguidasLista.clear();
        c.mortes.clear();
        Abismo.chamar(sp, laco);
    }

    // =====================================================================
    // Descrever a causa
    // =====================================================================

    private static Morte morte(long t, DamageSource s, String codigo) {
        if (s == null) {
            return new Morte(t, "desconhecida", codigo, codigo != null
                    ? Component.translatable("onipotencia.yog.causa_codigo")
                    : Component.translatable("onipotencia.yog.causa_desconhecida"));
        }
        return new Morte(t, assinatura(s), codigo, descrever(s));
    }

    /** "tipo|atacante": o tipo de dano e o tipo de quem causou (ou "-"). */
    public static String assinatura(DamageSource s) {
        String tipo;
        try {
            tipo = s.typeHolder().unwrapKey().map(k -> k.location().toString()).orElse(s.getMsgId());
        } catch (Throwable e) {
            tipo = s.getMsgId();
        }
        Entity quem = s.getEntity() != null ? s.getEntity() : s.getDirectEntity();
        String atacante = quem == null ? "-" : String.valueOf(EntityType.getKey(quem.getType()));
        return tipo + "|" + atacante;
    }

    private static Component descrever(DamageSource s) {
        String tipo = assinatura(s);
        tipo = tipo.substring(0, tipo.indexOf('|'));
        Entity quem = s.getEntity() != null ? s.getEntity() : s.getDirectEntity();
        if (quem != null) {
            return Component.translatable("onipotencia.yog.causa", quem.getType().getDescription(), tipo);
        }
        return Component.translatable("onipotencia.yog.causa_sem", tipo);
    }

    // =====================================================================
    // A linha de código: a primeira classe de outro mod na pilha
    // =====================================================================

    private static final String[] DO_JOGO = {
            "java.", "javax.", "jdk.", "sun.", "com.sun.", "net.minecraft.", "net.minecraftforge.", "com.mojang.", "cpw.mods.",
            "org.spongepowered.", "com.onipotencia.", "io.netty.", "it.unimi.", "com.google.", "org.apache.", "org.slf4j.",
            "org.objectweb.", "org.lwjgl.", "org.joml.", "kotlin.", "scala.", "oshi.", "me.jellysquid.", "org.embeddedt.",
            "net.neoforged.", "com.llamalad7.", "org.openjdk.", "MC-BOOTSTRAP", "net.jodah.", "com.electronwill.",
            "net.fabricmc.", "org.jline.", "io.github.douira.", "net.irisshaders."
    };

    public static boolean doJogo(String classe) {
        if (classe == null || classe.contains("$$Lambda") || classe.startsWith("$Proxy")) return true;
        for (String p : DO_JOGO) if (classe.startsWith(p)) return true;
        return false;
    }

    /** A primeira classe de outro mod que está chamando isto agora (ou null se a morte veio do próprio jogo). */
    public static String quemChamou() {
        try {
            return StackWalker.getInstance().walk(s -> s.map(StackWalker.StackFrame::getClassName)
                    .filter(c -> !doJogo(c)).map(MorteContinua::exterior).findFirst().orElse(null));
        } catch (Throwable t) {
            return null;
        }
    }

    /** Classes internas (Procedimento$1) contam como a classe de fora. */
    private static String exterior(String classe) {
        int i = classe.indexOf('$');
        return i > 0 ? classe.substring(0, i) : classe;
    }

    /** Alguma classe apagada está na pilha agora? */
    public static boolean codigoNaPilha(Set<String> marcas) {
        boolean tem = false;
        for (String m : marcas) {
            if (m.startsWith("codigo:")) {
                tem = true;
                break;
            }
        }
        if (!tem) return false;
        try {
            return StackWalker.getInstance().walk(s -> s.map(StackWalker.StackFrame::getClassName)
                    .filter(c -> !doJogo(c)).anyMatch(c -> marcas.contains("codigo:" + exterior(c))));
        } catch (Throwable t) {
            return false;
        }
    }

    // =====================================================================
    // Apagar
    // =====================================================================

    public static Set<String> apagadas(ServerPlayer sp) {
        return APAGADAS.computeIfAbsent(sp.getUUID(), k -> Collections.synchronizedSet(new LinkedHashSet<>(ler(sp))));
    }

    /** Apaga as causas do laço e guarda no jogador. */
    public static Apagamento apagar(ServerPlayer sp, List<Morte> laco) {
        Set<String> marcas = apagadas(sp);
        List<Component> causas = new ArrayList<>();
        List<String> linhas = new ArrayList<>();
        List<String> novas = new ArrayList<>();
        Set<String> vistas = new LinkedHashSet<>();
        for (Morte m : laco) {
            if (vistas.add(m.dano() + "#" + m.codigo())) causas.add(m.descricao());
            if (m.dano() != null && !m.dano().equals("tela") && !m.dano().equals("desconhecida")) {
                String d = "dano:" + m.dano();
                if (marcas.add(d)) novas.add(d);
            }
            if (m.codigo() != null) {
                String c = "codigo:" + m.codigo();
                if (marcas.add(c)) novas.add(c);
                if (!linhas.contains(m.codigo())) linhas.add(m.codigo());
            }
        }
        gravar(sp);
        sincronizar(sp);
        return new Apagamento(laco.size(), causas, linhas, novas);
    }

    private static List<String> ler(ServerPlayer sp) {
        List<String> l = new ArrayList<>();
        try {
            CompoundTag pers = sp.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
            ListTag lista = pers.getList(CHAVE, Tag.TAG_STRING);
            for (int i = 0; i < lista.size(); i++) l.add(lista.getString(i));
        } catch (Throwable ignored) {
            // nada
        }
        return l;
    }

    private static void gravar(ServerPlayer sp) {
        try {
            CompoundTag dados = sp.getPersistentData();
            CompoundTag pers = dados.getCompound(Player.PERSISTED_NBT_TAG);
            ListTag lista = new ListTag();
            synchronized (apagadas(sp)) {
                for (String s : apagadas(sp)) lista.add(StringTag.valueOf(s));
            }
            pers.put(CHAVE, lista);
            dados.put(Player.PERSISTED_NBT_TAG, pers);
        } catch (Throwable t) {
            LOGGER.warn("[Onipotência] Não deu para gravar o que o Yog-Sothoth apagou: {}", t.toString());
        }
    }

    public static void sincronizar(ServerPlayer sp) {
        List<String> l;
        synchronized (apagadas(sp)) {
            l = new ArrayList<>(apagadas(sp));
        }
        Rede.sendToPlayer(sp, new ApagadasPayload(l));
    }

    @SubscribeEvent
    public static void aoEntrar(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer sp)) return;
        APAGADAS.remove(sp.getUUID());
        apagadas(sp);
        sincronizar(sp);
    }

    @SubscribeEvent
    public static void aoSair(PlayerEvent.PlayerLoggedOutEvent event) {
        CICLOS.remove(event.getEntity().getUUID());
        APAGADAS.remove(event.getEntity().getUUID());
    }

    // =====================================================================
    // O que foi apagado não toca mais no onipotente
    // =====================================================================

    /** Este dano/esta morte vem de algo apagado? */
    public static boolean apagada(ServerPlayer sp, DamageSource s) {
        Set<String> marcas = APAGADAS.get(sp.getUUID());
        if (marcas == null || marcas.isEmpty() || !onipotente(sp)) return false;
        if (s != null && marcas.contains("dano:" + assinatura(s))) return true;
        return codigoNaPilha(marcas);
    }

    /** Vida zerada direto (sem dano): vem de uma classe apagada? (chamado pelo setHealth, só quando a vida iria a 0) */
    public static boolean vidaApagada(ServerPlayer sp) {
        Set<String> marcas = APAGADAS.get(sp.getUUID());
        if (marcas == null || marcas.isEmpty() || !onipotente(sp)) return false;
        return codigoNaPilha(marcas);
    }

    /** Volta inteiro. */
    public static void salvar(ServerPlayer sp) {
        sp.setHealth(sp.getMaxHealth());
        sp.clearFire();
        sp.deathTime = 0;
        sp.setAirSupply(sp.getMaxAirSupply());
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void aoSerAtacado(LivingAttackEvent event) {
        if (event.getEntity() instanceof ServerPlayer sp && apagada(sp, event.getSource())) event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void aoLevarDano(LivingDamageEvent event) {
        if (event.getEntity() instanceof ServerPlayer sp && apagada(sp, event.getSource())) event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void antesDeMorrer(LivingDeathEvent event) {
        if (event.getEntity() instanceof ServerPlayer sp && apagada(sp, event.getSource())) {
            event.setCanceled(true);
            salvar(sp);
        }
    }

    /** Texto de uma lista (para a fala): "a, b e c". */
    static MutableComponent juntar(List<Component> partes, Component vazio) {
        if (partes.isEmpty()) return vazio.copy();
        MutableComponent r = Component.empty();
        for (int i = 0; i < partes.size(); i++) {
            if (i > 0) r.append(Component.literal(i == partes.size() - 1 ? " + " : ", "));
            r.append(partes.get(i));
        }
        return r;
    }

    static MutableComponent linhas(List<String> linhas) {
        if (linhas.isEmpty()) return Component.translatable("onipotencia.yog.sem_linha");
        MutableComponent r = Component.empty();
        for (int i = 0; i < linhas.size(); i++) {
            if (i > 0) r.append(Component.literal(", "));
            r.append(Component.literal(linhas.get(i)).withStyle(ChatFormatting.GOLD));
        }
        return r;
    }
}
