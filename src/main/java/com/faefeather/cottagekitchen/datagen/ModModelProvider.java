package com.faefeather.cottagekitchen.datagen;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.item.ModItems;
import com.faefeather.cottagekitchen.util.DecorativeBlockStates;
import com.faefeather.cottagekitchen.util.KitchenBlockStates;
import com.faefeather.cottagekitchen.util.FridgeBlockStates;
import com.faefeather.cottagekitchen.util.StoveBlockStates;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.registry.Registries;

public class ModModelProvider extends FabricModelProvider {
  public ModModelProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
    for (Block block : Registries.BLOCK) {
      var id = Registries.BLOCK.getId(block);
      if (!id.getNamespace().equals(CottageKitchen.MOD_ID)) continue;
      if (isSimpleCube(id.getPath())) {
        blockStateModelGenerator.registerSimpleCubeAll(block);
      }
    }

    DecorativeBlockStates.register(blockStateModelGenerator);
    KitchenBlockStates.register(blockStateModelGenerator);
    StoveBlockStates.register(blockStateModelGenerator);
    FridgeBlockStates.register(blockStateModelGenerator);
  }

  private static boolean isSimpleCube(String path) {
    return path.startsWith("overgrown_cobblestone")
        || path.contains("wallpaper")
        || path.startsWith("large_tile_")
        || path.startsWith("tile_")
        || path.startsWith("plaster_")
        || (path.startsWith("panel_") && path.endsWith("_block"));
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