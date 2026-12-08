package com.fae_feather.cottage_kitchen.util;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.ModBlocks;
import com.fae_feather.cottage_kitchen.block.custom.CurtainBlock;
import net.minecraft.block.Block;
import net.minecraft.data.client.*;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

import java.util.Optional;
import java.util.Set;


public class CurtainBlockStates {
  private static final TextureKey CURTAIN = TextureKey.of("0");
  private static final TextureKey ROD = TextureKey.of("1");

  private static final Model CURTAIN_CLOSED = template("curtain_only_closed", CURTAIN, TextureKey.PARTICLE);
  private static final Model CURTAIN_OPEN = template("curtain_only_open", CURTAIN, TextureKey.PARTICLE);
  private static final Model ROD_MODEL = template("curtain_rod_without", ROD, TextureKey.PARTICLE);
  private static final Model CURTAIN_ITEM = template("curtains_back_wall_closed", CURTAIN, ROD, TextureKey.PARTICLE);

  public static void register(BlockStateModelGenerator generator) {
    int rods = ModBlocks.CURTAIN_RODS.length;
    Identifier[] rodModels = new Identifier[rods];
    for (int r = 0; r < rods; r++) {
      String rod = ModBlocks.CURTAIN_RODS[r];
      TextureMap textures = new TextureMap().put(ROD, rodTexture(rod)).put(TextureKey.PARTICLE, rodTexture(rod));
      rodModels[r] = ROD_MODEL.upload(model("curtain_rod_" + rod), textures, generator.modelCollector);
    }

    for (int p = 0; p < ModBlocks.CURTAIN_PATTERNS.length; p++) {
      String pattern = ModBlocks.CURTAIN_PATTERNS[p];
      Identifier fabric = curtainTexture(pattern);
      TextureMap curtainTextures = new TextureMap().put(CURTAIN, fabric).put(TextureKey.PARTICLE, fabric);
      Identifier closed = CURTAIN_CLOSED.upload(model("curtains_" + pattern + "_closed"), curtainTextures,
          generator.modelCollector);
      Identifier open = CURTAIN_OPEN.upload(model("curtains_" + pattern + "_open"), curtainTextures,
          generator.modelCollector);

      for (int r = 0; r < rods; r++) {
        Block block = ModBlocks.CURTAINS[p * rods + r];
        TextureMap itemTextures = new TextureMap().put(CURTAIN, fabric)
            .put(ROD, rodTexture(ModBlocks.CURTAIN_RODS[r])).put(TextureKey.PARTICLE, fabric);
        CURTAIN_ITEM.upload(ModelIds.getItemModelId(block.asItem()), itemTextures, generator.modelCollector);
        generator.blockStateCollector.accept(blockState(block, closed, open, rodModels[r]));
      }
    }
  }

  private static MultipartBlockStateSupplier blockState(Block block, Identifier closed, Identifier open,
                                                        Identifier rod) {
    MultipartBlockStateSupplier supplier = MultipartBlockStateSupplier.create(block);
    for (Direction facing : Direction.Type.HORIZONTAL) {
      supplier.with(When.create().set(CurtainBlock.FACING, facing).set(CurtainBlock.OPEN, false),
          rotated(closed, facing));
      supplier.with(When.create().set(CurtainBlock.FACING, facing).set(CurtainBlock.OPEN, true),
          rotated(open, facing));
    }
    for (Direction facing : Direction.Type.HORIZONTAL) {
      supplier.with(When.create().set(CurtainBlock.FACING, facing), rotated(rod, facing));
    }
    return supplier;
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

  private static final Set<String> NO_TEXTURE_SUFFIX = Set.of("lace", "lace_black", "lace_white", "polka_dot");

  private static Identifier curtainTexture(String pattern) {
    String name = NO_TEXTURE_SUFFIX.contains(pattern) ? "curtains_" + pattern : "curtains_" + pattern + "_texture";
    return new Identifier(CottageKitchen.MOD_ID, "block/" + name);
  }

  private static Identifier rodTexture(String rod) {
    return new Identifier(CottageKitchen.MOD_ID, "block/curtain_rod_" + rod);
  }

  private static Identifier model(String name) {
    return new Identifier(CottageKitchen.MOD_ID, "block/" + name);
  }

  private static Model template(String name, TextureKey... keys) {
    return new Model(Optional.of(new Identifier(CottageKitchen.MOD_ID, "block/" + name)), Optional.empty(), keys);
  }
}
