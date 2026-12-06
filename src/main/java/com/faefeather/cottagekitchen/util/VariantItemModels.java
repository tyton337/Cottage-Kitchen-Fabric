package com.faefeather.cottagekitchen.util;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.block.Block;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ModelIds;
import net.minecraft.util.Identifier;


public class VariantItemModels {
  public static void register(BlockStateModelGenerator generator, Block block, String property, Identifier[] models) {
    JsonObject json = new JsonObject();
    json.addProperty("parent", models[0].toString());

    JsonArray overrides = new JsonArray();
    for (int i = 1; i < models.length; i++) {
      JsonObject predicate = new JsonObject();
      predicate.addProperty(CottageKitchen.MOD_ID + ":" + property, i / 10f - 0.05f);
      JsonObject override = new JsonObject();
      override.add("predicate", predicate);
      override.addProperty("model", models[i].toString());
      overrides.add(override);
    }
    json.add("overrides", overrides);

    generator.modelCollector.accept(ModelIds.getItemModelId(block.asItem()), () -> json);
  }
}
