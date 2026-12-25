package com.dragn0007.dragncrops.blocks.custom.crafting;

import com.dragn0007.dragncrops.blocks.COBlockEntities;
import com.dragn0007.dragncrops.blocks.custom.entity.WineBarrelBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

public class WineBarrelBlock extends BrewingBlock<WineBarrelBlockEntity> {
    private static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 16, 16);

    public WineBarrelBlock(Properties properties) {
        super(properties, SHAPE, COBlockEntities.WINE_BARREL);
    }
}