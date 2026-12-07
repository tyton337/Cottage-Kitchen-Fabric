package com.fae_feather.cottage_kitchen.datagen;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.util.KitchenBlockStates;
import com.fae_feather.cottage_kitchen.util.FridgeBlockStates;
import com.fae_feather.cottage_kitchen.util.RangeHoodBlockStates;
import com.fae_feather.cottage_kitchen.util.StoveBlockStates;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import com.fae_feather.cottage_kitchen.item.ModItems;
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

    KitchenBlockStates.register(blockStateModelGenerator);
    StoveBlockStates.register(blockStateModelGenerator);
    FridgeBlockStates.register(blockStateModelGenerator);
    RangeHoodBlockStates.register(blockStateModelGenerator);
  }

  private static boolean isSimpleCube(String path) {
    return path.contains("wallpaper")
        || path.startsWith("large_tile_")
        || path.startsWith("tile_");
  }

  @Override
  public void generateItemModels(ItemModelGenerator itemModelGenerator) {
    itemModelGenerator.register(ModItems.TAB_ICON, Models.GENERATED);
  }
}