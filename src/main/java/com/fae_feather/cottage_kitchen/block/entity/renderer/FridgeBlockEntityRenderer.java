package com.fae_feather.cottage_kitchen.block.entity.renderer;

import com.fae_feather.cottage_kitchen.block.custom.FridgeBlock;
import com.fae_feather.cottage_kitchen.block.entity.FridgeBlockEntity;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class FridgeBlockEntityRenderer implements BlockEntityRenderer<FridgeBlockEntity> {
  private static final float HINGE_X = 0.5f / 16.0f;
  private static final float HINGE_Z = 1.2f / 16.0f;
  private static final float OPEN_DEGREES = 20.0f;

  private static final Map<Block, Identifier> DOOR_MODELS = new HashMap<>();

  public FridgeBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
  }

  public static void registerDoorModels() {
    ModelLoadingPlugin.register(context -> context.addModels(allDoorModelIds()));
  }

  private static List<Identifier> allDoorModelIds() {
    List<Identifier> ids = new ArrayList<>();
    for (var block : Registries.BLOCK) {
      if (!(block instanceof FridgeBlock)) continue;
      ids.add(doorModelId(Registries.BLOCK.getId(block)));
    }
    return ids;
  }

  private static Identifier doorModelId(Identifier blockId) {
    return new Identifier(blockId.getNamespace(), "block/" + blockId.getPath() + "_door");
  }

  @Override
  public void render(FridgeBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    World world = entity.getWorld();
    if (world == null) return;

    BlockState state = entity.getCachedState();
    if (!state.contains(FridgeBlock.FACING) || !state.contains(Properties.OPEN))
      return;

    Direction facing = state.get(FridgeBlock.FACING);
    BlockPos pos = entity.getPos();
    Identifier id = DOOR_MODELS.computeIfAbsent(state.getBlock(), block -> doorModelId(Registries.BLOCK.getId(block)));
    BakedModel model = MinecraftClient.getInstance().getBakedModelManager().getModel(id);

    float progress = entity.getDoorProgress(world.getTime() + (double) tickDelta, state.get(Properties.OPEN));
    VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayers.getBlockLayer(state));

    matrices.push();
    matrices.translate(0.5, 0.0, 0.5);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - facing.asRotation()));
    matrices.translate(-0.5, 0.0, -0.5);
    matrices.translate(HINGE_X, 0.0, HINGE_Z);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(OPEN_DEGREES * progress));
    matrices.translate(-HINGE_X, 0.0, -HINGE_Z);

    RotatedModelRenderer.draw(world, model, state, pos, facing, matrices, consumer, OverlayTexture.DEFAULT_UV);
    matrices.pop();
  }
}
