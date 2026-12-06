package com.faefeather.cottagekitchen;

import com.faefeather.cottagekitchen.block.ModBlocks;
import com.faefeather.cottagekitchen.block.entity.ModBlockEntities;
import com.faefeather.cottagekitchen.item.ModItemGroups;
import com.faefeather.cottagekitchen.item.ModItems;
import com.faefeather.cottagekitchen.painting.ModPaintings;
import com.faefeather.cottagekitchen.recipe.ModRecipes;
import com.faefeather.cottagekitchen.screen.ModScreenHandlers;
import com.faefeather.cottagekitchen.sound.ModSounds;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CottageKitchen implements ModInitializer {
  public static final String MOD_ID = "cottagekitchen";
  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

  @Override
  public void onInitialize() {
    ModItemGroups.registerItemGroups();
    ModItems.registerModItems();
    ModBlocks.registerModBlocks();
    ModPaintings.registerPaintings();
    ModSounds.registerSounds();
    ModBlockEntities.registerBlockEntities();
    ModRecipes.registerRecipes();
    ModScreenHandlers.registerScreenHandlers();
  }
}