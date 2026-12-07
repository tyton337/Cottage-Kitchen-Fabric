package com.fae_feather.cottage_kitchen.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public class CounterScreen extends KitchenScreen<CounterScreenHandler> {
  public CounterScreen(CounterScreenHandler handler, PlayerInventory inventory, Text title) {
    super(handler, inventory, title, "counter_gui", 166);
  }
}