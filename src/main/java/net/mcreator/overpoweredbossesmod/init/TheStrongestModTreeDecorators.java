package net.mcreator.overpoweredbossesmod.init;

import net.mcreator.overpoweredbossesmod.world.features.treedecorators.FlamingMythicalBiomeLeaveDecorator;
import net.mcreator.overpoweredbossesmod.world.features.treedecorators.FlamingMythicalBiomeTrunkDecorator;
import net.mcreator.overpoweredbossesmod.world.features.treedecorators.FrozenMythicalBiomeLeaveDecorator;
import net.mcreator.overpoweredbossesmod.world.features.treedecorators.FrozenMythicalBiomeTrunkDecorator;
import net.mcreator.overpoweredbossesmod.world.features.treedecorators.MythicalBiomeOfLifeLeaveDecorator;
import net.mcreator.overpoweredbossesmod.world.features.treedecorators.MythicalBiomeOfLifeTrunkDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Os decoradores das árvores dos biomas míticos (na 1.20 eles são registrados e usados pelos JSON das árvores). */
public class TheStrongestModTreeDecorators {
   public static final DeferredRegister<TreeDecoratorType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.TREE_DECORATOR_TYPES, "the_strongest");
   public static final RegistryObject<TreeDecoratorType<?>> FLAMING_MYTHICAL_BIOME_TREE_LEAVE_DECORATOR = REGISTRY.register("flaming_mythical_biome_tree_leave_decorator", () -> new TreeDecoratorType<>(FlamingMythicalBiomeLeaveDecorator.CODEC));
   public static final RegistryObject<TreeDecoratorType<?>> FLAMING_MYTHICAL_BIOME_TREE_TRUNK_DECORATOR = REGISTRY.register("flaming_mythical_biome_tree_trunk_decorator", () -> new TreeDecoratorType<>(FlamingMythicalBiomeTrunkDecorator.CODEC));
   public static final RegistryObject<TreeDecoratorType<?>> FROZEN_MYTHICAL_BIOME_TREE_LEAVE_DECORATOR = REGISTRY.register("frozen_mythical_biome_tree_leave_decorator", () -> new TreeDecoratorType<>(FrozenMythicalBiomeLeaveDecorator.CODEC));
   public static final RegistryObject<TreeDecoratorType<?>> FROZEN_MYTHICAL_BIOME_TREE_TRUNK_DECORATOR = REGISTRY.register("frozen_mythical_biome_tree_trunk_decorator", () -> new TreeDecoratorType<>(FrozenMythicalBiomeTrunkDecorator.CODEC));
   public static final RegistryObject<TreeDecoratorType<?>> MYTHICAL_BIOME_OF_LIFE_TREE_LEAVE_DECORATOR = REGISTRY.register("mythical_biome_of_life_tree_leave_decorator", () -> new TreeDecoratorType<>(MythicalBiomeOfLifeLeaveDecorator.CODEC));
   public static final RegistryObject<TreeDecoratorType<?>> MYTHICAL_BIOME_OF_LIFE_TREE_TRUNK_DECORATOR = REGISTRY.register("mythical_biome_of_life_tree_trunk_decorator", () -> new TreeDecoratorType<>(MythicalBiomeOfLifeTrunkDecorator.CODEC));
}
