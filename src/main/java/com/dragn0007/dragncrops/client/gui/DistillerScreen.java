package com.dragn0007.dragncrops.client.gui;

import com.dragn0007.dragncrops.common.gui.DistillerMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class DistillerScreen extends BrewingScreen<DistillerMenu> {
   public DistillerScreen(DistillerMenu menu, Inventory inventory, Component title) {
      super(menu, inventory, title, "distiller", 45);
   }
}
