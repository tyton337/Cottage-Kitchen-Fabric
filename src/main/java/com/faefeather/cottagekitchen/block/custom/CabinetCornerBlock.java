package com.faefeather.cottagekitchen.block.custom;

import com.faefeather.cottagekitchen.block.entity.CabinetBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

public class CabinetCornerBlock extends FacingStorageBlock {
  public CabinetCornerBlock(Settings settings) {
    super(settings);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new CabinetBlockEntity(pos, state);
  }
}