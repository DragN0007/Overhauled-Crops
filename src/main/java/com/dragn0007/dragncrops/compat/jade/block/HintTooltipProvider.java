package com.dragn0007.dragncrops.compat.jade.block;

import com.dragn0007.dragncrops.CropOverhaul;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public class HintTooltipProvider implements IBlockComponentProvider {
    private final ResourceLocation uid;

    public HintTooltipProvider(String name) {
        this.uid = new ResourceLocation(CropOverhaul.MODID, name);
    }

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        tooltip.add(Component.translatable("jade." + uid.getNamespace() + "." + uid.getPath()));
    }

    @Override
    public ResourceLocation getUid() {
        return uid;
    }
}
