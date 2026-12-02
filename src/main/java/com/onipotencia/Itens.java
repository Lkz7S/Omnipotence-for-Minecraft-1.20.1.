package com.onipotencia;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;

/**
 * Os dados que o mod guarda nos itens. Na 1.21.1 ficam nos "componentes" do item; no Minecraft 1.20.1, no NBT do item
 * (as mesmas chaves, então o que está escrito no item é igual nas duas versões).
 */
public final class Itens {
    private Itens() {}

    /** Uma cópia do NBT do item (vazio se não tem). */
    public static CompoundTag tag(ItemStack s) {
        CompoundTag t = s.getTag();
        return t == null ? new CompoundTag() : t.copy();
    }

    /** Muda o NBT do item. */
    public static void atualizar(ItemStack s, Consumer<CompoundTag> f) {
        f.accept(s.getOrCreateTag());
    }

    public static boolean contem(ItemStack s, String chave) {
        CompoundTag t = s.getTag();
        return t != null && t.contains(chave);
    }

    /** Nunca quebra. */
    public static void inquebravel(ItemStack s) {
        s.getOrCreateTag().putBoolean("Unbreakable", true);
    }

    /** Esconde (ou mostra) os modificadores de atributo na descrição (o dano gigante aparece numa linha do mod). */
    public static void esconderModificadores(ItemStack s, boolean esconder) {
        bandeira(s, 2, esconder);
    }

    private static void bandeira(ItemStack s, int bit, boolean ligar) {
        CompoundTag t = s.getOrCreateTag();
        int f = t.getInt("HideFlags");
        f = ligar ? (f | bit) : (f & ~bit);
        if (f == 0) t.remove("HideFlags");
        else t.putInt("HideFlags", f);
    }

    /** Esconde (ou mostra) a lista de encantamentos do jogo na descrição (o mod mostra os níveis de verdade). */
    public static void esconderEncantamentos(ItemStack s, boolean esconder) {
        bandeira(s, 1, esconder);
    }
}
