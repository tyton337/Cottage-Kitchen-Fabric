package com.fae_feather.cottage_kitchen.screen;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.util.math.MatrixStack;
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
  protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
    int available = backgroundWidth - 2 * titleX;
    int width = textRenderer.getWidth(title);
    if (width <= available) {
      context.drawText(textRenderer, title, titleX, titleY, 0x404040, false);
    } else {
      float scale = (float) available / width;
      MatrixStack matrices = context.getMatrices();
      matrices.push();
      matrices.scale(scale, scale, 1.0f);
      context.drawText(textRenderer, title, Math.round(titleX / scale),
          Math.round((titleY + 4 - 4 * scale) / scale), 0x404040, false);
      matrices.pop();
    }
    context.drawText(textRenderer, playerInventoryTitle, playerInventoryTitleX, playerInventoryTitleY, 0x404040, false);
  }

  @Override
  public void render(DrawContext context, int mouseX, int mouseY, float delta) {
    renderBackground(context);
    super.render(context, mouseX, mouseY, delta);
    drawMouseoverTooltip(context, mouseX, mouseY);
  }
}