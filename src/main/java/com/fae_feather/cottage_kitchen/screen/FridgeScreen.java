package com.fae_feather.cottage_kitchen.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public class FridgeScreen extends KitchenScreen<FridgeScreenHandler> {
  public FridgeScreen(FridgeScreenHandler handler, PlayerInventory inventory, Text title) {
    super(handler, inventory, title, "fridge_gui", 222);
  }
}