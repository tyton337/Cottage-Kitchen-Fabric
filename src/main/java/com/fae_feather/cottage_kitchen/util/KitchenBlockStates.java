package com.fae_feather.cottage_kitchen.util;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.custom.SinkBlock;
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

  private static final Model COUNTER = template("kitchen_counter_template", TEX_0, TextureKey.PARTICLE);
  private static final Model COUNTER_BODY = template("kitchen_counter_body_template", TEX_0, TextureKey.PARTICLE);
  private static final Model COUNTER_DRAWER = template("kitchen_counter_drawer_template", TEX_0, TextureKey.PARTICLE);
  private static final Model CORNER_COUNTER = template("kitchen_corner_counter_template", TEX_0, TextureKey.PARTICLE);
  private static final Model CABINET = template("kitchen_cabinet_template", TEX_1, TEX_2, TextureKey.PARTICLE);
  private static final Model CABINET_BODY = template("kitchen_cabinet_body_template", TEX_1, TEX_2,
      TextureKey.PARTICLE);
  private static final Model CORNER_CABINET_BODY = template("kitchen_corner_cabinet_body_template", TEX_1, TEX_2,
      TextureKey.PARTICLE);
  private static final Model CABINET_DOOR_LEFT = template("kitchen_cabinet_door_left_template", TEX_1, TEX_2,
      TextureKey.PARTICLE);
  private static final Model CABINET_DOOR_RIGHT = template("kitchen_cabinet_door_right_template", TEX_1, TEX_2,
      TextureKey.PARTICLE);
  private static final Model CORNER_CABINET = template("kitchen_corner_cabinet_template", TEX_1, TEX_2,
      TextureKey.PARTICLE);
  private static final Model SINK = template("kitchen_sink_template", TEX_1, TEX_2, TextureKey.PARTICLE);
  private static final Identifier STREAM_MODEL = new Identifier(CottageKitchen.MOD_ID, "block" +
      "/kitchen_sink_water_stream");

  public static void register(BlockStateModelGenerator generator) {
    Identifier glass = texture("cabinet_glass_texture");
    Identifier sinkWhite = texture("kitchen_sink_texture_white");

    for (String wood : WOODS) {
      Block sink = block("kitchen_sink_" + wood);
      Identifier counterTex = texture("kitchen_counter_" + wood);
      Identifier cornerCounterTex = texture("kitchen_corner_counter_" + wood);
      Identifier cabinetTex = texture("kitchen_cabinet_" + wood);
      Identifier sinkModel = SINK.upload(sink,
          new TextureMap().put(TEX_1, sinkWhite).put(TEX_2, counterTex).put(TextureKey.PARTICLE, counterTex),
          generator.modelCollector);

      TextureMap cabinetTextures = new TextureMap().put(TEX_1, cabinetTex).put(TEX_2, glass).put(TextureKey.PARTICLE,
          cabinetTex);

      registerCounter(generator, block("kitchen_counter_" + wood),
          new TextureMap().put(TEX_0, counterTex).put(TextureKey.PARTICLE, counterTex));
      registerFacing(generator, block("kitchen_corner_counter_" + wood), CORNER_COUNTER,
          new TextureMap().put(TEX_0, cornerCounterTex).put(TextureKey.PARTICLE, cornerCounterTex));
      registerCabinet(generator, block("kitchen_cabinet_" + wood), cabinetTextures);
      registerCornerCabinet(generator, block("kitchen_corner_cabinet_" + wood), cabinetTextures);

      generator.blockStateCollector.accept(sinkBlockState(sink, sinkModel));
      if (GENERATE_ITEM_MODELS) generator.registerParentedItemModel(sink, sinkModel);
    }
  }

  private static void registerCounter(BlockStateModelGenerator generator, Block block, TextureMap textures) {
    Identifier whole = COUNTER.upload(block, textures, generator.modelCollector);
    Identifier body = COUNTER_BODY.upload(block, "_body", textures, generator.modelCollector);
    COUNTER_DRAWER.upload(block, "_drawer", textures, generator.modelCollector);

    BlockStateVariantMap.DoubleProperty<Direction, Boolean> variants =
        BlockStateVariantMap.create(Properties.HORIZONTAL_FACING, Properties.OPEN);
    for (Direction facing : Direction.Type.HORIZONTAL) {
      variants.register(facing, false, rotated(body, facing));
      variants.register(facing, true, rotated(body, facing));
    }
    generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block).coordinate(variants));
    if (GENERATE_ITEM_MODELS) generator.registerParentedItemModel(block, whole);
  }

  private static void registerCabinet(BlockStateModelGenerator generator, Block block, TextureMap textures) {
    Identifier whole = CABINET.upload(block, textures, generator.modelCollector);
    Identifier body = CABINET_BODY.upload(block, "_body", textures, generator.modelCollector);
    CABINET_DOOR_LEFT.upload(block, "_door_left", textures, generator.modelCollector);
    CABINET_DOOR_RIGHT.upload(block, "_door_right", textures, generator.modelCollector);

    BlockStateVariantMap.DoubleProperty<Direction, Boolean> variants =
        BlockStateVariantMap.create(Properties.HORIZONTAL_FACING, Properties.OPEN);
    for (Direction facing : Direction.Type.HORIZONTAL) {
      variants.register(facing, false, rotated(body, facing));
      variants.register(facing, true, rotated(body, facing));
    }
    generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block).coordinate(variants));
    if (GENERATE_ITEM_MODELS) generator.registerParentedItemModel(block, whole);
  }

  private static void registerCornerCabinet(BlockStateModelGenerator generator, Block block, TextureMap textures) {
    Identifier whole = CORNER_CABINET.upload(block, textures, generator.modelCollector);
    Identifier body = CORNER_CABINET_BODY.upload(block, "_body", textures, generator.modelCollector);

    BlockStateVariantMap.DoubleProperty<Direction, Boolean> variants =
        BlockStateVariantMap.create(Properties.HORIZONTAL_FACING, Properties.OPEN);
    for (Direction facing : Direction.Type.HORIZONTAL) {
      variants.register(facing, false, rotated(body, facing));
      variants.register(facing, true, rotated(body, facing));
    }
    generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block).coordinate(variants));
    if (GENERATE_ITEM_MODELS) generator.registerParentedItemModel(block, whole);
  }

  private static BlockStateVariant rotated(Identifier model, Direction facing) {
    BlockStateVariant variant = BlockStateVariant.create().put(VariantSettings.MODEL, model);
    return switch (facing) {
      case EAST -> variant.put(VariantSettings.Y, VariantSettings.Rotation.R90);
      case SOUTH -> variant.put(VariantSettings.Y, VariantSettings.Rotation.R180);
      case WEST -> variant.put(VariantSettings.Y, VariantSettings.Rotation.R270);
      default -> variant;
    };
  }

  private static void registerFacing(BlockStateModelGenerator generator, Block block, Model template,
                                     TextureMap textures) {
    Identifier model = template.upload(block, textures, generator.modelCollector);
    generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block).coordinate(horizontalFacing(model)));
    if (GENERATE_ITEM_MODELS) generator.registerParentedItemModel(block, model);
  }

  private static BlockStateVariantMap horizontalFacing(Identifier model) {
    return BlockStateVariantMap.create(Properties.HORIZONTAL_FACING)
        .register(Direction.NORTH, BlockStateVariant.create().put(VariantSettings.MODEL, model))
        .register(Direction.EAST, BlockStateVariant.create().put(VariantSettings.MODEL, model).put(VariantSettings.Y,
            VariantSettings.Rotation.R90))
        .register(Direction.SOUTH, BlockStateVariant.create().put(VariantSettings.MODEL, model).put(VariantSettings.Y
            , VariantSettings.Rotation.R180))
        .register(Direction.WEST, BlockStateVariant.create().put(VariantSettings.MODEL, model).put(VariantSettings.Y,
            VariantSettings.Rotation.R270));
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
    return new Model(Optional.of(new Identifier(CottageKitchen.MOD_ID, "block/" + name)), Optional.empty(),
        requiredKeys);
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