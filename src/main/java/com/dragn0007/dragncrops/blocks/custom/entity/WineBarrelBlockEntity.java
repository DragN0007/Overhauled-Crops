package com.dragn0007.dragncrops.blocks.custom.entity;

import com.dragn0007.dragncrops.blocks.COBlockEntities;
import com.dragn0007.dragncrops.common.gui.WineBarrelMenu;
import com.dragn0007.dragncrops.items.COItems;
import com.dragn0007.dragncrops.recipe.BrewingMachine;
import com.dragn0007.dragncrops.util.COTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;


public class WineBarrelBlockEntity extends BrewingBlockEntity {
   public static final int ADD_IN_SLOT = 0;
   public static final int GRAPE_SLOT = 1;
   public static final int GRAIN_SLOT = 2;
   public static final int OUTPUT_SLOT = 3;
   public static final int LIQUID_SLOT = 4;

   public WineBarrelBlockEntity(BlockPos pos, BlockState state) {
      super(COBlockEntities.WINE_BARREL.get(), pos, state, BrewingMachine.WINE_BARREL, 5, OUTPUT_SLOT);
   }

   public static boolean accepts(int slot, ItemStack stack) {
      return switch (slot) {
         case ADD_IN_SLOT -> stack.is(COTags.Items.BREWING_ADD_INS);
         case GRAPE_SLOT -> stack.is(COTags.Items.GRAPES);
         case GRAIN_SLOT -> stack.is(COItems.GRAIN.get());
         case LIQUID_SLOT -> isWater(stack);
         default -> false;
      };
   }

   @Override
   public boolean canPlaceItem(int slot, ItemStack stack) {
      return accepts(slot, stack);
   }

   @Override
   protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
      return new WineBarrelMenu(containerId, inventory, this, dataAccess);
   }
}