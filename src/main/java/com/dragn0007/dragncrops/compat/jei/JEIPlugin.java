package com.dragn0007.dragncrops.compat.jei;

import com.dragn0007.dragncrops.CropOverhaul;
import com.dragn0007.dragncrops.blocks.COBlocks;
import com.dragn0007.dragncrops.blocks.custom.crafting.DistillerBlock;
import com.dragn0007.dragncrops.blocks.custom.crafting.PotBlock;
import com.dragn0007.dragncrops.blocks.custom.crafting.TeapotBlock;
import com.dragn0007.dragncrops.blocks.custom.crafting.WineBarrelBlock;
import com.dragn0007.dragncrops.client.gui.DistillerScreen;
import com.dragn0007.dragncrops.client.gui.PotScreen;
import com.dragn0007.dragncrops.client.gui.TeapotScreen;
import com.dragn0007.dragncrops.client.gui.WineBarrelScreen;
import com.dragn0007.dragncrops.compat.jei.BrewingCategory.SlotPos;
import com.dragn0007.dragncrops.recipe.BrewingMachine;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.Map;

//Authored by Savendro
// Fixed by Mothfet ..

@JeiPlugin
public class JEIPlugin implements IModPlugin {
    private List<BrewingCategory> brewing = List.of();

    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(CropOverhaul.MODID, "dragncrops_jei");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper helper = registration.getJeiHelpers().getGuiHelper();

        BrewingCategory teapot = new BrewingCategory(helper, BrewingMachine.TEAPOT, TeapotBlock.class, COBlocks.TERRACOTTA_TEAPOT.get(),
                16, 14, true,
                Map.of("add_in", new SlotPos(17, 17),
                        "leaf", new SlotPos(79, 17)));

        BrewingCategory pot = new BrewingCategory(helper, BrewingMachine.POT, PotBlock.class, COBlocks.IRON_POT.get(),
                45, 43, true,
                Map.of("liquid", new SlotPos(17, 17),
                        "left", new SlotPos(56, 24),
                        "right", new SlotPos(102, 24)));

        BrewingCategory distiller = new BrewingCategory(helper, BrewingMachine.DISTILLER, DistillerBlock.class, COBlocks.DISTILLER.get(),
                45, 43, false,
                Map.of("liquid", new SlotPos(17, 17),
                        "add_in", new SlotPos(56, 24),
                        "mash", new SlotPos(102, 24)));

        BrewingCategory wineBarrel = new BrewingCategory(helper, BrewingMachine.WINE_BARREL, WineBarrelBlock.class, COBlocks.OAK_WINE_BARREL.get(),
                45, 43, false,
                Map.of("liquid", new SlotPos(17, 17),
                        "add_in", new SlotPos (56, 24),
                        "grapes", new SlotPos(79, 17),
                        "grain", new SlotPos(102, 24)));

        brewing = List.of(teapot, pot, distiller, wineBarrel);
        registration.addRecipeCategories(brewing.toArray(new IRecipeCategory[0]));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipes = Minecraft.getInstance().level.getRecipeManager();
        for (BrewingCategory category : brewing) {
            registration.addRecipes(category.getRecipeType(),
                    recipes.getAllRecipesFor(category.getMachine().type()));
        }
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        for (Block block : ForgeRegistries.BLOCKS.getValues()) {
            ItemStack stack = new ItemStack(block);
            if (stack.isEmpty()) continue;

            for (BrewingCategory category : brewing) {
                if (category.isMadeIn(block)) {
                    registration.addRecipeCatalyst(stack, category.getRecipeType());
                }
            }
        }
    }

    // click a machine's arrow to open JEI page
    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(TeapotScreen.class, 97, 16, 9, 28,
                BrewingCategory.typeOf(BrewingMachine.TEAPOT));
        registration.addRecipeClickArea(PotScreen.class, 97, 45, 9, 28,
                BrewingCategory.typeOf(BrewingMachine.POT));
        registration.addRecipeClickArea(DistillerScreen.class, 97, 45, 9, 28,
                BrewingCategory.typeOf(BrewingMachine.DISTILLER));
        registration.addRecipeClickArea(WineBarrelScreen.class, 97, 45, 9, 28,
                BrewingCategory.typeOf(BrewingMachine.WINE_BARREL));
    }
}