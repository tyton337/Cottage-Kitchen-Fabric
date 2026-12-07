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


public class StoveBlockStates {
  private static final TextureKey LOG = TextureKey.of("4");
  private static final TextureKey TOP = TextureKey.of("5");
  private static final TextureKey GLASS = TextureKey.of("6");
  private static final TextureKey BODY = TextureKey.of("7");
  private static final TextureKey TRIM = TextureKey.of("8");
  private static final TextureKey SOOT = TextureKey.of("9");

  private static final Model STOVE = new Model(
      Optional.of(new Identifier(CottageKitchen.MOD_ID, "block/kitchen_stove_template")), Optional.empty(),
      LOG, TOP, GLASS, BODY, TRIM, SOOT, TextureKey.PARTICLE);

  private static final String[] BODIES = {"iron", "charcoal", "quartz"};
  private static final String[] TRIMS = {"gold", "amethyst", "diamond", "emerald", "lapis", "redstone"};

  private static String blockName(String body, String trim) {
    String name = "kitchen_stove_" + body;
    return trim.equals("gold") ? name : name + "_" + trim;
  }

  private static String bodyTextureName(String body) {
    return "kitchen_stove_texture_" + body;
  }

  public static void register(BlockStateModelGenerator generator) {
    for (String body : BODIES) {
      Identifier bodyTexture = texture(bodyTextureName(body));
      for (String trim : TRIMS) {
        Block block = block(blockName(body, trim));

        TextureMap textures = new TextureMap()
            .put(LOG, texture("kitchen_stove_log"))
            .put(TOP, texture("stove_top_texture"))
            .put(GLASS, texture("kitchen_stove_glass_texture"))
            .put(BODY, bodyTexture)
            .put(TRIM, texture("kitchen_stove_trim_" + trim))
            .put(SOOT, texture("kitchen_stove_soot"))
            .put(TextureKey.PARTICLE, bodyTexture);
        Identifier model = STOVE.upload(block, textures, generator.modelCollector);

        BlockStateVariantMap.DoubleProperty<Direction, Boolean> variants =
            BlockStateVariantMap.create(Properties.HORIZONTAL_FACING, Properties.LIT);
        for (Direction facing : Direction.Type.HORIZONTAL) {
          variants.register(facing, false, rotated(model, facing));
          variants.register(facing, true, rotated(model, facing));
        }

        generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block).coordinate(variants));
        generator.registerParentedItemModel(block, model);
      }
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
