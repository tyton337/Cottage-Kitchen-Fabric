package com.faefeather.cottagekitchen.block.entity.renderer;

import com.faefeather.cottagekitchen.block.custom.CabinetBlock;
import com.faefeather.cottagekitchen.block.entity.CabinetBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;


public class CabinetBlockEntityRenderer implements BlockEntityRenderer<CabinetBlockEntity> {
  private static final float[] COL_X = {0.25f, 0.50f, 0.75f};
  private static final float[] SHELF_Y = {7.0f / 16.0f, 2.1f / 16.0f};
  private static final float DEPTH_Z = 0.33f;
  private static final float SCALE = 0.39f;

  private final ItemRenderer itemRenderer;

  public CabinetBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
    this.itemRenderer = ctx.getItemRenderer();
  }

  @Override
  public void render(CabinetBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    World world = entity.getWorld();
    if (world == null) return;

    BlockState state = entity.getCachedState();
    if (!state.contains(CabinetBlock.FACING)) return;
    Direction facing = state.get(CabinetBlock.FACING);

    int lit = WorldRenderer.getLightmapCoordinates(world, entity.getPos().offset(facing));

    matrices.push();
    matrices.translate(0.5, 0.0, 0.5);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-facing.asRotation()));
    matrices.translate(-0.5, 0.0, -0.5);

    for (int slot = 0; slot < CabinetBlockEntity.SIZE; slot++) {
      ItemStack stack = entity.getStack(slot);
      if (stack.isEmpty()) continue;

      int row = slot / CabinetBlockEntity.COLUMNS;
      int col = slot % CabinetBlockEntity.COLUMNS;

      BakedModel model = itemRenderer.getModel(stack, world, null, (int) entity.getPos().asLong() + slot);
      float halfHeight = (model.hasDepth() ? 0.25f : 0.5f) * SCALE;

      matrices.push();
      matrices.translate(COL_X[col], SHELF_Y[row] + halfHeight + 0.002f, DEPTH_Z);
      matrices.scale(SCALE, SCALE, SCALE);
      itemRenderer.renderItem(stack, ModelTransformationMode.FIXED, lit, OverlayTexture.DEFAULT_UV,
          matrices, vertexConsumers, world, (int) entity.getPos().asLong() + slot);
      matrices.pop();
    }

    matrices.pop();
  }
}
