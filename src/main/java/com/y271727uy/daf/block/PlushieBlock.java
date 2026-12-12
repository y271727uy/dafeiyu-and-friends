package com.y271727uy.daf.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PlushieBlock extends HorizontalDirectionalBlock
{
    private static final double[][] BOXES = {
            {5.0, 1.0, 6.0, 11.0, 7.0, 10.0},
            {4.0, 7.0, 4.0, 12.0, 15.0, 12.0},
            {4.0, 1.0, 4.0, 6.0, 7.0, 10.0},
            {10.0, 1.0, 4.0, 12.0, 7.0, 10.0},
            {6.0, 0.0, 5.0, 8.0, 3.0, 7.0},
            {8.0, 0.0, 5.0, 10.0, 3.0, 7.0}
    };

    private static final VoxelShape SHAPE_NORTH = buildShape(0);
    private static final VoxelShape SHAPE_EAST = buildShape(1);
    private static final VoxelShape SHAPE_SOUTH = buildShape(2);
    private static final VoxelShape SHAPE_WEST = buildShape(3);

    public PlushieBlock(Properties properties)
    {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context)
    {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        builder.add(FACING);
    }

    @SuppressWarnings("deprecation")
    @Override
    public BlockState rotate(BlockState state, Rotation rotation)
    {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @SuppressWarnings("deprecation")
    @Override
    public BlockState mirror(BlockState state, Mirror mirror)
    {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @SuppressWarnings("deprecation")
    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return switch (state.getValue(FACING))
        {
            case EAST -> SHAPE_EAST;
            case SOUTH -> SHAPE_SOUTH;
            case WEST -> SHAPE_WEST;
            default -> SHAPE_NORTH;
        };
    }

    @Override
    public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos)
    {
        return true;
    }

    private static VoxelShape buildShape(int turns)
    {
        VoxelShape shape = Shapes.empty();
        for (double[] b : BOXES)
        {
            double x1 = b[0], z1 = b[2], x2 = b[3], z2 = b[5];
            double nx1 = x1, nz1 = z1, nx2 = x2, nz2 = z2;
            switch (turns)
            {
                case 1 -> { nx1 = 16 - z2; nx2 = 16 - z1; nz1 = x1; nz2 = x2; }
                case 2 -> { nx1 = 16 - x2; nx2 = 16 - x1; nz1 = 16 - z2; nz2 = 16 - z1; }
                case 3 -> { nx1 = z1; nx2 = z2; nz1 = 16 - x2; nz2 = 16 - x1; }
            }
            shape = Shapes.or(shape, Block.box(nx1, b[1], nz1, nx2, b[4], nz2));
        }
        return shape;
    }
}
