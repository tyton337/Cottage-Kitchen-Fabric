package com.fae_feather.cottage_kitchen;

import com.fae_feather.cottage_kitchen.datagen.ModBlockTagProvider;
import com.fae_feather.cottage_kitchen.datagen.ModLootTableProvider;
import com.fae_feather.cottage_kitchen.datagen.ModModelProvider;
import com.fae_feather.cottage_kitchen.datagen.ModRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class CottageKitchenDataGenerator implements DataGeneratorEntrypoint {
  @Override
  public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
    FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
    pack.addProvider(ModBlockTagProvider::new);
    pack.addProvider(ModLootTableProvider::new);
    pack.addProvider(ModModelProvider::new);
    pack.addProvider(ModRecipeProvider::new);
  }
}
