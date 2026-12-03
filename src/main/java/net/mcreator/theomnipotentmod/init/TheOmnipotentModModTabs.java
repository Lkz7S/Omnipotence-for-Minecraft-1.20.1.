package net.mcreator.theomnipotentmod.init;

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

import java.util.List;

/** As abas do modo criativo (na 1.20 elas são registradas, e os itens entram nelas pelas listas abaixo). */
@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class TheOmnipotentModModTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "the_omnipotent_mod");

    private static List<RegistryObject<Item>> ferramentas() {
        return List.of(TheOmnipotentModModItems.THE_STRONGEST_GLOVE, TheOmnipotentModModItems.THE_OMNIPOTENT_HELMET, TheOmnipotentModModItems.THE_OMNIPOTENT_CHESTPLATE, TheOmnipotentModModItems.THE_OMNIPOTENT_LEGGINGS, TheOmnipotentModModItems.THE_OMNIPOTENT_BOOTS, TheOmnipotentModModItems.ERROR_422_SWORD, TheOmnipotentModModItems.THE_CREATOR_STICK, TheOmnipotentModModItems.THE_DEATROYER_SWORD, TheOmnipotentModModItems.DONT_DOTHIS, TheOmnipotentModModItems.INFINITY_GLOVE, TheOmnipotentModModItems.TRANSCENDENT_BOW, TheOmnipotentModModItems.TRANSCENDENT_ARROW, TheOmnipotentModModItems.NAVIEM_SWORD, TheOmnipotentModModItems.OMNIPOTENT_PICKAXE, TheOmnipotentModModItems.TRANSCENDENT_TRIDENT, TheOmnipotentModModItems.VENUZDONOA_SWORD, TheOmnipotentModModItems.GREEN_TEA, TheOmnipotentModModItems.KUY);
    }

    private static List<RegistryObject<Item>> chefes() {
        return List.of(TheOmnipotentModModItems.THE_STRONGEST, TheOmnipotentModModItems.THE_BOUNDLESS_GOD, TheOmnipotentModModItems.THE_GOD_BOSS, TheOmnipotentModModItems.HEROBRINE, TheOmnipotentModModItems.OMNIPOTENT_KING, TheOmnipotentModModItems.PLAYER, TheOmnipotentModModItems.OMNIPOTENT_QUEEN, TheOmnipotentModModItems.PATO, TheOmnipotentModModItems.STAIRWAY_TO_HEAVEN, TheOmnipotentModModItems.PATO_UPGRADE_FORM, TheOmnipotentModModItems.DUMMY, TheOmnipotentModModItems.I_AM_THAT_I_AM_SPAWN_EGG, TheOmnipotentModModItems.THE_CREATOR_SPAWN_EGG, TheOmnipotentModModItems.THE_DESTROYER_SPAWN_EGG, TheOmnipotentModModItems.ERROR_SPAWN_EGG, TheOmnipotentModModItems.THE_OMNIPOTENT_GOD_SPAWN_EGG, TheOmnipotentModModItems.HACKER_324_SPAWN_EGG, TheOmnipotentModModItems.XTROTOST_SPAWN_EGG, TheOmnipotentModModItems.GOD_OF_STORY_SPAWN_EGG, TheOmnipotentModModItems.TRANSCENDENT_GOD_SPAWN_EGG, TheOmnipotentModModItems.STAIRWAY_TO_HEAVEN_FINAL_FORM_SPAWN_EGG, TheOmnipotentModModItems.THE_TERMINUS_SPAWN_EGG);
    }

    private static List<RegistryObject<Item>> combate() {
        return List.of(TheOmnipotentModModItems.TRANSCENDENT_HELMET, TheOmnipotentModModItems.TRANSCENDENT_CHESTPLATE, TheOmnipotentModModItems.TRANSCENDENT_LEGGINGS, TheOmnipotentModModItems.TRANSCENDENT_BOOTS, TheOmnipotentModModItems.EMERALD_SWORD, TheOmnipotentModModItems.GOD_HELMET, TheOmnipotentModModItems.GOD_CHESTPLATE, TheOmnipotentModModItems.GOD_LEGGINGS, TheOmnipotentModModItems.GOD_BOOTS, TheOmnipotentModModItems.BOUNDLESS_HELMET, TheOmnipotentModModItems.BOUNDLESS_CHESTPLATE, TheOmnipotentModModItems.BOUNDLESS_LEGGINGS, TheOmnipotentModModItems.BOUNDLESS_BOOTS, TheOmnipotentModModItems.INFINITY_HELMET, TheOmnipotentModModItems.INFINITY_CHESTPLATE, TheOmnipotentModModItems.INFINITY_LEGGINGS, TheOmnipotentModModItems.INFINITY_BOOTS);
    }

    public static final RegistryObject<CreativeModeTab> TAB_THE_STRONGEST_TOOLS = REGISTRY.register("tabthe_strongest_tools",
            () -> CreativeModeTab.builder().title(Component.translatable("itemGroup.tabthe_strongest_tools"))
                    .icon(() -> new ItemStack(TheOmnipotentModModItems.THE_STRONGEST_GLOVE.get()))
                    .displayItems((params, saida) -> ferramentas().forEach(i -> saida.accept(i.get()))).build());

    public static final RegistryObject<CreativeModeTab> TAB_THE_STRONGEST_BOSS = REGISTRY.register("tabthe_strongest_boss",
            () -> CreativeModeTab.builder().title(Component.translatable("itemGroup.tabthe_strongest_boss"))
                    .icon(() -> new ItemStack(TheOmnipotentModModItems.OMNIPOTENT_PICKAXE.get()))
                    .displayItems((params, saida) -> chefes().forEach(i -> saida.accept(i.get()))).build());

    @SubscribeEvent
    public static void aoMontarAbas(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) combate().forEach(i -> event.accept(i.get()));
    }
}
