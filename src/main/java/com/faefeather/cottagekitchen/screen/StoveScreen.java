package com.faefeather.cottagekitchen.screen;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class StoveScreen extends HandledScreen<StoveScreenHandler> {
  private static final Identifier TEXTURE = new Identifier(CottageKitchen.MOD_ID, "textures/gui/stove_gui.png");

  private static final int TOP = 12;

  public StoveScreen(StoveScreenHandler handler, PlayerInventory inventory, Text title) {
    super(handler, inventory, title);
    this.backgroundHeight = 166 + TOP;
  }

  @Override
  protected void init() {
    super.init();
    playerInventoryTitleY = 1000;
  }

  @Override
  protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
    RenderSystem.setShader(GameRenderer::getPositionColorTexProgram);
    RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    RenderSystem.setShaderTexture(0, TEXTURE);
    int x = (width - backgroundWidth) / 2;
    int y = (height - backgroundHeight) / 2;
    context.drawTexture(TEXTURE, x, y, 0, 0, backgroundWidth, backgroundHeight);

    renderFlame(context, x, y);
    renderProgressArrow(context, x, y);
  }

  private void renderFlame(DrawContext context, int x, int y) {
    if (handler.isBurning()) {
      int k = handler.getScaledFuelProgress();
      context.drawTexture(TEXTURE, x + 45, y + 47 + TOP + 13 - k, 176, 15 + 13 - k, 13, k);
    }
  }

  private void renderProgressArrow(DrawContext context, int x, int y) {
    if (handler.isCrafting()) {
      context.drawTexture(TEXTURE, x + 80, y + 35 + TOP, 176, 0, handler.getScaledProgress(), 15);
    }
  }

  @Override
  public void render(DrawContext context, int mouseX, int mouseY, float delta) {
    renderBackground(context);
    super.render(context, mouseX, mouseY, delta);
    drawMouseoverTooltip(context, mouseX, mouseY);
  }
}