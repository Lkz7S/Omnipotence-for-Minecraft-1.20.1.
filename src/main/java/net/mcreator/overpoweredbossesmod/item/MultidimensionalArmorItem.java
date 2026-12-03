package net.mcreator.overpoweredbossesmod.item;

import net.minecraft.sounds.SoundEvents;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModBlocks;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;

public abstract class MultidimensionalArmorItem extends ArmorItem {
   public MultidimensionalArmorItem(ArmorItem.Type type, Properties properties) {
      super(new ArmorMaterial() {
         @Override
         public int getDurabilityForType(ArmorItem.Type type) {
            return new int[]{13, 15, 16, 11}[type.getSlot().getIndex()] * 300;
         }

         @Override
         public int getDefenseForType(ArmorItem.Type type) {
            return new int[]{40, 120, 100, 40}[type.getSlot().getIndex()];
         }

         @Override
         public int getEnchantmentValue() {
            return 90;
         }

         @Override
         public SoundEvent getEquipSound() {
            return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(""));
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModBlocks.MULTI_DIMENSIONAL_MATTER.get())});
         }

         @Override
         public String getName() {
            return "multidimensional_armor";
         }

         @Override
         public float getToughness() {
            return 0.0F;
         }

         @Override
         public float getKnockbackResistance() {
            return 0.0F;
         }
      }, type, properties);
   }

   public static class Boots extends MultidimensionalArmorItem {
      public Boots() {
         super(ArmorItem.Type.BOOTS, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/newmultidimensionalarmor_layer_1.png";
      }
   }

   public static class Chestplate extends MultidimensionalArmorItem {
      public Chestplate() {
         super(ArmorItem.Type.CHESTPLATE, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/newmultidimensionalarmor_layer_1.png";
      }
   }

   public static class Helmet extends MultidimensionalArmorItem {
      public Helmet() {
         super(ArmorItem.Type.HELMET, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/newmultidimensionalarmor_layer_1.png";
      }
   }

   public static class Leggings extends MultidimensionalArmorItem {
      public Leggings() {
         super(ArmorItem.Type.LEGGINGS, new Properties());
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/newmultidimensionalarmor_layer_2.png";
      }
   }
}
