package com.faefeather.cottagekitchen.item;

import com.faefeather.cottagekitchen.CottageKitchen;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
  //public static final Item RUBY = registerItem("ruby", new Item(new FabricItemSettings()));

  private static void addItemsToIngredientTabItemGroup(FabricItemGroupEntries entries) {
  }

  private static Item registerItem(String name, Item item) {
    return Registry.register(Registries.ITEM, new Identifier(CottageKitchen.MOD_ID, name), item);
  }

  public static void registerModItems() {
    CottageKitchen.LOGGER.info("Registering Mod Items for " + CottageKitchen.MOD_ID);
  }
}
