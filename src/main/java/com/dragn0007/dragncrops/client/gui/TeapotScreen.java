package com.dragn0007.dragncrops.client.gui;

import com.dragn0007.dragncrops.common.gui.TeapotMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class TeapotScreen extends BrewingScreen<TeapotMenu> {
   public TeapotScreen(TeapotMenu menu, Inventory inventory, Component title) {
      super(menu, inventory, title, "teapot", 16);
   }
}
 