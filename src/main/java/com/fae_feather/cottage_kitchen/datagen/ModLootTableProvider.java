package com.fae_feather.cottage_kitchen.datagen;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.custom.FridgeBlock;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.loot.condition.SurvivesExplosionLootCondition;
import net.minecraft.loot.entry.ItemEntry;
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
          if (block instanceof FridgeBlock) {
            addDrop(block, fridgeDrops(block));
          } else if (block instanceof SlabBlock) {
            addDrop(block, slabDrops(block));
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
        .with(ItemEntry.builder(block)));
  }
}
