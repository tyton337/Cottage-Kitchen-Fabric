package com.fae_feather.cottage_kitchen.block.entity.renderer;

import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;


public final class RotatedModelRenderer {
  private static final Direction[] DIRECTIONS = Direction.values();

  private RotatedModelRenderer() {
  }

  public static void draw(BlockRenderView world, BakedModel model, BlockState state, BlockPos pos, Direction facing,
                          MatrixStack matrices, VertexConsumer consumer, int overlay) {
    int turns = (facing.getHorizontal() - Direction.NORTH.getHorizontal() + 4) % 4;
    int light = WorldRenderer.getLightmapCoordinates(world, state, pos);
    long seed = state.getRenderingSeed(pos);
    MatrixStack.Entry entry = matrices.peek();
    Random random = Random.create(seed);

    for (int i = 0; i <= DIRECTIONS.length; i++) {
      Direction side = i < DIRECTIONS.length ? DIRECTIONS[i] : null;
      random.setSeed(seed);
      for (BakedQuad quad : model.getQuads(state, side, random)) {
        float brightness = world.getBrightness(rotate(quad.getFace(), turns), quad.hasShade());
        consumer.quad(entry, quad, brightness, brightness, brightness, light, overlay);
      }
    }
  }

  private static Direction rotate(Direction face, int turns) {
    if (face.getAxis() == Direction.Axis.Y) return face;
    for (int i = 0; i < turns; i++) face = face.rotateYClockwise();
    return face;
  }
}
