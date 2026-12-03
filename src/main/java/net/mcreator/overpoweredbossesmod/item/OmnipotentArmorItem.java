package net.mcreator.overpoweredbossesmod.item;

import net.minecraft.sounds.SoundEvents;
import java.util.List;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModItems;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTabs;
import net.mcreator.overpoweredbossesmod.procedures.OmnipotentArmorBodyTickEventProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmnipotentArmorBootsTickEventProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmnipotentArmorHelmetTickEventProcedure;
import net.mcreator.overpoweredbossesmod.procedures.OmnipotentArmorLeggingsTickEventProcedure;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;

public abstract class OmnipotentArmorItem extends ArmorItem {
   public OmnipotentArmorItem(ArmorItem.Type type, Properties properties) {
      super(new ArmorMaterial() {
         @Override
         public int getDurabilityForType(ArmorItem.Type type) {
            return new int[]{13, 15, 16, 11}[type.getSlot().getIndex()] * 1024;
         }

         @Override
         public int getDefenseForType(ArmorItem.Type type) {
            return new int[]{1024, 1024, 1024, 1024}[type.getSlot().getIndex()];
         }

         @Override
         public int getEnchantmentValue() {
            return 100;
         }

         @Override
         public SoundEvent getEquipSound() {
            return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("entity.blaze.ambient"));
         }

         @Override
         public Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack((ItemLike)TheStrongestModItems.TRANSCENDENT_SHARD.get())});
         }

         @Override
         public String getName() {
            return "omnipotent_armor";
         }

         @Override
         public float getToughness() {
            return 10.0F;
         }

         @Override
         public float getKnockbackResistance() {
            return 5.0F;
         }
      }, type, properties);
   }

   public static class Boots extends OmnipotentArmorItem {
      public Boots() {
         super(ArmorItem.Type.BOOTS, new Properties().fireResistant());
      }

      @Override
      public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
         super.appendHoverText(itemstack, world, list, flag);
         list.add(Component.literal("Dolphin's Grace 255"));
         list.add(Component.literal("Flight"));
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/omnipotent_armor_layer_1.png";
      }

      @Override
      public void onArmorTick(ItemStack itemstack, Level world, Player entity) {
         OmnipotentArmorBootsTickEventProcedure.execute(entity, itemstack);
      }
   }

   public static class Chestplate extends OmnipotentArmorItem {
      public Chestplate() {
         super(ArmorItem.Type.CHESTPLATE, new Properties().fireResistant());
      }

      @Override
      public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
         super.appendHoverText(itemstack, world, list, flag);
         list.add(Component.literal("Resistance 255"));
         list.add(Component.literal("Fire resistance 255"));
         list.add(Component.literal("Regeneration 255"));
         list.add(Component.literal("Saturation 255"));
         list.add(Component.literal("Instant Health 255"));
         list.add(Component.literal("Luck 255"));
         list.add(Component.literal("Conduit Power 255"));
         list.add(Component.literal("Water Breathing 255"));
         list.add(Component.literal("Strength 5000"));
         list.add(Component.literal("Absorption 20 (+80 hearts)"));
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/omnipotent_armor_layer_1.png";
      }

      @Override
      public void onArmorTick(ItemStack itemstack, Level world, Player entity) {
         OmnipotentArmorBodyTickEventProcedure.execute(entity, itemstack);
      }
   }

   public static class Helmet extends OmnipotentArmorItem {
      public Helmet() {
         super(ArmorItem.Type.HELMET, new Properties().fireResistant());
      }

      @Override
      public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
         super.appendHoverText(itemstack, world, list, flag);
         list.add(Component.literal("Haste 255"));
         list.add(Component.literal("Night vision 255"));
         list.add(Component.literal("removes effect wither"));
         list.add(Component.literal("poison"));
         list.add(Component.literal("hunger"));
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/omnipotent_armor_layer_1.png";
      }

      @Override
      public void onArmorTick(ItemStack itemstack, Level world, Player entity) {
         OmnipotentArmorHelmetTickEventProcedure.execute(entity, itemstack);
      }
   }

   public static class Leggings extends OmnipotentArmorItem {
      public Leggings() {
         super(ArmorItem.Type.LEGGINGS, new Properties().fireResistant());
      }

      @Override
      public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
         super.appendHoverText(itemstack, world, list, flag);
         list.add(Component.literal("Hero Of The Village 255"));
         list.add(Component.literal("Slow falling 1"));
         list.add(Component.literal("Jump Boost 10"));
         list.add(Component.literal("Speed 10"));
         list.add(Component.literal("Removes effects Instant damage"));
         list.add(Component.literal("bad omen"));
         list.add(Component.literal("mining fatigue"));
         list.add(Component.literal("nausea"));
         list.add(Component.literal("blindness"));
         list.add(Component.literal("unluck"));
      }

      @Override
      public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
         return "the_strongest:textures/models/armor/omnipotent_armor_layer_2.png";
      }

      @Override
      public void onArmorTick(ItemStack itemstack, Level world, Player entity) {
         OmnipotentArmorLeggingsTickEventProcedure.execute(entity, itemstack);
      }
   }
}
