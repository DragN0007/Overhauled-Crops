package com.dragn0007.dragncrops.recipe;

import com.dragn0007.dragncrops.CropOverhaul;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.EnumMap;
import java.util.Map;


public class CORecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, CropOverhaul.MODID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, CropOverhaul.MODID);

    // one recipe type & serializer per machine
    public static final Map<BrewingMachine, RegistryObject<RecipeType<BrewingRecipe>>> BREWING_TYPES = new EnumMap<>(BrewingMachine.class);
    public static final Map<BrewingMachine, RegistryObject<RecipeSerializer<BrewingRecipe>>> BREWING_SERIALIZERS = new EnumMap<>(BrewingMachine.class);

    static {
        for (BrewingMachine machine : BrewingMachine.values()) {
            ResourceLocation id = new ResourceLocation(CropOverhaul.MODID, machine.id());
            BREWING_TYPES.put(machine, TYPES.register(machine.id(), () -> RecipeType.simple(id)));
            BREWING_SERIALIZERS.put(machine, SERIALIZERS.register(machine.id(), () -> new BrewingRecipe.Serializer(machine)));
        }
    }

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
        TYPES.register(eventBus);
    }
}