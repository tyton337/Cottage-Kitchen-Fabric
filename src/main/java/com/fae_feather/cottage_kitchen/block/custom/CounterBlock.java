package com.fae_feather.cottage_kitchen.block.custom;

import com.fae_feather.cottage_kitchen.block.entity.CounterBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

public class CounterBlock extends FacingStorageBlock {
  public CounterBlock(Settings settings) {
    super(settings);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new CounterBlockEntity(pos, state);
  }
}