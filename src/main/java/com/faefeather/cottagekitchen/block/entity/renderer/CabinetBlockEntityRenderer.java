package com.faefeather.cottagekitchen.block.entity.renderer;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.block.custom.CabinetBlock;
import com.faefeather.cottagekitchen.block.custom.CabinetCornerBlock;
import com.faefeather.cottagekitchen.block.entity.CabinetBlockEntity;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.BakedModelManager;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class CabinetBlockEntityRenderer implements BlockEntityRenderer<CabinetBlockEntity> {
  private static final float[] COL_X = {0.25f, 0.50f, 0.75f};
  private static final float[] SHELF_Y = {7.0f / 16.0f, 2.1f / 16.0f};
  private static final float DEPTH_Z = 0.33f;
  private static final float SCALE = 0.39f;
  private static final float HINGE_Z = 7.0f / 16.0f;
  private static final float LEFT_HINGE_X = 1.0f / 16.0f;
  private static final float RIGHT_HINGE_X = 15.0f / 16.0f;
  private static final float OPEN_DEGREES = 90.0f;
  private static final float CORNER_CLOSED_DEGREES = 45.0f;
  private static final float CORNER_OPEN_DEGREES = -45.0f;
  private static final float CORNER_ITEM_YAW = -135.0f;

  private static final double CORNER_SHIFT_X = -9.3 / 16.0;
  private static final double CORNER_SHIFT_Z = -5.7 / 16.0;
  private static final double CORNER_PIVOT_X = 5.7 / 16.0;
  private static final double CORNER_PIVOT_Z = 0.8 / 16.0;
  private static final double CORNER_HINGE_X;
  private static final double CORNER_HINGE_Z;

  private static final float[][] CORNER_SLOTS = {
      {12.0f / 16.0f, 4.0f / 16.0f},
      {8.0f / 16.0f, 8.0f / 16.0f},
      {4.0f / 16.0f, 12.0f / 16.0f}
  };

  static {
    double c = Math.cos(Math.toRadians(CORNER_CLOSED_DEGREES));
    double s = Math.sin(Math.toRadians(CORNER_CLOSED_DEGREES));
    double dx = (15.0 / 16.0 + CORNER_SHIFT_X) - CORNER_PIVOT_X;
    double dz = (7.0 / 16.0 + CORNER_SHIFT_Z) - CORNER_PIVOT_Z;
    CORNER_HINGE_X = CORNER_PIVOT_X + dx * c + dz * s;
    CORNER_HINGE_Z = CORNER_PIVOT_Z - dx * s + dz * c;
  }

  private static final Map<Block, Identifier[]> DOOR_MODELS = new HashMap<>();

  private static final String CORNER_PREFIX = "kitchen_corner_cabinet_";

  private final ItemRenderer itemRenderer;
  private final BlockRenderManager blockRenderManager;

  public CabinetBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
    this.itemRenderer = ctx.getItemRenderer();
    this.blockRenderManager = ctx.getRenderManager();
  }

  public static void registerDoorModels() {
    ModelLoadingPlugin.register(context -> context.addModels(allDoorModelIds()));
  }

  private static List<Identifier> allDoorModelIds() {
    List<Identifier> ids = new ArrayList<>();
    for (Block block : Registries.BLOCK) {
      Identifier blockId = Registries.BLOCK.getId(block);
      if (blockId.getNamespace().equals(CottageKitchen.MOD_ID) && blockId.getPath().startsWith("kitchen_cabinet_")) {
        ids.add(doorModelId(blockId, "left"));
        ids.add(doorModelId(blockId, "right"));
      }
    }
    return ids;
  }

  private static Identifier doorModelId(Identifier blockId, String side) {
    return new Identifier(blockId.getNamespace(), "block/" + blockId.getPath() + "_door_" + side);
  }

  @Override
  public void render(CabinetBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    World world = entity.getWorld();
    if (world == null) return;

    BlockState state = entity.getCachedState();
    if (!state.contains(CabinetBlock.FACING)) return;
    Direction facing = state.get(CabinetBlock.FACING);

    if (state.contains(Properties.OPEN)) {
      renderDoors(entity, state, world, facing, tickDelta, matrices, vertexConsumers);
    }
    if (state.getBlock() instanceof CabinetCornerBlock) {
      renderCornerItems(entity, world, facing, matrices, vertexConsumers);
    } else {
      renderItems(entity, world, facing, matrices, vertexConsumers);
    }
  }

  private void renderDoors(CabinetBlockEntity entity, BlockState state, World world, Direction facing,
                           float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers) {
    Identifier[] ids = DOOR_MODELS.computeIfAbsent(state.getBlock(), block -> {
      Identifier blockId = Registries.BLOCK.getId(block);
      String path = blockId.getPath();
      if (path.startsWith(CORNER_PREFIX)) {
        blockId = new Identifier(blockId.getNamespace(), "kitchen_cabinet_" + path.substring(CORNER_PREFIX.length()));
      }
      return new Identifier[]{doorModelId(blockId, "left"), doorModelId(blockId, "right")};
    });
    BakedModelManager models = MinecraftClient.getInstance().getBakedModelManager();

    float progress = entity.getDoorProgress(world.getTime() + (double) tickDelta, state.get(Properties.OPEN));
    BlockPos pos = entity.getPos();
    VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayers.getBlockLayer(state));
    long seed = state.getRenderingSeed(pos);

    matrices.push();
    matrices.translate(0.5, 0.0, 0.5);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - facing.asRotation()));
    matrices.translate(-0.5, 0.0, -0.5);

    if (Registries.BLOCK.getId(state.getBlock()).getPath().startsWith(CORNER_PREFIX)) {
      drawCornerDoor(models.getModel(ids[1]), progress, world, state, pos, matrices, consumer, seed);
    } else {
      drawDoor(models.getModel(ids[0]), LEFT_HINGE_X, OPEN_DEGREES * progress, world, state, pos, matrices, consumer,
          seed);
      drawDoor(models.getModel(ids[1]), RIGHT_HINGE_X, -OPEN_DEGREES * progress, world, state, pos, matrices,
          consumer, seed);
    }

    matrices.pop();
  }

  private void drawCornerDoor(BakedModel model, float progress, World world, BlockState state, BlockPos pos,
                              MatrixStack matrices, VertexConsumer consumer, long seed) {
    matrices.push();
    matrices.translate(CORNER_HINGE_X, 0.0, CORNER_HINGE_Z);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(CORNER_OPEN_DEGREES * progress));
    matrices.translate(-CORNER_HINGE_X, 0.0, -CORNER_HINGE_Z);
    matrices.translate(CORNER_PIVOT_X, 0.0, CORNER_PIVOT_Z);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(CORNER_CLOSED_DEGREES));
    matrices.translate(-CORNER_PIVOT_X, 0.0, -CORNER_PIVOT_Z);
    matrices.translate(CORNER_SHIFT_X, 0.0, CORNER_SHIFT_Z);
    blockRenderManager.getModelRenderer().render(world, model, state, pos, matrices, consumer, false,
        Random.create(seed), seed, OverlayTexture.DEFAULT_UV);
    matrices.pop();
  }

  private void drawDoor(BakedModel model, float hingeX, float degrees, World world, BlockState state, BlockPos pos,
                        MatrixStack matrices, VertexConsumer consumer, long seed) {
    matrices.push();
    matrices.translate(hingeX, 0.0, HINGE_Z);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(degrees));
    matrices.translate(-hingeX, 0.0, -HINGE_Z);
    blockRenderManager.getModelRenderer().render(world, model, state, pos, matrices, consumer, false,
        Random.create(seed), seed, OverlayTexture.DEFAULT_UV);
    matrices.pop();
  }

  private void renderItems(CabinetBlockEntity entity, World world, Direction facing, MatrixStack matrices,
                           VertexConsumerProvider vertexConsumers) {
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

  private void renderCornerItems(CabinetBlockEntity entity, World world, Direction facing, MatrixStack matrices,
                                 VertexConsumerProvider vertexConsumers) {
    int lit = WorldRenderer.getLightmapCoordinates(world, entity.getPos().offset(facing));

    matrices.push();
    matrices.translate(0.5, 0.0, 0.5);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - facing.asRotation()));
    matrices.translate(-0.5, 0.0, -0.5);

    for (int slot = 0; slot < CabinetBlockEntity.SIZE; slot++) {
      ItemStack stack = entity.getStack(slot);
      if (stack.isEmpty()) continue;

      int row = slot / CabinetBlockEntity.COLUMNS;
      int col = slot % CabinetBlockEntity.COLUMNS;

      BakedModel model = itemRenderer.getModel(stack, world, null, (int) entity.getPos().asLong() + slot);
      float halfHeight = (model.hasDepth() ? 0.25f : 0.5f) * SCALE;

      matrices.push();
      matrices.translate(CORNER_SLOTS[col][0], SHELF_Y[row] + halfHeight + 0.002f, CORNER_SLOTS[col][1]);
      matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(CORNER_ITEM_YAW));
      matrices.scale(SCALE, SCALE, SCALE);
      itemRenderer.renderItem(stack, ModelTransformationMode.FIXED, lit, OverlayTexture.DEFAULT_UV,
          matrices, vertexConsumers, world, (int) entity.getPos().asLong() + slot);
      matrices.pop();
    }
    matrices.pop();
  }
}