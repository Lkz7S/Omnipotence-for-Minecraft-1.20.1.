package net.mcreator.theomnipotentmod.entity;

import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.util.RandomSource;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModEntities;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModItems;
import net.mcreator.theomnipotentmod.procedures.TranscendentBowProjectileHitsBlockProcedure;
import net.minecraft.network.protocol.Packet;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PlayMessages;
import net.minecraftforge.registries.ForgeRegistries;

@OnlyIn(value=Dist.CLIENT, _interface=ItemSupplier.class)
public class TranscendentBowEntity
extends AbstractArrow
implements ItemSupplier {
    public TranscendentBowEntity(PlayMessages.SpawnEntity packet, Level world) {
        super((EntityType)TheOmnipotentModModEntities.TRANSCENDENT_BOW.get(), world);
    }

    public TranscendentBowEntity(EntityType<? extends TranscendentBowEntity> type, Level world) {
        super(type, world);
    }

    public TranscendentBowEntity(EntityType<? extends TranscendentBowEntity> type, double x, double y, double z, Level world) {
        super(type, x, y, z, world);
    }

    public TranscendentBowEntity(EntityType<? extends TranscendentBowEntity> type, LivingEntity entity, Level world) {
        super(type, entity, world);
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket((Entity)this);
    }

    @OnlyIn(value=Dist.CLIENT)
    @Override
    public ItemStack getItem() {
        return new ItemStack((ItemLike)TheOmnipotentModModItems.TRANSCENDENT_ARROW.get());
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack((ItemLike)TheOmnipotentModModItems.TRANSCENDENT_ARROW.get());
    }

    @Override
    protected void doPostHurtEffects(LivingEntity entity) {
        super.doPostHurtEffects(entity);
        entity.setArrowCount(entity.getArrowCount() - 1);
    }

    @Override
    public void onHitBlock(BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        TranscendentBowProjectileHitsBlockProcedure.execute((LevelAccessor)this.level(), blockHitResult.getBlockPos().getX(), blockHitResult.getBlockPos().getY(), blockHitResult.getBlockPos().getZ());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.inGround) {
            this.discard();
        }
    }

    public static TranscendentBowEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
        TranscendentBowEntity entityarrow = new TranscendentBowEntity((EntityType<? extends TranscendentBowEntity>)((EntityType)TheOmnipotentModModEntities.TRANSCENDENT_BOW.get()), entity, world);
        entityarrow.shoot(entity.getViewVector((float)1.0f).x, entity.getViewVector((float)1.0f).y, entity.getViewVector((float)1.0f).z, power * 2.0f, 0.0f);
        entityarrow.setSilent(true);
        entityarrow.setCritArrow(false);
        entityarrow.setBaseDamage(damage);
        entityarrow.setKnockback(knockback);
        world.addFreshEntity((Entity)entityarrow);
        world.playSound(null, entity.getX(), entity.getY(), entity.getZ(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.arrow.shoot")), SoundSource.PLAYERS, 1.0f, 1.0f / (random.nextFloat() * 0.5f + 1.0f) + power / 2.0f);
        return entityarrow;
    }

    public static TranscendentBowEntity shoot(LivingEntity entity, LivingEntity target) {
        TranscendentBowEntity entityarrow = new TranscendentBowEntity((EntityType<? extends TranscendentBowEntity>)((EntityType)TheOmnipotentModModEntities.TRANSCENDENT_BOW.get()), entity, entity.level());
        double dx = target.getX() - entity.getX();
        double dy = target.getY() + (double)target.getEyeHeight() - 1.1;
        double dz = target.getZ() - entity.getZ();
        entityarrow.shoot(dx, dy - entityarrow.getY() + Math.hypot(dx, dz) * (double)0.2f, dz, 200.0f, 12.0f);
        entityarrow.setSilent(true);
        entityarrow.setBaseDamage(10000.0);
        entityarrow.setKnockback(500);
        entityarrow.setCritArrow(false);
        entity.level().addFreshEntity((Entity)entityarrow);
        entity.level().playSound(null, entity.getX(), entity.getY(), entity.getZ(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.arrow.shoot")), SoundSource.PLAYERS, 1.0f, 1.0f / (new java.util.Random().nextFloat() * 0.5f + 1.0f));
        return entityarrow;
    }
}

