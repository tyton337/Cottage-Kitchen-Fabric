package com.fae_feather.cottage_kitchen.screen;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public class CabinetScreen extends KitchenScreen<CabinetScreenHandler> {
  public CabinetScreen(CabinetScreenHandler handler, PlayerInventory inventory, Text title) {
    super(handler, inventory, title, "cabinet_gui", 166);
  }
}