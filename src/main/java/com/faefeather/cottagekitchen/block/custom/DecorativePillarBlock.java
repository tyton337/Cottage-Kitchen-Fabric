package com.faefeather.cottagekitchen.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.Nullable;

public class DecorativePillarBlock extends Block {
  public static final DirectionProperty FACING = Properties.FACING;

  public DecorativePillarBlock(Settings settings) {
    super(settings);
    setDefaultState(this.getDefaultState().with(FACING, Direction.NORTH));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(FACING);
  }

  @Override
  public @Nullable BlockState getPlacementState(ItemPlacementContext context) {
    return this.getDefaultState().with(FACING, context.getSide());
  }
}
