package com.faefeather.cottagekitchen.block.custom;

import com.faefeather.cottagekitchen.block.entity.FridgeBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

public class FridgeBlock extends FacingStorageBlock {
  public static final EnumProperty<Handle> HANDLE = EnumProperty.of("handle", Handle.class);
  public static final EnumProperty<DoubleBlockHalf> HALF = Properties.DOUBLE_BLOCK_HALF;
  private static final VoxelShape SHAPE = Block.createCuboidShape(0.01, 0, 0.01, 15.99, 16, 15.99);

  public FridgeBlock(Settings settings) {
    super(settings);
    setDefaultState(this.getDefaultState()
        .with(Properties.OPEN, false)
        .with(HANDLE, Handle.IRON)
        .with(HALF, DoubleBlockHalf.LOWER));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    super.appendProperties(builder);
    builder.add(Properties.OPEN, HANDLE, HALF);
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return state.get(HALF) == DoubleBlockHalf.LOWER ? new FridgeBlockEntity(pos, state) : null;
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

  @Override
  public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
    world.setBlockState(pos.up(), state.with(HALF, DoubleBlockHalf.UPPER), Block.NOTIFY_ALL);
  }

  @Override
  public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState,
                                              WorldAccess world, BlockPos pos, BlockPos neighborPos) {
    DoubleBlockHalf half = state.get(HALF);
    boolean towardsOtherHalf =
        direction.getAxis() == Direction.Axis.Y && (half == DoubleBlockHalf.LOWER) == (direction == Direction.UP);
    if (towardsOtherHalf) {
      boolean otherHalfPresent = neighborState.isOf(this) && neighborState.get(HALF) != half;
      return otherHalfPresent ? state : Blocks.AIR.getDefaultState();
    }
    return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
  }

  @Override
  public void onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
    if (!world.isClient && player.isCreative() && state.get(HALF) == DoubleBlockHalf.UPPER) {
      BlockPos lowerPos = pos.down();
      BlockState lower = world.getBlockState(lowerPos);
      if (lower.isOf(this) && lower.get(HALF) == DoubleBlockHalf.LOWER) {
        world.setBlockState(lowerPos, Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL | Block.SKIP_DROPS);
      }
    }
    super.onBreak(world, pos, state, player);
  }

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand,
                            BlockHitResult hit) {
    if (state.get(HALF) == DoubleBlockHalf.UPPER) {
      BlockPos lowerPos = pos.down();
      BlockState lower = world.getBlockState(lowerPos);
      if (!lower.isOf(this)) return ActionResult.PASS;
      return onUse(lower, world, lowerPos, player, hand, hit);
    }

    if (player.isSneaking() && player.getStackInHand(hand).isEmpty()) {
      if (!world.isClient && world.getBlockEntity(pos) instanceof FridgeBlockEntity fridge) {
        fridge.toggleDoor();
      }
      return ActionResult.success(world.isClient);
    }

    ItemStack held = player.getStackInHand(hand);
    Handle newHandle = Handle.fromItem(held.getItem());
    if (newHandle != null) {
      if (newHandle == state.get(HANDLE)) return ActionResult.CONSUME;
      if (!world.isClient) {
        world.setBlockState(pos, state.with(HANDLE, newHandle), Block.NOTIFY_ALL);
        BlockState upper = world.getBlockState(pos.up());
        if (upper.isOf(this)) world.setBlockState(pos.up(), upper.with(HANDLE, newHandle), Block.NOTIFY_ALL);
        world.playSound(null, pos, SoundEvents.BLOCK_SMITHING_TABLE_USE, SoundCategory.BLOCKS, 0.6f, 1.2f);
        if (!player.getAbilities().creativeMode) held.decrement(1);
      }
      return ActionResult.success(world.isClient);
    }

    return super.onUse(state, world, pos, player, hand, hit);
  }

  @Override
  public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
    if (world.getBlockEntity(pos) instanceof FridgeBlockEntity fridge) {
      fridge.tick();
    }
  }

  public enum Handle implements StringIdentifiable {
    IRON("iron", "quartz", Items.IRON_INGOT),
    GOLD("gold", "iron", Items.GOLD_INGOT);

    private final String name;
    private final String back;
    public final Item item;

    Handle(String name, String back, Item item) {
      this.name = name;
      this.back = back;
      this.item = item;
    }

    @Override
    public String asString() {
      return name;
    }

    public String handleTextureName() {
      return "fridge_handle_texture_" + name;
    }

    public String backTextureName() {
      return "fridge_texture_" + back + "_back";
    }

    @Nullable
    public static Handle fromItem(Item item) {
      for (Handle handle : values()) {
        if (handle.item == item) return handle;
      }
      return null;
    }
  }
}
