package com.dragn0007.dragncrops.common.gui;

import com.dragn0007.dragncrops.blocks.custom.entity.WineBarrelBlockEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class WineBarrelMenu extends BrewingMenu {

    public WineBarrelMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
        this(containerId, inventory, new SimpleContainer(5), new SimpleContainerData(2));
    }

    public WineBarrelMenu(int containerId, Inventory inventory, Container container, ContainerData data) {
        super(COMenuTypes.WINE_BARREL_MENU.get(), containerId, container, data, WineBarrelBlockEntity::accepts);
        addMachineSlot(WineBarrelBlockEntity.GRAPE_SLOT, 79, 17);
        addMachineSlot(WineBarrelBlockEntity.GRAIN_SLOT, 102, 24);
        addMachineSlot(WineBarrelBlockEntity.ADD_IN_SLOT, 56, 24);
        addMachineSlot(WineBarrelBlockEntity.OUTPUT_SLOT, 79, 58);
        addMachineSlot(WineBarrelBlockEntity.LIQUID_SLOT, 17, 17);
        addPlayerInventory(inventory);
    }
}