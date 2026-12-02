package com.faefeather.cottagekitchen.datagen;

import com.faefeather.cottagekitchen.CottageKitchen;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.Registries;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
  public ModLootTableProvider(FabricDataOutput dataOutput) {
    super(dataOutput);
  }

  @Override
  public void generate() {
    Registries.BLOCK.stream()
        .filter(block -> Registries.BLOCK.getId(block).getNamespace().equals(CottageKitchen.MOD_ID))
        .forEach(this::addDrop);
  }
}