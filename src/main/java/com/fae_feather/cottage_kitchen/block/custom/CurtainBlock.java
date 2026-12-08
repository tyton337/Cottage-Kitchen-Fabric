package com.fae_feather.cottage_kitchen.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;


public class CurtainBlock extends HorizontalFacingBlock {
  public static final BooleanProperty OPEN = Properties.OPEN;

  private static final VoxelShape NORTH_SHAPE = Block.createCuboidShape(0, 0, 12.5, 16, 16, 16);
  private static final VoxelShape SOUTH_SHAPE = Block.createCuboidShape(0, 0, 0, 16, 16, 3.5);
  private static final VoxelShape WEST_SHAPE = Block.createCuboidShape(12.5, 0, 0, 16, 16, 16);
  private static final VoxelShape EAST_SHAPE = Block.createCuboidShape(0, 0, 0, 3.5, 16, 16);

  public CurtainBlock(Settings settings) {
    super(settings);
    setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH).with(OPEN, false));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(FACING, OPEN);
  }

  @Override
  public @Nullable BlockState getPlacementState(ItemPlacementContext context) {
    Direction side = context.getSide();
    Direction facing = side.getAxis().isHorizontal() ? side : context.getHorizontalPlayerFacing().getOpposite();
    return this.getDefaultState().with(FACING, facing);
  }

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand,
                            BlockHitResult hit) {
    if (!world.isClient) {
      world.setBlockState(pos, state.cycle(OPEN), Block.NOTIFY_ALL);
      world.playSound(null, pos, SoundEvents.ITEM_ARMOR_EQUIP_LEATHER, SoundCategory.BLOCKS, 1.0f,
          world.getRandom().nextFloat() * 0.1f + 0.9f);
    }
    return ActionResult.success(world.isClient);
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
