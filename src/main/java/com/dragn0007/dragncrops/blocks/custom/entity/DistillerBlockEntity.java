package com.dragn0007.dragncrops.blocks.custom.entity;

import com.dragn0007.dragncrops.blocks.COBlockEntities;
import com.dragn0007.dragncrops.common.gui.DistillerMenu;
import com.dragn0007.dragncrops.items.COItems;
import com.dragn0007.dragncrops.recipe.BrewingMachine;
import com.dragn0007.dragncrops.util.COTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public class DistillerBlockEntity extends BrewingBlockEntity {
   public static final int ADD_IN_SLOT = 0;
   public static final int MASH_SLOT = 1;
   public static final int OUTPUT_SLOT = 2;
   public static final int LIQUID_SLOT = 3;

   public DistillerBlockEntity(BlockPos pos, BlockState state) {
      super(COBlockEntities.DISTILLER.get(), pos, state, BrewingMachine.DISTILLER, 4, OUTPUT_SLOT);
   }

   public static boolean accepts(int slot, ItemStack stack) {
      return switch (slot) {
         case ADD_IN_SLOT -> stack.is(COTags.Items.BREWING_ADD_INS);
         case MASH_SLOT -> stack.is(COItems.MASH.get());
         case LIQUID_SLOT -> isWater(stack);
         default -> false; // output slot
      };
   }

   @Override
   public boolean canPlaceItem(int slot, ItemStack stack) {
      return accepts(slot, stack);
   }

   @Override
   protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
      return new DistillerMenu(containerId, inventory, this, dataAccess);
   }
}