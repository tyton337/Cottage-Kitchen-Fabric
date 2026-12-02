package com.faefeather.cottagekitchen.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.Nullable;


public class DryingHerbsBlock extends HorizontalFacingBlock {
  private static final double HERBS_MIN_Y = 12.0;
  private static final double HERBS_MAX_Y = 15.0;
  private static final VoxelShape NORTH_SHAPE =
      Block.createCuboidShape(1.0, HERBS_MIN_Y, 15.0, 15.0, HERBS_MAX_Y, 16.0);
  private static final VoxelShape SOUTH_SHAPE =
      Block.createCuboidShape(1.0, HERBS_MIN_Y, 0.0, 15.0, HERBS_MAX_Y, 1.0);
  private static final VoxelShape WEST_SHAPE =
      Block.createCuboidShape(15.0, HERBS_MIN_Y, 1.0, 16.0, HERBS_MAX_Y, 15.0);
  private static final VoxelShape EAST_SHAPE =
      Block.createCuboidShape(0.0, HERBS_MIN_Y, 1.0, 1.0, HERBS_MAX_Y, 15.0);

  public DryingHerbsBlock(Settings settings) {
    super(settings);
    setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(FACING);
  }

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return switch (state.get(FACING)) {
      case SOUTH -> SOUTH_SHAPE;
      case WEST -> WEST_SHAPE;
      case EAST -> EAST_SHAPE;
      default -> NORTH_SHAPE;
    };
  }

  @Override
  public @Nullable BlockState getPlacementState(ItemPlacementContext context) {
    Direction side = context.getSide();
    Direction facing = side.getAxis().isHorizontal() ? side : context.getHorizontalPlayerFacing().getOpposite();
    BlockState state = this.getDefaultState().with(FACING, facing);
    return state.canPlaceAt(context.getWorld(), context.getBlockPos()) ? state : null;
  }

  @Override
  public boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
    Direction facing = state.get(FACING);
    BlockPos wall = pos.offset(facing.getOpposite());
    return world.getBlockState(wall).isSideSolidFullSquare(world, wall, facing);
  }

  @Override
  public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState,
                                              WorldAccess world, BlockPos pos, BlockPos neighborPos) {

    if (direction == state.get(FACING).getOpposite() && !state.canPlaceAt(world, pos)) {
      return Blocks.AIR.getDefaultState();
    }
    return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
  }
}