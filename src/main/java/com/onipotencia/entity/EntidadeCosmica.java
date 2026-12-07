package com.onipotencia.entity;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * A Entidade Cósmica: um ser feito do próprio espaço (a skin de galáxia, roxa de um lado e azul do outro), que flutua em
 * volta de quem ela caça. Tem 87 octilhões de vida (87 × 10²⁷) e ataques que lembram o espaço:
 *
 * - Punho Estelar (de perto), Chuva de Meteoros, Singularidade (um buraco negro que puxa tudo e depois colapsa),
 *   Supernova (carrega e explode em volta dela), Constelação (estrelas em volta do alvo, ligadas por linhas que acendem
 *   e prendem quem está dentro), Raio de Quasar (um feixe que varre), Colapso Gravitacional (tudo sobe e é jogado no
 *   chão), Buraco de Minhoca (ela some e aparece atrás do alvo), Nebulosa (uma nuvem colorida que cega e corrói) e,
 *   abaixo da metade da vida, o Big Bang (escuridão, tudo converge num ponto e uma onda de luz varre tudo).
 * - A vida de verdade fica num BigDecimal (o jogo só guarda até 1024 num float); a vida do jogo é só a fração dela.
 *   Dano normal tira o valor exato. O golpe de um Onipotente só a derruba de uma vez se o dano da arma passar de toda a
 *   vida que resta.
 * - Nenhum ataque quebra blocos.
 */
public class EntidadeCosmica extends PathfinderMob implements Enemy {
    public static final float LARGURA = 1.2F, ALTURA = 3.6F, ESCALA = 2.0F;
    /** 87 octilhões. */
    public static final BigDecimal VIDA_MAX = new BigDecimal("87e27").setScale(0, RoundingMode.UNNECESSARY);

    public static final int NADA = 0, GOLPE = 1, METEOROS = 2, SINGULARIDADE = 3, SUPERNOVA = 4, CONSTELACAO = 5, QUASAR = 6,
            GRAVIDADE = 7, MINHOCA = 8, NEBULOSA = 9, BIG_BANG = 10;
    public static final int[] DURACAO = {1, 16, 50, 110, 60, 60, 50, 70, 24, 130, 120};
    public static final String[] NOMES = {"", "golpe", "meteoros", "singularidade", "supernova", "constelacao", "quasar",
            "gravidade", "minhoca", "nebulosa", "big_bang"};

    private static final EntityDataAccessor<Integer> ACAO = SynchedEntityData.defineId(EntidadeCosmica.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> INICIO = SynchedEntityData.defineId(EntidadeCosmica.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> FASE = SynchedEntityData.defineId(EntidadeCosmica.class, EntityDataSerializers.INT);

    private static final Vector3f[] CORES = {new Vector3f(0.62F, 0.25F, 1.0F), new Vector3f(0.22F, 0.38F, 1.0F),
            new Vector3f(0.95F, 0.4F, 0.9F), new Vector3f(0.45F, 0.85F, 1.0F), new Vector3f(0.85F, 0.8F, 1.0F)};

    /** A vida de verdade (null só durante o construtor do jogo, que chama setHealth antes de tudo). */
    private BigDecimal vida = VIDA_MAX;
    private boolean mexendo = false;
    private final ServerBossEvent barra = new ServerBossEvent(this.getDisplayName(), BossEvent.BossBarColor.PURPLE,
            BossEvent.BossBarOverlay.PROGRESS);
    private String textoBarra = "";
    private int faseAnunciada = 1;

    private final List<Efeito> efeitos = new ArrayList<>();
    private int espera = 50, esperaGolpe = 0, esperaBigBang = 300, proximaBusca = 0, ultima = NADA;
    private Vec3 ancora, alvoDoPoder, destinoMinhoca;
    private double angOrbita, yawQuasar, pitchQuasar;
    private final List<UUID> levantados = new ArrayList<>();

    public EntidadeCosmica(EntityType<? extends EntidadeCosmica> tipo, Level level) {
        super(tipo, level);
        this.setPersistenceRequired();
        this.setNoGravity(true);
        this.xpReward = 1000;
        this.angOrbita = this.random.nextDouble() * Math.PI * 2;
    }

    public static AttributeSupplier.Builder atributos() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 1024.0)
                .add(Attributes.ATTACK_DAMAGE, 60.0)
                .add(Attributes.MOVEMENT_SPEED, 0.35)
                .add(Attributes.FLYING_SPEED, 0.6)
                .add(Attributes.FOLLOW_RANGE, 96.0)
                .add(Attributes.ARMOR, 30.0)
                .add(Attributes.ARMOR_TOUGHNESS, 20.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(ACAO, NADA);
        this.entityData.define(INICIO, 0);
        this.entityData.define(FASE, 1);
    }

    // =====================================================================
    // O que o desenho lê
    // =====================================================================

    public int acao() {
        return this.entityData.get(ACAO);
    }

    public int faseVista() {
        return this.entityData.get(FASE);
    }

    /** 0 a 1: em que ponto da ação ela está. */
    public float faseDaAcao(float pt) {
        int a = acao();
        if (a <= NADA || a >= DURACAO.length) return 0;
        return Mth.clamp((this.tickCount - this.entityData.get(INICIO) + pt) / DURACAO[a], 0.0F, 1.0F);
    }

    @Override
    public AABB getBoundingBoxForCulling() {
        return this.getBoundingBox().inflate(3.0);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double d) {
        return d < 192.0 * 192.0;
    }

    // =====================================================================
    // A vida de 87 octilhões
    // =====================================================================

    public BigDecimal vidaReal() {
        return vida;
    }

    /** Quanto da vida resta (0 a 1). */
    public double fracao() {
        return vida == null ? 1.0 : vida.divide(VIDA_MAX, MathContext.DECIMAL64).doubleValue();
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
        else mostrarVida(); // ela não se cura por fora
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

    /** O golpe de um Onipotente (o dano da arma, já com a resistência): só a derruba se passar de toda a vida que resta. */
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

    private void atualizarBarra() {
        barra.setProgress((float) Mth.clamp(fracao(), 0.0, 1.0));
        int f = fase();
        barra.setColor(f == 1 ? BossEvent.BossBarColor.PURPLE : f == 2 ? BossEvent.BossBarColor.BLUE : BossEvent.BossBarColor.WHITE);
        String chave = vida.round(new MathContext(4, RoundingMode.DOWN)).toString();
        if (!chave.equals(textoBarra) || this.tickCount % 100 == 0) {
            textoBarra = chave;
            barra.setName(Component.translatable("onipotencia.cosmico.barra", this.getDisplayName(), vidaTexto(vida)));
        }
        if (this.entityData.get(FASE) != f) this.entityData.set(FASE, f);
        if (f > faseAnunciada) {
            faseAnunciada = f;
            avisar(Component.translatable("onipotencia.cosmico.fase" + f).withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.ITALIC), false, 96);
            som(SoundEvents.ENDER_DRAGON_GROWL, 6.0F, 0.6F);
            if (this.level() instanceof ServerLevel n) {
                part(n, ParticleTypes.FLASH, getX(), getY() + 2, getZ(), 3, 1, 1, 1, 0);
                part(n, ParticleTypes.END_ROD, getX(), getY() + 2, getZ(), 150, 0.5, 0.5, 0.5, 0.6);
            }
        }
    }

    // =====================================================================
    // Quem ela ataca
    // =====================================================================

    /** Pode ser atingido pelos poderes dela (todos os vivos, menos ela, outras entidades cósmicas e quem só observa). */
    private boolean atingivel(LivingEntity e) {
        if (e == this || !e.isAlive() || e instanceof EntidadeCosmica || e instanceof ArmorStand) return false;
        return !(e instanceof Player p) || (!p.isCreative() && !p.isSpectator());
    }

    private LivingEntity procurar(double raio) {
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

    // =====================================================================
    // O tique
    // =====================================================================

    @Override
    protected void registerGoals() {
        // tudo no tique
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide()) {
            auraNoCliente();
            return;
        }
        ServerLevel nivel = (ServerLevel) this.level();
        if (this.isDeadOrDying()) return;
        atualizarBarra();

        for (int i = efeitos.size() - 1; i >= 0; i--) {
            if (!efeitos.get(i).tick(nivel)) efeitos.remove(i);
        }

        LivingEntity alvo = this.getTarget();
        if (alvo != null && (!alvo.isAlive() || !atingivel(alvo) || alvo.distanceToSqr(this) > 112 * 112 || alvo.level() != nivel)) {
            this.setTarget(null);
            alvo = null;
        }
        if (--proximaBusca <= 0) {
            proximaBusca = 10;
            LivingEntity novo = procurar(64.0);
            if (novo != null && (alvo == null || novo.distanceToSqr(this) < alvo.distanceToSqr(this) * 0.5)) {
                this.setTarget(novo);
                alvo = novo;
            }
        }
        if (alvo != null) alvoDoPoder = alvo.position();

        int a = acao();
        if (a != NADA) {
            int t = this.tickCount - this.entityData.get(INICIO);
            agir(nivel, a, t, alvo);
            if (t >= DURACAO[a]) this.entityData.set(ACAO, NADA);
        }
        a = acao();

        voar(alvo, a);

        if (esperaGolpe > 0) esperaGolpe--;
        if (espera > 0) espera--;
        if (esperaBigBang > 0) esperaBigBang--;
        if (alvo != null && a == NADA) escolher(alvo);
        if (this.tickCount % 160 == 0 && this.random.nextInt(2) == 0) som(SoundEvents.BEACON_AMBIENT, 3.0F, 0.5F);
    }

    private void voar(LivingEntity alvo, int a) {
        Vec3 destino;
        if (alvo != null) {
            angOrbita += 0.01 + 0.006 * fase();
            if (a == GOLPE || a == MINHOCA) {
                Vec3 fora = this.position().subtract(alvo.position()).multiply(1, 0, 1);
                fora = fora.lengthSqr() < 1.0E-4 ? new Vec3(1, 0, 0) : fora.normalize();
                destino = alvo.position().add(fora.scale(2.2)).add(0, 0.6, 0);
            } else {
                destino = alvo.position().add(Math.cos(angOrbita) * 9.0, 4.5 + Math.sin(this.tickCount * 0.05) * 1.2, Math.sin(angOrbita) * 9.0);
            }
            this.getLookControl().setLookAt(alvo, 40.0F, 40.0F);
            double dx = alvo.getX() - getX(), dz = alvo.getZ() - getZ();
            float yaw = (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90.0F;
            this.setYRot(yaw);
            this.yBodyRot = yaw;
            this.yHeadRot = yaw;
        } else {
            if (ancora == null) ancora = this.position();
            destino = ancora.add(0, Math.sin(this.tickCount * 0.04) * 0.8, 0);
        }
        boolean parado = a == SUPERNOVA || a == QUASAR || a == BIG_BANG;
        Vec3 v = this.getDeltaMovement();
        if (!parado) {
            Vec3 d = destino.subtract(this.position());
            double dist = d.length();
            if (dist > 0.3) v = v.add(d.scale(Math.min(0.05 + 0.02 * fase(), dist * 0.03) / dist));
        } else {
            v = v.scale(0.6);
            if (a == BIG_BANG && this.tickCount - this.entityData.get(INICIO) < 60) v = v.add(0, 0.04, 0);
        }
        if (this.horizontalCollision) v = v.add(0, 0.12, 0);
        this.setDeltaMovement(v);
    }

    @Override
    public void travel(Vec3 entrada) {
        if (this.isControlledByLocalInstance()) {
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9));
        }
        this.calculateEntityAnimation(false);
    }

    @Override
    public boolean causeFallDamage(float distancia, float mult, DamageSource fonte) {
        return false;
    }

    @Override
    protected void checkFallDamage(double y, boolean chao, BlockState estado, BlockPos pos) {
        // ela flutua
    }

    @Override
    public boolean onClimbable() {
        return false;
    }

    private void escolher(LivingEntity alvo) {
        double d = alvo.distanceTo(this);
        int f = fase();
        if (d < 5.0 && esperaGolpe <= 0) {
            comecar(GOLPE);
            esperaGolpe = 22;
            return;
        }
        if (espera > 0) return;
        int escolha;
        if (f >= 2 && esperaBigBang <= 0) {
            escolha = BIG_BANG;
            esperaBigBang = f >= 3 ? 500 : 800;
        } else {
            int[] op = d > 26 ? new int[]{MINHOCA, METEOROS, QUASAR, MINHOCA}
                    : new int[]{METEOROS, SINGULARIDADE, SUPERNOVA, CONSTELACAO, QUASAR, GRAVIDADE, MINHOCA, NEBULOSA};
            escolha = op[this.random.nextInt(op.length)];
            if (escolha == ultima) escolha = op[this.random.nextInt(op.length)];
        }
        ultima = escolha;
        comecar(escolha);
        espera = DURACAO[escolha] + (f == 1 ? 50 : f == 2 ? 30 : 15) + this.random.nextInt(30);
        avisar(Component.translatable("onipotencia.cosmico.ataque." + NOMES[escolha]).withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD),
                true, 64);
    }

    private void comecar(int a) {
        this.entityData.set(ACAO, a);
        this.entityData.set(INICIO, this.tickCount);
    }

    private float forca() {
        return (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
    }

    private Vec3 centro() {
        return this.position().add(0, ALTURA * 0.55, 0);
    }

    // =====================================================================
    // Os ataques
    // =====================================================================

    private void agir(ServerLevel n, int a, int t, LivingEntity alvo) {
        Vec3 p = alvo != null ? alvo.position() : alvoDoPoder != null ? alvoDoPoder : this.position().add(this.getLookAngle().scale(8));
        switch (a) {
            case GOLPE -> punho(n, t, alvo);
            case METEOROS -> meteoros(n, t, p);
            case SINGULARIDADE -> {
                if (t == 0) {
                    som(SoundEvents.BEACON_DEACTIVATE, 4.0F, 0.5F);
                    som(SoundEvents.PORTAL_TRIGGER, 3.0F, 0.6F);
                }
                if (t == 6) efeitos.add(new Singularidade(p.add(0, 1.5, 0), 95));
            }
            case SUPERNOVA -> supernova(n, t);
            case CONSTELACAO -> {
                if (t == 0) efeitos.add(new Constelacao(p));
            }
            case QUASAR -> quasar(n, t, alvo);
            case GRAVIDADE -> gravidade(n, t);
            case MINHOCA -> minhoca(n, t, alvo);
            case NEBULOSA -> {
                if (t == 0) som(SoundEvents.AMETHYST_BLOCK_RESONATE, 4.0F, 0.5F);
                if (t == 6) efeitos.add(new Nebulosa(p.add(0, 1, 0), 8.0, 120));
            }
            case BIG_BANG -> bigBang(n, t);
            default -> {
            }
        }
    }

    // ---- Punho Estelar ----
    private void punho(ServerLevel n, int t, LivingEntity alvo) {
        if (t != 8 || alvo == null || alvo.distanceTo(this) > 6.5) return;
        alvo.hurt(this.damageSources().mobAttack(this), forca());
        empurrar(alvo, this.position(), 2.0, 0.5);
        Vec3 q = alvo.position().add(0, 1, 0);
        part(n, ParticleTypes.FLASH, q.x, q.y, q.z, 1, 0, 0, 0, 0);
        part(n, ParticleTypes.END_ROD, q.x, q.y, q.z, 40, 0.3, 0.3, 0.3, 0.45);
        part(n, poeira(1, 2.5F), q.x, q.y, q.z, 25, 0.6, 0.6, 0.6, 0);
        n.playSound(null, q.x, q.y, q.z, SoundEvents.PLAYER_ATTACK_STRONG, SoundSource.HOSTILE, 2.0F, 0.6F);
        n.playSound(null, q.x, q.y, q.z, SoundEvents.AMETHYST_BLOCK_BREAK, SoundSource.HOSTILE, 3.0F, 0.5F);
    }

    // ---- Chuva de Meteoros ----
    private void meteoros(ServerLevel n, int t, Vec3 p) {
        if (t == 0) {
            som(SoundEvents.BEACON_ACTIVATE, 4.0F, 0.5F);
            Vec3 c = centro();
            part(n, ParticleTypes.FLAME, c.x, c.y + 2, c.z, 40, 0.5, 0.8, 0.5, 0.05);
        }
        if (t < 4 || t > 40 || t % 3 != 1) return;
        double ang = this.random.nextDouble() * Math.PI * 2, r = this.random.nextDouble() * 7.0;
        Vec3 chao = p.add(Math.cos(ang) * r, 0, Math.sin(ang) * r);
        Vec3 de = chao.add((this.random.nextDouble() - 0.5) * 16, 30 + this.random.nextDouble() * 10, (this.random.nextDouble() - 0.5) * 16);
        efeitos.add(new Meteorinho(de, chao.subtract(de).normalize().scale(1.3)));
        if (t % 9 == 1) n.playSound(null, de.x, de.y, de.z, SoundEvents.FIRECHARGE_USE, SoundSource.HOSTILE, 4.0F, 0.5F);
    }

    // ---- Supernova ----
    private void supernova(ServerLevel n, int t) {
        Vec3 c = centro();
        if (t < 40) {
            for (int i = 0; i < 6; i++) {
                Vec3 o = aleatorioNaEsfera(10.0);
                part(n, ParticleTypes.END_ROD, c.x + o.x, c.y + o.y, c.z + o.z, 0, -o.x, -o.y, -o.z, 0.09);
                if (i % 2 == 0) part(n, ParticleTypes.FLAME, c.x + o.x * 0.6, c.y + o.y * 0.6, c.z + o.z * 0.6, 0, -o.x, -o.y, -o.z, 0.06);
            }
            part(n, poeira(4, 3.5F), c.x, c.y, c.z, 6, 0.5, 0.5, 0.5, 0);
            if (t % 8 == 0) som(SoundEvents.BEACON_POWER_SELECT, 4.0F, 0.5F + t / 40.0F);
        }
        if (t != 42) return;
        float f = forca();
        for (LivingEntity e : n.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(18.0), this::atingivel)) {
            double d = e.distanceTo(this);
            if (d > 18.0) continue;
            e.hurt(this.damageSources().explosion(this, this), (float) Math.max(f * 0.2, f * 1.8 * (1.0 - d / 20.0)));
            e.setSecondsOnFire(6);
            e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 30, 0));
            empurrar(e, c, 2.4, 0.8);
        }
        part(n, ParticleTypes.FLASH, c.x, c.y, c.z, 4, 2, 2, 2, 0);
        part(n, ParticleTypes.EXPLOSION_EMITTER, c.x, c.y, c.z, 2, 1, 1, 1, 0);
        part(n, ParticleTypes.END_ROD, c.x, c.y, c.z, 250, 0.3, 0.3, 0.3, 1.0);
        part(n, ParticleTypes.FLAME, c.x, c.y, c.z, 150, 0.3, 0.3, 0.3, 0.8);
        part(n, poeira(4, 4.0F), c.x, c.y, c.z, 80, 3, 3, 3, 0);
        som(SoundEvents.GENERIC_EXPLODE, 6.0F, 0.5F);
        som(SoundEvents.LIGHTNING_BOLT_THUNDER, 6.0F, 0.6F);
        efeitos.add(new Onda(c, 18.0, 1.5, 0, ParticleTypes.FLAME, poeira(4, 3.0F)));
    }

    // ---- Raio de Quasar ----
    private void quasar(ServerLevel n, int t, LivingEntity alvo) {
        Vec3 olho = this.getEyePosition();
        if (t == 0) {
            som(SoundEvents.BEACON_ACTIVATE, 4.0F, 2.0F);
            som(SoundEvents.GUARDIAN_ATTACK, 4.0F, 0.5F);
        }
        if (t < 12) {
            Vec3 frente = olho.add(this.getLookAngle().scale(1.5));
            for (int i = 0; i < 4; i++) {
                Vec3 o = aleatorioNaEsfera(3.0);
                part(n, ParticleTypes.END_ROD, frente.x + o.x, frente.y + o.y, frente.z + o.z, 0, -o.x, -o.y, -o.z, 0.12);
            }
            part(n, poeira(3, 2.0F), frente.x, frente.y, frente.z, 4, 0.2, 0.2, 0.2, 0);
            if (t == 11) {
                Vec3 mira = alvo != null ? alvo.position().add(0, alvo.getBbHeight() * 0.5, 0) : olho.add(this.getLookAngle().scale(10));
                Vec3 d = mira.subtract(olho);
                yawQuasar = Math.atan2(d.z, d.x);
                pitchQuasar = Math.atan2(d.y, Math.sqrt(d.x * d.x + d.z * d.z));
            }
            return;
        }
        if (t > 44) return;
        double yaw = yawQuasar + (-0.45 + 0.9 * (t - 12) / 32.0);
        Vec3 dir = new Vec3(Math.cos(yaw) * Math.cos(pitchQuasar), Math.sin(pitchQuasar), Math.sin(yaw) * Math.cos(pitchQuasar));
        this.setYRot((float) (yaw * Mth.RAD_TO_DEG) - 90.0F);
        this.yBodyRot = this.getYRot();
        this.yHeadRot = this.getYRot();
        Vec3 fim = olho.add(dir.scale(48));
        HitResult hr = n.clip(new ClipContext(olho, fim, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        if (hr.getType() != HitResult.Type.MISS) fim = hr.getLocation();
        double comp = fim.distanceTo(olho);
        for (double s = 1.0; s < comp; s += 1.0) {
            Vec3 q = olho.add(dir.scale(s));
            part(n, ParticleTypes.END_ROD, q.x, q.y, q.z, 1, 0.03, 0.03, 0.03, 0.0);
            if (((int) s) % 2 == 0) part(n, poeira(3, 1.8F), q.x, q.y, q.z, 1, 0.1, 0.1, 0.1, 0);
        }
        if (t % 3 == 0) {
            part(n, ParticleTypes.EXPLOSION, fim.x, fim.y, fim.z, 1, 0.3, 0.3, 0.3, 0);
            part(n, ParticleTypes.LAVA, fim.x, fim.y, fim.z, 2, 0.3, 0.3, 0.3, 0);
        }
        if (t % 10 == 2) n.playSound(null, fim.x, fim.y, fim.z, SoundEvents.BEACON_AMBIENT, SoundSource.HOSTILE, 3.0F, 2.0F);
        if (t % 4 != 0) return;
        AABB caixa = new AABB(olho, fim).inflate(1.5);
        for (LivingEntity e : n.getEntitiesOfClass(LivingEntity.class, caixa, this::atingivel)) {
            if (e.getBoundingBox().inflate(0.6).clip(olho, fim).isEmpty()) continue;
            e.hurt(this.damageSources().indirectMagic(this, this), forca() * 0.4F);
            e.setSecondsOnFire(3);
        }
    }

    // ---- Colapso Gravitacional ----
    private void gravidade(ServerLevel n, int t) {
        if (t == 0) {
            levantados.clear();
            som(SoundEvents.ELDER_GUARDIAN_CURSE, 4.0F, 0.6F);
            for (LivingEntity e : n.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(22.0), this::atingivel)) {
                if (e.distanceTo(this) > 22.0) continue;
                levantados.add(e.getUUID());
                Vec3 v = e.getDeltaMovement();
                e.setDeltaMovement(v.x * 0.2, 1.35, v.z * 0.2);
                e.hurtMarked = true;
                e.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 34, 2));
                part(n, ParticleTypes.REVERSE_PORTAL, e.getX(), e.getY() + 1, e.getZ(), 30, 0.4, 1.5, 0.4, 0.05);
            }
            return;
        }
        if (t < 40) {
            if (t % 2 == 0) for (UUID u : levantados) {
                if (n.getEntity(u) instanceof LivingEntity e) part(n, ParticleTypes.REVERSE_PORTAL, e.getX(), e.getY(), e.getZ(), 4, 0.4, 0.2, 0.4, 0.02);
            }
            return;
        }
        if (t != 40) return;
        som(SoundEvents.WARDEN_SONIC_BOOM, 5.0F, 0.6F);
        for (UUID u : levantados) {
            if (!(n.getEntity(u) instanceof LivingEntity e) || !e.isAlive() || e.distanceTo(this) > 48) continue;
            e.removeEffect(MobEffects.LEVITATION);
            e.setDeltaMovement(0, -3.2, 0);
            e.hurtMarked = true;
            e.hurt(this.damageSources().indirectMagic(this, this), forca() * 0.5F);
            part(n, ParticleTypes.EXPLOSION, e.getX(), e.getY() + 1, e.getZ(), 2, 0.3, 0.3, 0.3, 0);
            part(n, poeira(0, 3.0F), e.getX(), e.getY() + 1, e.getZ(), 20, 0.5, 1, 0.5, 0);
        }
        levantados.clear();
    }

    // ---- Buraco de Minhoca ----
    private void minhoca(ServerLevel n, int t, LivingEntity alvo) {
        if (t == 0) {
            Vec3 olhar = alvo != null ? alvo.getLookAngle().multiply(1, 0, 1) : this.getLookAngle().multiply(1, 0, 1);
            olhar = olhar.lengthSqr() < 1.0E-4 ? new Vec3(1, 0, 0) : olhar.normalize();
            Vec3 base = alvo != null ? alvo.position() : this.position();
            destinoMinhoca = base.subtract(olhar.scale(3.0)).add(0, 0.5, 0);
            if (!n.noCollision(this, this.getBoundingBox().move(destinoMinhoca.subtract(this.position())))) destinoMinhoca = base.add(0, 3.0, 0);
            portal(n, centro());
            portal(n, destinoMinhoca.add(0, 1.8, 0));
            som(SoundEvents.ENDERMAN_TELEPORT, 4.0F, 0.5F);
            n.playSound(null, destinoMinhoca.x, destinoMinhoca.y, destinoMinhoca.z, SoundEvents.ENDERMAN_TELEPORT, SoundSource.HOSTILE, 4.0F, 0.5F);
            return;
        }
        if (t < 8 && destinoMinhoca != null) {
            anel(n, centro(), 1.6, t * 0.4, poeira(0, 2.0F));
            anel(n, destinoMinhoca.add(0, 1.8, 0), 1.6, -t * 0.4, poeira(1, 2.0F));
            return;
        }
        if (t == 8 && destinoMinhoca != null) {
            this.teleportTo(destinoMinhoca.x, destinoMinhoca.y, destinoMinhoca.z);
            this.setDeltaMovement(Vec3.ZERO);
            part(n, ParticleTypes.REVERSE_PORTAL, getX(), getY() + 1.8, getZ(), 120, 0.6, 1.4, 0.6, 0.3);
            return;
        }
        if (t != 12 || alvo == null || alvo.distanceTo(this) > 6.5) return;
        alvo.hurt(this.damageSources().mobAttack(this), forca() * 1.1F);
        alvo.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
        empurrar(alvo, this.position(), 1.6, 0.5);
        n.playSound(null, alvo.getX(), alvo.getY(), alvo.getZ(), SoundEvents.PLAYER_ATTACK_CRIT, SoundSource.HOSTILE, 2.0F, 0.6F);
        n.playSound(null, alvo.getX(), alvo.getY(), alvo.getZ(), SoundEvents.ENDERMAN_SCREAM, SoundSource.HOSTILE, 2.0F, 0.5F);
    }

    // ---- Big Bang ----
    private void bigBang(ServerLevel n, int t) {
        Vec3 c = centro();
        if (t == 0) {
            som(SoundEvents.BEACON_DEACTIVATE, 6.0F, 0.5F);
            som(SoundEvents.ENDER_DRAGON_GROWL, 6.0F, 0.5F);
            for (Player q : n.getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(64.0), this::atingivel)) {
                q.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 140, 0));
            }
        }
        if (t < 60) {
            for (int i = 0; i < 10; i++) {
                Vec3 o = aleatorioNaEsfera(30.0);
                part(n, ParticleTypes.END_ROD, c.x + o.x, c.y + o.y, c.z + o.z, 0, -o.x, -o.y, -o.z, 0.06);
            }
            part(n, poeira(4, 2.0F), c.x, c.y, c.z, 4, 0.3, 0.3, 0.3, 0);
            if (t % 15 == 0) som(SoundEvents.WARDEN_HEARTBEAT, 6.0F, 0.5F);
            return;
        }
        if (t < 70) {
            if (t % 3 == 0) part(n, ParticleTypes.END_ROD, c.x, c.y, c.z, 6, 0.05, 0.05, 0.05, 0.01);
            return;
        }
        if (t != 70) return;
        part(n, ParticleTypes.FLASH, c.x, c.y, c.z, 8, 3, 3, 3, 0);
        part(n, ParticleTypes.EXPLOSION_EMITTER, c.x, c.y, c.z, 6, 4, 4, 4, 0);
        part(n, ParticleTypes.END_ROD, c.x, c.y, c.z, 400, 0.5, 0.5, 0.5, 1.6);
        part(n, ParticleTypes.FLAME, c.x, c.y, c.z, 200, 0.5, 0.5, 0.5, 1.2);
        part(n, poeira(4, 4.0F), c.x, c.y, c.z, 120, 6, 6, 6, 0);
        som(SoundEvents.GENERIC_EXPLODE, 10.0F, 0.3F);
        som(SoundEvents.LIGHTNING_BOLT_THUNDER, 10.0F, 0.4F);
        som(SoundEvents.WITHER_SPAWN, 6.0F, 0.6F);
        efeitos.add(new Onda(c, 42.0, 1.3, forca() * 2.2F, ParticleTypes.END_ROD, poeira(4, 4.0F)));
    }

    // =====================================================================
    // Efeitos que duram (cada um anda um tique por vez)
    // =====================================================================

    private interface Efeito {
        /** false = acabou. */
        boolean tick(ServerLevel n);
    }

    /** Um meteoro pequeno: cai, e ao tocar o chão (ou alguém) explode sem quebrar nada. */
    private final class Meteorinho implements Efeito {
        private Vec3 pos, vel;
        private int idade;

        Meteorinho(Vec3 pos, Vec3 vel) {
            this.pos = pos;
            this.vel = vel;
        }

        @Override
        public boolean tick(ServerLevel n) {
            idade++;
            Vec3 prox = pos.add(vel);
            HitResult hr = n.clip(new ClipContext(pos, prox, ClipContext.Block.COLLIDER, ClipContext.Fluid.ANY, EntidadeCosmica.this));
            boolean bateu = hr.getType() != HitResult.Type.MISS;
            if (bateu) prox = hr.getLocation();
            if (!bateu) bateu = !n.getEntitiesOfClass(LivingEntity.class, new AABB(prox, prox).inflate(1.6), EntidadeCosmica.this::atingivel).isEmpty();
            for (int i = 0; i < 3; i++) {
                Vec3 q = pos.add(vel.scale(i / 3.0));
                part(n, ParticleTypes.FLAME, q.x, q.y, q.z, 3, 0.25, 0.25, 0.25, 0.02);
                part(n, poeira(2, 3.0F), q.x, q.y, q.z, 1, 0.2, 0.2, 0.2, 0);
            }
            part(n, ParticleTypes.LARGE_SMOKE, pos.x, pos.y, pos.z, 2, 0.3, 0.3, 0.3, 0.01);
            part(n, ParticleTypes.LAVA, pos.x, pos.y, pos.z, 1, 0.2, 0.2, 0.2, 0);
            pos = prox;
            if (vel.length() < 2.6) vel = vel.scale(1.04);
            if (!bateu && idade < 90) return true;
            n.explode(EntidadeCosmica.this, pos.x, pos.y + 0.3, pos.z, 2.5F, false, Level.ExplosionInteraction.NONE);
            ferirEmVolta(n, pos, 3.0, forca() * 0.4F, 0.6);
            part(n, ParticleTypes.FLAME, pos.x, pos.y + 0.5, pos.z, 30, 0.3, 0.3, 0.3, 0.25);
            part(n, ParticleTypes.LAVA, pos.x, pos.y + 0.5, pos.z, 10, 0.6, 0.3, 0.6, 0);
            return false;
        }
    }

    /** Um buraco negro: puxa tudo em volta, fere quem chega no centro e, no fim, colapsa. */
    private final class Singularidade implements Efeito {
        private final Vec3 c;
        private final int vida;
        private int idade;

        Singularidade(Vec3 c, int vida) {
            this.c = c;
            this.vida = vida;
        }

        @Override
        public boolean tick(ServerLevel n) {
            idade++;
            for (LivingEntity e : n.getEntitiesOfClass(LivingEntity.class, new AABB(c, c).inflate(16.0), EntidadeCosmica.this::atingivel)) {
                Vec3 d = c.subtract(e.position().add(0, e.getBbHeight() * 0.5, 0));
                double dist = d.length();
                if (dist > 16.0 || dist < 1.0E-3) continue;
                e.setDeltaMovement(e.getDeltaMovement().scale(0.9).add(d.scale((0.06 + 0.14 * (1.0 - dist / 16.0)) / dist)));
                e.hurtMarked = true;
                e.fallDistance = 0;
                if (dist < 2.4 && idade % 10 == 0) {
                    e.hurt(EntidadeCosmica.this.damageSources().indirectMagic(EntidadeCosmica.this, EntidadeCosmica.this), forca() * 0.25F);
                    e.addEffect(new MobEffectInstance(MobEffects.WITHER, 40, 1));
                }
            }
            part(n, ParticleTypes.SQUID_INK, c.x, c.y, c.z, 6, 0.35, 0.35, 0.35, 0.01);
            for (int i = 0; i < 20; i++) {
                double a = i * Math.PI * 2 / 20 + idade * 0.25;
                double r = 3.2 + Math.sin(i * 1.7 + idade * 0.1) * 0.3;
                part(n, i % 3 == 0 ? poeira(2, 1.6F) : poeira(0, 1.6F), c.x + Math.cos(a) * r, c.y + Math.sin(a * 2) * 0.15,
                        c.z + Math.sin(a) * r, 1, 0, 0, 0, 0);
            }
            for (int i = 0; i < 8; i++) {
                Vec3 o = aleatorioNaEsfera(9.0);
                part(n, ParticleTypes.PORTAL, c.x, c.y, c.z, 0, o.x, o.y, o.z, 1.0);
            }
            if (idade % 20 == 1) n.playSound(null, c.x, c.y, c.z, SoundEvents.PORTAL_AMBIENT, SoundSource.HOSTILE, 3.0F, 0.5F);
            if (idade < vida) return true;
            // colapso
            part(n, ParticleTypes.EXPLOSION_EMITTER, c.x, c.y, c.z, 1, 0, 0, 0, 0);
            part(n, ParticleTypes.END_ROD, c.x, c.y, c.z, 80, 0.2, 0.2, 0.2, 0.6);
            n.playSound(null, c.x, c.y, c.z, SoundEvents.GENERIC_EXPLODE, SoundSource.HOSTILE, 4.0F, 0.6F);
            n.playSound(null, c.x, c.y, c.z, SoundEvents.WARDEN_SONIC_BOOM, SoundSource.HOSTILE, 4.0F, 0.8F);
            for (LivingEntity e : n.getEntitiesOfClass(LivingEntity.class, new AABB(c, c).inflate(6.0), EntidadeCosmica.this::atingivel)) {
                if (e.position().distanceTo(c) > 6.5) continue;
                e.hurt(EntidadeCosmica.this.damageSources().indirectMagic(EntidadeCosmica.this, EntidadeCosmica.this), forca() * 0.7F);
                empurrar(e, c, 1.8, 0.6);
            }
            return false;
        }
    }

    /** Estrelas em volta do alvo; as linhas entre elas acendem e prendem quem está dentro. */
    private final class Constelacao implements Efeito {
        private final Vec3[] estrelas;
        private final double y0, y1;
        private int idade;

        Constelacao(Vec3 alvo) {
            int k = 7;
            estrelas = new Vec3[k];
            double base = EntidadeCosmica.this.random.nextDouble() * Math.PI * 2;
            double mn = Double.MAX_VALUE, mx = -Double.MAX_VALUE;
            for (int i = 0; i < k; i++) {
                double a = base + i * Math.PI * 2 / k + (EntidadeCosmica.this.random.nextDouble() - 0.5) * 0.5;
                double r = 4.5 + EntidadeCosmica.this.random.nextDouble() * 2.5;
                estrelas[i] = alvo.add(Math.cos(a) * r, 0.5 + EntidadeCosmica.this.random.nextDouble() * 2.5, Math.sin(a) * r);
                mn = Math.min(mn, estrelas[i].y);
                mx = Math.max(mx, estrelas[i].y);
            }
            y0 = mn - 1.5;
            y1 = mx + 2.0;
        }

        @Override
        public boolean tick(ServerLevel n) {
            idade++;
            int vis = Math.min(estrelas.length, idade / 3 + 1);
            for (int i = 0; i < vis; i++) {
                Vec3 s = estrelas[i];
                part(n, ParticleTypes.END_ROD, s.x, s.y, s.z, 2, 0.05, 0.05, 0.05, 0.0);
                part(n, poeira(4, 2.0F), s.x, s.y, s.z, 1, 0, 0, 0, 0);
            }
            if (idade <= estrelas.length * 3 && idade % 3 == 1) {
                Vec3 s = estrelas[Math.min(estrelas.length - 1, idade / 3)];
                n.playSound(null, s.x, s.y, s.z, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.HOSTILE, 3.0F, 0.8F + idade * 0.03F);
            }
            boolean acesa = idade >= 28 && idade <= 46;
            if (idade % 2 == 0) {
                for (int i = 0; i < vis - (vis == estrelas.length ? 0 : 1); i++) {
                    Vec3 a = estrelas[i], b = estrelas[(i + 1) % estrelas.length];
                    linha(n, a, b, acesa ? 0.5 : 0.7, acesa ? ParticleTypes.END_ROD : poeira(3, 0.9F));
                }
            }
            if (idade == 28) {
                for (Vec3 s : estrelas) part(n, ParticleTypes.FLASH, s.x, s.y, s.z, 1, 0, 0, 0, 0);
                Vec3 m = estrelas[0];
                n.playSound(null, m.x, m.y, m.z, SoundEvents.BEACON_ACTIVATE, SoundSource.HOSTILE, 4.0F, 1.6F);
                n.playSound(null, m.x, m.y, m.z, SoundEvents.EVOKER_CAST_SPELL, SoundSource.HOSTILE, 4.0F, 0.6F);
                AABB caixa = new AABB(m, m).inflate(10.0, 6.0, 10.0);
                for (LivingEntity e : n.getEntitiesOfClass(LivingEntity.class, caixa, EntidadeCosmica.this::atingivel)) {
                    boolean dentro = e.getY() >= y0 && e.getY() <= y1 && dentro(e.getX(), e.getZ());
                    boolean naLinha = false;
                    Vec3 meio = e.position().add(0, e.getBbHeight() * 0.5, 0);
                    for (int i = 0; i < estrelas.length && !naLinha; i++) {
                        naLinha = distanciaAoSegmento(meio, estrelas[i], estrelas[(i + 1) % estrelas.length]) < 1.4;
                    }
                    if (!dentro && !naLinha) continue;
                    e.hurt(EntidadeCosmica.this.damageSources().indirectMagic(EntidadeCosmica.this, EntidadeCosmica.this),
                            forca() * (dentro ? 0.9F : 0.6F));
                    e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 3));
                    if (dentro) e.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 20, 0));
                }
            }
            return idade < 60;
        }

        private boolean dentro(double x, double z) {
            boolean d = false;
            for (int i = 0, j = estrelas.length - 1; i < estrelas.length; j = i++) {
                Vec3 a = estrelas[i], b = estrelas[j];
                if ((a.z > z) != (b.z > z) && x < (b.x - a.x) * (z - a.z) / (b.z - a.z) + a.x) d = !d;
            }
            return d;
        }
    }

    /** A nuvem colorida: cega, enfraquece e corrói quem está dentro. */
    private final class Nebulosa implements Efeito {
        private final Vec3 c;
        private final double raio;
        private final int vida;
        private int idade;

        Nebulosa(Vec3 c, double raio, int vida) {
            this.c = c;
            this.raio = raio;
            this.vida = vida;
        }

        @Override
        public boolean tick(ServerLevel n) {
            idade++;
            for (int i = 0; i < 28; i++) {
                Vec3 o = aleatorioNaEsfera(raio);
                part(n, poeira(EntidadeCosmica.this.random.nextInt(CORES.length), 2.5F + EntidadeCosmica.this.random.nextFloat()),
                        c.x + o.x, c.y + o.y * 0.6, c.z + o.z, 1, 0, 0, 0, 0);
            }
            Vec3 o = aleatorioNaEsfera(raio);
            part(n, ParticleTypes.WITCH, c.x + o.x, c.y + o.y * 0.6, c.z + o.z, 3, 0.3, 0.3, 0.3, 0);
            if (idade % 5 == 0) {
                Vec3 s = aleatorioNaEsfera(raio);
                part(n, ParticleTypes.END_ROD, c.x + s.x, c.y + s.y * 0.6, c.z + s.z, 1, 0, 0, 0, 0);
            }
            if (idade % 20 == 0) {
                n.playSound(null, c.x, c.y, c.z, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.HOSTILE, 3.0F, 0.5F);
                for (LivingEntity e : n.getEntitiesOfClass(LivingEntity.class, new AABB(c, c).inflate(raio), EntidadeCosmica.this::atingivel)) {
                    if (e.position().distanceTo(c) > raio + 1) continue;
                    e.hurt(EntidadeCosmica.this.damageSources().indirectMagic(EntidadeCosmica.this, EntidadeCosmica.this), forca() * 0.15F);
                    e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 50, 0));
                    e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 1));
                    e.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 50, 1));
                }
            }
            return idade < vida;
        }
    }

    /** Uma onda que cresce (o anel da supernova, a casca de luz do Big Bang): fere quem ela atravessa uma vez. */
    private final class Onda implements Efeito {
        private final Vec3 c;
        private final double max, passo;
        private final float dano;
        private final ParticleOptions p1, p2;
        private final Set<UUID> atingidos = new HashSet<>();
        private double r = 0;

        Onda(Vec3 c, double max, double passo, float dano, ParticleOptions p1, ParticleOptions p2) {
            this.c = c;
            this.max = max;
            this.passo = passo;
            this.dano = dano;
            this.p1 = p1;
            this.p2 = p2;
        }

        @Override
        public boolean tick(ServerLevel n) {
            r += passo;
            int pontos = (int) Math.min(120, 10 + r * 5);
            for (int i = 0; i < pontos; i++) {
                double a = i * Math.PI * 2 / pontos;
                part(n, i % 2 == 0 ? p1 : p2, c.x + Math.cos(a) * r, c.y - 1.5, c.z + Math.sin(a) * r, 1, 0, 0.1, 0, 0);
                if (r > 6 && i % 4 == 0) {
                    double h = r * 0.45;
                    part(n, p2, c.x + Math.cos(a) * r * 0.9, c.y + h, c.z + Math.sin(a) * r * 0.9, 1, 0, 0, 0, 0);
                }
            }
            if (dano > 0) {
                for (LivingEntity e : n.getEntitiesOfClass(LivingEntity.class, new AABB(c, c).inflate(r + 2), EntidadeCosmica.this::atingivel)) {
                    double d = e.position().distanceTo(c);
                    if (d > r || d < r - passo - 1.5 || !atingidos.add(e.getUUID())) continue;
                    e.hurt(EntidadeCosmica.this.damageSources().explosion(EntidadeCosmica.this, EntidadeCosmica.this), dano);
                    e.setSecondsOnFire(6);
                    empurrar(e, c, 2.8, 0.8);
                }
            }
            return r < max;
        }
    }

    // =====================================================================
    // Ajudantes
    // =====================================================================

    private static DustParticleOptions poeira(int cor, float tamanho) {
        return new DustParticleOptions(CORES[Math.floorMod(cor, CORES.length)], Math.min(4.0F, tamanho));
    }

    private Vec3 aleatorioNaEsfera(double r) {
        double u = this.random.nextDouble() * 2 - 1, a = this.random.nextDouble() * Math.PI * 2;
        double s = Math.sqrt(1 - u * u), k = r * (0.35 + 0.65 * this.random.nextDouble());
        return new Vec3(s * Math.cos(a) * k, u * k, s * Math.sin(a) * k);
    }

    /** Partículas visíveis de longe (até 200 blocos), para todo mundo no mundo. */
    private static void part(ServerLevel n, ParticleOptions o, double x, double y, double z, int c, double dx, double dy, double dz, double v) {
        for (ServerPlayer sp : n.players()) {
            if (sp.distanceToSqr(x, y, z) < 200.0 * 200.0) n.sendParticles(sp, o, true, x, y, z, c, dx, dy, dz, v);
        }
    }

    private static void linha(ServerLevel n, Vec3 a, Vec3 b, double passo, ParticleOptions o) {
        double d = a.distanceTo(b);
        for (double s = 0; s <= d; s += passo) {
            Vec3 q = a.add(b.subtract(a).scale(s / d));
            part(n, o, q.x, q.y, q.z, 1, 0, 0, 0, 0);
        }
    }

    private static void anel(ServerLevel n, Vec3 c, double r, double giro, ParticleOptions o) {
        for (int i = 0; i < 16; i++) {
            double a = i * Math.PI * 2 / 16 + giro;
            part(n, o, c.x + Math.cos(a) * r, c.y + Math.sin(a) * r, c.z, 1, 0, 0, 0, 0);
        }
    }

    private void portal(ServerLevel n, Vec3 c) {
        part(n, ParticleTypes.PORTAL, c.x, c.y, c.z, 120, 0.8, 1.6, 0.8, 0.6);
        part(n, ParticleTypes.REVERSE_PORTAL, c.x, c.y, c.z, 40, 0.5, 1.2, 0.5, 0.05);
        anel(n, c, 1.6, 0, poeira(0, 2.0F));
    }

    private static double distanciaAoSegmento(Vec3 p, Vec3 a, Vec3 b) {
        Vec3 ab = b.subtract(a);
        double t = Mth.clamp(p.subtract(a).dot(ab) / Math.max(1.0E-6, ab.lengthSqr()), 0.0, 1.0);
        return p.distanceTo(a.add(ab.scale(t)));
    }

    private void empurrar(LivingEntity e, Vec3 de, double forca, double sobe) {
        Vec3 fora = e.position().subtract(de).multiply(1, 0, 1);
        fora = fora.lengthSqr() < 1.0E-4 ? new Vec3(1, 0, 0) : fora.normalize();
        e.setDeltaMovement(e.getDeltaMovement().add(fora.x * forca, sobe, fora.z * forca));
        e.hurtMarked = true;
    }

    private void ferirEmVolta(ServerLevel n, Vec3 onde, double raio, float dano, double empurra) {
        for (LivingEntity e : n.getEntitiesOfClass(LivingEntity.class, new AABB(onde, onde).inflate(raio), this::atingivel)) {
            if (e.position().distanceTo(onde) > raio + 0.5) continue;
            e.hurt(this.damageSources().explosion(this, this), dano);
            empurrar(e, onde, empurra, 0.3);
        }
    }

    private void som(SoundEvent s, float volume, float tom) {
        this.level().playSound(null, getX(), getY() + 2, getZ(), s, SoundSource.HOSTILE, volume, tom);
    }

    private void avisar(Component c, boolean barraDeAcao, double raio) {
        if (!(this.level() instanceof ServerLevel n)) return;
        for (ServerPlayer sp : n.players()) {
            if (sp.distanceToSqr(this) < raio * raio) sp.displayClientMessage(c, barraDeAcao);
        }
    }

    private void auraNoCliente() {
        int a = acao();
        double h = ALTURA;
        for (int i = 0; i < 2; i++) {
            Vector3f cor = CORES[this.random.nextInt(CORES.length)];
            this.level().addParticle(new DustParticleOptions(cor, 1.0F + this.random.nextFloat() * 0.8F),
                    getX() + (this.random.nextDouble() - 0.5) * LARGURA * 2, getY() + this.random.nextDouble() * h,
                    getZ() + (this.random.nextDouble() - 0.5) * LARGURA * 2, 0, 0, 0);
        }
        if (this.random.nextInt(3) == 0) {
            this.level().addParticle(ParticleTypes.END_ROD, getX() + (this.random.nextDouble() - 0.5) * 2.4,
                    getY() + this.random.nextDouble() * h, getZ() + (this.random.nextDouble() - 0.5) * 2.4, 0, 0.02, 0);
        }
        // o anel que gira na cintura
        for (int k = 0; k < 2; k++) {
            double ang = this.tickCount * 0.15 + k * Math.PI;
            this.level().addParticle(new DustParticleOptions(CORES[k == 0 ? 0 : 1], 1.2F), getX() + Math.cos(ang) * 1.8,
                    getY() + h * 0.5, getZ() + Math.sin(ang) * 1.8, 0, 0, 0);
        }
        if (a != NADA && a != GOLPE) {
            for (int i = 0; i < 3; i++) {
                double ox = (this.random.nextDouble() - 0.5) * 6, oy = this.random.nextDouble() * 5, oz = (this.random.nextDouble() - 0.5) * 6;
                this.level().addParticle(ParticleTypes.PORTAL, getX(), getY() + h * 0.9, getZ(), ox, oy - 2, oz);
            }
        }
    }

    // =====================================================================
    // Dano, morte, chefe, salvar
    // =====================================================================

    @Override
    public boolean hurt(DamageSource fonte, float dano) {
        if (fonte.is(DamageTypes.IN_WALL) || fonte.is(DamageTypes.FALL) || fonte.is(DamageTypes.DROWN) || fonte.is(DamageTypes.CRAMMING)
                || fonte.is(DamageTypes.FLY_INTO_WALL)) return false;
        if (fonte.getEntity() == this || fonte.getEntity() instanceof EntidadeCosmica) return false;
        boolean r = super.hurt(fonte, dano);
        if (r && fonte.getEntity() instanceof LivingEntity quem && atingivel(quem) && quem != this.getTarget()
                && (this.getTarget() == null || this.random.nextInt(3) == 0)) this.setTarget(quem);
        return r;
    }

    @Override
    protected void tickDeath() {
        super.tickDeath();
        if (!(this.level() instanceof ServerLevel n)) return;
        Vec3 c = centro();
        for (int i = 0; i < 12; i++) {
            Vec3 o = aleatorioNaEsfera(6.0);
            part(n, ParticleTypes.END_ROD, c.x + o.x, c.y + o.y, c.z + o.z, 0, -o.x, -o.y, -o.z, 0.15);
        }
        part(n, poeira(this.deathTime, 3.0F), c.x, c.y, c.z, 8, 1, 1.5, 1, 0);
        if (this.deathTime == 19) {
            part(n, ParticleTypes.FLASH, c.x, c.y, c.z, 4, 1, 1, 1, 0);
            part(n, ParticleTypes.END_ROD, c.x, c.y, c.z, 300, 0.3, 0.3, 0.3, 1.2);
            part(n, poeira(0, 4.0F), c.x, c.y, c.z, 60, 3, 3, 3, 0);
            part(n, poeira(1, 4.0F), c.x, c.y, c.z, 60, 3, 3, 3, 0);
            som(SoundEvents.END_GATEWAY_SPAWN, 8.0F, 0.5F);
        }
    }

    @Override
    public void die(DamageSource fonte) {
        super.die(fonte);
        barra.setProgress(0.0F);
        if (!this.level().isClientSide()) {
            avisar(Component.translatable("onipotencia.cosmico.morreu").withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.ITALIC), false, 128);
        }
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource fonte, int saque, boolean jogador) {
        super.dropCustomDeathLoot(fonte, saque, jogador);
        this.spawnAtLocation(new ItemStack(Items.NETHER_STAR, 8));
        this.spawnAtLocation(new ItemStack(Items.END_CRYSTAL, 4));
        this.spawnAtLocation(new ItemStack(Items.AMETHYST_SHARD, 32));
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
    protected SoundEvent getAmbientSound() {
        return SoundEvents.AMETHYST_BLOCK_RESONATE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource fonte) {
        return SoundEvents.AMETHYST_BLOCK_HIT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.WITHER_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 3.0F;
    }

    @Override
    public float getVoicePitch() {
        return 0.5F;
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
                vida = VIDA_MAX;
            }
        }
        if (vida.compareTo(VIDA_MAX) > 0) vida = VIDA_MAX;
        if (vida.signum() <= 0) vida = BigDecimal.ONE;
        faseAnunciada = Math.max(1, tag.getInt("FaseAnunciada"));
        textoBarra = "";
        mostrarVida();
    }

    /** Nome com estilo (para o chat da invocação). */
    public static MutableComponent nome() {
        return Component.translatable("entity.onipotencia.entidade_cosmica").withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD);
    }
}
