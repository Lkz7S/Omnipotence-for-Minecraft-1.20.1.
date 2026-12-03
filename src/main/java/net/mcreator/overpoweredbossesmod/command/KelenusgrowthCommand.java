package net.mcreator.overpoweredbossesmod.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.HashMap;
import net.mcreator.overpoweredbossesmod.procedures.KelenusgrowthCommandExecutedProcedure;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class KelenusgrowthCommand {
   @SubscribeEvent
   public static void registerCommand(RegisterCommandsEvent event) {
      event.getDispatcher()
         .register(
            (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.literal("kelenusgrowthset").requires(s -> s.hasPermission(3)))
                  .then(Commands.argument("arguments", StringArgumentType.greedyString()).executes(arguments -> {
                     ServerLevel world = ((CommandSourceStack)arguments.getSource()).getLevel();
                     double x = ((CommandSourceStack)arguments.getSource()).getPosition().x();
                     double y = ((CommandSourceStack)arguments.getSource()).getPosition().y();
                     double z = ((CommandSourceStack)arguments.getSource()).getPosition().z();
                     Entity entity = ((CommandSourceStack)arguments.getSource()).getEntity();
                     if (entity == null) {
                        entity = FakePlayerFactory.getMinecraft(world);
                     }

                     Direction direction = entity.getDirection();
                     HashMap<String, String> cmdparams = new HashMap<>();
                     int index = -1;

                     for (String param : arguments.getInput().split("\\s+")) {
                        if (index >= 0) {
                           cmdparams.put(Integer.toString(index), param);
                        }

                        index++;
                     }

                     KelenusgrowthCommandExecutedProcedure.execute(world, cmdparams);
                     return 0;
                  })))
               .executes(arguments -> {
                  ServerLevel world = ((CommandSourceStack)arguments.getSource()).getLevel();
                  double x = ((CommandSourceStack)arguments.getSource()).getPosition().x();
                  double y = ((CommandSourceStack)arguments.getSource()).getPosition().y();
                  double z = ((CommandSourceStack)arguments.getSource()).getPosition().z();
                  Entity entity = ((CommandSourceStack)arguments.getSource()).getEntity();
                  if (entity == null) {
                     entity = FakePlayerFactory.getMinecraft(world);
                  }

                  Direction direction = entity.getDirection();
                  HashMap<String, String> cmdparams = new HashMap<>();
                  int index = -1;

                  for (String param : arguments.getInput().split("\\s+")) {
                     if (index >= 0) {
                        cmdparams.put(Integer.toString(index), param);
                     }

                     index++;
                  }

                  KelenusgrowthCommandExecutedProcedure.execute(world, cmdparams);
                  return 0;
               })
         );
   }
}
