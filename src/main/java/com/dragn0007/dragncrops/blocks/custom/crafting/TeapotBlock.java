package com.dragn0007.dragncrops.blocks.custom.crafting;

import com.dragn0007.dragncrops.blocks.COBlockEntities;
import com.dragn0007.dragncrops.blocks.custom.entity.TeapotBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

public class TeapotBlock extends BrewingBlock<TeapotBlockEntity> {
    private static final VoxelShape SHAPE = Block.box(4, 0, 4, 12, 16, 12);

    public TeapotBlock(Properties properties) {
        super(properties, SHAPE, COBlockEntities.TEAPOT);
    }
}