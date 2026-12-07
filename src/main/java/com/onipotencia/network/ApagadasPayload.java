package com.onipotencia.network;

import net.minecraft.network.FriendlyByteBuf;

import java.util.ArrayList;
import java.util.List;

/** Servidor -> cliente: o que o Yog-Sothoth apagou do seu destino (o cliente usa para barrar telas de morte forçadas). */
public record ApagadasPayload(List<String> lista) {
    public void encode(FriendlyByteBuf buf) {
        buf.writeVarInt(lista.size());
        for (String s : lista) buf.writeUtf(s, 1024);
    }

    public static ApagadasPayload decode(FriendlyByteBuf buf) {
        int n = Math.min(buf.readVarInt(), 4096);
        List<String> l = new ArrayList<>(n);
        for (int i = 0; i < n; i++) l.add(buf.readUtf(1024));
        return new ApagadasPayload(l);
    }
}
