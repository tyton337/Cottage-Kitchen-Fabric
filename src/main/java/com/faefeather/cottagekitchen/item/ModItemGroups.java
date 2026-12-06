package com.faefeather.cottagekitchen.item;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.block.ModBlocks;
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

import java.util.Comparator;
import java.util.function.Predicate;


public class ModItemGroups {
  public static final ItemGroup BOARDS_PANELS_GROUP = register("cottagekitchen.boards_panels",
      "creativetab.cottagekitchen.boards_panels", ModBlocks.BOARDS_MAGENTA,
      ModItemGroups::isBoardOrPanel, false);

  public static final ItemGroup TILES_GROUP = register("cottagekitchen.tiles",
      "creativetab.cottagekitchen.tiles", ModBlocks.TILE_WARPED_NETHER_BRICK_RED,
      ModItemGroups::isTile, false);

  public static final ItemGroup COTTAGE_KITCHEN_GROUP = register("cottagekitchen",
      "creativetab.cottagekitchen", ModBlocks.OVERGROWN_COBBLESTONE,
      path -> !isBoardOrPanel(path) && !isTile(path), true);

  private static boolean isBoardOrPanel(String path) {
    return path.startsWith("boards_") || path.startsWith("panel_");
  }

  private static boolean isTile(String path) {
    return path.startsWith("tile_") || path.startsWith("large_tile_");
  }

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
                  .sorted(Comparator.comparing((Block block) -> Registries.BLOCK.getId(block).getPath()))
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