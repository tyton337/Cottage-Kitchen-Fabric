package com.faefeather.cottagekitchen.block.custom;

import com.faefeather.cottagekitchen.block.entity.ModBlockEntities;
import com.faefeather.cottagekitchen.block.entity.StoveBlockEntity;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class StoveBlock extends BlockWithEntity implements BlockEntityProvider {
  public static final DirectionProperty FACING = Properties.HORIZONTAL_FACING;
  public static final BooleanProperty LIT = Properties.LIT;
  public static final EnumProperty<Trim> TRIM = EnumProperty.of("trim", Trim.class);

  public enum Trim implements StringIdentifiable {
    GOLD("gold", Items.GOLD_INGOT),
    AMETHYST("amethyst", Items.AMETHYST_SHARD),
    DIAMOND("diamond", Items.DIAMOND),
    EMERALD("emerald", Items.EMERALD),
    LAPIS("lapis", Items.LAPIS_LAZULI),
    REDSTONE("redstone", Items.REDSTONE);

    private final String name;
    public final Item item;

    Trim(String name, Item item) {
      this.name = name;
      this.item = item;
    }

    @Override
    public String asString() {
      return name;
    }

    public String textureName() {
      return "kitchen_stove_trim_" + name;
    }

    @Nullable
    public static Trim fromItem(Item item) {
      for (Trim trim : values()) {
        if (trim.item == item) return trim;
      }
      return null;
    }
  }

  public StoveBlock(Settings settings) {
    super(settings);
    setDefaultState(this.stateManager.getDefaultState()
        .with(FACING, Direction.NORTH)
        .with(LIT, false)
        .with(TRIM, Trim.GOLD));
  }

  @Override
  public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new StoveBlockEntity(pos, state);
  }

  @Override
  @Nullable
  public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state,
                                                                BlockEntityType<T> type) {
    if (world.isClient) return null;
    return checkType(type, ModBlockEntities.STOVE_BLOCK_ENTITY, StoveBlockEntity::tick);
  }

  @Override
  public BlockRenderType getRenderType(BlockState state) {
    return BlockRenderType.MODEL;
  }

  @Override
  public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
    if (state.getBlock() != newState.getBlock()) {
      BlockEntity blockEntity = world.getBlockEntity(pos);
      if (blockEntity instanceof StoveBlockEntity stove) {
        ItemScatterer.spawn(world, pos, stove);
        if (world instanceof ServerWorld serverWorld) {
          stove.dropExperience(serverWorld, Vec3d.ofCenter(pos));
        }
        world.updateComparators(pos, this);
      }
      super.onStateReplaced(state, world, pos, newState, moved);
    }
  }

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand,
                            BlockHitResult hit) {
    ItemStack held = player.getStackInHand(hand);
    Trim newTrim = Trim.fromItem(held.getItem());
    if (newTrim != null) {
      if (newTrim == state.get(TRIM)) return ActionResult.CONSUME;
      if (!world.isClient) {
        world.setBlockState(pos, state.with(TRIM, newTrim), Block.NOTIFY_LISTENERS);
        world.playSound(null, pos, SoundEvents.BLOCK_SMITHING_TABLE_USE, SoundCategory.BLOCKS, 0.6f, 1.2f);
        if (!player.getAbilities().creativeMode) held.decrement(1);
      }
      return ActionResult.success(world.isClient);
    }

    if (!world.isClient) {
      NamedScreenHandlerFactory screenHandlerFactory = state.createScreenHandlerFactory(world, pos);
      if (screenHandlerFactory != null) {
        player.openHandledScreen(screenHandlerFactory);
      }
    }
    return ActionResult.success(world.isClient);
  }

  @Override
  public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
    if (!state.get(LIT)) return;
    double x = pos.getX() + 0.5;
    double y = pos.getY();
    double z = pos.getZ() + 0.5;
    if (random.nextDouble() < 0.1) {
      world.playSound(x, y, z, SoundEvents.BLOCK_FURNACE_FIRE_CRACKLE, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
    }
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
    builder.add(FACING, LIT, TRIM);
  }
}