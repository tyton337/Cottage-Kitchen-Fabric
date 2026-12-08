package com.fae_feather.cottage_kitchen.datagen;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.block.SlabBlock;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;


public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
  public ModBlockTagProvider(FabricDataOutput output,
                             CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
    super(output, registriesFuture);
  }

  @Override
  protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
    for (Block block : Registries.BLOCK) {
      var id = Registries.BLOCK.getId(block);
      if (!id.getNamespace().equals(CottageKitchen.MOD_ID)) continue;
      String path = id.getPath();

      if (path.startsWith("tile_") || path.startsWith("large_tile_")
          || path.startsWith("fridge") || path.startsWith("range_hood") || path.startsWith("kitchen_stove") || path.equals("mortar_and_pestle")) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE).add(block);
        if (block instanceof SlabBlock) getOrCreateTagBuilder(BlockTags.SLABS).add(block);
      } else if (path.startsWith("kitchen_")) {
        getOrCreateTagBuilder(BlockTags.AXE_MINEABLE).add(block);
      }
    }
  }
}
