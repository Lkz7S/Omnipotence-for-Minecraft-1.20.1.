package net.mcreator.theomnipotentmod.procedures;

import java.util.Comparator;
import net.mcreator.theomnipotentmod.TheOmnipotentModMod;
import net.mcreator.theomnipotentmod.entity.IAmThatIAmEntity;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModEntities;
import net.mcreator.theomnipotentmod.init.TheOmnipotentModModMobEffects;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;

public class IAmThatIAmOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, final double x, final double y, final double z, final Entity entity) {
        MinecraftServer _mcserv;
        Level _level;
        if (entity == null) {
            return;
        }
        new Object(){
            private int ticks = 0;
            private float waitTicks;
            private LevelAccessor world;

            public void start(LevelAccessor world, int waitTicks) {
                this.waitTicks = waitTicks;
                MinecraftForge.EVENT_BUS.register((Object)this);
                this.world = world;
            }

            @SubscribeEvent
            public void tick(TickEvent.ServerTickEvent event) {
                if (event.phase == TickEvent.Phase.END) {
                    ++this.ticks;
                    if ((float)this.ticks >= this.waitTicks) {
                        this.run();
                    }
                }
            }

            private void run() {
                Entity entity2 = this.world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)9999.0, (double)9999.0, (double)9999.0), e -> true).stream().sorted(new Object(){

                    Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                        return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
                    }
                }.compareDistOf(x, y, z)).findFirst().orElse(null);
                if (entity2 instanceof LivingEntity) {
                    LivingEntity _entity = (LivingEntity)entity2;
                    _entity.addEffect(new MobEffectInstance((MobEffect)TheOmnipotentModModMobEffects.I_AM_THAT_I_AM_EFFECT.get(), 60, 255, false, false));
                }
                Entity _ent = entity;
                if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                    _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "/kill @e[type=!the_omnipotent_mod:i_am_that_i_am]");
                }
                MinecraftForge.EVENT_BUS.unregister((Object)this);
            }
        }.start(world, 0);
        Entity _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "setworldspawn");
        }
        _ent = entity;
        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
            _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "clear @a");
        }
        if (world instanceof Level) {
            _level = (Level)world;
            ((GameRules.BooleanValue)_level.getGameRules().getRule(GameRules.RULE_SHOWDEATHMESSAGES)).set(false, _level.getServer());
        }
        if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("\u00a7e\u00a7l[Debug] \u00a7f\u00a7lyou is can't survive because I AM THAT I AM is here!"), false);
        }
        if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("Remove.event/target entity=living entity [!/entity_=!Remove] (Remove.event) file=I AM THAT I AM.jar"), false);
        }
        if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("<I AM THAT I AM> You're so stupid, humans. I'm a being from the 26th dimension, the final dimension. Maybe someone is watching you from behind. Stop playing the game and do something else. I can see you. Even though you're in the game, my power is too great for a game to handle. Hurry up and leave the title screen now before my power affects the real world."), false);
        }
        if (!world.isClientSide() && (_mcserv = ServerLifecycleHooks.getCurrentServer()) != null) {
            _mcserv.getPlayerList().broadcastSystemMessage((Component)Component.literal("<Omnipotent God> We can't stop it anymore, hurry up and exit the game now. Notch is trying to fix it now, hoping Notch will succeed. That bastard is too powerful, I can't resist him anymore, I'm running away!!"), false);
        }
        TheOmnipotentModMod.LOGGER.fatal("I AM THAT I AM is here!");
        if (!new Object(){

            public boolean checkGamemode(Entity _ent) {
                if (_ent instanceof ServerPlayer _serverPlayer) {
                    return _serverPlayer.gameMode.getGameModeForPlayer() == GameType.ADVENTURE;
                }
                if (_ent.level().isClientSide() && _ent instanceof Player) {
                    Player _player = (Player)_ent;
                    return Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()) != null && Minecraft.getInstance().getConnection().getPlayerInfo(_player.getGameProfile().getId()).getGameMode() == GameType.ADVENTURE;
                }
                return false;
            }
        }.checkGamemode(entity)) {
            _ent = entity;
            if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "gamemode adventure @a");
            }
        }
        if (world.getDifficulty() == Difficulty.PEACEFUL) {
            _ent = entity;
            if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "difficulty hard");
            }
        }
        if (!(!world.getEntitiesOfClass(IAmThatIAmEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)999999.0, (double)999999.0, (double)999999.0), e -> true).isEmpty())) {
            _ent = entity;
            if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                _ent.getServer().getCommands().performPrefixedCommand(_ent.createCommandSourceStack().withSuppressedOutput().withPermission(4), "kick @a Notch is fixing bugs");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                IAmThatIAmEntity entityToSpawn = new IAmThatIAmEntity((EntityType<IAmThatIAmEntity>)((EntityType)TheOmnipotentModModEntities.I_AM_THAT_I_AM.get()), _level);
                entityToSpawn.moveTo(x, y, z, world.getRandom().nextFloat() * 360.0f, 0.0f);
                {
                Mob _mobToSpawn = entityToSpawn;
                    _mobToSpawn.finalizeSpawn((ServerLevelAccessor)_level, world.getCurrentDifficultyAt(entityToSpawn.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                }
                world.addFreshEntity((Entity)entityToSpawn);
            }
        }
    }
}

