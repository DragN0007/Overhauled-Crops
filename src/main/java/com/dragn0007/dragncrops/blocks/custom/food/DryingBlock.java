package com.dragn0007.dragncrops.blocks.custom.food;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Supplier;

public class DryingBlock extends HorizontalDirectionalBlock {
    public static final IntegerProperty DRY_TIME = IntegerProperty.create("ferment_time", 0, 101);
    // kept ferment_time label so blocks already placed in worlds keep their progress when mod is updated
    public static final int MAX_DRY_TIME = 100;

    private static final VoxelShape NORTH = Block.box(3, 0, 14, 13, 14, 16);
    private static final VoxelShape EAST = Block.box(0, 0, 3, 2, 14, 13);
    private static final VoxelShape SOUTH = Block.box(3, 0, 0, 13, 14, 2);
    private static final VoxelShape WEST = Block.box(14, 0, 3, 16, 14, 13);

    private final Supplier<Block> result;

    public DryingBlock(Supplier<Block> result) {
        super(Properties.of().sound(SoundType.FUNGUS).strength(0.2F).pushReaction(PushReaction.DESTROY)
                .noOcclusion().noCollission().randomTicks());
        this.result = result;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(DRY_TIME, 0));
    }

    public int getMaxDryTime() {
        return MAX_DRY_TIME;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(DRY_TIME, FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        if (face == Direction.UP || face == Direction.DOWN) {
            return null;
        }
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction facing = state.getValue(FACING);
        BlockPos wallPos = pos.relative(facing.getOpposite());
        return level.getBlockState(wallPos).isFaceSturdy(level, wallPos, facing);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(FACING)) {
            case EAST -> EAST;
            case SOUTH -> SOUTH;
            case WEST -> WEST;
            default -> NORTH;
        };
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int time = state.getValue(DRY_TIME);
        if (time >= MAX_DRY_TIME) {
            level.setBlockAndUpdate(pos, result.get().defaultBlockState().setValue(FACING, state.getValue(FACING)));
        } else {
            level.setBlockAndUpdate(pos, state.setValue(DRY_TIME, time + 1));
        }
    }
}
