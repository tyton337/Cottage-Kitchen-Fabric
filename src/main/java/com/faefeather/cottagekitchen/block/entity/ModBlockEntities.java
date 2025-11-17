package com.faefeather.cottagekitchen.block.entity;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
  public static final BlockEntityType<StoveBlockEntity> STOVE_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(CottageKitchen.MOD_ID, "stove_be"),
          FabricBlockEntityTypeBuilder.create(StoveBlockEntity::new, ModBlocks.KITCHEN_STOVE).build());
  public static final BlockEntityType<CabinetBlockEntity> CABINET_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(CottageKitchen.MOD_ID, "cabinet_be"),
          FabricBlockEntityTypeBuilder.create(CabinetBlockEntity::new, ModBlocks.KITCHEN_CABINET_ACACIA).build());
  public static final BlockEntityType<CounterBlockEntity> COUNTER_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(CottageKitchen.MOD_ID, "counter_be"),
          FabricBlockEntityTypeBuilder.create(CounterBlockEntity::new, ModBlocks.KITCHEN_COUNTER_ACACIA).build());
  public static final BlockEntityType<FridgeBlockEntity> FRIDGE_BLOCK_ENTITY =
      Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(CottageKitchen.MOD_ID, "fridge_be"),
          FabricBlockEntityTypeBuilder.create(FridgeBlockEntity::new, ModBlocks.FRIDGE).build());

  public static void registerBlockEntities() {
    CottageKitchen.LOGGER.info("Registering Block Entities for " + CottageKitchen.MOD_ID);
  }
}
