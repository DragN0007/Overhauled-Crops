package com.dragn0007.dragncrops.blocks.custom.crafting;

import com.dragn0007.dragncrops.blocks.COBlockEntities;
import com.dragn0007.dragncrops.blocks.custom.entity.DistillerBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

public class DistillerBlock extends BrewingBlock<DistillerBlockEntity> {
    private static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 16, 16);

    public DistillerBlock(Properties properties) {
        super(properties, SHAPE, COBlockEntities.DISTILLER);
    }
}
