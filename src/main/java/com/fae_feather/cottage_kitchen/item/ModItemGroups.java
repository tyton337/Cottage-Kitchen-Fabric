package com.fae_feather.cottage_kitchen.item;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Predicate;


public class ModItemGroups {
  public static final ItemGroup TILES_GROUP = register("cottage_kitchen.tiles",
      "creativetab.cottage_kitchen.tiles", ModBlocks.TILE_WARPED_NETHER_BRICK_RED,
      ModItemGroups::isTile, false);

  public static final ItemGroup COTTAGE_KITCHEN_GROUP = register("cottage_kitchen",
      "creativetab.cottage_kitchen", ModBlocks.KITCHEN_STOVE_IRON,
      path -> !isTile(path), true);

  private static boolean isTile(String path) {
    return path.startsWith("tile_") || path.startsWith("large_tile_");
  }

  // Blocks are grouped by category in this order; anything else goes last.
  private static final String[][] CATEGORY_ORDER = {
      {"wallpaper"},
      {"kitchen_cabinet", "kitchen_corner_cabinet"},
      {"kitchen_counter", "kitchen_corner_counter"},
      {"kitchen_sink"},
      {"kitchen_stove"},
      {"fridge"}
  };

  private static int category(String path) {
    for (int i = 0; i < CATEGORY_ORDER.length; i++) {
      for (String prefix : CATEGORY_ORDER[i]) {
        if (prefix.equals("wallpaper") ? path.contains("wallpaper") : path.startsWith(prefix)) return i;
      }
    }
    return CATEGORY_ORDER.length;
  }

  // Within a category blocks sort by id, except stoves and fridges, which stay in KITCHEN_STOVES / FRIDGES
  // order (every trim or handle of one body before moving on to the next body).
  private static String sortKey(Block block) {
    String path = Registries.BLOCK.getId(block).getPath();
    int stove = Arrays.asList(ModBlocks.KITCHEN_STOVES).indexOf(block);
    if (stove >= 0) return String.format("kitchen_stove#%02d", stove);
    int fridge = Arrays.asList(ModBlocks.FRIDGES).indexOf(block);
    if (fridge >= 0) return String.format("fridge#%02d", fridge);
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