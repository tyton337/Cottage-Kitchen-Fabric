package com.fae_feather.cottage_kitchen.block.entity.renderer;

import com.fae_feather.cottage_kitchen.block.custom.CounterBlock;
import com.fae_feather.cottage_kitchen.block.custom.CounterDrawerBlock;
import com.fae_feather.cottage_kitchen.block.entity.CounterBlockEntity;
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


public class CounterBlockEntityRenderer implements BlockEntityRenderer<CounterBlockEntity> {
  private static final float DRAWER_TRAVEL = 6.0f / 16.0f;

  private static final Map<Block, Identifier> DRAWER_MODELS = new HashMap<>();

  public CounterBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
  }

  public static void registerDrawerModels() {
    ModelLoadingPlugin.register(context -> context.addModels(allDrawerModelIds()));
  }

  private static List<Identifier> allDrawerModelIds() {
    List<Identifier> ids = new ArrayList<>();
    for (var block : Registries.BLOCK) {
      if (block instanceof CounterDrawerBlock) ids.add(drawerModelId(Registries.BLOCK.getId(block)));
    }
    return ids;
  }

  private static Identifier drawerModelId(Identifier blockId) {
    return new Identifier(blockId.getNamespace(), "block/" + blockId.getPath() + "_drawer");
  }

  @Override
  public void render(CounterBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    World world = entity.getWorld();
    if (world == null) return;

    BlockState state = entity.getCachedState();
    if (!(state.getBlock() instanceof CounterDrawerBlock) || !state.contains(Properties.OPEN)) return;

    Direction facing = state.get(CounterBlock.FACING);
    BlockPos pos = entity.getPos();
    BakedModel model = MinecraftClient.getInstance().getBakedModelManager()
        .getModel(DRAWER_MODELS.computeIfAbsent(state.getBlock(), b -> drawerModelId(Registries.BLOCK.getId(b))));

    float progress = entity.getDrawerProgress(world.getTime() + (double) tickDelta, state.get(Properties.OPEN));
    VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayers.getBlockLayer(state));

    matrices.push();
    matrices.translate(0.5, 0.0, 0.5);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - facing.asRotation()));
    matrices.translate(-0.5, 0.0, -0.5);
    matrices.translate(0.0, 0.0, -DRAWER_TRAVEL * progress);

    RotatedModelRenderer.draw(world, model, state, pos, facing, matrices, consumer, OverlayTexture.DEFAULT_UV);
    matrices.pop();
  }
}
