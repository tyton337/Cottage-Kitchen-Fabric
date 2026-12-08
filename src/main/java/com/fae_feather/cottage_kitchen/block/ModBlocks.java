package com.fae_feather.cottage_kitchen.block;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.custom.*;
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

  //Sinks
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
  public static final Block KITCHEN_STOVE_IRON = registerBlock("kitchen_stove_iron",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_IRON_AMETHYST = registerBlock("kitchen_stove_iron_amethyst",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_IRON_DIAMOND = registerBlock("kitchen_stove_iron_diamond",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_IRON_EMERALD = registerBlock("kitchen_stove_iron_emerald",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_IRON_LAPIS = registerBlock("kitchen_stove_iron_lapis",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_IRON_REDSTONE = registerBlock("kitchen_stove_iron_redstone",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_CHARCOAL = registerBlock("kitchen_stove_charcoal",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_CHARCOAL_AMETHYST = registerBlock("kitchen_stove_charcoal_amethyst",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_CHARCOAL_DIAMOND = registerBlock("kitchen_stove_charcoal_diamond",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_CHARCOAL_EMERALD = registerBlock("kitchen_stove_charcoal_emerald",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_CHARCOAL_LAPIS = registerBlock("kitchen_stove_charcoal_lapis",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_CHARCOAL_REDSTONE = registerBlock("kitchen_stove_charcoal_redstone",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_QUARTZ = registerBlock("kitchen_stove_quartz",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_QUARTZ_AMETHYST = registerBlock("kitchen_stove_quartz_amethyst",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_QUARTZ_DIAMOND = registerBlock("kitchen_stove_quartz_diamond",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_QUARTZ_EMERALD = registerBlock("kitchen_stove_quartz_emerald",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_QUARTZ_LAPIS = registerBlock("kitchen_stove_quartz_lapis",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));
  public static final Block KITCHEN_STOVE_QUARTZ_REDSTONE = registerBlock("kitchen_stove_quartz_redstone",
      new StoveBlock(FabricBlockSettings.copyOf(Blocks.FURNACE)
          .luminance(state -> state.get(StoveBlock.LIT) ? 13 : 0).nonOpaque()));

  public static final Block[][] KITCHEN_STOVES_BY_BODY = {
      {KITCHEN_STOVE_IRON, KITCHEN_STOVE_IRON_AMETHYST, KITCHEN_STOVE_IRON_DIAMOND, KITCHEN_STOVE_IRON_EMERALD,
          KITCHEN_STOVE_IRON_LAPIS, KITCHEN_STOVE_IRON_REDSTONE},
      {KITCHEN_STOVE_CHARCOAL, KITCHEN_STOVE_CHARCOAL_AMETHYST, KITCHEN_STOVE_CHARCOAL_DIAMOND,
          KITCHEN_STOVE_CHARCOAL_EMERALD, KITCHEN_STOVE_CHARCOAL_LAPIS, KITCHEN_STOVE_CHARCOAL_REDSTONE},
      {KITCHEN_STOVE_QUARTZ, KITCHEN_STOVE_QUARTZ_AMETHYST, KITCHEN_STOVE_QUARTZ_DIAMOND,
          KITCHEN_STOVE_QUARTZ_EMERALD, KITCHEN_STOVE_QUARTZ_LAPIS, KITCHEN_STOVE_QUARTZ_REDSTONE}};
  public static final Block[] KITCHEN_STOVES = java.util.Arrays.stream(KITCHEN_STOVES_BY_BODY)
      .flatMap(java.util.Arrays::stream).toArray(Block[]::new);

  //Fridges
  public static final Block FRIDGE_QUARTZ = registerBlock("fridge_quartz",
      new FridgeBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));
  public static final Block FRIDGE_IRON = registerBlock("fridge_iron",
      new FridgeBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));
  public static final Block FRIDGE_CHARCOAL = registerBlock("fridge_charcoal",
      new FridgeBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));
  public static final Block FRIDGE_QUARTZ_GOLD_HANDLE = registerBlock("fridge_quartz_gold_handle",
      new FridgeBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));
  public static final Block FRIDGE_IRON_GOLD_HANDLE = registerBlock("fridge_iron_gold_handle",
      new FridgeBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));
  public static final Block FRIDGE_CHARCOAL_GOLD_HANDLE = registerBlock("fridge_charcoal_gold_handle",
      new FridgeBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));

  public static final Block[][] FRIDGES_BY_BODY = {
      {FRIDGE_QUARTZ, FRIDGE_QUARTZ_GOLD_HANDLE},
      {FRIDGE_IRON, FRIDGE_IRON_GOLD_HANDLE},
      {FRIDGE_CHARCOAL, FRIDGE_CHARCOAL_GOLD_HANDLE}};
  public static final Block[] FRIDGES = java.util.Arrays.stream(FRIDGES_BY_BODY)
      .flatMap(java.util.Arrays::stream).toArray(Block[]::new);

  //Range Hoods
  public static final Block RANGE_HOOD_QUARTZ = registerBlock("range_hood_quartz",
      new RangeHoodBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));
  public static final Block RANGE_HOOD_IRON = registerBlock("range_hood_iron",
      new RangeHoodBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));
  public static final Block RANGE_HOOD_CHARCOAL = registerBlock("range_hood_charcoal",
      new RangeHoodBlock(FabricBlockSettings.create().nonOpaque().strength(2f).requiresTool().sounds(BlockSoundGroup.METAL)));

  public static final Block[] RANGE_HOODS = {RANGE_HOOD_QUARTZ, RANGE_HOOD_IRON, RANGE_HOOD_CHARCOAL};

  //Curtains
  public static final String[] CURTAIN_PATTERNS = {
      "bee", "lace", "lace_black", "lace_white", "lemon", "lime", "orange", "polka_dot", "strawberry",
      "plaid_crimson", "plaid_cyan", "plaid_gray", "plaid_green", "plaid_light_gray", "plaid_magenta_green",
      "plaid_periwinkle", "plaid_pink", "plaid_warped", "plaid_yellow"
  };
  public static final String[] CURTAIN_RODS = {"gold", "iron", "charcoal"};
  public static final Block[] CURTAINS = java.util.Arrays.stream(CURTAIN_PATTERNS)
      .flatMap(pattern -> java.util.Arrays.stream(CURTAIN_RODS).map(rod -> "curtains_" + pattern + "_" + rod))
      .map(name -> registerBlock(name, new CurtainBlock(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL).nonOpaque())))
      .toArray(Block[]::new);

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