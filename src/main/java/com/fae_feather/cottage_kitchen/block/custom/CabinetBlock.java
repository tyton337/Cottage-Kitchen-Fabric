package com.fae_feather.cottage_kitchen.block.custom;

import com.fae_feather.cottage_kitchen.block.entity.CabinetBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CabinetBlock extends FacingStorageBlock {
  private static final VoxelShape NORTH_SHAPE = Block.createCuboidShape(0.0, 1.0, 7.0, 16.0, 16.0, 16.0);
  private static final VoxelShape SOUTH_SHAPE = Block.createCuboidShape(0.0, 1.0, 0.0, 16.0, 16.0, 9.0);
  private static final VoxelShape WEST_SHAPE = Block.createCuboidShape(7.0, 1.0, 0.0, 16.0, 16.0, 16.0);
  private static final VoxelShape EAST_SHAPE = Block.createCuboidShape(0.0, 1.0, 0.0, 9.0, 16.0, 16.0);

  public CabinetBlock(Settings settings) {
    super(settings);
    setDefaultState(this.getDefaultState().with(Properties.OPEN, false));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    super.appendProperties(builder);
    builder.add(Properties.OPEN);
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

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand,
                            BlockHitResult hit) {
    if (player.isSneaking() && player.getStackInHand(hand).isEmpty()) {
      if (!world.isClient && world.getBlockEntity(pos) instanceof CabinetBlockEntity cabinet) {
        cabinet.toggleDoors();
      }
      return ActionResult.success(world.isClient);
    }
    return super.onUse(state, world, pos, player, hand, hit);
  }

  @Override
  public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
    if (world.getBlockEntity(pos) instanceof CabinetBlockEntity cabinet) {
      cabinet.flushSync();
      cabinet.tick();
    }
  }
}