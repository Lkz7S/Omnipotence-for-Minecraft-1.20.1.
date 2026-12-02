package com.onipotencia.network;

import com.onipotencia.Coordenadas;
import net.minecraft.network.FriendlyByteBuf;

/** Servidor -> cliente: onde uma entidade está além das 3 dimensões. */
public record CoordenadasPayload(int entidade, double w, double v, double fase, int prof, boolean superposto, boolean visao8, int posto, boolean dez, boolean onze) {
    public static CoordenadasPayload de(int id, Coordenadas c) {
        return c == null ? new CoordenadasPayload(id, 0, 0, 0, 0, false, false, 3, false, false)
                : new CoordenadasPayload(id, c.w, c.v, c.fase, c.prof, c.superposto, c.visao8, c.posto, c.dez, c.onze);
    }

    public Coordenadas coordenadas() {
        Coordenadas c = new Coordenadas();
        c.w = w;
        c.v = v;
        c.fase = fase;
        c.prof = prof;
        c.superposto = superposto;
        c.visao8 = visao8;
        c.posto = posto;
        c.dez = dez;
        c.onze = onze;
        return c;
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeInt(entidade);
        buf.writeDouble(w);
        buf.writeDouble(v);
        buf.writeDouble(fase);
        buf.writeInt(prof);
        buf.writeBoolean(superposto);
        buf.writeBoolean(visao8);
        buf.writeInt(posto);
        buf.writeBoolean(dez);
        buf.writeBoolean(onze);
    }

    public static CoordenadasPayload decode(FriendlyByteBuf buf) {
        return new CoordenadasPayload(buf.readInt(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readInt(), buf.readBoolean(), buf.readBoolean(), buf.readInt(), buf.readBoolean(), buf.readBoolean());
    }
}
