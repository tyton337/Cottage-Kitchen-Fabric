package com.fae_feather.cottage_kitchen.item;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
  public static final Item TAB_ICON = Registry.register(Registries.ITEM,
      new Identifier(CottageKitchen.MOD_ID, "tab_icon"), new Item(new Item.Settings()));

  public static void registerModItems() {
    CottageKitchen.LOGGER.info("Registering Mod Items for " + CottageKitchen.MOD_ID);
  }
}
