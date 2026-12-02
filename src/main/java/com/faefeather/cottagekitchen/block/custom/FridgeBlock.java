package com.faefeather.cottagekitchen.block.custom;

import com.faefeather.cottagekitchen.block.entity.FridgeBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class FridgeBlock extends FacingStorageBlock {
  private static final VoxelShape SHAPE =
      Block.createCuboidShape(0, 0, 0, 16, 32, 16);

  public FridgeBlock(Settings settings) {
    super(settings);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new FridgeBlockEntity(pos, state);
  }

  @Override
  public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
    return SHAPE;
  }

  @Override
  public @Nullable BlockState getPlacementState(ItemPlacementContext ctx) {
    World world = ctx.getWorld();
    BlockPos above = ctx.getBlockPos().up();
    if (above.getY() >= world.getTopY() || !world.getBlockState(above).canReplace(ctx)) {
      return null;
    }
    return super.getPlacementState(ctx);
  }
}