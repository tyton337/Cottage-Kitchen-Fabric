package com.faefeather.cottagekitchen.screen;

import com.faefeather.cottagekitchen.CottageKitchen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;


public abstract class KitchenScreen<T extends ScreenHandler> extends HandledScreen<T> {
  protected final Identifier texture;

  protected KitchenScreen(T handler, PlayerInventory inventory, Text title, String textureName, int backgroundHeight) {
    super(handler, inventory, title);
    this.texture = new Identifier(CottageKitchen.MOD_ID, "textures/gui/" + textureName + ".png");
    this.backgroundHeight = backgroundHeight;
  }

  @Override
  protected void init() {
    super.init();
    playerInventoryTitleY = 1000;
  }

  @Override
  protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
    context.drawTexture(texture, x, y, 0, 0, backgroundWidth, backgroundHeight);
  }

  @Override
  public void render(DrawContext context, int mouseX, int mouseY, float delta) {
    renderBackground(context);
    super.render(context, mouseX, mouseY, delta);
    drawMouseoverTooltip(context, mouseX, mouseY);
  }
}