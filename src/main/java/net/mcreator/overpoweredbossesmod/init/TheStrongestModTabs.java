package net.mcreator.overpoweredbossesmod.init;

import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** As abas do criativo do jeito da 1.20: a aba do mod é registrada e os itens das abas do jogo entram pelo evento. */
@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class TheStrongestModTabs {
   public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "the_strongest");
   public static final RegistryObject<CreativeModeTab> TAB_INFINITE_POWER_TOOLS = REGISTRY.register(
      "tabinfinite_power_tools",
      () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.tabinfinite_power_tools"))
            .icon(() -> new ItemStack(TheStrongestModItems.INFINITY_SWORD.get()))
            .displayItems((params, saida) -> {
               for (RegistryObject<Item> i : List.of(
                  TheStrongestModItems.OMNIPOTENT_ARMOR_HELMET,
            TheStrongestModItems.OMNIPOTENT_ARMOR_CHESTPLATE,
            TheStrongestModItems.OMNIPOTENT_ARMOR_LEGGINGS,
            TheStrongestModItems.OMNIPOTENT_ARMOR_BOOTS,
            TheStrongestModItems.TRANSCENDENT_ARROW,
            TheStrongestModItems.TRANSCENDENT_BOW,
            TheStrongestModItems.INFINITY_HOE,
            TheStrongestModItems.INFINITY_SHOVEL,
            TheStrongestModItems.INFINITY_PICKAXE,
            TheStrongestModItems.INFINITY_AXE,
            TheStrongestModItems.INFINITY_SWORD,
            TheStrongestModItems.GIANT_SWORD,
            TheStrongestModItems.OMNIVERSAL_BLADE,
            TheStrongestModItems.BEYOND_INFINITY_BLADE,
            TheStrongestModItems.MILLIA_SWORD,
            TheStrongestModItems.PARADEISOS,
            TheStrongestModItems.KOLASI,
            TheStrongestModItems.ABYSSAL_BLOCK,
            TheStrongestModItems.GODLY_ORE,
            TheStrongestModItems.GODLY_BLOCK,
            TheStrongestModItems.CURSED_BLADE_OF_SHI,
            TheStrongestModItems.BLESSED_SWORD_OF_INOCHI
               )) saida.accept(i.get());
               // os ovos também ficam aqui (além da aba "Ovos geradores" do jogo)
               for (RegistryObject<Item> i : List.of(
                  TheStrongestModItems.THE_GALACTIC_GUARD_SPAWN_EGG,
                  TheStrongestModItems.SPIDER_QUEEN_SPAWN_EGG,
                  TheStrongestModItems.THE_DIMENSIONAL_GUARD_SPAWN_EGG,
                  TheStrongestModItems.NETHER_DRAGON_SPAWN_EGG,
                  TheStrongestModItems.THE_COSMIC_GUARD_SPAWN_EGG,
                  TheStrongestModItems.SUPERGIANT_SLIME_SPAWN_EGG,
                  TheStrongestModItems.ICE_ELEMENTAL_SPAWN_EGG,
                  TheStrongestModItems.LIGHTNING_ELEMENTAL_SPAWN_EGG,
                  TheStrongestModItems.WATER_ELEMENTAL_SPAWN_EGG,
                  TheStrongestModItems.FIRE_ELEMENTAL_SPAWN_EGG,
                  TheStrongestModItems.EARTH_ELEMENTAL_SPAWN_EGG,
                  TheStrongestModItems.THE_LOST_SOUL_SPAWN_EGG,
                  TheStrongestModItems.THE_ELEMENTAL_SPAWN_EGG,
                  TheStrongestModItems.SKY_DRAGON_SPAWN_EGG,
                  TheStrongestModItems.ULTRA_BLAZE_SPAWN_EGG,
                  TheStrongestModItems.ULTRA_SOUL_BLAZE_SPAWN_EGG,
                  TheStrongestModItems.SEA_KING_SPAWN_EGG,
                  TheStrongestModItems.HUGE_ENDERMITE_SPAWN_EGG,
                  TheStrongestModItems.GARGANTUAN_SILVERFISH_SPAWN_EGG,
                  TheStrongestModItems.TREMENDOUS_ZOMBIE_SPAWN_EGG,
                  TheStrongestModItems.STORM_CREEPER_SPAWN_EGG,
                  TheStrongestModItems.HELLISH_BLAZE_SPAWN_EGG,
                  TheStrongestModItems.HYPERGIANT_SLIME_SPAWN_EGG,
                  TheStrongestModItems.OMEGA_IRON_GOLEM_SPAWN_EGG,
                  TheStrongestModItems.DIMENSIONAL_SEALER_SPAWN_EGG,
                  TheStrongestModItems.THE_COSMIC_RULER_SPAWN_EGG,
                  TheStrongestModItems.GOD_SPAWN_EGG,
                  TheStrongestModItems.OMNIPOTENT_QUEEN_SPAWN_EGG,
                  TheStrongestModItems.OMNIPOTENT_KING_SPAWN_EGG,
                  TheStrongestModItems.MONUMENTAL_ENDERMAN_SPAWN_EGG,
                  TheStrongestModItems.GIANT_DRAGON_SPAWN_EGG,
                  TheStrongestModItems.THE_ENCHANTER_SPAWN_EGG,
                  TheStrongestModItems.RED_BEAST_SPAWN_EGG
               )) saida.accept(i.get());
            })
            .build()
   );

   @SubscribeEvent
   public static void aoMontarAbas(BuildCreativeModeTabContentsEvent event) {
      if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
         for (RegistryObject<Item> i : List.of(
            TheStrongestModItems.OMEGA,
            TheStrongestModItems.ABYSSAL,
            TheStrongestModItems.GODLY,
            TheStrongestModItems.MILLIA_METAL,
            TheStrongestModItems.TRANSCENDENT_SHARD,
            TheStrongestModItems.MILLIA_STICK,
            TheStrongestModItems.DARK_ENERGY,
            TheStrongestModItems.ULTRA_ICE,
            TheStrongestModItems.ULTRA_FLAMES,
            TheStrongestModItems.SEA_KING_EYE,
            TheStrongestModItems.GIANT_DNA,
            TheStrongestModItems.WORLD_ENDER_SUMMONER,
            TheStrongestModItems.ANCIENT_GUARDIAN_SUMMONER,
            TheStrongestModItems.GIANT_WITHER_SUMMONER,
            TheStrongestModItems.ORB_OF_OMNIPOTENCE,
            TheStrongestModItems.TRANSCENDENT_ORB
         )) event.accept(i.get());
      }
      if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
         for (RegistryObject<Item> i : List.of(
            TheStrongestModItems.THE_GALACTIC_GUARD_SPAWN_EGG,
            TheStrongestModItems.SPIDER_QUEEN_SPAWN_EGG,
            TheStrongestModItems.THE_DIMENSIONAL_GUARD_SPAWN_EGG,
            TheStrongestModItems.NETHER_DRAGON_SPAWN_EGG,
            TheStrongestModItems.THE_COSMIC_GUARD_SPAWN_EGG,
            TheStrongestModItems.SUPERGIANT_SLIME_SPAWN_EGG,
            TheStrongestModItems.ICE_ELEMENTAL_SPAWN_EGG,
            TheStrongestModItems.LIGHTNING_ELEMENTAL_SPAWN_EGG,
            TheStrongestModItems.WATER_ELEMENTAL_SPAWN_EGG,
            TheStrongestModItems.FIRE_ELEMENTAL_SPAWN_EGG,
            TheStrongestModItems.EARTH_ELEMENTAL_SPAWN_EGG,
            TheStrongestModItems.THE_LOST_SOUL_SPAWN_EGG,
            TheStrongestModItems.THE_ELEMENTAL_SPAWN_EGG,
            TheStrongestModItems.SKY_DRAGON_SPAWN_EGG,
            TheStrongestModItems.ULTRA_BLAZE_SPAWN_EGG,
            TheStrongestModItems.ULTRA_SOUL_BLAZE_SPAWN_EGG,
            TheStrongestModItems.SEA_KING_SPAWN_EGG,
            TheStrongestModItems.HUGE_ENDERMITE_SPAWN_EGG,
            TheStrongestModItems.GARGANTUAN_SILVERFISH_SPAWN_EGG,
            TheStrongestModItems.TREMENDOUS_ZOMBIE_SPAWN_EGG,
            TheStrongestModItems.STORM_CREEPER_SPAWN_EGG,
            TheStrongestModItems.HELLISH_BLAZE_SPAWN_EGG,
            TheStrongestModItems.HYPERGIANT_SLIME_SPAWN_EGG,
            TheStrongestModItems.OMEGA_IRON_GOLEM_SPAWN_EGG,
            TheStrongestModItems.DIMENSIONAL_SEALER_SPAWN_EGG,
            TheStrongestModItems.THE_COSMIC_RULER_SPAWN_EGG,
            TheStrongestModItems.GOD_SPAWN_EGG,
            TheStrongestModItems.OMNIPOTENT_QUEEN_SPAWN_EGG,
            TheStrongestModItems.OMNIPOTENT_KING_SPAWN_EGG,
            TheStrongestModItems.MONUMENTAL_ENDERMAN_SPAWN_EGG,
            TheStrongestModItems.GIANT_DRAGON_SPAWN_EGG,
            TheStrongestModItems.THE_ENCHANTER_SPAWN_EGG,
            TheStrongestModItems.RED_BEAST_SPAWN_EGG
         )) event.accept(i.get());
      }
      if (event.getTabKey() == CreativeModeTabs.COMBAT) {
         for (RegistryObject<Item> i : List.of(
            TheStrongestModItems.ICY_ARMOR_HELMET,
            TheStrongestModItems.ICY_ARMOR_CHESTPLATE,
            TheStrongestModItems.ICY_ARMOR_LEGGINGS,
            TheStrongestModItems.ICY_ARMOR_BOOTS,
            TheStrongestModItems.COSMIC_ARMOR_HELMET,
            TheStrongestModItems.COSMIC_ARMOR_CHESTPLATE,
            TheStrongestModItems.COSMIC_ARMOR_LEGGINGS,
            TheStrongestModItems.COSMIC_ARMOR_BOOTS,
            TheStrongestModItems.MULTIDIMENSIONAL_ARMOR_HELMET,
            TheStrongestModItems.MULTIDIMENSIONAL_ARMOR_CHESTPLATE,
            TheStrongestModItems.MULTIDIMENSIONAL_ARMOR_LEGGINGS,
            TheStrongestModItems.MULTIDIMENSIONAL_ARMOR_BOOTS,
            TheStrongestModItems.OMEGA_ARMOR_HELMET,
            TheStrongestModItems.OMEGA_ARMOR_CHESTPLATE,
            TheStrongestModItems.OMEGA_ARMOR_LEGGINGS,
            TheStrongestModItems.OMEGA_ARMOR_BOOTS,
            TheStrongestModItems.ABYSSAL_ARMOR_HELMET,
            TheStrongestModItems.ABYSSAL_ARMOR_CHESTPLATE,
            TheStrongestModItems.ABYSSAL_ARMOR_LEGGINGS,
            TheStrongestModItems.ABYSSAL_ARMOR_BOOTS,
            TheStrongestModItems.GODLY_ARMOR_HELMET,
            TheStrongestModItems.GODLY_ARMOR_CHESTPLATE,
            TheStrongestModItems.GODLY_ARMOR_LEGGINGS,
            TheStrongestModItems.GODLY_ARMOR_BOOTS,
            TheStrongestModItems.ICY_SWORD,
            TheStrongestModItems.FLAMING_SWORD,
            TheStrongestModItems.COSMIC_SWORD,
            TheStrongestModItems.MULTIDIMENSIONAL_SWORD,
            TheStrongestModItems.OMEGA_SWORD,
            TheStrongestModItems.ABYSSAL_SWORD,
            TheStrongestModItems.GODLY_SWORD,
            TheStrongestModItems.SEAL_OF_UNIMAGINABLE_POWER,
            TheStrongestModItems.GRAVITATIONAL_ORB,
            TheStrongestModItems.SPIDERWEB,
            TheStrongestModItems.OMEGA_TRIDENT,
            TheStrongestModItems.ICY_BOW,
            TheStrongestModItems.FLAMING_BOW,
            TheStrongestModItems.DIMENSIONAL_SEAL
         )) event.accept(i.get());
      }
      if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
         for (RegistryObject<Item> i : List.of(
            TheStrongestModItems.OMEGA_PICKAXE,
            TheStrongestModItems.OMEGA_AXE,
            TheStrongestModItems.OMEGA_SHOVEL,
            TheStrongestModItems.OMEGA_HOE,
            TheStrongestModItems.COSMIC_PICKAXE,
            TheStrongestModItems.COSMIC_AXE,
            TheStrongestModItems.COSMIC_SHOVEL,
            TheStrongestModItems.COSMIC_HOE,
            TheStrongestModItems.ABYSSAL_PICKAXE,
            TheStrongestModItems.ABYSSAL_AXE,
            TheStrongestModItems.ABYSSAL_SHOVEL,
            TheStrongestModItems.ABYSSAL_HOE,
            TheStrongestModItems.GODLY_PICKAXE,
            TheStrongestModItems.GODLY_AXE,
            TheStrongestModItems.GODLY_SHOVEL,
            TheStrongestModItems.GODLY_HOE,
            TheStrongestModItems.MULTIDIMENSIONAL_PICKAXE,
            TheStrongestModItems.MULTIDIMENSIONAL_AXE,
            TheStrongestModItems.MULTIDIMENSIONAL_SHOVEL,
            TheStrongestModItems.MULTIDIMENSIONAL_HOE,
            TheStrongestModItems.ICY_PICKAXE,
            TheStrongestModItems.ICY_AXE,
            TheStrongestModItems.ICY_SHOVEL,
            TheStrongestModItems.ICY_HOE,
            TheStrongestModItems.FLAMING_PICKAXE,
            TheStrongestModItems.FLAMING_AXE,
            TheStrongestModItems.FLAMING_SHOVEL,
            TheStrongestModItems.FLAMING_HOE,
            TheStrongestModItems.SUPER_PICKAXE,
            TheStrongestModItems.THE_FIRST,
            TheStrongestModItems.THE_ABYSS,
            TheStrongestModItems.THE_CELESTIAL_DIMENSION,
            TheStrongestModItems.THE_GATEWAY,
            TheStrongestModItems.COSMIC_DIMENSION,
            TheStrongestModItems.LEGENDS_GREATSWORD
         )) event.accept(i.get());
      }
      if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
         for (RegistryObject<Item> i : List.of(
            TheStrongestModItems.OMEGA_ORE,
            TheStrongestModItems.OMEGA_BLOCK,
            TheStrongestModItems.ABYSSAL_ORE,
            TheStrongestModItems.QUINTESSENCE,
            TheStrongestModItems.MULTI_DIMENSIONAL_MATTER,
            TheStrongestModItems.MYSTIC_LEAVES_OF_LIFE,
            TheStrongestModItems.MYSTIC_LEAVES_OF_DEATH,
            TheStrongestModItems.FROZEN_MYSTIC_LEAVES,
            TheStrongestModItems.FLAMING_MYSTIC_LEAVES,
            TheStrongestModItems.MYTHICAL_LOGS
         )) event.accept(i.get());
      }
   }
}
