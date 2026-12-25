package com.dragn0007.dragncrops.client.gui;

import com.dragn0007.dragncrops.CropOverhaul;
import com.dragn0007.dragncrops.common.gui.BrewingMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public abstract class BrewingScreen<M extends BrewingMenu> extends AbstractContainerScreen<M> {

    private static final int[] BUBBLE_HEIGHTS = new int[]{29, 24, 20, 16, 11, 6, 0};
    private static final int ARROW_X = 97, ARROW_HEIGHT = 28;
    private static final int BUBBLES_X = 63, BUBBLES_HEIGHT = 29;

    private final ResourceLocation texture;
    private final int arrowY;
    private final int bubblesY;

    protected BrewingScreen(M menu, Inventory inventory, Component title, String textureName, int arrowY) {
        super(menu, inventory, title);
        this.texture = new ResourceLocation(CropOverhaul.MODID, "textures/gui/" + textureName + ".png");
        this.arrowY = arrowY;
        this.bubblesY = arrowY - 2;
    }

    @Override
    protected void init() {
        super.init();
        this.titleLabelX = (this.imageWidth - this.font.width(this.title)) / 2;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int left = (this.width - this.imageWidth) / 2;
        int top = (this.height - this.imageHeight) / 2;
        graphics.blit(texture, left, top, 0, 0, this.imageWidth, this.imageHeight);

        int ticksLeft = this.menu.getBrewingTicks();
        if (ticksLeft <= 0) {
            return;
        }

        float progress = 1.0F - (float) ticksLeft / Math.max(1, this.menu.getBrewingTotal());
        int arrowHeight = (int) (ARROW_HEIGHT * progress);
        if (arrowHeight > 0) {
            graphics.blit(texture, left + ARROW_X, top + arrowY, 176, 0, 9, arrowHeight);
        }

        int bubbleHeight = BUBBLE_HEIGHTS[ticksLeft / 2 % BUBBLE_HEIGHTS.length];
        if (bubbleHeight > 0) {
            graphics.blit(texture, left + BUBBLES_X, top + bubblesY + BUBBLES_HEIGHT - bubbleHeight,
                    185, BUBBLES_HEIGHT - bubbleHeight, 12, bubbleHeight);
        }
    }
}
