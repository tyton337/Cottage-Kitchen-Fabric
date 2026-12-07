package com.fae_feather.cottage_kitchen.block.entity.renderer;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.custom.StoveBlock;
import com.fae_feather.cottage_kitchen.block.entity.StoveBlockEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;


public class StoveBlockEntityRenderer implements BlockEntityRenderer<StoveBlockEntity> {
  private static final Identifier FIRE_TEXTURE = new Identifier(CottageKitchen.MOD_ID, "textures/block/fire_static" +
      ".png");

  private static final float FIRE_CENTER_X = 8.0f / 16.0f;
  private static final float FIRE_BASE_Y = 7.2f / 16.0f;
  private static final float FIRE_CENTER_Z = 7.8f / 16.0f;
  private static final float FIRE_WIDTH = 5.0f / 16.0f;
  private static final float FIRE_HEIGHT = 4.5f / 16.0f;

  public StoveBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
  }

  @Override
  public void render(StoveBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    if (entity.getWorld() == null || !entity.getCachedState().contains(StoveBlock.LIT)
        || !entity.getCachedState().get(StoveBlock.LIT)) {
      return;
    }
    Direction facing = entity.getCachedState().get(StoveBlock.FACING);

    VertexConsumer buffer = vertexConsumers.getBuffer(RenderLayer.getEntityCutout(FIRE_TEXTURE));
    int glowLight = 15728880;
    int totalFrames = 32;
    long time = entity.getWorld().getTime();
    int frame = (int) ((time / 2) % totalFrames);
    float frameHeight = 1.0f / totalFrames;
    float vMin = frame * frameHeight;
    float vMax = (frame + 1) * frameHeight;

    matrices.push();
    matrices.translate(0.5, 0.0, 0.5);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - facing.asRotation()));
    matrices.translate(-0.5, 0.0, -0.5);
    matrices.translate(FIRE_CENTER_X, FIRE_BASE_Y, FIRE_CENTER_Z);
    matrices.scale(FIRE_WIDTH, FIRE_HEIGHT, FIRE_WIDTH);

    MatrixStack.Entry entry = matrices.peek();
    Matrix4f pos = entry.getPositionMatrix();
    drawFireQuad(pos, entry, buffer, -0.5f, 0.5f, vMin, vMax, glowLight);
    drawFireQuad(pos, entry, buffer, 0.5f, -0.5f, vMin, vMax, glowLight);
    matrices.pop();
  }

  private void drawFireQuad(Matrix4f pos, MatrixStack.Entry entry, VertexConsumer buffer,
                            float z1, float z2, float vMin, float vMax, int light) {
    float x1 = -0.5f;
    float x2 = 0.5f;
    renderVertex(pos, entry, buffer, x1, 0, z1, 0, vMax, light);
    renderVertex(pos, entry, buffer, x2, 0, z2, 1, vMax, light);
    renderVertex(pos, entry, buffer, x2, 1, z2, 1, vMin, light);
    renderVertex(pos, entry, buffer, x1, 1, z1, 0, vMin, light);
    renderVertex(pos, entry, buffer, x2, 0, z2, 0, vMax, light);
    renderVertex(pos, entry, buffer, x1, 0, z1, 1, vMax, light);
    renderVertex(pos, entry, buffer, x1, 1, z1, 1, vMin, light);
    renderVertex(pos, entry, buffer, x2, 1, z2, 0, vMin, light);
  }

  private void renderVertex(Matrix4f positionMatrix, MatrixStack.Entry entry, VertexConsumer buffer,
                            float x, float y, float z, float u, float v, int light) {
    buffer.vertex(positionMatrix, x, y, z)
        .color(255, 255, 255, 255)
        .texture(u, v)
        .overlay(OverlayTexture.DEFAULT_UV)
        .light(light)
        .normal(entry.getNormalMatrix(), 0, 1, 0)
        .next();
  }
}
