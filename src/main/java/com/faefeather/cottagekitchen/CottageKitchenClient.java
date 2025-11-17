package com.faefeather.cottagekitchen;

import com.faefeather.cottagekitchen.block.ModBlocks;
import com.faefeather.cottagekitchen.screen.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;

public class CottageKitchenClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CABINET_ACACIA, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CABINET_BIRCH, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CABINET_CHERRY, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CABINET_CRIMSON, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CABINET_DARK_OAK, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CABINET_JUNGLE, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CABINET_MANGROVE, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CABINET_OAK, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CABINET_SPRUCE, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CABINET_WARPED, RenderLayer.getTranslucent());

		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CORNER_CABINET_ACACIA, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CORNER_CABINET_BIRCH, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CORNER_CABINET_CHERRY, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CORNER_CABINET_CRIMSON, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CORNER_CABINET_DARK_OAK, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CORNER_CABINET_JUNGLE, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CORNER_CABINET_MANGROVE, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CORNER_CABINET_OAK, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CORNER_CABINET_SPRUCE, RenderLayer.getTranslucent());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.KITCHEN_CORNER_CABINET_WARPED, RenderLayer.getTranslucent());

		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.MORTAR_AND_PESTLE, RenderLayer.getTranslucent());

		HandledScreens.register(ModScreenHandlers.STOVE_SCREEN_HANDLER, StoveScreen::new);
		HandledScreens.register(ModScreenHandlers.CABINET_SCREEN_HANDLER, CabinetScreen::new);
		HandledScreens.register(ModScreenHandlers.COUNTER_SCREEN_HANDLER, CounterScreen::new);
		HandledScreens.register(ModScreenHandlers.FRIDGE_SCREEN_HANDLER, FridgeScreen::new);
	}
}