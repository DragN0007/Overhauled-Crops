package com.dragn0007.dragncrops.compat.jei;

import com.dragn0007.dragncrops.CropOverhaul;
import com.dragn0007.dragncrops.compat.jei.recipe.JeiTeapotRecipe;
import com.dragn0007.dragncrops.compat.jei.recipe.TeapotCategory;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeManager;

import java.util.List;

//Authored by Savendro
@JeiPlugin
public class JEIPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(CropOverhaul.MODID, "dragncrops_jei");
    }
    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new TeapotCategory(registration.getJeiHelpers().getGuiHelper()));
    }
    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipeManager = Minecraft.getInstance().level.getRecipeManager();
        List<JeiTeapotRecipe> teapotRecipes = recipeManager.getAllRecipesFor(JeiTeapotRecipe.Type.INSTANCE);

        registration.addRecipes(TeapotCategory.TEAPOT_TYPE, teapotRecipes);
    }
    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(com.dragn0007.dragncrops.client.gui.TeapotScreen.class, 15, 43, 20, 18, TeapotCategory.TEAPOT_TYPE);
    }
}