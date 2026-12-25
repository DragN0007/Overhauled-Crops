package com.dragn0007.dragncrops.common.gui;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public abstract class BrewingMenu extends AbstractContainerMenu {

    public interface SlotRule {
        boolean accepts(int slot, ItemStack stack);
    }

    protected final Container container;
    private final ContainerData data;
    private final SlotRule slotRule;
    private int machineSlotCount = 0;

    protected BrewingMenu(MenuType<?> type,int containerId, Container container, ContainerData data, SlotRule slotRule) {
        super(type, containerId);
        this.container = container;
        this.data = data;
        this.slotRule = slotRule;
        this.addDataSlots(data);
    }

    protected void addMachineSlot(int slotIndex, int x, int y) {
        this.addSlot(new Slot(container, slotIndex, x, y) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return slotRule.accepts(getContainerSlot(), stack);
            }
        });
    }

    protected void addPlayerInventory(Inventory inventory) {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                this.addSlot(new Slot(inventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            this.addSlot(new Slot(inventory, column, 8 + column * 18, 142));
        }
    }

    public int getBrewingTicks() {
        return data.get(0);
    }

    public int getBrewingTotal() {
        return data.get(1);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotId) {
        Slot slot = this.slots.get(slotId);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack stack = slot.getItem();
        ItemStack before = stack.copy();

        if (slotId < machineSlotCount) {
            if (!this.moveItemStackTo(stack, machineSlotCount, this.slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!this.moveItemStackTo(stack, 0, machineSlotCount, false)) {
            return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        if (stack.getCount() == before.getCount()) {
            return ItemStack.EMPTY;
        }
        slot.onTake(player, stack);
        return before;
    }

    @Override
    public boolean stillValid(Player player) {
        return container.stillValid(player);
    }
}
