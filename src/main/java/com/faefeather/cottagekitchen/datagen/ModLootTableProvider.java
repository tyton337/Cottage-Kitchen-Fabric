package com.faefeather.cottagekitchen.datagen;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.block.custom.FridgeBlock;
import com.faefeather.cottagekitchen.block.custom.StoveBlock;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.loot.condition.SurvivesExplosionLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.CopyStateFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.registry.Registries;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
  public ModLootTableProvider(FabricDataOutput dataOutput) {
    super(dataOutput);
  }

  @Override
  public void generate() {
    Registries.BLOCK.stream()
        .filter(block -> Registries.BLOCK.getId(block).getNamespace().equals(CottageKitchen.MOD_ID))
        .forEach(block -> {
          if (block instanceof StoveBlock) {
            addDrop(block, stoveDrops(block));
          } else if (block instanceof FridgeBlock) {
            addDrop(block, fridgeDrops(block));
          } else {
            addDrop(block);
          }
        });
  }

  private static LootTable.Builder fridgeDrops(Block block) {
    return LootTable.builder().pool(LootPool.builder()
        .rolls(ConstantLootNumberProvider.create(1.0f))
        .conditionally(BlockStatePropertyLootCondition.builder(block)
            .properties(StatePredicate.Builder.create().exactMatch(FridgeBlock.HALF, DoubleBlockHalf.LOWER)))
        .conditionally(SurvivesExplosionLootCondition.builder())
        .with(ItemEntry.builder(block)
            .apply(CopyStateFunction.builder(block).addProperty(FridgeBlock.HANDLE))));
  }

  private static LootTable.Builder stoveDrops(Block block) {
    return LootTable.builder().pool(LootPool.builder()
        .rolls(ConstantLootNumberProvider.create(1.0f))
        .conditionally(SurvivesExplosionLootCondition.builder())
        .with(ItemEntry.builder(block)
            .apply(CopyStateFunction.builder(block).addProperty(StoveBlock.TRIM))));
  }
}
