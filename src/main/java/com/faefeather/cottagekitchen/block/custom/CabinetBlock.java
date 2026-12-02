package com.faefeather.cottagekitchen.block.custom;

import com.faefeather.cottagekitchen.block.entity.CabinetBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.Nullable;

public class CabinetBlock extends FacingStorageBlock {
  private static final VoxelShape NORTH_SHAPE =
      Block.createCuboidShape(0.0, 0.0, 7.0, 16.0, 15.0, 16.0);
  private static final VoxelShape SOUTH_SHAPE =
      Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 15.0, 9.0);
  private static final VoxelShape WEST_SHAPE =
      Block.createCuboidShape(7.0, 0.0, 0.0, 16.0, 15.0, 16.0);
  private static final VoxelShape EAST_SHAPE =
      Block.createCuboidShape(0.0, 0.0, 0.0, 9.0, 15.0, 16.0);

  public CabinetBlock(Settings settings) {
    super(settings);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new CabinetBlockEntity(pos, state);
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
}