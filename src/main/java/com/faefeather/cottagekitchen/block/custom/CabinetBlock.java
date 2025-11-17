package com.faefeather.cottagekitchen.block.custom;

import com.faefeather.cottagekitchen.block.entity.CabinetBlockEntity;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CabinetBlock extends BlockWithEntity implements BlockEntityProvider {
    private static VoxelShape SHAPE = Block.createCuboidShape(0.0, 0.0, 7.0, 16.0, 15.0, 16.0);
    public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;

    public CabinetBlock(Settings settings) {
      super(settings);
      setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH));
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
      return new CabinetBlockEntity(pos, state);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
      this.setShape(state);
      return SHAPE;
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
      return BlockRenderType.MODEL;
    }

    @Override
    public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
      if (state.getBlock() != newState.getBlock()) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (blockEntity instanceof  CabinetBlockEntity) {
          ItemScatterer.spawn(world, pos, (CabinetBlockEntity)blockEntity);
          world.updateComparators(pos, this);
        }
        super.onStateReplaced(state, world, pos, newState, moved);
      }
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
      if(!world.isClient) {
        NamedScreenHandlerFactory screenHandlerFactory = ((CabinetBlockEntity) world.getBlockEntity(pos));
        if (screenHandlerFactory != null) {
          player.openHandledScreen(screenHandlerFactory);
        }
      }
      return ActionResult.SUCCESS;
    }
    @Override
    @Nullable
    public BlockState getPlacementState(ItemPlacementContext ctx) {
      return this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    public BlockState rotate(BlockState state, BlockRotation rotation) {
      return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, BlockMirror mirror) {
      return state.rotate(mirror.getRotation(state.get(FACING)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
      builder.add(FACING);
    }

  private void setShape(BlockState state) {
    switch (state.get(FACING)) {
      case SOUTH:
        SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 15.0, 9.0);
        break;
      case WEST:
        SHAPE = Block.createCuboidShape(7.0,  0.0, 0.0, 16.0, 15.0, 16.0);
        break;
      case NORTH:
        SHAPE = Block.createCuboidShape(0.0, 0.0, 7.0, 16.0, 15.0, 16.0);
        break;
      case EAST:
        SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 9.0, 15.0, 16.0);
        break;
    }
  }
  }