package net.mcreator.overpoweredbossesmod.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableMultimap.Builder;
import java.util.List;
import net.mcreator.overpoweredbossesmod.init.TheStrongestModTabs;
import net.mcreator.overpoweredbossesmod.procedures.MilliaSwordHitsEntityProcedure;
import net.mcreator.overpoweredbossesmod.procedures.MilliaSwordToolInHandTickProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class MilliaSwordItem extends Item {
   public MilliaSwordItem() {
      super(new Properties().durability(0).fireResistant());
   }

   @Override
   public float getDestroySpeed(ItemStack itemstack, BlockState blockstate) {
      return List.of().contains(blockstate.getBlock()) ? 4.0F : 1.0F;
   }

   @Override
   public boolean mineBlock(ItemStack itemstack, Level world, BlockState blockstate, BlockPos pos, LivingEntity entity) {
      itemstack.hurtAndBreak(1, entity, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
      return true;
   }

   @Override
   public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
      itemstack.hurtAndBreak(2, entity, i -> i.broadcastBreakEvent(EquipmentSlot.MAINHAND));
      MilliaSwordHitsEntityProcedure.execute(entity.level(), entity);
      return true;
   }

   @Override
   public int getEnchantmentValue() {
      return 128000;
   }

   @Override
   public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot equipmentSlot) {
      if (equipmentSlot == EquipmentSlot.MAINHAND) {
         Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
         builder.putAll(super.getDefaultAttributeModifiers(equipmentSlot));
         builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Tool modifier", 2.1474836E9F, Operation.ADDITION));
         builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Tool modifier", 2.147483647E9, Operation.ADDITION));
         return builder.build();
      } else {
         return super.getDefaultAttributeModifiers(equipmentSlot);
      }
   }

   @Override
   public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, world, list, flag);
      list.add(Component.literal("+1e3003 Omnipotent damage"));
      list.add(Component.literal("+Despawns any entity other than Omnipotent God and Transcendent Soul"));
      list.add(Component.literal("+Strength 20000"));
      list.add(Component.literal("Instant kill any mob except Transcendent Soul"));
      list.add(Component.literal("Wither 5000 on any entity hit"));
      list.add(Component.literal("Poison 5000 on any entity hit"));
      list.add(Component.literal("+Ω Damage to all non-omnipotent beings"));
      list.add(
         Component.literal(
            "The Millia Sword is the strongest weapon ever wielded by a mortal. The name of the mortal was Fortissimus, and he was the creator of the Millia Sword. It is said to be able to defeat almost any creature, and harm even the Wither God. However, the Millia Sword is only one of nine keys to achieving the strongest weapon in all of existence."
         )
      );
   }

   @Override
   public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
      super.inventoryTick(itemstack, world, entity, slot, selected);
      if (selected) {
         MilliaSwordToolInHandTickProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, itemstack);
      }
   }
}
