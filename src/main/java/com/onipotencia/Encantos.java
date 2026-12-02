package com.onipotencia;

import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * Encantamentos em qualquer nível (o jogo só guarda até 255).
 * O nível de verdade fica salvo no item, e os efeitos acima de 255 são aplicados aqui:
 * afiação/julgamento/ruína dos artrópodes/poder = dano extra; proteções = imunidade; repulsão = arremesso;
 * aspecto flamejante = fogo; pilhagem/fortuna = drops multiplicados; espinhos = devolve dano; inquebrável = nunca quebra.
 */
public final class Encantos {
    public static final String TAG = "onipotencia_niveis";

    private Encantos() {}

    public static String id(Holder<Enchantment> h) {
        return h.unwrapKey().map(k -> k.location().toString()).orElse("");
    }

    public static String id(Enchantment e) {
        net.minecraft.resources.ResourceLocation rl = net.minecraft.core.registries.BuiltInRegistries.ENCHANTMENT.getKey(e);
        return rl == null ? "" : rl.toString();
    }

    /** Os níveis escritos como foram pedidos (2000000000000000, 1e1000...). */
    public static final String TAG_TEXTO = "onipotencia_niveis_texto";

    /** Encanta com qualquer nível (1e100, infinito...). */
    public static void definir(ItemStack item, Holder<Enchantment> encantamento, double nivel) {
        definir(item, encantamento, nivel, null);
    }

    public static void definir(ItemStack item, Holder<Enchantment> encantamento, double nivel, String literal) {
        int doJogo = (int) Math.max(1, Math.min(nivel, 255));
        // No 1.20.1 ItemStack#enchant repete o encantamento se ele já existe: aqui ele é trocado (como na 1.21.1)
        java.util.Map<Enchantment, Integer> todos = new java.util.LinkedHashMap<>(net.minecraft.world.item.enchantment.EnchantmentHelper.getEnchantments(item));
        todos.put(encantamento.value(), doJogo);
        net.minecraft.world.item.enchantment.EnchantmentHelper.setEnchantments(todos, item);
        String id = id(encantamento);
        String texto = nivel > 255 && !Double.isInfinite(nivel) && literal != null && !literal.isEmpty() ? literal : null;
        Itens.atualizar(item, tag -> {
            CompoundTag niveis = tag.getCompound(TAG);
            if (nivel > 255) niveis.putDouble(id, nivel);
            else niveis.remove(id);
            if (niveis.isEmpty()) tag.remove(TAG);
            else tag.put(TAG, niveis);
            CompoundTag textos = tag.getCompound(TAG_TEXTO);
            if (texto != null) textos.putString(id, texto);
            else textos.remove(id);
            if (textos.isEmpty()) tag.remove(TAG_TEXTO);
            else tag.put(TAG_TEXTO, textos);
        });
        if (nivel > 255 && id.equals("minecraft:unbreaking")) Itens.inquebravel(item);
        // a lista do jogo mostraria "255"; o mod mostra o nível de verdade na descrição
        Itens.esconderEncantamentos(item, temAlgum(item));
    }

    public static boolean temAlgum(ItemStack item) {
        if (item.isEmpty()) return false;
        return Itens.contem(item, TAG);
    }

    /** O nível de verdade (0 = não tem acima de 255). */
    public static double nivel(ItemStack item, String id) {
        if (item == null || !temAlgum(item)) return 0;
        return Itens.tag(item).getCompound(TAG).getDouble(id);
    }

    /** O nível exatamente como foi pedido (null se não tem). */
    public static String texto(ItemStack item, String id) {
        if (item == null || !temAlgum(item)) return null;
        CompoundTag t = Itens.tag(item).getCompound(TAG_TEXTO);
        return t.contains(id) ? t.getString(id) : null;
    }

    /** O arco (ou besta) de quem atirou: no Minecraft 1.20.1 a flecha não lembra de qual arma saiu. */
    private static ItemStack arcoDe(Player p) {
        ItemStack m = p.getMainHandItem();
        if (m.getItem() instanceof net.minecraft.world.item.ProjectileWeaponItem) return m;
        ItemStack o = p.getOffhandItem();
        return o.getItem() instanceof net.minecraft.world.item.ProjectileWeaponItem ? o : m;
    }

    /** Quanto passa de 255. */
    private static double acima(ItemStack item, String id) {
        double n = nivel(item, id);
        return n > 255 ? n - 255 : 0;
    }

    private static float limitar(double v) {
        return (float) Math.min(v, Float.MAX_VALUE);
    }

    // =====================================================================
    // Efeitos
    // =====================================================================

    /** Dano extra das armas (corpo a corpo e flechas). */
    @SubscribeEvent
    public static void danoExtra(LivingDamageEvent event) {
        DamageSource fonte = event.getSource();
        LivingEntity alvo = event.getEntity();
        double extra = 0;
        if (fonte.getEntity() instanceof Player p && fonte.getDirectEntity() == p) {
            ItemStack arma = p.getMainHandItem();
            if (!temAlgum(arma)) return;
            extra += acima(arma, "minecraft:sharpness") * 0.5;
            if (alvo.getMobType() == net.minecraft.world.entity.MobType.UNDEAD) extra += acima(arma, "minecraft:smite") * 2.5;
            if (alvo.getMobType() == net.minecraft.world.entity.MobType.ARTHROPOD) extra += acima(arma, "minecraft:bane_of_arthropods") * 2.5;
            if (alvo.getMobType() == net.minecraft.world.entity.MobType.WATER) extra += acima(arma, "minecraft:impaling") * 2.5;
        } else if (fonte.getDirectEntity() instanceof AbstractArrow && fonte.getEntity() instanceof Player atirador) {
            ItemStack arco = arcoDe(atirador);
            if (arco == null || !temAlgum(arco)) return;
            extra += acima(arco, "minecraft:power") * 1.0;
        }
        if (extra > 0) event.setAmount(limitar(event.getAmount() + extra));
    }

    /** Proteções acima de 255 = imunidade àquele tipo de dano. Espinhos devolvem o dano. */
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void protecao(LivingAttackEvent event) {
        LivingEntity alvo = event.getEntity();
        if (alvo.level().isClientSide()) return;
        DamageSource fonte = event.getSource();
        if (fonte.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return;
        double espinhos = 0;
        boolean imune = false;
        for (ItemStack peca : alvo.getArmorSlots()) {
            if (!temAlgum(peca)) continue;
            if (nivel(peca, "minecraft:protection") > 255) imune = true;
            if (nivel(peca, "minecraft:fire_protection") > 255 && fonte.is(DamageTypeTags.IS_FIRE)) imune = true;
            if (nivel(peca, "minecraft:blast_protection") > 255 && fonte.is(DamageTypeTags.IS_EXPLOSION)) imune = true;
            if (nivel(peca, "minecraft:projectile_protection") > 255 && fonte.is(DamageTypeTags.IS_PROJECTILE)) imune = true;
            if (nivel(peca, "minecraft:feather_falling") > 255 && fonte.is(DamageTypeTags.IS_FALL)) imune = true;
            if (nivel(peca, "minecraft:respiration") > 255 && fonte.is(DamageTypeTags.IS_DROWNING)) imune = true;
            espinhos += acima(peca, "minecraft:thorns");
        }
        if (espinhos > 0 && !fonte.is(DamageTypes.THORNS) && fonte.getEntity() instanceof LivingEntity atacante && atacante != alvo) {
            atacante.hurt(alvo.damageSources().thorns(alvo), limitar(espinhos * 0.5));
        }
        if (imune) event.setCanceled(true);
    }

    /** Repulsão e aspecto flamejante acima de 255. */
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void depoisDoGolpe(LivingDamageEvent event) {
        DamageSource fonte = event.getSource();
        LivingEntity alvo = event.getEntity();
        if (alvo.level().isClientSide()) return;
        ItemStack arma = null;
        Entity origem = null;
        if (fonte.getEntity() instanceof Player p && fonte.getDirectEntity() == p) {
            arma = p.getMainHandItem();
            origem = p;
        } else if (fonte.getDirectEntity() instanceof AbstractArrow && fonte.getEntity() instanceof Player p) {
            arma = arcoDe(p);
            origem = p;
        }
        if (arma == null || origem == null || !temAlgum(arma)) return;
        double empurrao = acima(arma, "minecraft:knockback") + acima(arma, "minecraft:punch");
        if (empurrao > 0) {
            float ang = origem.getYRot() * Mth.DEG_TO_RAD;
            alvo.knockback(Math.min(empurrao * 0.5, 100.0), Mth.sin(ang), -Mth.cos(ang));
            alvo.hurtMarked = true;
        }
        double fogo = Math.max(nivel(arma, "minecraft:fire_aspect"), nivel(arma, "minecraft:flame"));
        if (fogo > 255) alvo.setSecondsOnFire((int) Math.ceil(limitar(Math.min(fogo * 4.0, 1.0e6))));
    }

    /** Pilhagem acima de 255: drops das criaturas multiplicados. */
    @SubscribeEvent
    public static void pilhagem(LivingDropsEvent event) {
        if (!(event.getSource().getEntity() instanceof Player p)) return;
        double nivel = nivel(p.getMainHandItem(), "minecraft:looting");
        if (nivel <= 255) return;
        multiplicar(event.getDrops(), nivel);
    }

    /** Fortuna acima de 255: drops dos blocos multiplicados. */
    /** Fortuna acima de 255 (chamado pelo modificador de saque SoltarBlocos). */
    public static void fortuna(ItemStack ferramenta, List<ItemStack> drops) {
        double nivel = nivel(ferramenta, "minecraft:fortune");
        if (nivel <= 255) return;
        int vezes = (int) Math.min(64, Math.ceil(nivel / 255.0));
        List<ItemStack> extras = new ArrayList<>();
        for (ItemStack drop : drops) {
            for (int n = 1; n < vezes; n++) extras.add(drop.copy());
        }
        drops.addAll(extras);
    }

    private static void multiplicar(java.util.Collection<ItemEntity> drops, double nivel) {
        int vezes = (int) Math.min(64, Math.ceil(nivel / 255.0));
        List<ItemEntity> extras = new ArrayList<>();
        for (ItemEntity drop : drops) {
            for (int i = 1; i < vezes; i++) {
                extras.add(new ItemEntity(drop.level(), drop.getX(), drop.getY(), drop.getZ(), drop.getItem().copy()));
            }
        }
        drops.addAll(extras);
    }

    /** Eficiência acima de 255: quebra qualquer bloco na hora. */
    @SubscribeEvent
    public static void eficiencia(PlayerEvent.BreakSpeed event) {
        if (nivel(event.getEntity().getMainHandItem(), "minecraft:efficiency") > 255) event.setNewSpeed(1.0e9F);
    }
}
