package net.mcreator.overpoweredbossesmod.procedures;

import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class StormCreeperEntityDiesProcedure {
   public static void execute(LevelAccessor world, final double x, final double y, final double z) {
      double Yexplosion = 0.0;
      if (world instanceof ServerLevel _level) {
         LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
         entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
         entityToSpawn.setVisualOnly(true);
         _level.addFreshEntity(entityToSpawn);
      }

      if (world instanceof Level _level && !_level.isClientSide()) {
         _level.explode(null, x, y, z, 4.0F, Level.ExplosionInteraction.TNT);
      }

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
               if (this.world instanceof ServerLevel _level) {
                  LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                  entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                  entityToSpawn.setVisualOnly(true);
                  _level.addFreshEntity(entityToSpawn);
               }

               if (this.world instanceof Level _level && !_level.isClientSide()) {
                  _level.explode(null, x, y, z, 5.0F, Level.ExplosionInteraction.TNT);
               }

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
                        if (this.world instanceof ServerLevel _level) {
                           LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                           entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                           entityToSpawn.setVisualOnly(true);
                           _level.addFreshEntity(entityToSpawn);
                        }

                        if (this.world instanceof Level _level && !_level.isClientSide()) {
                           _level.explode(null, x, y, z, 10.0F, Level.ExplosionInteraction.TNT);
                        }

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
                                 if (this.world instanceof ServerLevel _level) {
                                    LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                    entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                    entityToSpawn.setVisualOnly(true);
                                    _level.addFreshEntity(entityToSpawn);
                                 }

                                 if (this.world instanceof Level _level && !_level.isClientSide()) {
                                    _level.explode(null, x, y, z, 20.0F, Level.ExplosionInteraction.TNT);
                                 }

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
                                          if (this.world instanceof ServerLevel _level) {
                                             LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                             entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                             entityToSpawn.setVisualOnly(true);
                                             _level.addFreshEntity(entityToSpawn);
                                          }

                                          if (this.world instanceof Level _level && !_level.isClientSide()) {
                                             _level.explode(null, x, y, z, 40.0F, Level.ExplosionInteraction.TNT);
                                          }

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
                                                   if (this.world instanceof ServerLevel _level) {
                                                      _level.getServer()
                                                         .getCommands()
                                                         .performPrefixedCommand(
                                                            new CommandSourceStack(
                                                                  CommandSource.NULL,
                                                                  new Vec3(x, y, z),
                                                                  Vec2.ZERO,
                                                                  _level,
                                                                  4,
                                                                  "",
                                                                  Component.literal(""),
                                                                  _level.getServer(),
                                                                  null
                                                               )
                                                               .withSuppressedOutput(),
                                                            "kill @e[type=item]"
                                                         );
                                                   }

                                                   if (this.world instanceof ServerLevel _level) {
                                                      LightningBolt entityToSpawn = (LightningBolt)EntityType.LIGHTNING_BOLT.create(_level);
                                                      entityToSpawn.moveTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
                                                      entityToSpawn.setVisualOnly(true);
                                                      _level.addFreshEntity(entityToSpawn);
                                                   }

                                                   MinecraftForge.EVENT_BUS.unregister(this);
                                                }
                                             })
                                             .start(this.world, 100);
                                          MinecraftForge.EVENT_BUS.unregister(this);
                                       }
                                    })
                                    .start(this.world, 100);
                                 MinecraftForge.EVENT_BUS.unregister(this);
                              }
                           })
                           .start(this.world, 1);
                        MinecraftForge.EVENT_BUS.unregister(this);
                     }
                  })
                  .start(this.world, 1);
               MinecraftForge.EVENT_BUS.unregister(this);
            }
         })
         .start(world, 1);
      if (world instanceof ServerLevel _serverworld) {
         StructureTemplate template = _serverworld.getStructureManager().getOrCreate(new ResourceLocation("the_strongest", "stormcreeperdeathexplosion"));
         if (template != null) {
            template.placeInWorld(
               _serverworld,
               BlockPos.containing(x, -40.0, z),
               BlockPos.containing(x, -40.0, z),
               new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
               _serverworld.random,
               3
            );
         }
      }

      if (world instanceof ServerLevel _serverworldx) {
         StructureTemplate template = _serverworldx.getStructureManager().getOrCreate(new ResourceLocation("the_strongest", "stormcreeperdeathexplosion"));
         if (template != null) {
            template.placeInWorld(
               _serverworldx,
               BlockPos.containing(x, 0.0, z),
               BlockPos.containing(x, 0.0, z),
               new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
               _serverworldx.random,
               3
            );
         }
      }

      if (world instanceof ServerLevel _serverworldxx) {
         StructureTemplate template = _serverworldxx.getStructureManager().getOrCreate(new ResourceLocation("the_strongest", "stormcreeperdeathexplosion"));
         if (template != null) {
            template.placeInWorld(
               _serverworldxx,
               BlockPos.containing(x, 40.0, z),
               BlockPos.containing(x, 40.0, z),
               new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
               _serverworldxx.random,
               3
            );
         }
      }

      if (world instanceof ServerLevel _serverworldxxx) {
         StructureTemplate template = _serverworldxxx.getStructureManager().getOrCreate(new ResourceLocation("the_strongest", "stormcreeperdeathexplosion"));
         if (template != null) {
            template.placeInWorld(
               _serverworldxxx,
               BlockPos.containing(x, 80.0, z),
               BlockPos.containing(x, 80.0, z),
               new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false),
               _serverworldxxx.random,
               3
            );
         }
      }

      Yexplosion = -40.0;
      if (world instanceof ServerLevel _level) {
         _level.getServer()
            .getCommands()
            .performPrefixedCommand(
               new CommandSourceStack(
                     CommandSource.NULL, new Vec3(x, Yexplosion, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null
                  )
                  .withSuppressedOutput(),
               "fill ~-90 ~ ~-90 ~90 ~ ~90 air"
            );
      }

      for (int index0 = 0; index0 < 120; index0++) {
         Yexplosion++;
         if (world instanceof ServerLevel _level) {
            _level.getServer()
               .getCommands()
               .performPrefixedCommand(
                  new CommandSourceStack(
                        CommandSource.NULL, new Vec3(x, Yexplosion, z), Vec2.ZERO, _level, 4, "", Component.literal(""), _level.getServer(), null
                     )
                     .withSuppressedOutput(),
                  "fill ~-90 ~ ~-90 ~90 ~ ~90 air"
               );
         }
      }
   }
}
