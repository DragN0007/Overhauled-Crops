package com.dragn0007.dragncrops.client.gui;

import com.dragn0007.dragncrops.common.gui.WineBarrelMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class WineBarrelScreen extends BrewingScreen<WineBarrelMenu> {
   public WineBarrelScreen(WineBarrelMenu menu, Inventory inventory, Component title) {
      super(menu, inventory, title, "wine_barrel", 45);
   }
}
