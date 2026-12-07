package com.fae_feather.cottage_kitchen.util;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.custom.FridgeBlock;
import net.minecraft.block.Block;
import net.minecraft.block.enums.DoubleBlockHalf;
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


public class FridgeBlockStates {
  private static final TextureKey BODY = TextureKey.of("1");
  private static final TextureKey DOOR = TextureKey.of("3");
  private static final TextureKey BACK = TextureKey.of("4");
  private static final TextureKey SHELF = TextureKey.of("5");
  private static final TextureKey HANDLE = TextureKey.of("6");

  private static final Model BODY_MODEL = template("fridge_body_template", BODY, BACK, SHELF, HANDLE,
      TextureKey.PARTICLE);
  private static final Model DOOR_MODEL = template("fridge_door_template", BODY, DOOR, HANDLE, TextureKey.PARTICLE);
  private static final Model ITEM_MODEL = template("fridge_item_template", BODY, DOOR, BACK, SHELF, HANDLE,
      TextureKey.PARTICLE);

  // The upper half has no geometry of its own; this model only supplies its break particle.
  private static final Model TOP_MODEL = new Model(Optional.empty(), Optional.of("_top"), TextureKey.PARTICLE);

  private static final String[] BODIES = {"quartz", "iron", "charcoal"};

  private static final String[] HANDLES = {"iron", "gold"};

  private static String blockName(String body, String handle) {
    String name = "fridge_" + body;
    return handle.equals("gold") ? name + "_gold_handle" : name;
  }

  public static void register(BlockStateModelGenerator generator) {
    for (String body : BODIES) {
      Identifier bodyTexture = texture("kitchen_fridge_texture_" + body);
      Identifier doorTexture = texture("fridge_texture_door_" + body + "_cats");
      for (String handle : HANDLES) {
        Block block = block(blockName(body, handle));
        Identifier handleTexture = texture("fridge_handle_texture_" + handle);
        Identifier backTexture = texture(handle.equals("gold") ? "fridge_texture_iron_back" : "fridge_texture_quartz_back");

        TextureMap bodyTextures = new TextureMap()
            .put(BODY, bodyTexture)
            .put(BACK, backTexture)
            .put(SHELF, texture("fridge_shelf_texture_white"))
            .put(HANDLE, handleTexture)
            .put(TextureKey.PARTICLE, bodyTexture);
        TextureMap doorTextures = new TextureMap()
            .put(BODY, bodyTexture)
            .put(DOOR, doorTexture)
            .put(HANDLE, handleTexture)
            .put(TextureKey.PARTICLE, bodyTexture);
        TextureMap itemTextures = new TextureMap()
            .put(BODY, bodyTexture)
            .put(DOOR, doorTexture)
            .put(BACK, backTexture)
            .put(SHELF, texture("fridge_shelf_texture_white"))
            .put(HANDLE, handleTexture)
            .put(TextureKey.PARTICLE, bodyTexture);

        Identifier topModel = TOP_MODEL.upload(block, TextureMap.particle(bodyTexture), generator.modelCollector);
        Identifier bodyModel = BODY_MODEL.upload(block, "_body", bodyTextures, generator.modelCollector);
        DOOR_MODEL.upload(block, "_door", doorTextures, generator.modelCollector);
        Identifier itemModel = ITEM_MODEL.upload(block, "_item", itemTextures, generator.modelCollector);

        BlockStateVariantMap.TripleProperty<Direction, Boolean, DoubleBlockHalf> variants =
            BlockStateVariantMap.create(Properties.HORIZONTAL_FACING, Properties.OPEN, FridgeBlock.HALF);
        for (Direction facing : Direction.Type.HORIZONTAL) {
          for (boolean open : new boolean[]{false, true}) {
            variants.register(facing, open, DoubleBlockHalf.LOWER, rotated(bodyModel, facing));
            variants.register(facing, open, DoubleBlockHalf.UPPER,
                BlockStateVariant.create().put(VariantSettings.MODEL, topModel));
          }
        }

        generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block).coordinate(variants));
        generator.registerParentedItemModel(block, itemModel);
      }
    }
  }

  private static Model template(String name, TextureKey... keys) {
    return new Model(Optional.of(new Identifier(CottageKitchen.MOD_ID, "block/" + name)), Optional.empty(), keys);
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
