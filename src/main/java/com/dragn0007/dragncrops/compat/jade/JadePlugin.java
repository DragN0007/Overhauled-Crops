package com.dragn0007.dragncrops.compat.jade;

import com.dragn0007.dragncrops.blocks.custom.crafting.PotBlock;
import com.dragn0007.dragncrops.blocks.custom.crafting.TeapotBlock;
import com.dragn0007.dragncrops.blocks.custom.food.*;
import com.dragn0007.dragncrops.compat.jade.block.*;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class JadePlugin implements IWailaPlugin {

    @Override
    public void registerClient(IWailaClientRegistration registration) {

        // how many items a stacking block holds
        registration.registerBlockComponent(new CountTooltipProvider("apples", AppleBlock.APPLES), AppleBlock.class);
        registration.registerBlockComponent(new CountTooltipProvider("bottles", MeadBottleBlock.BOTTLES), MeadBottleBlock.class);
        registration.registerBlockComponent(new CountTooltipProvider("candies", CandyBlock.CANDIES), CandyBlock.class);
        registration.registerBlockComponent(new CountTooltipProvider("cans", CanBlock.CANS), CanBlock.class);
        registration.registerBlockComponent(new CountTooltipProvider("jars", JamJarBlock.JAM_JARS), JamJarBlock.class);

        // how far along fermenting / drying are
        registration.registerBlockComponent(new FermentTooltipProvider(), FermentingBlock.class);
        registration.registerBlockComponent(new DryTooltipProvider(), DryingBlock.class);

        // usage hints
        registration.registerBlockComponent(new HintTooltipProvider("flail_hint"), GrainBlock.class);
        registration.registerBlockComponent(new HintTooltipProvider("tea_hint"), TeapotBlock.class);
        registration.registerBlockComponent(new HintTooltipProvider("pot_hint"), PotBlock.class);
    }
}
