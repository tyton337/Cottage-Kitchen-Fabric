package com.faefeather.cottagekitchen.util;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.block.custom.SinkBlock;
import net.minecraft.block.Block;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.BlockStateVariant;
import net.minecraft.data.client.BlockStateVariantMap;
import net.minecraft.data.client.Model;
import net.minecraft.data.client.MultipartBlockStateSupplier;
import net.minecraft.data.client.TextureKey;
import net.minecraft.data.client.TextureMap;
import net.minecraft.data.client.VariantSettings;
import net.minecraft.data.client.VariantsBlockStateSupplier;
import net.minecraft.data.client.When;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

import java.util.Optional;


public class KitchenBlockStates {
  private static final boolean GENERATE_ITEM_MODELS = true;

  private static final String[] WOODS = {
      "acacia", "birch", "cherry", "crimson", "dark_oak", "jungle", "mangrove", "oak", "spruce", "warped"
  };

  private static final TextureKey TEX_0 = TextureKey.of("0");
  private static final TextureKey TEX_1 = TextureKey.of("1");
  private static final TextureKey TEX_2 = TextureKey.of("2");

  private static final Model COUNTER = template("kitchen_counter_template",
      TEX_0, TextureKey.PARTICLE);
  private static final Model CORNER_COUNTER = template("kitchen_corner_counter_template",
      TEX_0, TextureKey.PARTICLE);
  private static final Model CABINET = template("kitchen_cabinet_template", TEX_1, TEX_2,
      TextureKey.PARTICLE);
  private static final Model CORNER_CABINET = template("kitchen_corner_cabinet_template",
      TEX_1, TEX_2, TextureKey.PARTICLE);
  private static final Model SINK = template("kitchen_sink_template", TEX_1, TEX_2, TextureKey.PARTICLE);

  private static final Identifier STREAM_MODEL = new Identifier(CottageKitchen.MOD_ID,
      "block/kitchen_sink_water_stream");

  public static void register(BlockStateModelGenerator generator) {
    Identifier glass = texture("cabinet_glass_texture");
    Identifier sinkWhite = texture("kitchen_sink_texture_white");

    for (String wood : WOODS) {
      Identifier counterTex = texture("kitchen_counter_" + wood);
      registerFacing(generator, block("kitchen_counter_" + wood), COUNTER,
          new TextureMap().put(TEX_0, counterTex).put(TextureKey.PARTICLE, counterTex));

      Identifier cornerCounterTex = texture("kitchen_corner_counter_" + wood);
      registerFacing(generator, block("kitchen_corner_counter_" + wood), CORNER_COUNTER,
          new TextureMap().put(TEX_0, cornerCounterTex).put(TextureKey.PARTICLE, cornerCounterTex));

      Identifier cabinetTex = texture("kitchen_cabinet_" + wood);
      TextureMap cabinetTextures = new TextureMap().put(TEX_1, cabinetTex).put(TEX_2, glass)
          .put(TextureKey.PARTICLE, cabinetTex);
      registerFacing(generator, block("kitchen_cabinet_" + wood), CABINET, cabinetTextures);
      registerFacing(generator, block("kitchen_corner_cabinet_" + wood), CORNER_CABINET, cabinetTextures);

      Block sink = block("kitchen_sink_" + wood);
      Identifier sinkModel = SINK.upload(sink,
          new TextureMap().put(TEX_1, sinkWhite).put(TEX_2, counterTex).put(TextureKey.PARTICLE, counterTex),
          generator.modelCollector);
      generator.blockStateCollector.accept(sinkBlockState(sink, sinkModel));
      if (GENERATE_ITEM_MODELS) generator.registerParentedItemModel(sink, sinkModel);
    }
  }

  private static void registerFacing(BlockStateModelGenerator generator,
                                     Block block, Model template, TextureMap textures) {
    Identifier model = template.upload(block, textures, generator.modelCollector);
    generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block).coordinate(horizontalFacing(model)));
    if (GENERATE_ITEM_MODELS) generator.registerParentedItemModel(block, model);
  }

  private static BlockStateVariantMap horizontalFacing(Identifier model) {
    return BlockStateVariantMap.create(Properties.HORIZONTAL_FACING)
        .register(Direction.NORTH, BlockStateVariant.create().put(VariantSettings.MODEL, model))
        .register(Direction.EAST, BlockStateVariant.create().put(VariantSettings.MODEL, model)
            .put(VariantSettings.Y, VariantSettings.Rotation.R90))
        .register(Direction.SOUTH, BlockStateVariant.create().put(VariantSettings.MODEL, model)
            .put(VariantSettings.Y, VariantSettings.Rotation.R180))
        .register(Direction.WEST, BlockStateVariant.create().put(VariantSettings.MODEL, model)
            .put(VariantSettings.Y, VariantSettings.Rotation.R270));
  }

  private static MultipartBlockStateSupplier sinkBlockState(Block sink, Identifier sinkModel) {
    MultipartBlockStateSupplier supplier = MultipartBlockStateSupplier.create(sink);
    for (Direction facing : Direction.Type.HORIZONTAL) {
      VariantSettings.Rotation rotation = switch (facing) {
        case EAST -> VariantSettings.Rotation.R90;
        case SOUTH -> VariantSettings.Rotation.R180;
        case WEST -> VariantSettings.Rotation.R270;
        default -> VariantSettings.Rotation.R0;
      };
      supplier.with(When.create().set(SinkBlock.FACING, facing),
          BlockStateVariant.create().put(VariantSettings.MODEL, sinkModel).put(VariantSettings.Y, rotation));
      supplier.with(When.create().set(SinkBlock.FACING, facing).set(SinkBlock.WATER_STAGE, 1),
          BlockStateVariant.create().put(VariantSettings.MODEL, STREAM_MODEL).put(VariantSettings.Y, rotation));
    }
    return supplier;
  }

  private static Model template(String name, TextureKey... requiredKeys) {
    return new Model(Optional.of(new Identifier(CottageKitchen.MOD_ID, "block/" + name)),
        Optional.empty(), requiredKeys);
  }

  private static Block block(String name) {
    Identifier id = new Identifier(CottageKitchen.MOD_ID, name);
    return Registries.BLOCK.getOrEmpty(id)
        .orElseThrow(() -> new IllegalStateException("Block not registered: " + id));
  }

  private static Identifier texture(String name) {
    return new Identifier(CottageKitchen.MOD_ID, "block/" + name);
  }
}