package com.fae_feather.cottage_kitchen;

import com.fae_feather.cottage_kitchen.block.ModBlocks;
import com.fae_feather.cottage_kitchen.block.entity.ModBlockEntities;
import com.fae_feather.cottage_kitchen.item.ModItemGroups;
import com.fae_feather.cottage_kitchen.item.ModItems;
import com.fae_feather.cottage_kitchen.screen.ModScreenHandlers;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CottageKitchen implements ModInitializer {
  public static final String MOD_ID = "cottage_kitchen";
  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

  @Override
  public void onInitialize() {
    ModItems.registerModItems();
    ModItemGroups.registerItemGroups();
    ModBlocks.registerModBlocks();
    ModBlockEntities.registerBlockEntities();
    ModScreenHandlers.registerScreenHandlers();
  }
}