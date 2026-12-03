package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.network.TheStrongestModVariables;
import net.minecraft.Util;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class CursedBladeOfShiToolInHandTickProcedure {
   public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
      if (entity != null) {
         if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == TheStrongestModItems.CURSED_BLADE_OF_SHI.get()
            && entity instanceof LivingEntity _entity) {
            _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, 1000000, false, false));
         }

         if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == TheStrongestModItems.CURSED_BLADE_OF_SHI.get()) {
            if (entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 1000000, false, false));
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60, 1000000, false, false));
            }
         }

         if (Math.random() < 1.0E-4 && !world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal(
                        "<SHI> Use me, mortal. I will grant you powers you've never imagined of... Death will be brought upon against anyone I hit..."
                     ), false);
            }
         }

         if (Math.random() < 0.001 && TheStrongestModVariables.MapVariables.get(world).DoesExistWitherGod && !world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal("<SHI> Don't you want to become the Great God of Death? I can defeat the Wither God for you... Come on, player."), false);
            }
         }

         if (Math.random() < 0.001 && TheStrongestModVariables.MapVariables.get(world).DoesExistAncientGuardian && !world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal("<SHI> The protector of all, shall be defeated by you. Mortal, you must let me defeat him."), false);
            }
         }

         if (Math.random() < 0.001 && TheStrongestModVariables.MapVariables.get(world).IsWorldEnderDestroyingUniverse && !world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal(
                        "<SHI> He's going to destroy everything. You know it. Before the Great God of destruction ends this dimension, slay him. I can help you."
                     ), false);
            }
         }

         if (Math.random() < 0.001 && TheStrongestModVariables.MapVariables.get(world).DoesExistOmniGod && !world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal("<SHI> Mortal, I can defeat him. Just a stab through his heart, then a few hits should be enough... Player... Use me."), false);
            }
         }

         if (Math.random() < 0.001 && TheStrongestModVariables.MapVariables.get(world).DoesExistTranscendentSoul && !world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal(
                        "<SHI> Mortal, though I do not have the power to harm this immortal being known as \"The Transcendent Soul\", I can protect you from it. I can prevent DEATH."
                     ), false);
            }
         }

         if (Math.random() < 0.001 && TheStrongestModVariables.MapVariables.get(world).DoesExistTranscendentGod && !world.isClientSide()) {
            MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
            if (_mcserv != null) {
               _mcserv.getPlayerList()
                  .broadcastSystemMessage(
                     Component.literal("<SHI> You're going to die, mortal. Use me. Shield yourself. Only death awaits if you do nothing."), false);
            }
         }

         if (Math.random() < 0.01 && (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1.0F) < 4.0F) {
            if (!world.isClientSide()) {
               MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
               if (_mcserv != null) {
                  _mcserv.getPlayerList().broadcastSystemMessage(Component.literal("<SHI> You're going to die. Here, let me help you."), false);
               }
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 200, 9999999, false, false));
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 200, 256, false, false));
            }

            if (entity instanceof LivingEntity _entity) {
               _entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 9999999, false, false));
            }

            entity.setDeltaMovement(new Vec3(0.0, 10.0, 0.0));
            (new Object() {
                  private int ticks = 0;
                  private float waitTicks;
                  private LevelAccessor world;

                  public void start(LevelAccessor world, int waitTicks) {
                     this.waitTicks = (float)waitTicks;
                     MinecraftForge.EVENT_BUS.register(this);
                     this.world = world;
                  }

                  @SubscribeEvent
                  public void tick(ServerTickEvent event) {
                     if (event.phase == Phase.END) {
                        this.ticks++;
                        if ((float)this.ticks >= this.waitTicks) {
                           this.run();
                        }
                     }
                  }

                  private void run() {
                     if (!this.world.isClientSide()) {
                        MinecraftServer _mcserv = ServerLifecycleHooks.getCurrentServer();
                        if (_mcserv != null) {
                           _mcserv.getPlayerList()
                              .broadcastSystemMessage(
                                 Component.literal(
                                    "<SHI> There, all good. I just gave you 40001000 extra health points, and fast regeneration. It will only last ten seconds though. Come on, use me. Defend yourself. Fight."
                                 ), false);
                        }
                     }

                     MinecraftForge.EVENT_BUS.unregister(this);
                  }
               })
               .start(world, 400);
         }

         itemstack.getOrCreateTag().putBoolean("nbt_dmg_extension", true);
         itemstack.getOrCreateTag().putDouble("nbt_dmg_amount", 1.0);
         itemstack.getOrCreateTag().putDouble("nbt_dmg_digits", Math.pow(10.0, 10.0));
         itemstack.getOrCreateTag().putDouble("nbt_dmg_level", 3.0);
      }
   }
}
