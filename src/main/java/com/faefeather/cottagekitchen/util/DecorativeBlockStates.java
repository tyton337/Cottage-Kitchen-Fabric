package com.faefeather.cottagekitchen.util;

import com.faefeather.cottagekitchen.CottageKitchen;
import net.minecraft.block.Block;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.BlockStateVariant;
import net.minecraft.data.client.BlockStateVariantMap;
import net.minecraft.data.client.Models;
import net.minecraft.data.client.TextureMap;
import net.minecraft.data.client.VariantSettings;
import net.minecraft.data.client.VariantsBlockStateSupplier;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

import static net.minecraft.data.client.VariantSettings.Rotation.R0;
import static net.minecraft.data.client.VariantSettings.Rotation.R180;
import static net.minecraft.data.client.VariantSettings.Rotation.R270;
import static net.minecraft.data.client.VariantSettings.Rotation.R90;


public class DecorativeBlockStates {
  private static final String[] MATERIALS = {
      "acacia", "bamboo", "birch", "cherry", "crimson", "dark_oak",
      "jungle", "mangrove", "mushroom_stem", "oak", "spruce", "warped",
      "black", "blue", "brown", "cyan", "gray", "green", "light_blue",
      "light_gray", "lime", "magenta", "orange", "pink", "purple", "red", "white", "yellow"
  };

  public static void register(BlockStateModelGenerator generator) {
    for (String material : MATERIALS) {
      Block boards = block("boards_" + material);
      Identifier boardsModel = Models.CUBE_ALL.upload(boards, TextureMap.all(texture("boards_" + material)),
          generator.modelCollector);
      generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(boards).coordinate(boardsVariants(boardsModel)));
      generator.registerParentedItemModel(boards, boardsModel);

      Block end = block("panel_" + material + "_end");
      Identifier endModel = Models.CUBE_COLUMN.upload(end,
          TextureMap.sideEnd(texture("panel_" + material + "_side"), texture("panel_" + material + "_end")),
          generator.modelCollector);
      generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(end).coordinate(panelVariants(endModel)));
      generator.registerParentedItemModel(end, endModel);

      Block middle = block("panel_" + material + "_middle");
      Identifier middleModel = Models.CUBE_ALL.upload(middle,
          TextureMap.all(texture("panel_" + material + "_middle")), generator.modelCollector);
      generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(middle).coordinate(panelVariants(middleModel)));
      generator.registerParentedItemModel(middle, middleModel);
    }
  }

  private static BlockStateVariantMap boardsVariants(Identifier model) {
    return BlockStateVariantMap.create(Properties.FACING)
        .register(Direction.NORTH, variant(model, R90, R0))
        .register(Direction.SOUTH, variant(model, R90, R0))
        .register(Direction.EAST, variant(model, R90, R90))
        .register(Direction.WEST, variant(model, R90, R90))
        .register(Direction.UP, variant(model, R0, R0))
        .register(Direction.DOWN, variant(model, R0, R180));
  }

  private static BlockStateVariantMap panelVariants(Identifier model) {
    return BlockStateVariantMap.create(Properties.FACING)
        .register(Direction.NORTH, variant(model, R90, R180))
        .register(Direction.SOUTH, variant(model, R90, R0))
        .register(Direction.EAST, variant(model, R90, R270))
        .register(Direction.WEST, variant(model, R90, R90))
        .register(Direction.UP, variant(model, R0, R0))
        .register(Direction.DOWN, variant(model, R180, R0));
  }

  private static BlockStateVariant variant(Identifier model, VariantSettings.Rotation x, VariantSettings.Rotation y) {
    BlockStateVariant variant = BlockStateVariant.create().put(VariantSettings.MODEL, model);
    if (x != R0) variant.put(VariantSettings.X, x);
    if (y != R0) variant.put(VariantSettings.Y, y);
    return variant;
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