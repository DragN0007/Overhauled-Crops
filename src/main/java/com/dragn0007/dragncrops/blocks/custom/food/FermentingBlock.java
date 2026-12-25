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
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Supplier;

public class FermentingBlock  extends HorizontalDirectionalBlock {
    public static final IntegerProperty FERMENT_TIME = IntegerProperty.create("ferment_time", 0, 201);
    public static final int MAX_FERMENT_TIME = 200;

    public static final VoxelShape MEAD_SHAPE = Shapes.or(
            Block.box(4, 0, 4, 12, 9, 12),
            Block.box(6.5, 9, 6.5, 9.5, 11, 9.5),
            Block.box(6.2, 11, 6.2, 9.8, 12, 9.8));
    public static final VoxelShape PICKLES_SHAPE = Block.box(5, 0, 5, 11, 9.5, 11);

    private final VoxelShape shape;
    private final Supplier<Block> result;

    public FermentingBlock(VoxelShape shape, Supplier<Block> result) {
        super(Properties.of().sound(SoundType.STONE).strength(0.3F).noOcclusion());
        this.shape = shape;
        this.result = result;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(FERMENT_TIME, 0));
    }

    public int getMaxFermentTime() {
        return MAX_FERMENT_TIME;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FERMENT_TIME, FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return Block.canSupportCenter(level, pos.below(), Direction.UP);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shape;
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level,BlockPos pos, RandomSource random) {
        int time = state.getValue(FERMENT_TIME);
        if (time >+ MAX_FERMENT_TIME) {
            level.setBlockAndUpdate(pos, result.get().defaultBlockState().setValue(FACING, state.getValue(FACING)));
        } else {
            level.setBlockAndUpdate(pos, state.setValue(FERMENT_TIME, time + 1));
        }
    }
}
