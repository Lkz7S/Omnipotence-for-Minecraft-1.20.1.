package com.onipotencia.entity;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * O que os chefes cósmicos têm em comum:
 * - a vida de verdade num BigDecimal (octilhões; o jogo só guarda até 1024 num float, então a vida do jogo é a fração);
 *   todo dano tira o valor exato; o golpe de um Onipotente só derruba de uma vez se passar de toda a vida restante;
 * - a barra de chefe (o jogo a mantém; o cliente a desenha do nosso jeito, BarraChefe);
 * - a lista de efeitos que duram (cada um anda um tique por vez) e os efeitos visíveis (EfeitoCosmico) que eles usam.
 */
public abstract class ChefeCosmico extends PathfinderMob implements Enemy {
    private static final EntityDataAccessor<Integer> ACAO = SynchedEntityData.defineId(ChefeCosmico.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> INICIO = SynchedEntityData.defineId(ChefeCosmico.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> FASE = SynchedEntityData.defineId(ChefeCosmico.class, EntityDataSerializers.INT);

    protected static final Vector3f[] CORES = {new Vector3f(0.62F, 0.25F, 1.0F), new Vector3f(0.22F, 0.38F, 1.0F),
            new Vector3f(0.95F, 0.4F, 0.9F), new Vector3f(0.45F, 0.85F, 1.0F), new Vector3f(0.85F, 0.8F, 1.0F)};

    /** A vida de verdade (null só durante o construtor do jogo, que chama setHealth antes de tudo). */
    private BigDecimal vida;
    private boolean mexendo = false;
    protected final ServerBossEvent barra;
    private String textoBarra = "";
    private int faseAnunciada = 1;
    protected final List<Efeito> efeitos = new ArrayList<>();

    protected ChefeCosmico(EntityType<? extends ChefeCosmico> tipo, Level level, BossEvent.BossBarColor cor) {
        super(tipo, level);
        this.vida = vidaMaxima();
        this.barra = new ServerBossEvent(Component.translatable(chaveBarra(), this.getDisplayName(), vidaTexto(vida)), cor,
                BossEvent.BossBarOverlay.PROGRESS);
        this.setPersistenceRequired();
        this.xpReward = 2000;
    }

    /** 87 octilhões, 55 octilhões... */
    protected abstract BigDecimal vidaMaxima();

    /** A chave do nome da barra (o cliente reconhece o chefe por ela e desenha a barra dele). */
    protected abstract String chaveBarra();

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ACAO, 0);
        this.entityData.define(INICIO, 0);
        this.entityData.define(FASE, 1);
    }

    // =====================================================================
    // Ação atual (o desenho lê para animar)
    // =====================================================================

    public int acao() {
        return this.entityData.get(ACAO);
    }

    public int inicioAcao() {
        return this.entityData.get(INICIO);
    }

    protected void comecar(int a) {
        this.entityData.set(ACAO, a);
        this.entityData.set(INICIO, this.tickCount);
    }

    protected void parar() {
        this.entityData.set(ACAO, 0);
    }

    public int faseVista() {
        return this.entityData.get(FASE);
    }

    // =====================================================================
    // A vida
    // =====================================================================

    public BigDecimal vidaReal() {
        return vida;
    }

    public double fracao() {
        return vida == null ? 1.0 : vida.divide(vidaMaxima(), MathContext.DECIMAL64).doubleValue();
    }

    public int fase() {
        double f = fracao();
        return f > 0.5 ? 1 : f > 0.15 ? 2 : 3;
    }

    @Override
    public void setHealth(float h) {
        if (vida == null || mexendo || this.level().isClientSide()) {
            super.setHealth(h);
            return;
        }
        if (Float.isNaN(h)) return;
        float antes = this.getHealth();
        if (h < antes) perder((double) antes - (double) h); // o jogo faz vida - dano: a diferença é o dano inteiro
        else mostrarVida(); // não se cura por fora
    }

    private void perder(double perda) {
        if (perda > 0) {
            if (Double.isInfinite(perda)) vida = BigDecimal.ZERO;
            else vida = vida.subtract(new BigDecimal(perda));
            if (vida.signum() <= 0) vida = BigDecimal.ZERO;
        }
        mostrarVida();
    }

    private void mostrarVida() {
        mexendo = true;
        try {
            if (vida.signum() <= 0) super.setHealth(0.0F);
            else super.setHealth((float) Math.max(1.0, fracao() * this.getMaxHealth()));
        } finally {
            mexendo = false;
        }
    }

    /** O golpe de um Onipotente (o dano da arma, já com a resistência): só derruba se passar de toda a vida que resta. */
    public void danoOnipotente(double efetivo) {
        if (Double.isNaN(efetivo) || efetivo <= 0) return;
        if (Double.isInfinite(efetivo) || new BigDecimal(efetivo).compareTo(vida) >= 0) {
            vida = BigDecimal.ZERO;
            mostrarVida();
        }
    }

    /** "86,99 octilhões" (o separador e o nome da ordem vêm da língua de quem vê). */
    public static Component vidaTexto(BigDecimal v) {
        if (v.signum() <= 0) return Component.literal("0");
        int ordem = v.precision() - v.scale() - 1;
        if (ordem < 3) return Component.literal(v.setScale(0, RoundingMode.CEILING).toPlainString());
        int grupo = Math.min(ordem / 3, 9);
        BigDecimal m = v.movePointLeft(grupo * 3).setScale(2, RoundingMode.DOWN);
        String inteiro = m.toBigInteger().toString();
        int dec = m.remainder(BigDecimal.ONE).movePointRight(2).intValue();
        return Component.translatable("onipotencia.cosmico.num", inteiro, String.format(java.util.Locale.ROOT, "%02d", dec),
                Component.translatable("onipotencia.cosmico.e" + grupo * 3));
    }

    protected void atualizarBarra() {
        barra.setProgress((float) Mth.clamp(fracao(), 0.0, 1.0));
        int f = fase();
        String chave = vida.round(new MathContext(4, RoundingMode.DOWN)).toString();
        if (!chave.equals(textoBarra) || this.tickCount % 100 == 0) {
            textoBarra = chave;
            barra.setName(Component.translatable(chaveBarra(), this.getDisplayName(), vidaTexto(vida)));
        }
        if (this.entityData.get(FASE) != f) this.entityData.set(FASE, f);
        if (f > faseAnunciada) {
            faseAnunciada = f;
            mudouDeFase(f);
        }
    }

    /** Ao entrar na fase 2 ou 3. */
    protected abstract void mudouDeFase(int f);

    // =====================================================================
    // Quem pode ser atingido
    // =====================================================================

    protected boolean atingivel(LivingEntity e) {
        if (e == this || !e.isAlive() || e instanceof ChefeCosmico || e instanceof ArmorStand) return false;
        return !(e instanceof Player p) || (!p.isCreative() && !p.isSpectator());
    }

    protected LivingEntity procurar(double raio) {
        LivingEntity melhor = null;
        double md = Double.MAX_VALUE;
        for (Player p : this.level().getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(raio), this::atingivel)) {
            double d = p.distanceToSqr(this);
            if (d < md) {
                md = d;
                melhor = p;
            }
        }
        return melhor;
    }

    protected float forca() {
        return (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
    }

    // =====================================================================
    // Efeitos
    // =====================================================================

    protected interface Efeito {
        /** false = acabou. */
        boolean tick(ServerLevel n);

        /** Quando acaba ou o chefe some: tira o que for visível. */
        default void fim() {
        }
    }

    protected void tickEfeitos(ServerLevel n) {
        for (int i = efeitos.size() - 1; i >= 0; i--) {
            Efeito e = efeitos.get(i);
            boolean segue;
            try {
                segue = e.tick(n);
            } catch (RuntimeException ex) {
                segue = false;
            }
            if (!segue) {
                e.fim();
                efeitos.remove(i);
            }
        }
    }

    protected EfeitoCosmico visual(ServerLevel n, int tipo, Vec3 pos, float raio, int cor) {
        return EfeitoCosmico.criar(n, tipo, pos, raio, cor);
    }

    protected static void tirar(EfeitoCosmico e) {
        if (e != null && !e.isRemoved()) e.discard();
    }

    @Override
    public void remove(RemovalReason motivo) {
        for (Efeito e : efeitos) e.fim();
        efeitos.clear();
        super.remove(motivo);
    }

    // =====================================================================
    // Ajudantes
    // =====================================================================

    protected static DustParticleOptions poeira(int cor, float tamanho) {
        return new DustParticleOptions(CORES[Math.floorMod(cor, CORES.length)], Math.min(4.0F, tamanho));
    }

    protected Vec3 aleatorioNaEsfera(double r) {
        double u = this.random.nextDouble() * 2 - 1, a = this.random.nextDouble() * Math.PI * 2;
        double s = Math.sqrt(1 - u * u), k = r * (0.35 + 0.65 * this.random.nextDouble());
        return new Vec3(s * Math.cos(a) * k, u * k, s * Math.sin(a) * k);
    }

    /** Partículas visíveis de longe (até 256 blocos), para todo mundo no mundo. */
    protected static void part(ServerLevel n, ParticleOptions o, double x, double y, double z, int c, double dx, double dy, double dz, double v) {
        for (ServerPlayer sp : n.players()) {
            if (sp.distanceToSqr(x, y, z) < 256.0 * 256.0) n.sendParticles(sp, o, true, x, y, z, c, dx, dy, dz, v);
        }
    }

    protected void empurrar(LivingEntity e, Vec3 de, double forca, double sobe) {
        Vec3 fora = e.position().subtract(de).multiply(1, 0, 1);
        fora = fora.lengthSqr() < 1.0E-4 ? new Vec3(1, 0, 0) : fora.normalize();
        e.setDeltaMovement(e.getDeltaMovement().add(fora.x * forca, sobe, fora.z * forca));
        e.hurtMarked = true;
    }

    /** Fere quem está a até "raio" de "onde" (uma vez), com o dano caindo um pouco com a distância. */
    protected void ferirEmVolta(ServerLevel n, Vec3 onde, double raio, float dano, double empurra, DamageSource fonte) {
        for (LivingEntity e : n.getEntitiesOfClass(LivingEntity.class, new AABB(onde, onde).inflate(raio), this::atingivel)) {
            double d = e.position().add(0, e.getBbHeight() * 0.5, 0).distanceTo(onde);
            if (d > raio + 0.5) continue;
            e.hurt(fonte, (float) (dano * (1.0 - 0.4 * Mth.clamp(d / raio, 0, 1))));
            if (empurra > 0) empurrar(e, onde, empurra, 0.4 + empurra * 0.15);
        }
    }

    protected DamageSource magia() {
        return this.damageSources().indirectMagic(this, this);
    }

    protected DamageSource explosao() {
        return this.damageSources().explosion(this, this);
    }

    protected void som(SoundEvent s, float volume, float tom) {
        this.level().playSound(null, getX(), getY() + this.getBbHeight() * 0.5, getZ(), s, SoundSource.HOSTILE, volume, tom);
    }

    protected void somEm(ServerLevel n, Vec3 p, SoundEvent s, float volume, float tom) {
        n.playSound(null, p.x, p.y, p.z, s, SoundSource.HOSTILE, volume, tom);
    }

    protected void avisar(Component c, boolean barraDeAcao, double raio) {
        if (!(this.level() instanceof ServerLevel n)) return;
        for (ServerPlayer sp : n.players()) {
            if (sp.distanceToSqr(this) < raio * raio) sp.displayClientMessage(c, barraDeAcao);
        }
    }

    protected void anunciar(String chave, double raio) {
        avisar(Component.translatable(chave).withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD), true, raio);
    }

    // =====================================================================
    // Dano, chefe, salvar
    // =====================================================================

    @Override
    public boolean hurt(DamageSource fonte, float dano) {
        if (fonte.is(DamageTypes.IN_WALL) || fonte.is(DamageTypes.FALL) || fonte.is(DamageTypes.DROWN) || fonte.is(DamageTypes.CRAMMING)
                || fonte.is(DamageTypes.FLY_INTO_WALL) || fonte.is(DamageTypes.SONIC_BOOM) && fonte.getEntity() == this) return false;
        if (fonte.getEntity() == this || fonte.getEntity() instanceof ChefeCosmico) return false;
        boolean r = super.hurt(fonte, dano);
        if (r && fonte.getEntity() instanceof LivingEntity quem && atingivel(quem) && quem != this.getTarget()
                && (this.getTarget() == null || this.random.nextInt(3) == 0)) this.setTarget(quem);
        return r;
    }

    @Override
    public void die(DamageSource fonte) {
        super.die(fonte);
        barra.setProgress(0.0F);
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    public boolean removeWhenFarAway(double d) {
        return false;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer p) {
        super.startSeenByPlayer(p);
        barra.addPlayer(p);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer p) {
        super.stopSeenByPlayer(p);
        barra.removePlayer(p);
    }

    @Override
    public void setCustomName(Component nome) {
        super.setCustomName(nome);
        textoBarra = "";
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("VidaCosmica", vida.toPlainString());
        tag.putInt("FaseAnunciada", faseAnunciada);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        mexendo = true;
        try {
            super.readAdditionalSaveData(tag);
        } finally {
            mexendo = false;
        }
        if (tag.contains("VidaCosmica")) {
            try {
                vida = new BigDecimal(tag.getString("VidaCosmica"));
            } catch (NumberFormatException ignored) {
                vida = vidaMaxima();
            }
        }
        if (vida.compareTo(vidaMaxima()) > 0) vida = vidaMaxima();
        if (vida.signum() <= 0) vida = BigDecimal.ONE;
        faseAnunciada = Math.max(1, tag.getInt("FaseAnunciada"));
        textoBarra = "";
        mostrarVida();
    }
}
