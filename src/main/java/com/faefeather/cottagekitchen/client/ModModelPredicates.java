package com.faefeather.cottagekitchen.client;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.block.ModBlocks;
import com.faefeather.cottagekitchen.block.custom.FridgeBlock;
import com.faefeather.cottagekitchen.block.custom.StoveBlock;
import net.minecraft.block.Block;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;


public class ModModelPredicates {
  public static void register() {
    for (Block stove : ModBlocks.KITCHEN_STOVES) {
      ModelPredicateProviderRegistry.register(stove.asItem(), new Identifier(CottageKitchen.MOD_ID, "trim"),
          (stack, world, entity, seed) -> value(stack, "trim", StoveBlock.Trim.values()));
    }
    for (Block fridge : ModBlocks.FRIDGES) {
      ModelPredicateProviderRegistry.register(fridge.asItem(), new Identifier(CottageKitchen.MOD_ID, "handle"),
          (stack, world, entity, seed) -> value(stack, "handle", FridgeBlock.Handle.values()));
    }
  }

  private static float value(ItemStack stack, String property, StringIdentifiable[] values) {
    NbtCompound tag = stack.getSubNbt("BlockStateTag");
    if (tag == null) return 0f;
    String stored = tag.getString(property);
    for (int i = 0; i < values.length; i++) {
      if (values[i].asString().equals(stored)) return i / 10f;
    }
    return 0f;
  }
}