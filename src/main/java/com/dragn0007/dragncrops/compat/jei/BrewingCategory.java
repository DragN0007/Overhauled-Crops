package com.dragn0007.dragncrops.compat.jei;

import com.dragn0007.dragncrops.CropOverhaul;
import com.dragn0007.dragncrops.recipe.BrewingMachine;
import com.dragn0007.dragncrops.recipe.BrewingRecipe;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import java.util.EnumMap;
import java.util.Map;

// one JEI page per brewing machine, drawn from existing GUI texture
public class BrewingCategory implements IRecipeCategory<BrewingRecipe> {

    // part of each machine's texture that holds it's slots
    private static final int CROP_X = 12, CROP_Y = 12, WIDTH = 112, HEIGHT = 68;

    // output slot placement
    private static final int OUTPUT_X = 79, OUTPUT_Y = 58;

    // slot position in machine screen
    public record SlotPos(int x, int y) {}

    private static final Map<BrewingMachine, RecipeType<BrewingRecipe>> TYPES = new EnumMap<>(BrewingMachine.class);

    public static RecipeType<BrewingRecipe> typeOf(BrewingMachine machine) {
        return TYPES.computeIfAbsent(machine, m -> RecipeType.create(CropOverhaul.MODID, m.id(), BrewingRecipe.class));
    }

    private final BrewingMachine machine;
    private final Class<? extends Block> blockClass;
    private final Map<String, SlotPos> slots;
    private final int arrowY;
    private final int bubblesY;
    private final boolean needsHeat;
    private final Component title;
    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawableAnimated arrow;
    private final IDrawableAnimated bubbles;

    public BrewingCategory(IGuiHelper helper, BrewingMachine machine, Class<? extends Block> blockClass, ItemLike iconBlock,
                           int arrowY, int bubblesY, boolean needsHeat, Map<String, SlotPos> slots) {
        this.machine = machine;
        this.blockClass = blockClass;
        this.slots = slots;
        this.arrowY = arrowY;
        this.bubblesY = bubblesY;
        this.needsHeat = needsHeat;
        this.title = Component.translatable("blockentities." + CropOverhaul.MODID + "." + machine.id());

        ResourceLocation texture = new ResourceLocation(CropOverhaul.MODID, "textures/gui/" + machine.id() + ".png");
        this.background = helper.createDrawable(texture, CROP_X, CROP_Y, WIDTH, HEIGHT);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(iconBlock));
        this.arrow = helper.drawableBuilder(texture, 176, 0, 9, 28)
                .buildAnimated(200, IDrawableAnimated.StartDirection.TOP, false);
        this.bubbles = helper.drawableBuilder(texture, 185, 0, 12, 29)
                .buildAnimated(200, IDrawableAnimated.StartDirection.BOTTOM, false);
    }

    public BrewingMachine getMachine() { return machine; }

    public boolean isMadeIn(Block block) {
        return blockClass.isInstance(block);
    }

    @Override
    public RecipeType<BrewingRecipe> getRecipeType() {
        return typeOf(machine);
    }

    @Override
    public Component getTitle() { return title; }

    @Override
    public int getWidth() { return WIDTH; }

    @Override
    public int getHeight() { return HEIGHT; }

    @Override
    public IDrawable getIcon() { return icon; }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, BrewingRecipe recipe, IFocusGroup focuses) {
        slots.forEach((name, pos) -> {
            Ingredient ingredient = recipe.getInput(name);
            if (!ingredient.isEmpty()) {
                builder.addSlot(RecipeIngredientRole.INPUT, pos.x() - CROP_X, pos.y() - CROP_Y).addIngredients(ingredient);
            }
        });
        builder.addSlot(RecipeIngredientRole.OUTPUT, OUTPUT_X - CROP_X, OUTPUT_Y - CROP_Y).addItemStack(recipe.getResult());
    }

    @Override
    public void draw(BrewingRecipe recipe, IRecipeSlotsView slotsView, GuiGraphics graphics, double mouseX, double mouseY) {
        background.draw(graphics);
        arrow.draw(graphics, 97 - CROP_X, arrowY - CROP_Y);
        bubbles.draw(graphics, 63 - CROP_X, bubblesY - CROP_Y);

        var font = Minecraft.getInstance().font;
        int seconds = recipe.getBrewTime() / 20;
        Component time = seconds >= 60
                ? Component.translatable("jei.dragncrops.brew_time.minutes", seconds / 60)
                : Component.translatable("jei.dragncrops.brew_time.seconds", seconds);
        graphics.drawString(font, time, 2, HEIGHT - 20, 0x404040, false);
        if (needsHeat) {
            graphics.drawString(font, Component.translatable("jei.dragncrops.needs_heat"), 2, HEIGHT - 10, 0x404040, false);
        }
    }
}
