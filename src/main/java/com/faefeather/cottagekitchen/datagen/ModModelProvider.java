package com.faefeather.cottagekitchen.datagen;

import com.faefeather.cottagekitchen.block.ModBlocks;
import com.faefeather.cottagekitchen.item.ModItems;
import com.faefeather.cottagekitchen.util.DecorativeBlockStates;
import com.faefeather.cottagekitchen.util.KitchenBlockStates;
import com.faefeather.cottagekitchen.util.SinkBlockStates;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
  public ModModelProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.OVERGROWN_COBBLESTONE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.OVERGROWN_COBBLESTONE_BLUE_FLOWER);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.OVERGROWN_COBBLESTONE_PINK_FLOWER);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.OVERGROWN_COBBLESTONE_PURPLE_FLOWER);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.OVERGROWN_COBBLESTONE_YELLOW_FLOWER);

    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FLORAL_WALLPAPER_BLACK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FLORAL_WALLPAPER_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FLORAL_WALLPAPER_GRAY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FLORAL_WALLPAPER_GREEN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FLORAL_WALLPAPER_MAGENTA);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FLORAL_WALLPAPER_PURPLE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FLORAL_WALLPAPER_RED);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FLORAL_WALLPAPER_WHITE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FRUITY_WALLPAPER_LEMON);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FRUITY_WALLPAPER_LIME);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FRUITY_WALLPAPER_ORANGE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.FRUITY_WALLPAPER_STRAWBERRY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MUSHROOM_WALLPAPER);

    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_AMETHYST);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_BLACK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_BROWN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_CRIMSON);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_CYAN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_DIAMOND);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_EMERALD);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_GOLD);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_GRAY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_GREEN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_LIGHT_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_LIGHT_GRAY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_LIME);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_MAGENTA);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_NETHER_BRICK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_NETHER_BRICK_RED);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_ORANGE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_PINK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_PURPLE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_RED);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_WARPED);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_WHITE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.LARGE_TILE_YELLOW);

    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_ACACIA_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_BAMBOO_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_BIRCH_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_BLACK_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_BLUE_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_BROWN_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_CHERRY_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_CRIMSON_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_CYAN_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_DARK_OAK_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_GRAY_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_GREEN_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_JUNGLE_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_LIGHT_BLUE_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_LIGHT_GRAY_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_LIME_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_MAGENTA_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_MANGROVE_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_MUSHROOM_STEM_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_OAK_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_ORANGE_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_PINK_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_PURPLE_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_RED_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_SPRUCE_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_WARPED_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_WHITE_BLOCK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PANEL_YELLOW_BLOCK);

    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_BLACK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_BROWN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_CYAN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_GRAY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_GREEN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_LIGHT_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_LIGHT_GRAY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_LIME);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_MAGENTA);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_ORANGE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_PINK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_PURPLE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_RED);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_WHITE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.PLASTER_YELLOW);

    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_AMETHYST);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_AMETHYST_DIAMOND);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_AMETHYST_GOLD);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_BLACK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_BLACK_BROWN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_BLACK_GRAY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_BLACK_RED);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_BLACK_WHITE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_BLUE_LIGHT_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_BROWN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_CRIMSON_NETHER_BRICK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_CYAN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_CYAN_ORANGE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_DIAMOND);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_EMERALD);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_EMERALD_AMETHYST);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_EMERALD_DIAMOND);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_GOLD);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_GOLD_DIAMOND);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_GOLD_EMERALD);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_GRAY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_GREEN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_GREEN_LIME);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_LIGHT_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_LIGHT_GRAY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_LIME);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_LIME_PINK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_MAGENTA);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_NETHER_BRICK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_ORANGE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_ORANGE_BROWN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_PINK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_PINK_MAGENTA);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_PURPLE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_PURPLE_AMETHYST);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_PURPLE_MAGENTA);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_PURPLE_ORANGE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_PURPLE_PINK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_RED);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_RED_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_RED_BROWN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_RED_GREEN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WARPED_NETHER_BRICK_RED);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_BROWN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_CYAN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_GRAY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_GREEN);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_LIGHT_BLUE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_LIGHT_GRAY);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_LIME);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_MAGENTA);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_ORANGE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_PINK);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_PURPLE);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_RED);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_WHITE_YELLOW);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_YELLOW);
    blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.TILE_YELLOW_ORANGE);

    SinkBlockStates.register(blockStateModelGenerator);
    DecorativeBlockStates.register(blockStateModelGenerator);
    KitchenBlockStates.register(blockStateModelGenerator);
  }

  @Override
  public void generateItemModels(ItemModelGenerator itemModelGenerator) {
    itemModelGenerator.register(ModItems.COTTAGE_KITCHEN_MUSIC_DISC, Models.GENERATED);
    itemModelGenerator.register(ModItems.PEACE_MUSIC_DISC, Models.GENERATED);
    itemModelGenerator.register(ModItems.SAUDADE_MUSIC_DISC, Models.GENERATED);
    itemModelGenerator.register(ModItems.SUNDAY_MUSIC_DISC, Models.GENERATED);
    itemModelGenerator.register(ModItems.THE_JOURNEY_BEGINS_MUSIC_DISC, Models.GENERATED);
    itemModelGenerator.register(ModItems.THE_JOURNEY_HOME_MUSIC_DISC, Models.GENERATED);
    itemModelGenerator.register(ModItems.VELLICHOR_MUSIC_DISC, Models.GENERATED);
  }
}
