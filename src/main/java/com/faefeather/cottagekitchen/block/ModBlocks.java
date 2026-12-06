package com.faefeather.cottagekitchen.block;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.block.custom.*;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class ModBlocks {
  //Boards
  public static final Block BOARDS_ACACIA = registerBlock("boards_acacia",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_BAMBOO = registerBlock("boards_bamboo",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_BIRCH = registerBlock("boards_birch",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_BLACK = registerBlock("boards_black",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_BLUE = registerBlock("boards_blue",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_BROWN = registerBlock("boards_brown",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_CHERRY = registerBlock("boards_cherry",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_CRIMSON = registerBlock("boards_crimson",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_CYAN = registerBlock("boards_cyan",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_DARK_OAK = registerBlock("boards_dark_oak",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_GRAY = registerBlock("boards_gray",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_GREEN = registerBlock("boards_green",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_JUNGLE = registerBlock("boards_jungle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_LIGHT_BLUE = registerBlock("boards_light_blue",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_LIGHT_GRAY = registerBlock("boards_light_gray",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_LIME = registerBlock("boards_lime",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_MAGENTA = registerBlock("boards_magenta",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_MANGROVE = registerBlock("boards_mangrove",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_MUSHROOM_STEM = registerBlock("boards_mushroom_stem",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_OAK = registerBlock("boards_oak",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_ORANGE = registerBlock("boards_orange",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_PINK = registerBlock("boards_pink",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_PURPLE = registerBlock("boards_purple",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_RED = registerBlock("boards_red",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_SPRUCE = registerBlock("boards_spruce",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_WARPED = registerBlock("boards_warped",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_WHITE = registerBlock("boards_white",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block BOARDS_YELLOW = registerBlock("boards_yellow",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  //Panels
  public static final Block PANEL_ACACIA_BLOCK = registerBlock("panel_acacia_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_ACACIA_END = registerBlock("panel_acacia_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_ACACIA_MIDDLE = registerBlock("panel_acacia_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_BAMBOO_BLOCK = registerBlock("panel_bamboo_block",
      new Block(FabricBlockSettings.copyOf(Blocks.BAMBOO_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_BAMBOO_END = registerBlock("panel_bamboo_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_BAMBOO_MIDDLE = registerBlock("panel_bamboo_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_BIRCH_BLOCK = registerBlock("panel_birch_block",
      new Block(FabricBlockSettings.copyOf(Blocks.BIRCH_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_BIRCH_END = registerBlock("panel_birch_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_BIRCH_MIDDLE = registerBlock("panel_birch_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_BLACK_BLOCK = registerBlock("panel_black_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_BLACK_END = registerBlock("panel_black_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_BLACK_MIDDLE = registerBlock("panel_black_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_BLUE_BLOCK = registerBlock("panel_blue_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_BLUE_END = registerBlock("panel_blue_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_BLUE_MIDDLE = registerBlock("panel_blue_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_BROWN_BLOCK = registerBlock("panel_brown_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_BROWN_END = registerBlock("panel_brown_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_BROWN_MIDDLE = registerBlock("panel_brown_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_CHERRY_BLOCK = registerBlock("panel_cherry_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_CHERRY_END = registerBlock("panel_cherry_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_CHERRY_MIDDLE = registerBlock("panel_cherry_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_CRIMSON_BLOCK = registerBlock("panel_crimson_block",
      new Block(FabricBlockSettings.copyOf(Blocks.CRIMSON_PLANKS).strength(2f).sounds(BlockSoundGroup.NETHER_WOOD)));
  public static final Block PANEL_CRIMSON_END = registerBlock("panel_crimson_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.NETHER_WOOD)));
  public static final Block PANEL_CRIMSON_MIDDLE = registerBlock("panel_crimson_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.NETHER_WOOD)));

  public static final Block PANEL_CYAN_BLOCK = registerBlock("panel_cyan_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_CYAN_END = registerBlock("panel_cyan_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_CYAN_MIDDLE = registerBlock("panel_cyan_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_DARK_OAK_BLOCK = registerBlock("panel_dark_oak_block",
      new Block(FabricBlockSettings.copyOf(Blocks.DARK_OAK_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_DARK_OAK_END = registerBlock("panel_dark_oak_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_DARK_OAK_MIDDLE = registerBlock("panel_dark_oak_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_GRAY_BLOCK = registerBlock("panel_gray_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_GRAY_END = registerBlock("panel_gray_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_GRAY_MIDDLE = registerBlock("panel_gray_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_GREEN_BLOCK = registerBlock("panel_green_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_GREEN_END = registerBlock("panel_green_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_GREEN_MIDDLE = registerBlock("panel_green_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_JUNGLE_BLOCK = registerBlock("panel_jungle_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_JUNGLE_END = registerBlock("panel_jungle_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_JUNGLE_MIDDLE = registerBlock("panel_jungle_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_LIGHT_BLUE_BLOCK = registerBlock("panel_light_blue_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_LIGHT_BLUE_END = registerBlock("panel_light_blue_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_LIGHT_BLUE_MIDDLE = registerBlock("panel_light_blue_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_LIGHT_GRAY_BLOCK = registerBlock("panel_light_gray_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_LIGHT_GRAY_END = registerBlock("panel_light_gray_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_LIGHT_GRAY_MIDDLE = registerBlock("panel_light_gray_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_LIME_BLOCK = registerBlock("panel_lime_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_LIME_END = registerBlock("panel_lime_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_LIME_MIDDLE = registerBlock("panel_lime_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_MAGENTA_BLOCK = registerBlock("panel_magenta_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_MAGENTA_END = registerBlock("panel_magenta_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_MAGENTA_MIDDLE = registerBlock("panel_magenta_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_MANGROVE_BLOCK = registerBlock("panel_mangrove_block",
      new Block(FabricBlockSettings.copyOf(Blocks.MANGROVE_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_MANGROVE_END = registerBlock("panel_mangrove_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_MANGROVE_MIDDLE = registerBlock("panel_mangrove_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_MUSHROOM_STEM_BLOCK = registerBlock("panel_mushroom_stem_block",
      new Block(FabricBlockSettings.copyOf(Blocks.MUSHROOM_STEM).strength(2f).sounds(BlockSoundGroup.STEM)));
  public static final Block PANEL_MUSHROOM_STEM_END = registerBlock("panel_mushroom_stem_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.STEM)));
  public static final Block PANEL_MUSHROOM_STEM_MIDDLE = registerBlock("panel_mushroom_stem_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.STEM)));

  public static final Block PANEL_OAK_BLOCK = registerBlock("panel_oak_block",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_OAK_END = registerBlock("panel_oak_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_OAK_MIDDLE = registerBlock("panel_oak_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_ORANGE_BLOCK = registerBlock("panel_orange_block",
      new Block(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_ORANGE_END = registerBlock("panel_orange_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_ORANGE_MIDDLE = registerBlock("panel_orange_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_PINK_BLOCK = registerBlock("panel_pink_block",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_PINK_END = registerBlock("panel_pink_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_PINK_MIDDLE = registerBlock("panel_pink_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_PURPLE_BLOCK = registerBlock("panel_purple_block",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_PURPLE_END = registerBlock("panel_purple_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_PURPLE_MIDDLE = registerBlock("panel_purple_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_RED_BLOCK = registerBlock("panel_red_block",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_RED_END = registerBlock("panel_red_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_RED_MIDDLE = registerBlock("panel_red_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_SPRUCE_BLOCK = registerBlock("panel_spruce_block",
      new Block(FabricBlockSettings.copyOf(Blocks.SPRUCE_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_SPRUCE_END = registerBlock("panel_spruce_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_SPRUCE_MIDDLE = registerBlock("panel_spruce_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_WARPED_BLOCK = registerBlock("panel_warped_block",
      new Block(FabricBlockSettings.copyOf(Blocks.WARPED_PLANKS).strength(2f).sounds(BlockSoundGroup.NETHER_WOOD)));
  public static final Block PANEL_WARPED_END = registerBlock("panel_warped_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.NETHER_WOOD)));
  public static final Block PANEL_WARPED_MIDDLE = registerBlock("panel_warped_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.NETHER_WOOD)));

  public static final Block PANEL_WHITE_BLOCK = registerBlock("panel_white_block",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_WHITE_END = registerBlock("panel_white_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_WHITE_MIDDLE = registerBlock("panel_white_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  public static final Block PANEL_YELLOW_BLOCK = registerBlock("panel_yellow_block",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_YELLOW_END = registerBlock("panel_yellow_end",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));
  public static final Block PANEL_YELLOW_MIDDLE = registerBlock("panel_yellow_middle",
      new DecorativePillarBlock(FabricBlockSettings.create().strength(2f).sounds(BlockSoundGroup.WOOD)));

  //Plaster
  public static final Block PLASTER_BLACK = registerBlock("plaster_black",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_BLUE = registerBlock("plaster_blue",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_BROWN = registerBlock("plaster_brown",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_CYAN = registerBlock("plaster_cyan",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_GRAY = registerBlock("plaster_gray",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_GREEN = registerBlock("plaster_green",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_LIGHT_BLUE = registerBlock("plaster_light_blue",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_LIGHT_GRAY = registerBlock("plaster_light_gray",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_LIME = registerBlock("plaster_lime",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_MAGENTA = registerBlock("plaster_magenta",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_ORANGE = registerBlock("plaster_orange",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_PINK = registerBlock("plaster_pink",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_PURPLE = registerBlock("plaster_purple",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_RED = registerBlock("plaster_red",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_WHITE = registerBlock("plaster_white",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));
  public static final Block PLASTER_YELLOW = registerBlock("plaster_yellow",
      new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).sounds(BlockSoundGroup.TUFF)));

  //Kitchen Cabinets
  public static final Block KITCHEN_CABINET_ACACIA = registerBlock("kitchen_cabinet_acacia",
      new CabinetBlock(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CABINET_BIRCH = registerBlock("kitchen_cabinet_birch",
      new CabinetBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CABINET_CHERRY = registerBlock("kitchen_cabinet_cherry",
      new CabinetBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CABINET_CRIMSON = registerBlock("kitchen_cabinet_crimson",
      new CabinetBlock(FabricBlockSettings.copyOf(Blocks.CRIMSON_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CABINET_DARK_OAK = registerBlock("kitchen_cabinet_dark_oak",
      new CabinetBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CABINET_JUNGLE = registerBlock("kitchen_cabinet_jungle",
      new CabinetBlock(FabricBlockSettings.copyOf(Blocks.JUNGLE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CABINET_MANGROVE = registerBlock("kitchen_cabinet_mangrove",
      new CabinetBlock(FabricBlockSettings.copyOf(Blocks.MANGROVE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CABINET_OAK = registerBlock("kitchen_cabinet_oak",
      new CabinetBlock(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CABINET_SPRUCE = registerBlock("kitchen_cabinet_spruce",
      new CabinetBlock(FabricBlockSettings.copyOf(Blocks.SPRUCE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CABINET_WARPED = registerBlock("kitchen_cabinet_warped",
      new CabinetBlock(FabricBlockSettings.copyOf(Blocks.WARPED_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));

  //Kitchen Corner Cabinets
  public static final Block KITCHEN_CORNER_CABINET_ACACIA = registerBlock("kitchen_corner_cabinet_acacia",
      new CabinetCornerBlock(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CORNER_CABINET_BIRCH = registerBlock("kitchen_corner_cabinet_birch",
      new CabinetCornerBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CORNER_CABINET_CHERRY = registerBlock("kitchen_corner_cabinet_cherry",
      new CabinetCornerBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CORNER_CABINET_CRIMSON = registerBlock("kitchen_corner_cabinet_crimson",
      new CabinetCornerBlock(FabricBlockSettings.copyOf(Blocks.CRIMSON_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CORNER_CABINET_DARK_OAK = registerBlock("kitchen_corner_cabinet_dark_oak",
      new CabinetCornerBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CORNER_CABINET_JUNGLE = registerBlock("kitchen_corner_cabinet_jungle",
      new CabinetCornerBlock(FabricBlockSettings.copyOf(Blocks.JUNGLE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CORNER_CABINET_MANGROVE = registerBlock("kitchen_corner_cabinet_mangrove",
      new CabinetCornerBlock(FabricBlockSettings.copyOf(Blocks.MANGROVE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CORNER_CABINET_OAK = registerBlock("kitchen_corner_cabinet_oak",
      new CabinetCornerBlock(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CORNER_CABINET_SPRUCE = registerBlock("kitchen_corner_cabinet_spruce",
      new CabinetCornerBlock(FabricBlockSettings.copyOf(Blocks.SPRUCE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_CORNER_CABINET_WARPED = registerBlock("kitchen_corner_cabinet_warped",
      new CabinetCornerBlock(FabricBlockSettings.copyOf(Blocks.WARPED_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));

  //Kitchen Counters
  public static final Block KITCHEN_COUNTER_ACACIA = registerBlock("kitchen_counter_acacia",
      new CounterDrawerBlock(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_BIRCH = registerBlock("kitchen_counter_birch",
      new CounterDrawerBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CHERRY = registerBlock("kitchen_counter_cherry",
      new CounterDrawerBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CRIMSON = registerBlock("kitchen_counter_crimson",
      new CounterDrawerBlock(FabricBlockSettings.copyOf(Blocks.CRIMSON_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_DARK_OAK = registerBlock("kitchen_counter_dark_oak",
      new CounterDrawerBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_JUNGLE = registerBlock("kitchen_counter_jungle",
      new CounterDrawerBlock(FabricBlockSettings.copyOf(Blocks.JUNGLE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_MANGROVE = registerBlock("kitchen_counter_mangrove",
      new CounterDrawerBlock(FabricBlockSettings.copyOf(Blocks.MANGROVE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_OAK = registerBlock("kitchen_counter_oak",
      new CounterDrawerBlock(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_SPRUCE = registerBlock("kitchen_counter_spruce",
      new CounterDrawerBlock(FabricBlockSettings.copyOf(Blocks.SPRUCE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_WARPED = registerBlock("kitchen_counter_warped",
      new CounterDrawerBlock(FabricBlockSettings.copyOf(Blocks.WARPED_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));

  //Kitchen Corner Counters
  public static final Block KITCHEN_COUNTER_CORNER_ACACIA = registerBlock("kitchen_corner_counter_acacia",
      new CounterBlock(FabricBlockSettings.copyOf(Blocks.ACACIA_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CORNER_BIRCH = registerBlock("kitchen_corner_counter_birch",
      new CounterBlock(FabricBlockSettings.copyOf(Blocks.BIRCH_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CORNER_CHERRY = registerBlock("kitchen_corner_counter_cherry",
      new CounterBlock(FabricBlockSettings.copyOf(Blocks.CHERRY_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CORNER_CRIMSON = registerBlock("kitchen_corner_counter_crimson",
      new CounterBlock(FabricBlockSettings.copyOf(Blocks.CRIMSON_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CORNER_DARK_OAK = registerBlock("kitchen_corner_counter_dark_oak",
      new CounterBlock(FabricBlockSettings.copyOf(Blocks.DARK_OAK_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CORNER_JUNGLE = registerBlock("kitchen_corner_counter_jungle",
      new CounterBlock(FabricBlockSettings.copyOf(Blocks.JUNGLE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CORNER_MANGROVE = registerBlock("kitchen_corner_counter_mangrove",
      new CounterBlock(FabricBlockSettings.copyOf(Blocks.MANGROVE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CORNER_OAK = registerBlock("kitchen_corner_counter_oak",
      new CounterBlock(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CORNER_SPRUCE = registerBlock("kitchen_corner_counter_spruce",
      new CounterBlock(FabricBlockSettings.copyOf(Blocks.SPRUCE_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_COUNTER_CORNER_WARPED = registerBlock("kitchen_corner_counter_warped",
      new CounterBlock(FabricBlockSettings.copyOf(Blocks.WARPED_PLANKS).strength(2f).nonOpaque().sounds(BlockSoundGroup.WOOD)));

  public static final Block KITCHEN_SINK_ACACIA = registerBlock("kitchen_sink_acacia",
      new SinkBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_SINK_BIRCH = registerBlock("kitchen_sink_birch",
      new SinkBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_SINK_CHERRY = registerBlock("kitchen_sink_cherry",
      new SinkBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_SINK_CRIMSON = registerBlock("kitchen_sink_crimson",
      new SinkBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_SINK_DARK_OAK = registerBlock("kitchen_sink_dark_oak",
      new SinkBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_SINK_JUNGLE = registerBlock("kitchen_sink_jungle",
      new SinkBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_SINK_MANGROVE = registerBlock("kitchen_sink_mangrove",
      new SinkBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_SINK_OAK = registerBlock("kitchen_sink_oak",
      new SinkBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_SINK_SPRUCE = registerBlock("kitchen_sink_spruce",
      new SinkBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.WOOD)));
  public static final Block KITCHEN_SINK_WARPED = registerBlock("kitchen_sink_warped",
      new SinkBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.WOOD)));

  //Wallpaper
  public static final Block FLORAL_WALLPAPER_BLACK = registerBlock("floral_wallpaper_black",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FLORAL_WALLPAPER_BLUE = registerBlock("floral_wallpaper_blue",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FLORAL_WALLPAPER_GRAY = registerBlock("floral_wallpaper_gray",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FLORAL_WALLPAPER_GREEN = registerBlock("floral_wallpaper_green",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FLORAL_WALLPAPER_PURPLE = registerBlock("floral_wallpaper_purple",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FLORAL_WALLPAPER_MAGENTA = registerBlock("floral_wallpaper_magenta",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FLORAL_WALLPAPER_RED = registerBlock("floral_wallpaper_red",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FLORAL_WALLPAPER_WHITE = registerBlock("floral_wallpaper_white",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FRUITY_WALLPAPER_LEMON = registerBlock("fruity_wallpaper_lemon",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FRUITY_WALLPAPER_LIME = registerBlock("fruity_wallpaper_lime",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FRUITY_WALLPAPER_ORANGE = registerBlock("fruity_wallpaper_orange",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block FRUITY_WALLPAPER_STRAWBERRY = registerBlock("fruity_wallpaper_strawberry",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
  public static final Block MUSHROOM_WALLPAPER = registerBlock("mushroom_wallpaper",
      new Block(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));

  //Cobblestone
  public static final Block OVERGROWN_COBBLESTONE = registerBlock("overgrown_cobblestone",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.STONE)));
  public static final Block OVERGROWN_COBBLESTONE_BLUE_FLOWER = registerBlock("overgrown_cobblestone_blue_flower",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.STONE)));
  public static final Block OVERGROWN_COBBLESTONE_PINK_FLOWER = registerBlock("overgrown_cobblestone_pink_flower",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.STONE)));
  public static final Block OVERGROWN_COBBLESTONE_PURPLE_FLOWER = registerBlock("overgrown_cobblestone_purple_flower",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.STONE)));
  public static final Block OVERGROWN_COBBLESTONE_YELLOW_FLOWER = registerBlock("overgrown_cobblestone_yellow_flower",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.STONE)));

  //Large Tiles
  public static final Block LARGE_TILE_AMETHYST = registerBlock("large_tile_amethyst",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_BLACK = registerBlock("large_tile_black",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_BLUE = registerBlock("large_tile_blue",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_BROWN = registerBlock("large_tile_brown",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_CRIMSON = registerBlock("large_tile_crimson",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_CYAN = registerBlock("large_tile_cyan",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_DIAMOND = registerBlock("large_tile_diamond",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_EMERALD = registerBlock("large_tile_emerald",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_GOLD = registerBlock("large_tile_gold",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_GRAY = registerBlock("large_tile_gray",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_GREEN = registerBlock("large_tile_green",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_LIGHT_BLUE = registerBlock("large_tile_light_blue",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_LIGHT_GRAY = registerBlock("large_tile_light_gray",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_LIME = registerBlock("large_tile_lime",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_MAGENTA = registerBlock("large_tile_magenta",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_NETHER_BRICK = registerBlock("large_tile_nether_brick",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_NETHER_BRICK_RED = registerBlock("large_tile_nether_brick_red",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_ORANGE = registerBlock("large_tile_orange",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_PINK = registerBlock("large_tile_pink",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_PURPLE = registerBlock("large_tile_purple",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_RED = registerBlock("large_tile_red",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_WARPED = registerBlock("large_tile_warped",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_WHITE = registerBlock("large_tile_white",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block LARGE_TILE_YELLOW = registerBlock("large_tile_yellow",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));

  //Small Tiles
  public static final Block TILE_AMETHYST = registerBlock("tile_amethyst",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_AMETHYST_DIAMOND = registerBlock("tile_amethyst_diamond",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_AMETHYST_GOLD = registerBlock("tile_amethyst_gold",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_BLACK = registerBlock("tile_black",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_BLACK_BROWN = registerBlock("tile_black_brown",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_BLACK_GRAY = registerBlock("tile_black_gray",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_BLACK_RED = registerBlock("tile_black_red",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_BLACK_WHITE = registerBlock("tile_black_white",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_BLUE = registerBlock("tile_blue",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_BLUE_LIGHT_BLUE = registerBlock("tile_blue_light_blue",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_BROWN = registerBlock("tile_brown",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_CRIMSON_NETHER_BRICK = registerBlock("tile_crimson_nether_brick",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_CYAN = registerBlock("tile_cyan",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_CYAN_ORANGE = registerBlock("tile_cyan_orange",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_DIAMOND = registerBlock("tile_diamond",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_EMERALD = registerBlock("tile_emerald",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_EMERALD_AMETHYST = registerBlock("tile_emerald_amethyst",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_EMERALD_DIAMOND = registerBlock("tile_emerald_diamond",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_GOLD = registerBlock("tile_gold",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_GOLD_DIAMOND = registerBlock("tile_gold_diamond",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_GOLD_EMERALD = registerBlock("tile_gold_emerald",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_GRAY = registerBlock("tile_gray",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_GREEN = registerBlock("tile_green",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_GREEN_LIME = registerBlock("tile_green_lime",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_LIGHT_BLUE = registerBlock("tile_light_blue",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_LIGHT_GRAY = registerBlock("tile_light_gray",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_LIME = registerBlock("tile_lime",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_LIME_PINK = registerBlock("tile_lime_pink",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_MAGENTA = registerBlock("tile_magenta",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_NETHER_BRICK = registerBlock("tile_nether_brick",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_ORANGE = registerBlock("tile_orange",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_ORANGE_BROWN = registerBlock("tile_orange_brown",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_PINK = registerBlock("tile_pink",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_PINK_MAGENTA = registerBlock("tile_pink_magenta",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_PURPLE = registerBlock("tile_purple",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_PURPLE_AMETHYST = registerBlock("tile_purple_amethyst",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_PURPLE_MAGENTA = registerBlock("tile_purple_magenta",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_PURPLE_ORANGE = registerBlock("tile_purple_orange",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_PURPLE_PINK = registerBlock("tile_purple_pink",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_RED = registerBlock("tile_red",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_RED_BLUE = registerBlock("tile_red_blue",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_RED_BROWN = registerBlock("tile_red_brown",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_RED_GREEN = registerBlock("tile_red_green",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WARPED_NETHER_BRICK_RED = registerBlock("tile_warped_nether_brick_red",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE = registerBlock("tile_white",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_BLUE = registerBlock("tile_white_blue",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_BROWN = registerBlock("tile_white_brown",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_CYAN = registerBlock("tile_white_cyan",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_GRAY = registerBlock("tile_white_gray",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_GREEN = registerBlock("tile_white_green",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_LIGHT_BLUE = registerBlock("tile_white_light_blue",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_LIGHT_GRAY = registerBlock("tile_white_light_gray",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_LIME = registerBlock("tile_white_lime",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_MAGENTA = registerBlock("tile_white_magenta",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_ORANGE = registerBlock("tile_white_orange",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_PINK = registerBlock("tile_white_pink",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_PURPLE = registerBlock("tile_white_purple",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_RED = registerBlock("tile_white_red",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_WHITE_YELLOW = registerBlock("tile_white_yellow",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_YELLOW = registerBlock("tile_yellow",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));
  public static final Block TILE_YELLOW_ORANGE = registerBlock("tile_yellow_orange",
      new Block(FabricBlockSettings.create().requiresTool().strength(2f).sounds(BlockSoundGroup.DEEPSLATE)));

  //Stoves
  public static final Block KITCHEN_STOVE = registerBlock("kitchen_stove",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_CHARCOAL = registerBlock("kitchen_stove_charcoal",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_QUARTZ = registerBlock("kitchen_stove_quartz",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));

  public static final Block[] KITCHEN_STOVES = {KITCHEN_STOVE, KITCHEN_STOVE_CHARCOAL, KITCHEN_STOVE_QUARTZ};

  //Fridges
  public static final Block FRIDGE = registerBlock("fridge",
      new FridgeBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));
  public static final Block FRIDGE_IRON = registerBlock("fridge_iron",
      new FridgeBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));
  public static final Block FRIDGE_CHARCOAL = registerBlock("fridge_charcoal",
      new FridgeBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));


  public static final Block[] FRIDGES = {FRIDGE, FRIDGE_IRON, FRIDGE_CHARCOAL};

  private static Block registerBlock(String name, Block block) {
    registerBlockItem(name, block);
    return Registry.register(Registries.BLOCK, new Identifier(CottageKitchen.MOD_ID, name), block);
  }

  private static Item registerBlockItem(String name, Block block) {
    return Registry.register(Registries.ITEM, new Identifier(CottageKitchen.MOD_ID, name),
        new BlockItem(block, new FabricItemSettings()));
  }

  public static void registerModBlocks() {
    CottageKitchen.LOGGER.info("Registering ModBlocks for " + CottageKitchen.MOD_ID);
  }
}