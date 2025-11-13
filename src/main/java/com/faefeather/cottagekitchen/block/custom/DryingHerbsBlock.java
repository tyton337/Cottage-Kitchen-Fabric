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

public class DryingHerbsBlock extends HorizontalFacingBlock {
  private VoxelShape shape = Block.createCuboidShape(1.0, 9.0, 0.0, 15.0, 15.0, 1.0);
  public DryingHerbsBlock(Settings settings) {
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
        this.shape = Block.createCuboidShape(1.0, 12.0, 0.0, 15.0, 15.0, 1.0);
        break;
      case WEST:
        this.shape = Block.createCuboidShape(15.0, 12.0, 1.0, 16.0, 15.0, 15.0);
        break;
      case NORTH:
        this.shape = Block.createCuboidShape(1.0, 12.0, 15.0, 15.0, 15.0, 16.0);
        break;
      case EAST:
        this.shape = Block.createCuboidShape(0.0, 12.0, 1.0, 1.0, 15.0, 15.0);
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
