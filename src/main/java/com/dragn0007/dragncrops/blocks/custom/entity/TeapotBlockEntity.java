package com.dragn0007.dragncrops.blocks.custom.entity;

import com.dragn0007.dragncrops.blocks.COBlockEntities;
import com.dragn0007.dragncrops.common.gui.TeapotMenu;
import com.dragn0007.dragncrops.recipe.BrewingMachine;
import com.dragn0007.dragncrops.util.COTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public class TeapotBlockEntity extends BrewingBlockEntity {
   public static final int LEAF_SLOT = 0;
   public static final int OUTPUT_SLOT = 1;
   public static final int ADD_IN_SLOT = 2;

   public TeapotBlockEntity(BlockPos pos, BlockState state) {
      super(COBlockEntities.TEAPOT.get(), pos, state, BrewingMachine.TEAPOT, 3, OUTPUT_SLOT);
   }

   public static boolean accepts(int slot, ItemStack stack) {
      return switch (slot) {
         case LEAF_SLOT -> stack.is(COTags.Items.TEA_LEAVES);
         case ADD_IN_SLOT -> stack.is(COTags.Items.BREWING_ADD_INS);
         default -> false; // output slot
      };
   }

   @Override
   public boolean canPlaceItem(int slot, ItemStack stack) {
      return accepts(slot, stack);
   }

   @Override
   protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
      return new TeapotMenu(containerId, inventory, this, dataAccess);
   }
}