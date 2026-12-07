package com.fae_feather.cottage_kitchen.util;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import net.minecraft.block.Block;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.BlockStateVariant;
import net.minecraft.data.client.BlockStateVariantMap;
import net.minecraft.data.client.Model;
import net.minecraft.data.client.TextureKey;
import net.minecraft.data.client.TextureMap;
import net.minecraft.data.client.VariantSettings;
import net.minecraft.data.client.VariantsBlockStateSupplier;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

import java.util.Optional;


public class RangeHoodBlockStates {
  private static final TextureKey BODY = TextureKey.of("0");
  private static final TextureKey GRILL = TextureKey.of("1");
  private static final TextureKey BULB = TextureKey.of("2");

  private static final Model RANGE_HOOD = new Model(
      Optional.of(new Identifier(CottageKitchen.MOD_ID, "block/range_hood_template")), Optional.empty(),
      BODY, GRILL, BULB, TextureKey.PARTICLE);

  private static final String[] BODIES = {"quartz", "iron", "charcoal"};

  public static void register(BlockStateModelGenerator generator) {
    for (String body : BODIES) {
      Block block = block("range_hood_" + body);
      Identifier bodyTexture = texture("range_hood_texture_" + body);

      TextureMap textures = new TextureMap()
          .put(BODY, bodyTexture)
          .put(GRILL, texture("range_hood_texture_grill"))
          .put(BULB, texture("range_hood_texture_bulb"))
          .put(TextureKey.PARTICLE, bodyTexture);
      Identifier model = RANGE_HOOD.upload(block, textures, generator.modelCollector);

      BlockStateVariantMap.SingleProperty<Direction> variants =
          BlockStateVariantMap.create(Properties.HORIZONTAL_FACING);
      for (Direction facing : Direction.Type.HORIZONTAL) {
        variants.register(facing, rotated(model, facing));
      }

      generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block).coordinate(variants));
      generator.registerParentedItemModel(block, model);
    }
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

  private static Block block(String name) {
    Identifier id = new Identifier(CottageKitchen.MOD_ID, name);
    return Registries.BLOCK.getOrEmpty(id)
        .orElseThrow(() -> new IllegalStateException("Block not registered: " + id));
  }

  private static Identifier texture(String name) {
    return new Identifier(CottageKitchen.MOD_ID, "block/" + name);
  }
}
