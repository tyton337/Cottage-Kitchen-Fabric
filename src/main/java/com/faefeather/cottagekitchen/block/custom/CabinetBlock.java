package com.faefeather.cottagekitchen.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.Nullable;

public class CabinetBlock extends HorizontalFacingBlock {
  private VoxelShape shape = Block.createCuboidShape(0.0, 0.0, 7.0, 16.0, 15.0, 16.0);

  public CabinetBlock(Settings settings) {
    super(settings);
    setDefaultState(this.getDefaultState().with(FACING, Direction.NORTH));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(FACING);
  }

  private void setShape(BlockState state) {
    switch (state.get(FACING)) {
      case SOUTH:
        this.shape = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 15.0, 9.0);
        break;
      case WEST:
        this.shape = Block.createCuboidShape(7.0,  0.0, 0.0, 16.0, 15.0, 16.0);
        break;
      case NORTH:
        this.shape = Block.createCuboidShape(0.0, 0.0, 7.0, 16.0, 15.0, 16.0);
        break;
      case EAST:
        this.shape = Block.createCuboidShape(0.0, 0.0, 0.0, 9.0, 15.0, 16.0);
        break;
    }
  }

  @Override
  public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    this.setShape(state);
    return shape;
  }

  @Override
  public @Nullable BlockState getPlacementState(ItemPlacementContext context) {
    return this.getDefaultState().with(FACING, context.getHorizontalPlayerFacing().getOpposite());
  }
}
