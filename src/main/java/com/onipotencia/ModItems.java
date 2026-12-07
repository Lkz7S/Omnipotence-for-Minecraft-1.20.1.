package com.onipotencia;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.onipotencia.item.CetroItem;
import com.onipotencia.item.CoroaItem;
import com.onipotencia.item.FrutoProibidoItem;
import com.onipotencia.item.InfinitoItem;
import com.onipotencia.item.OmnipotenceItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Onipotencia.MODID);

    /** /give @s onipotencia:omnipotence */
    public static final RegistryObject<OmnipotenceItem> OMNIPOTENCE = ITEMS.register("omnipotence",
            () -> new OmnipotenceItem(new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.EPIC)
                    .fireResistant()));

    /** O item animado que abre a tela de desejos. */
    public static final RegistryObject<InfinitoItem> INFINITO = ITEMS.register("infinito",
            () -> new InfinitoItem(new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.EPIC)
                    .fireResistant()));

    // ---- Extras ----

    public static final RegistryObject<CetroItem> CETRO = ITEMS.register("cetro",
            () -> new CetroItem(new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.EPIC)
                    .fireResistant()));

    public static final RegistryObject<CoroaItem> COROA = ITEMS.register("coroa",
            () -> new CoroaItem(new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.EPIC)
                    .fireResistant()));

    public static final RegistryObject<FrutoProibidoItem> FRUTO_PROIBIDO = ITEMS.register("fruto_proibido",
            () -> new FrutoProibidoItem(new Item.Properties()
                    .rarity(Rarity.EPIC)
                    .food(new FoodProperties.Builder()
                            .nutrition(20)
                            .saturationMod(1.2F)
                            .alwaysEat()
                            .build())));

    /** Ovo da Entidade Cósmica (fundo quase preto, pintas roxas). */
    public static final RegistryObject<net.minecraftforge.common.ForgeSpawnEggItem> OVO_COSMICO = ITEMS.register("entidade_cosmica_spawn_egg",
            () -> new net.minecraftforge.common.ForgeSpawnEggItem(ModEntities.COSMICA, 0x0b0626, 0x8a4dff, new Item.Properties()));

    private ModItems() {}
}
