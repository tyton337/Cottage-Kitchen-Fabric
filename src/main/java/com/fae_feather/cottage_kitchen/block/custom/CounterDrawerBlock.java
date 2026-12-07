package com.fae_feather.cottage_kitchen.block.custom;

import com.fae_feather.cottage_kitchen.block.entity.CounterBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;


public class CounterDrawerBlock extends CounterBlock {
  public CounterDrawerBlock(Settings settings) {
    super(settings);
    setDefaultState(this.getDefaultState().with(Properties.OPEN, false));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    super.appendProperties(builder);
    builder.add(Properties.OPEN);
  }

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand,
                            BlockHitResult hit) {
    if (player.isSneaking() && player.getStackInHand(hand).isEmpty()) {
      if (!world.isClient && world.getBlockEntity(pos) instanceof CounterBlockEntity counter) {
        counter.toggleDrawer();
      }
      return ActionResult.success(world.isClient);
    }
    return super.onUse(state, world, pos, player, hand, hit);
  }

  @Override
  public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
    if (world.getBlockEntity(pos) instanceof CounterBlockEntity counter) {
      counter.tick();
    }
  }
}
