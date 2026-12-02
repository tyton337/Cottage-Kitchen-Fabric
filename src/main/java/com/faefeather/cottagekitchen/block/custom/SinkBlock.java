package com.faefeather.cottagekitchen.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.potion.PotionUtil;
import net.minecraft.potion.Potions;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class SinkBlock extends HorizontalFacingBlock {

  public static final IntProperty WATER_STAGE = IntProperty.of("water_stage", 0, 5);

  private static final int LAST_STAGE = 5;
  private static final int STREAM_TICKS = 20;
  private static final int DRIP_INTERVAL = 5;
  private static final double SPOUT_Y = 19.2 / 16.0;
  private static final double SPOUT_BACK_OFFSET = (8.36 - 8.0) / 16.0;

  public SinkBlock(Settings settings) {
    super(settings);
    setDefaultState(this.stateManager.getDefaultState()
        .with(FACING, Direction.NORTH)
        .with(WATER_STAGE, 0));
  }

  @Override
  protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
    builder.add(FACING, WATER_STAGE);
  }

  @Override
  public @Nullable BlockState getPlacementState(ItemPlacementContext context) {
    return this.getDefaultState().with(FACING, context.getHorizontalPlayerFacing().getOpposite());
  }

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
    ItemStack heldItem = player.getStackInHand(hand);
    if (!heldItem.isOf(Items.BUCKET) && !heldItem.isOf(Items.GLASS_BOTTLE)) {
      return ActionResult.PASS;
    }

    if (!world.isClient) {
      if (heldItem.isOf(Items.BUCKET)) {
        player.setStackInHand(hand, ItemUsage.exchangeStack(heldItem, player, new ItemStack(Items.WATER_BUCKET)));
        world.playSound(null, pos, SoundEvents.ITEM_BUCKET_FILL, SoundCategory.BLOCKS, 1.0f, 1.0f);
      } else {
        ItemStack waterBottle = PotionUtil.setPotion(new ItemStack(Items.POTION), Potions.WATER);
        player.setStackInHand(hand, ItemUsage.exchangeStack(heldItem, player, waterBottle));
        world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.BLOCKS, 1.0f, 1.0f);
      }


      if (state.get(WATER_STAGE) == 0) {
        world.setBlockState(pos, state.with(WATER_STAGE, 1), Block.NOTIFY_LISTENERS);
        world.scheduleBlockTick(pos, this, STREAM_TICKS);
      }
    }
    return ActionResult.success(world.isClient);
  }

  @Override
  public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
    int stage = state.get(WATER_STAGE);
    if (stage == 0) return;

    if (stage >= LAST_STAGE) {
      world.setBlockState(pos, state.with(WATER_STAGE, 0), Block.NOTIFY_LISTENERS);
      return;
    }

    world.setBlockState(pos, state.with(WATER_STAGE, stage + 1), Block.NOTIFY_LISTENERS);
    spawnDrip(world, state, pos);
    world.scheduleBlockTick(pos, this, DRIP_INTERVAL);
  }

  private void spawnDrip(ServerWorld world, BlockState state, BlockPos pos) {
    Direction back = state.get(FACING).getOpposite();
    double x = pos.getX() + 0.5 + back.getOffsetX() * SPOUT_BACK_OFFSET;
    double y = pos.getY() + SPOUT_Y;
    double z = pos.getZ() + 0.5 + back.getOffsetZ() * SPOUT_BACK_OFFSET;

    world.spawnParticles(ParticleTypes.FALLING_WATER, x, y, z, 1, 0.0, 0.0, 0.0, 0.0);
    world.playSound(null, x, y, z, SoundEvents.BLOCK_POINTED_DRIPSTONE_DRIP_WATER,
        SoundCategory.BLOCKS, 0.5f, 1.0f);
  }
}