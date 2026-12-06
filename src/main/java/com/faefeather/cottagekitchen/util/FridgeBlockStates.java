package com.faefeather.cottagekitchen.util;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.block.custom.FridgeBlock;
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

  private static final Identifier EMPTY_MODEL = new Identifier(CottageKitchen.MOD_ID, "block/fridge_empty");

  private static final String[] BODIES = {"quartz", "iron", "charcoal"};

  private static String blockName(String body) {
    return body.equals("quartz") ? "fridge" : "fridge_" + body;
  }

  public static void register(BlockStateModelGenerator generator) {
    for (String body : BODIES) {
      Block block = block(blockName(body));
      Identifier bodyTexture = texture("kitchen_fridge_texture_" + body);
      Identifier doorTexture = texture("fridge_texture_door_" + body + "_cats");
      Identifier[] itemModels = new Identifier[FridgeBlock.Handle.values().length];

      BlockStateVariantMap.QuadrupleProperty<Direction, Boolean, FridgeBlock.Handle, DoubleBlockHalf> variants =
          BlockStateVariantMap.create(Properties.HORIZONTAL_FACING, Properties.OPEN, FridgeBlock.HANDLE,
              FridgeBlock.HALF);

      for (FridgeBlock.Handle handle : FridgeBlock.Handle.values()) {
        Identifier handleTexture = texture(handle.handleTextureName());
        Identifier backTexture = texture(handle.backTextureName());

        TextureMap bodyTextures = new TextureMap()
            .put(BODY, bodyTexture)
            .put(BACK, backTexture)
            .put(SHELF, texture("fridge_shelf_texture_white"))
            .put(HANDLE, handleTexture)
            .put(TextureKey.PARTICLE, texture("fridge_shelf_texture_white"));
        TextureMap doorTextures = new TextureMap()
            .put(BODY, bodyTexture)
            .put(DOOR, doorTexture)
            .put(HANDLE, handleTexture)
            .put(TextureKey.PARTICLE, texture("fridge_shelf_texture_white"));
        TextureMap itemTextures = new TextureMap()
            .put(BODY, bodyTexture)
            .put(DOOR, doorTexture)
            .put(BACK, backTexture)
            .put(SHELF, texture("fridge_shelf_texture_white"))
            .put(HANDLE, handleTexture)
            .put(TextureKey.PARTICLE, texture("fridge_shelf_texture_white"));

        Identifier bodyModel = BODY_MODEL.upload(block, "_body_" + handle.asString(), bodyTextures,
            generator.modelCollector);
        DOOR_MODEL.upload(block, "_door_" + handle.asString(), doorTextures, generator.modelCollector);
        itemModels[handle.ordinal()] = ITEM_MODEL.upload(block, "_item_" + handle.asString(), itemTextures,
            generator.modelCollector);

        for (Direction facing : Direction.Type.HORIZONTAL) {
          for (boolean open : new boolean[]{false, true}) {
            variants.register(facing, open, handle, DoubleBlockHalf.LOWER, rotated(bodyModel, facing));
            variants.register(facing, open, handle, DoubleBlockHalf.UPPER,
                BlockStateVariant.create().put(VariantSettings.MODEL, EMPTY_MODEL));
          }
        }
      }

      generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(block).coordinate(variants));
      VariantItemModels.register(generator, block, "handle", itemModels);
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
