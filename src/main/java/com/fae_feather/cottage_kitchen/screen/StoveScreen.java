package com.fae_feather.cottage_kitchen.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public class StoveScreen extends KitchenScreen<StoveScreenHandler> {
  private static final int TOP = 12;

  public StoveScreen(StoveScreenHandler handler, PlayerInventory inventory, Text title) {
    super(handler, inventory, title, "stove_gui", 166 + TOP);
  }

  @Override
  protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
    super.drawBackground(context, delta, mouseX, mouseY);
    renderFlame(context);
    renderProgressArrow(context);
  }

  private void renderFlame(DrawContext context) {
    if (handler.isBurning()) {
      int k = handler.getScaledFuelProgress();
      context.drawTexture(texture, x + 45, y + 47 + TOP + 13 - k, 176, 15 + 13 - k, 13, k);
    }
  }

  private void renderProgressArrow(DrawContext context) {
    if (handler.isCrafting()) {
      context.drawTexture(texture, x + 80, y + 35 + TOP, 176, 0, handler.getScaledProgress(), 15);
    }
  }
}