package com.faefeather.cottagekitchen.block.custom;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class SinkBlock extends CottageBlock {
  public SinkBlock(Settings settings) {
    super(settings);
  }

  @Override
  public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
    ItemStack heldItem = player.getStackInHand(hand);
    if (heldItem.getItem() == Items.BUCKET) {
      player.setStackInHand(hand, new ItemStack(Items.WATER_BUCKET));
    }
    return ActionResult.SUCCESS;
  }
}
