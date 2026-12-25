package com.dragn0007.dragncrops.blocks.custom.crafting;

import com.dragn0007.dragncrops.blocks.COBlockEntities;
import com.dragn0007.dragncrops.blocks.custom.entity.PotBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PotBlock extends BrewingBlock<PotBlockEntity> {
    private static final VoxelShape SHAPE = Block.box(3, 0, 3, 13, 8, 13);

    public PotBlock(Properties properties) {
        super(properties, SHAPE, COBlockEntities.POT);
    }
}