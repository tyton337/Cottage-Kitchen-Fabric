package com.fae_feather.cottage_kitchen.block.entity;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
  private static final Block[] CABINET_BLOCKS = {
      ModBlocks.KITCHEN_CABINET_ACACIA,
      ModBlocks.KITCHEN_CABINET_BIRCH,
      ModBlocks.KITCHEN_CABINET_CHERRY,
      ModBlocks.KITCHEN_CABINET_CRIMSON,
      ModBlocks.KITCHEN_CABINET_DARK_OAK,
      ModBlocks.KITCHEN_CABINET_JUNGLE,
      ModBlocks.KITCHEN_CABINET_MANGROVE,
      ModBlocks.KITCHEN_CABINET_OAK,
      ModBlocks.KITCHEN_CABINET_SPRUCE,
      ModBlocks.KITCHEN_CABINET_WARPED
  };

  private static final Block[] CORNER_CABINET_BLOCKS = {
      ModBlocks.KITCHEN_CORNER_CABINET_ACACIA,
      ModBlocks.KITCHEN_CORNER_CABINET_BIRCH,
      ModBlocks.KITCHEN_CORNER_CABINET_CHERRY,
      ModBlocks.KITCHEN_CORNER_CABINET_CRIMSON,
      ModBlocks.KITCHEN_CORNER_CABINET_DARK_OAK,
      ModBlocks.KITCHEN_CORNER_CABINET_JUNGLE,
      ModBlocks.KITCHEN_CORNER_CABINET_MANGROVE,
      ModBlocks.KITCHEN_CORNER_CABINET_OAK,
      ModBlocks.KITCHEN_CORNER_CABINET_SPRUCE,
      ModBlocks.KITCHEN_CORNER_CABINET_WARPED
  };

  private static final Block[] COUNTER_BLOCKS = {
      ModBlocks.KITCHEN_COUNTER_ACACIA,
      ModBlocks.KITCHEN_COUNTER_BIRCH,
      ModBlocks.KITCHEN_COUNTER_CHERRY,
      ModBlocks.KITCHEN_COUNTER_CRIMSON,
      ModBlocks.KITCHEN_COUNTER_DARK_OAK,
      ModBlocks.KITCHEN_COUNTER_JUNGLE,
      ModBlocks.KITCHEN_COUNTER_MANGROVE,
      ModBlocks.KITCHEN_COUNTER_OAK,
      ModBlocks.KITCHEN_COUNTER_SPRUCE,
      ModBlocks.KITCHEN_COUNTER_WARPED
  };

  private static final Block[] CORNER_COUNTER_BLOCKS = {
      ModBlocks.KITCHEN_COUNTER_CORNER_ACACIA,
      ModBlocks.KITCHEN_COUNTER_CORNER_BIRCH,
      ModBlocks.KITCHEN_COUNTER_CORNER_CHERRY,
      ModBlocks.KITCHEN_COUNTER_CORNER_CRIMSON,
      ModBlocks.KITCHEN_COUNTER_CORNER_DARK_OAK,
      ModBlocks.KITCHEN_COUNTER_CORNER_JUNGLE,
      ModBlocks.KITCHEN_COUNTER_CORNER_MANGROVE,
      ModBlocks.KITCHEN_COUNTER_CORNER_OAK,
      ModBlocks.KITCHEN_COUNTER_CORNER_SPRUCE,
      ModBlocks.KITCHEN_COUNTER_CORNER_WARPED
  };

  private static Block[] concat(Block[]... groups) {
    int total = 0;
    for (Block[] group : groups) total += group.length;
    Block[] result = new Block[total];
    int i = 0;
    for (Block[] group : groups) {
      System.arraycopy(group, 0, result, i, group.length);
      i += group.length;
    }
    return result;
  }

  public static final BlockEntityType<StoveBlockEntity> STOVE_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(CottageKitchen.MOD_ID, "stove_be"),
          FabricBlockEntityTypeBuilder.create(StoveBlockEntity::new, ModBlocks.KITCHEN_STOVES).build());
  public static final BlockEntityType<CabinetBlockEntity> CABINET_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(CottageKitchen.MOD_ID, "cabinet_be"),
          FabricBlockEntityTypeBuilder.create(CabinetBlockEntity::new, concat(CABINET_BLOCKS, CORNER_CABINET_BLOCKS)).build());
  public static final BlockEntityType<CounterBlockEntity> COUNTER_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(CottageKitchen.MOD_ID, "counter_be"),
          FabricBlockEntityTypeBuilder.create(CounterBlockEntity::new, concat(COUNTER_BLOCKS, CORNER_COUNTER_BLOCKS)).build());
  public static final BlockEntityType<FridgeBlockEntity> FRIDGE_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(CottageKitchen.MOD_ID, "fridge_be"),
          FabricBlockEntityTypeBuilder.create(FridgeBlockEntity::new, ModBlocks.FRIDGES).build());

  public static void registerBlockEntities() {
    CottageKitchen.LOGGER.info("Registering Block Entities for " + CottageKitchen.MOD_ID);
  }
}
