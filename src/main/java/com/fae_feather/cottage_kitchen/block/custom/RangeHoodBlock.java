package com.fae_feather.cottage_kitchen.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.Nullable;

public class RangeHoodBlock extends HorizontalFacingBlock {
  private static final double[][] NORTH_BOXES = {
      {0, 0, 0, 16, 8, 16},
      {0, 8, 8, 16, 16, 16}
  };

  private static final VoxelShape NORTH_SHAPE = shape(Direction.NORTH);
  private static final VoxelShape EAST_SHAPE = shape(Direction.EAST);
  private static final VoxelShape SOUTH_SHAPE = shape(Direction.SOUTH);
  private static final VoxelShape WEST_SHAPE = shape(Direction.WEST);

  public RangeHoodBlock(Settings settings) {
    super(settings);
    setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(FACING);
  }

  @Override
  public @Nullable BlockState getPlacementState(ItemPlacementContext context) {
    return this.getDefaultState().with(FACING, context.getHorizontalPlayerFacing().getOpposite());
  }

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return switch (state.get(FACING)) {
      case EAST -> EAST_SHAPE;
      case SOUTH -> SOUTH_SHAPE;
      case WEST -> WEST_SHAPE;
      default -> NORTH_SHAPE;
    };
  }

  private static VoxelShape shape(Direction facing) {
    VoxelShape shape = VoxelShapes.empty();
    for (double[] b : NORTH_BOXES) {
      double x1 = b[0], y1 = b[1], z1 = b[2], x2 = b[3], y2 = b[4], z2 = b[5];
      shape = VoxelShapes.union(shape, switch (facing) {
        case EAST -> Block.createCuboidShape(16 - z2, y1, x1, 16 - z1, y2, x2);
        case SOUTH -> Block.createCuboidShape(16 - x2, y1, 16 - z2, 16 - x1, y2, 16 - z1);
        case WEST -> Block.createCuboidShape(z1, y1, 16 - x2, z2, y2, 16 - x1);
        default -> Block.createCuboidShape(x1, y1, z1, x2, y2, z2);
      });
    }
    return shape;
  }
}
