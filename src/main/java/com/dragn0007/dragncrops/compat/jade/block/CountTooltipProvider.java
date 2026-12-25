package com.dragn0007.dragncrops.compat.jade.block;

import com.dragn0007.dragncrops.CropOverhaul;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public class CountTooltipProvider implements IBlockComponentProvider {
    private final ResourceLocation uid;
    private final IntegerProperty count;

    public CountTooltipProvider(String name, IntegerProperty count) {
        this.uid = new ResourceLocation(CropOverhaul.MODID, name);
        this.count = count;
    }

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        if (accessor.getBlockState().hasProperty(count)) {
            int amount = accessor.getBlockState().getValue(count);
            String key = "jade." + uid.getNamespace() + "." + uid.getPath() + (amount == 1 ? ".one" : ".many");
            tooltip.add(Component.translatable(key, amount));
        }
    }

    @Override
    public ResourceLocation getUid() {
        return uid;
    }
}
