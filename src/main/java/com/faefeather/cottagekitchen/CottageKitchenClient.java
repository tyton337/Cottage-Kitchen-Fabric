package com.faefeather.cottagekitchen;

import com.faefeather.cottagekitchen.block.ModBlocks;
import com.faefeather.cottagekitchen.block.entity.ModBlockEntities;
import com.faefeather.cottagekitchen.block.entity.renderer.CabinetBlockEntityRenderer;
import com.faefeather.cottagekitchen.block.entity.renderer.CounterBlockEntityRenderer;
import com.faefeather.cottagekitchen.block.entity.renderer.FridgeBlockEntityRenderer;
import com.faefeather.cottagekitchen.block.entity.renderer.StoveBlockEntityRenderer;
import com.faefeather.cottagekitchen.client.ModModelPredicates;
import com.faefeather.cottagekitchen.screen.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.client.color.world.BiomeColors;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;

public class CottageKitchenClient implements ClientModInitializer {
  @Override
  public void onInitializeClient() {
    BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getCutout(),
        ModBlocks.KITCHEN_CABINET_ACACIA, ModBlocks.KITCHEN_CABINET_BIRCH,
        ModBlocks.KITCHEN_CABINET_CHERRY, ModBlocks.KITCHEN_CABINET_CRIMSON,
        ModBlocks.KITCHEN_CABINET_DARK_OAK, ModBlocks.KITCHEN_CABINET_JUNGLE,
        ModBlocks.KITCHEN_CABINET_MANGROVE, ModBlocks.KITCHEN_CABINET_OAK,
        ModBlocks.KITCHEN_CABINET_SPRUCE, ModBlocks.KITCHEN_CABINET_WARPED,
        ModBlocks.KITCHEN_CORNER_CABINET_ACACIA, ModBlocks.KITCHEN_CORNER_CABINET_BIRCH,
        ModBlocks.KITCHEN_CORNER_CABINET_CHERRY, ModBlocks.KITCHEN_CORNER_CABINET_CRIMSON,
        ModBlocks.KITCHEN_CORNER_CABINET_DARK_OAK, ModBlocks.KITCHEN_CORNER_CABINET_JUNGLE,
        ModBlocks.KITCHEN_CORNER_CABINET_MANGROVE, ModBlocks.KITCHEN_CORNER_CABINET_OAK,
        ModBlocks.KITCHEN_CORNER_CABINET_SPRUCE, ModBlocks.KITCHEN_CORNER_CABINET_WARPED);

    ColorProviderRegistry.BLOCK.register(
        (state, world, pos, tintIndex) ->
            world != null && pos != null ? BiomeColors.getWaterColor(world, pos) : 0x3F76E4,
        ModBlocks.KITCHEN_SINK_ACACIA, ModBlocks.KITCHEN_SINK_BIRCH,
        ModBlocks.KITCHEN_SINK_CHERRY, ModBlocks.KITCHEN_SINK_CRIMSON,
        ModBlocks.KITCHEN_SINK_DARK_OAK, ModBlocks.KITCHEN_SINK_JUNGLE,
        ModBlocks.KITCHEN_SINK_MANGROVE, ModBlocks.KITCHEN_SINK_OAK,
        ModBlocks.KITCHEN_SINK_SPRUCE, ModBlocks.KITCHEN_SINK_WARPED);

    HandledScreens.register(ModScreenHandlers.STOVE_SCREEN_HANDLER, StoveScreen::new);
    HandledScreens.register(ModScreenHandlers.CABINET_SCREEN_HANDLER, CabinetScreen::new);
    BlockEntityRendererFactories.register(ModBlockEntities.CABINET_BLOCK_ENTITY, CabinetBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.STOVE_BLOCK_ENTITY,
        StoveBlockEntityRenderer::new);
    HandledScreens.register(ModScreenHandlers.COUNTER_SCREEN_HANDLER, CounterScreen::new);
    HandledScreens.register(ModScreenHandlers.FRIDGE_SCREEN_HANDLER, FridgeScreen::new);
    CabinetBlockEntityRenderer.registerDoorModels();
    BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getCutout(), ModBlocks.KITCHEN_STOVES);
    BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getCutout(), ModBlocks.FRIDGES);
    BlockEntityRendererFactories.register(ModBlockEntities.FRIDGE_BLOCK_ENTITY, FridgeBlockEntityRenderer::new);
    FridgeBlockEntityRenderer.registerDoorModels();
    ModModelPredicates.register();
    BlockEntityRendererFactories.register(ModBlockEntities.COUNTER_BLOCK_ENTITY, CounterBlockEntityRenderer::new);
    CounterBlockEntityRenderer.registerDrawerModels();
  }
}