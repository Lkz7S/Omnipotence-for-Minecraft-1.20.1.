package net.mcreator.overpoweredbossesmod.entity;

import net.minecraft.util.RandomSource;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModEntities;
import net.mcreator.overpoweredbossesmod.procedures.GiantFireballProjectileHitsLivingEntityProcedure;
import net.minecraft.network.protocol.Packet;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PlayMessages.SpawnEntity;
import net.minecraftforge.registries.ForgeRegistries;

@OnlyIn(
   value = Dist.CLIENT,
   _interface = ItemSupplier.class
)
public class GiantFireballEntity extends AbstractArrow implements ItemSupplier {
   public GiantFireballEntity(SpawnEntity packet, Level world) {
      super((EntityType)TheStrongestModEntities.GIANT_FIREBALL.get(), world);
   }

   public GiantFireballEntity(EntityType<? extends GiantFireballEntity> type, Level world) {
      super(type, world);
   }

   public GiantFireballEntity(EntityType<? extends GiantFireballEntity> type, double x, double y, double z, Level world) {
      super(type, x, y, z, world);
   }

   public GiantFireballEntity(EntityType<? extends GiantFireballEntity> type, LivingEntity entity, Level world) {
      super(type, entity, world);
   }

   @Override
   public Packet<ClientGamePacketListener> getAddEntityPacket() {
      return NetworkHooks.getEntitySpawningPacket(this);
   }

   @OnlyIn(Dist.CLIENT)
   @Override
   public ItemStack getItem() {
      return new ItemStack(Items.FIRE_CHARGE);
   }

   @Override
   protected ItemStack getPickupItem() {
      return ItemStack.EMPTY;
   }

   @Override
   protected void doPostHurtEffects(LivingEntity entity) {
      super.doPostHurtEffects(entity);
      entity.setArrowCount(entity.getArrowCount() - 1);
   }

   @Override
   public void onHitEntity(EntityHitResult entityHitResult) {
      super.onHitEntity(entityHitResult);
      GiantFireballProjectileHitsLivingEntityProcedure.execute(this.level(), this.getX(), this.getY(), this.getZ());
   }

   @Override
   public void onHitBlock(BlockHitResult blockHitResult) {
      super.onHitBlock(blockHitResult);
      GiantFireballProjectileHitsLivingEntityProcedure.execute(
         this.level(),
         (double)blockHitResult.getBlockPos().getX(),
         (double)blockHitResult.getBlockPos().getY(),
         (double)blockHitResult.getBlockPos().getZ()
      );
   }

   @Override
   public void tick() {
      super.tick();
      if (this.inGround) {
         this.discard();
      }
   }

   public static GiantFireballEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
      GiantFireballEntity entityarrow = new GiantFireballEntity(
         (EntityType<? extends GiantFireballEntity>)TheStrongestModEntities.GIANT_FIREBALL.get(), entity, world
      );
      entityarrow.shoot(entity.getViewVector(1.0F).x, entity.getViewVector(1.0F).y, entity.getViewVector(1.0F).z, power * 2.0F, 0.0F);
      entityarrow.setSilent(true);
      entityarrow.setCritArrow(false);
      entityarrow.setBaseDamage(damage);
      entityarrow.setKnockback(knockback);
      entityarrow.setSecondsOnFire(100);
      world.addFreshEntity(entityarrow);
      world.playSound(
         null,
         entity.getX(),
         entity.getY(),
         entity.getZ(),
         (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.shoot")),
         SoundSource.PLAYERS,
         1.0F,
         1.0F / (random.nextFloat() * 0.5F + 1.0F) + power / 2.0F
      );
      return entityarrow;
   }

   public static GiantFireballEntity shoot(LivingEntity entity, LivingEntity target) {
      GiantFireballEntity entityarrow = new GiantFireballEntity(
         (EntityType<? extends GiantFireballEntity>)TheStrongestModEntities.GIANT_FIREBALL.get(), entity, entity.level()
      );
      double dx = target.getX() - entity.getX();
      double dy = target.getY() + (double)target.getEyeHeight() - 1.1;
      double dz = target.getZ() - entity.getZ();
      entityarrow.shoot(dx, dy - entityarrow.getY() + Math.hypot(dx, dz) * 0.2F, dz, 6.0F, 12.0F);
      entityarrow.setSilent(true);
      entityarrow.setBaseDamage(10000.0);
      entityarrow.setKnockback(5);
      entityarrow.setCritArrow(false);
      entityarrow.setSecondsOnFire(100);
      entity.level().addFreshEntity(entityarrow);
      entity.level()
         .playSound(
            null,
            entity.getX(),
            entity.getY(),
            entity.getZ(),
            (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.shoot")),
            SoundSource.PLAYERS,
            1.0F,
            1.0F / (RandomSource.create().nextFloat() * 0.5F + 1.0F)
         );
      return entityarrow;
   }
}
