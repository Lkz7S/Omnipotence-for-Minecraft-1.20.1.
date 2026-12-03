package net.mcreator.theomnipotentmod.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.registries.ForgeRegistries;

public abstract class GodItem
extends ArmorItem {
    public GodItem(ArmorItem.Type type, Item.Properties properties) {
        super(new ArmorMaterial(){

            @Override

            public int getDurabilityForType(ArmorItem.Type type) {
                return (new int[]{13, 15, 16, 11})[type.getSlot().getIndex()] * 1024;
            }

            @Override

            public int getDefenseForType(ArmorItem.Type type) {
                return (new int[]{1024, 1024, 1024, 1024})[type.getSlot().getIndex()];
            }

            @Override
            public int getEnchantmentValue() {
                return 100;
            }

            @Override
            public SoundEvent getEquipSound() {
                return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.armor.equip_gold"));
            }

            @Override
            public Ingredient getRepairIngredient() {
                return Ingredient.EMPTY;
            }

            @Override
            public String getName() {
                return "god";
            }

            @Override
            public float getToughness() {
                return 10.0f;
            }

            @Override
            public float getKnockbackResistance() {
                return 5.0f;
            }
        }, type, properties);
    }

    public static class Boots
    extends GodItem {
        public Boots() {
            super(ArmorItem.Type.BOOTS, new Item.Properties().fireResistant());
        }

        @Override
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "the_omnipotent_mod:textures/models/armor/godarmortexture_layer_1.png";
        }
    }

    public static class Leggings
    extends GodItem {
        public Leggings() {
            super(ArmorItem.Type.LEGGINGS, new Item.Properties().fireResistant());
        }

        @Override
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "the_omnipotent_mod:textures/models/armor/godarmortexture_layer_2.png";
        }
    }

    public static class Chestplate
    extends GodItem {
        public Chestplate() {
            super(ArmorItem.Type.CHESTPLATE, new Item.Properties().fireResistant());
        }

        @Override
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "the_omnipotent_mod:textures/models/armor/godarmortexture_layer_1.png";
        }
    }

    public static class Helmet
    extends GodItem {
        public Helmet() {
            super(ArmorItem.Type.HELMET, new Item.Properties().fireResistant());
        }

        @Override
        public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
            return "the_omnipotent_mod:textures/models/armor/godarmortexture_layer_1.png";
        }
    }
}

