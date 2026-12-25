package com.dragn0007.dragncrops.common.gui;

import com.dragn0007.dragncrops.blocks.custom.entity.DistillerBlockEntity;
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

public class DistillerMenu extends BrewingMenu {

    public DistillerMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
        this(containerId, inventory, new SimpleContainer(4), new SimpleContainerData(2));
    }

    public DistillerMenu(int containerId, Inventory inventory, Container container, ContainerData data) {
        super(COMenuTypes.DISTILLER_MENU.get(), containerId, container, data, DistillerBlockEntity::accepts);
        addMachineSlot(DistillerBlockEntity.ADD_IN_SLOT, 56, 24);
        addMachineSlot(DistillerBlockEntity.MASH_SLOT, 102, 24);
        addMachineSlot(DistillerBlockEntity.OUTPUT_SLOT, 79, 58);
        addMachineSlot(DistillerBlockEntity.LIQUID_SLOT, 17, 17);
        addPlayerInventory(inventory);
    }
}