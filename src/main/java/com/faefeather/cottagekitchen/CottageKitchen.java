package com.faefeather.cottagekitchen;

import com.faefeather.cottagekitchen.block.ModBlocks;
import com.faefeather.cottagekitchen.item.ModItemGroups;
import com.faefeather.cottagekitchen.item.ModItems;
import com.faefeather.cottagekitchen.painting.ModPaintings;
import net.fabricmc.api.ModInitializer;

import net.minecraft.registry.Registries;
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
	}
}