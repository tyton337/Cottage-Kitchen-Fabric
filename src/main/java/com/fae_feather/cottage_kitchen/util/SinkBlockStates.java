package com.fae_feather.cottage_kitchen.util;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.ModBlocks;
import com.fae_feather.cottage_kitchen.block.custom.SinkBlock;
import net.minecraft.block.Block;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.BlockStateVariant;
import net.minecraft.data.client.MultipartBlockStateSupplier;
import net.minecraft.data.client.VariantSettings;
import net.minecraft.data.client.When;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

public class SinkBlockStates {
  private static final Identifier STREAM_MODEL =
      new Identifier(CottageKitchen.MOD_ID, "block/kitchen_sink_water_stream");

  public static void register(BlockStateModelGenerator generator) {
    registerSink(generator, ModBlocks.KITCHEN_SINK_ACACIA, "acacia");
    registerSink(generator, ModBlocks.KITCHEN_SINK_BIRCH, "birch");
    registerSink(generator, ModBlocks.KITCHEN_SINK_CHERRY, "cherry");
    registerSink(generator, ModBlocks.KITCHEN_SINK_CRIMSON, "crimson");
    registerSink(generator, ModBlocks.KITCHEN_SINK_DARK_OAK, "dark_oak");
    registerSink(generator, ModBlocks.KITCHEN_SINK_JUNGLE, "jungle");
    registerSink(generator, ModBlocks.KITCHEN_SINK_MANGROVE, "mangrove");
    registerSink(generator, ModBlocks.KITCHEN_SINK_OAK, "oak");
    registerSink(generator, ModBlocks.KITCHEN_SINK_SPRUCE, "spruce");
    registerSink(generator, ModBlocks.KITCHEN_SINK_WARPED, "warped");
  }

  private static void registerSink(BlockStateModelGenerator generator, Block block, String wood) {
    Identifier sinkModel = new Identifier(CottageKitchen.MOD_ID, "block/kitchen_sink_" + wood);
    MultipartBlockStateSupplier supplier = MultipartBlockStateSupplier.create(block);

    for (Direction facing : Direction.Type.HORIZONTAL) {
      VariantSettings.Rotation rotation = rotationFor(facing);

      supplier.with(
          When.create().set(SinkBlock.FACING, facing),
          BlockStateVariant.create()
              .put(VariantSettings.MODEL, sinkModel)
              .put(VariantSettings.Y, rotation));

      supplier.with(
          When.create().set(SinkBlock.FACING, facing).set(SinkBlock.WATER_STAGE, 1),
          BlockStateVariant.create()
              .put(VariantSettings.MODEL, STREAM_MODEL)
              .put(VariantSettings.Y, rotation));
    }

    generator.blockStateCollector.accept(supplier);
  }

  private static VariantSettings.Rotation rotationFor(Direction facing) {
    return switch (facing) {
      case EAST -> VariantSettings.Rotation.R90;
      case SOUTH -> VariantSettings.Rotation.R180;
      case WEST -> VariantSettings.Rotation.R270;
      default -> VariantSettings.Rotation.R0;
    };
  }
}
