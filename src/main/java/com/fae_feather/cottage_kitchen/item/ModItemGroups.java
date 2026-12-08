package com.fae_feather.cottage_kitchen.item;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.Block;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Predicate;


public class ModItemGroups {
  public static final ItemGroup COTTAGE_KITCHEN_GROUP = register("cottage_kitchen",
      "creativetab.cottage_kitchen", ModItems.TAB_ICON,
      path -> true, true);

  private static final String[][] CATEGORY_ORDER = {
      {"kitchen_cabinet", "kitchen_corner_cabinet"},
      {"kitchen_counter", "kitchen_corner_counter"},
      {"kitchen_sink"},
      {"kitchen_stove"},
      {"fridge"},
      {"range_hood"},
      {"curtains_"},
      {"wallpaper"},
      {"tile_", "large_tile_"}
  };

  private static int category(String path) {
    for (int i = 0; i < CATEGORY_ORDER.length; i++) {
      for (String prefix : CATEGORY_ORDER[i]) {
        if (prefix.equals("wallpaper") ? path.contains("wallpaper") : path.startsWith(prefix)) return i;
      }
    }
    return CATEGORY_ORDER.length;
  }

  private static String sortKey(Block block) {
    String path = Registries.BLOCK.getId(block).getPath();
    int stove = Arrays.asList(ModBlocks.KITCHEN_STOVES).indexOf(block);
    if (stove >= 0) return String.format("kitchen_stove#%02d", stove);
    int fridge = Arrays.asList(ModBlocks.FRIDGES).indexOf(block);
    if (fridge >= 0) return String.format("fridge#%02d", fridge);
    int hood = Arrays.asList(ModBlocks.RANGE_HOODS).indexOf(block);
    if (hood >= 0) return String.format("range_hood#%02d", hood);
    int curtain = Arrays.asList(ModBlocks.CURTAINS).indexOf(block);
    if (curtain >= 0) return String.format("curtains#%02d", curtain);
    return path;
  }

  private static final Comparator<Block> BLOCK_ORDER = Comparator
      .comparingInt((Block block) -> category(Registries.BLOCK.getId(block).getPath()))
      .thenComparing(ModItemGroups::sortKey);

  private static boolean isOurs(Identifier id) {
    return id.getNamespace().equals(CottageKitchen.MOD_ID);
  }

  private static ItemGroup register(String id, String translationKey, ItemConvertible icon,
                                    Predicate<String> blockFilter, boolean includeItems) {
    return Registry.register(Registries.ITEM_GROUP, new Identifier(CottageKitchen.MOD_ID, id),
        FabricItemGroup.builder()
            .displayName(Text.translatable(translationKey))
            .icon(() -> new ItemStack(icon))
            .entries((displayContext, entries) -> {
              Registries.BLOCK.stream()
                  .filter(block -> isOurs(Registries.BLOCK.getId(block)))
                  .filter(block -> blockFilter.test(Registries.BLOCK.getId(block).getPath()))
                  .sorted(BLOCK_ORDER)
                  .forEach(entries::add);

              if (includeItems) {
                Registries.ITEM.stream()
                    .filter(item -> isOurs(Registries.ITEM.getId(item)))
                    .filter(item -> !(item instanceof BlockItem))
                    .filter(item -> item != ModItems.TAB_ICON)
                    .sorted(Comparator.comparing((Item item) -> Registries.ITEM.getId(item).getPath()))
                    .forEach(entries::add);
              }
            })
            .build());
  }

  public static void registerItemGroups() {
    CottageKitchen.LOGGER.info("Registering Item Groups for " + CottageKitchen.MOD_ID);
  }
}