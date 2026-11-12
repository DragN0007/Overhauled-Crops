
package com.dragn0007.dragncrops.compat.jei;

import com.dragn0007.dragncrops.CropOverhaul;
import com.dragn0007.dragncrops.compat.jei.recipe.JeiTeapotRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

//Authored by Savendro
/* 
This code is here to serialize the teapot recipe for JEI. It is registered in the CropOverhaul class. 
this is a separate class from CORecipes because it is only used for JEI and not for the actual recipe registration. It is registered in the EventBuss */
public class JEIRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, CropOverhaul.MODID);

    public static final RegistryObject<RecipeSerializer<JeiTeapotRecipe>> TEAPOT_SERIALIZER =
            SERIALIZERS.register("teapot_jei", () -> JeiTeapotRecipe.Serializer.INSTANCE);

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}