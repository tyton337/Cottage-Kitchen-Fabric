package com.fae_feather.cottage_kitchen.datagen;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import com.fae_feather.cottage_kitchen.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Block;
import net.minecraft.block.SlabBlock;
import net.minecraft.data.server.recipe.CraftingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.data.server.recipe.SingleItemRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
  public ModRecipeProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generate(Consumer<RecipeJsonProvider> exporter) {
    offerKitchenRecipes(exporter);
    offerStoveRecipes(exporter);
    offerFridgeRecipes(exporter);
    offerRangeHoodRecipes(exporter);
    offerCurtainRecipes(exporter);
    offerTileRecipes(exporter);
    offerWallpaperRecipes(exporter);
  }

  private static Identifier recipeId(Block block) {
    return recipeId(block, "");
  }

  private static Identifier recipeId(Block block, String suffix) {
    return new Identifier(CottageKitchen.MOD_ID, getRecipeName(block) + suffix);
  }

  private static Block block(String path) {
    Identifier id = new Identifier(CottageKitchen.MOD_ID, path);
    if (!Registries.BLOCK.containsId(id)) throw new IllegalStateException("No block registered as " + id);
    return Registries.BLOCK.get(id);
  }

  private static <T extends CraftingRecipeJsonBuilder> T unlockedBy(T builder, ItemConvertible... items) {
    for (ItemConvertible item : items) {
      builder.criterion(hasItem(item), conditionsFromItem(item));
    }
    return builder;
  }

  //Kitchen Cabinets, Counters & Sinks
  private static final Ingredient ANY_COPPER = Ingredient.ofItems(Items.COPPER_BLOCK, Items.CUT_COPPER,
      Items.EXPOSED_COPPER, Items.EXPOSED_CUT_COPPER, Items.OXIDIZED_COPPER, Items.OXIDIZED_CUT_COPPER,
      Items.WAXED_COPPER_BLOCK, Items.WAXED_CUT_COPPER, Items.WAXED_EXPOSED_COPPER, Items.WAXED_EXPOSED_CUT_COPPER,
      Items.WAXED_OXIDIZED_COPPER, Items.WAXED_OXIDIZED_CUT_COPPER, Items.WAXED_WEATHERED_COPPER,
      Items.WAXED_WEATHERED_CUT_COPPER, Items.WEATHERED_COPPER, Items.WEATHERED_CUT_COPPER);

  private record KitchenWood(String name, Item slab, Ingredient accent, Item accentUnlock, Item cabinetHandle,
                             Item sinkHandle) {
    KitchenWood(String name, Item slab, Item accent, Item cabinetHandle, Item sinkHandle) {
      this(name, slab, Ingredient.ofItems(accent), accent, cabinetHandle, sinkHandle);
    }

    Item[] unlocks(Item... extra) {
      List<Item> items = new ArrayList<>(List.of(slab));
      for (Item item : extra) {
        if (item != null) items.add(item);
      }
      if (accentUnlock != null) items.add(accentUnlock);
      return items.toArray(Item[]::new);
    }
  }

  private static final KitchenWood[] KITCHEN_WOODS = {
      new KitchenWood("acacia", Items.ACACIA_SLAB, ANY_COPPER, null, Items.GOLD_NUGGET, Items.GOLD_NUGGET),
      new KitchenWood("birch", Items.BIRCH_SLAB, Items.QUARTZ_BLOCK, Items.GOLD_NUGGET, Items.IRON_NUGGET),
      new KitchenWood("cherry", Items.CHERRY_SLAB, Items.MAGENTA_TERRACOTTA, Items.IRON_NUGGET, Items.GOLD_NUGGET),
      new KitchenWood("crimson", Items.CRIMSON_SLAB, Items.NETHER_BRICK, Items.GOLD_NUGGET, Items.GOLD_NUGGET),
      new KitchenWood("dark_oak", Items.DARK_OAK_SLAB, Items.POLISHED_BLACKSTONE, Items.IRON_NUGGET,
          Items.GOLD_NUGGET),
      new KitchenWood("jungle", Items.JUNGLE_SLAB, Items.LIME_TERRACOTTA, Items.GOLD_NUGGET, Items.GOLD_NUGGET),
      new KitchenWood("mangrove", Items.MANGROVE_SLAB, Items.BROWN_TERRACOTTA, Items.GOLD_NUGGET, Items.GOLD_NUGGET),
      new KitchenWood("oak", Items.OAK_SLAB, Items.LIGHT_BLUE_TERRACOTTA, Items.GOLD_NUGGET, Items.GOLD_NUGGET),
      new KitchenWood("spruce", Items.SPRUCE_SLAB, Items.YELLOW_TERRACOTTA, Items.COAL, Items.GOLD_NUGGET),
      new KitchenWood("warped", Items.WARPED_SLAB, Items.RED_NETHER_BRICKS, Items.GOLD_NUGGET, Items.GOLD_NUGGET)};

  private void offerKitchenRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (KitchenWood wood : KITCHEN_WOODS) {
      offerKitchenBlock(exporter, block("kitchen_cabinet_" + wood.name()), wood, wood.cabinetHandle(), null,
          " S ", "GOG", " S ");
      offerKitchenBlock(exporter, block("kitchen_corner_cabinet_" + wood.name()), wood, wood.cabinetHandle(), null,
          "S S", "GOG", "S S");
      offerKitchenBlock(exporter, block("kitchen_counter_" + wood.name()), wood, Items.GOLD_NUGGET, null,
          "SSS", "GOG");
      offerKitchenBlock(exporter, block("kitchen_corner_counter_" + wood.name()), wood, null, null,
          "SSS", " O ");
      offerKitchenBlock(exporter, block("kitchen_sink_" + wood.name()), wood, wood.sinkHandle(), Items.CAULDRON,
          "SSS", "GOG", " C ");
    }
  }

  private static void offerKitchenBlock(Consumer<RecipeJsonProvider> exporter, Block target, KitchenWood wood,
                                        Item handle, Item cauldron, String... pattern) {
    ShapedRecipeJsonBuilder builder = ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, target, 4);
    for (String row : pattern) builder.pattern(row);
    builder.input('S', wood.slab());
    if (handle != null) builder.input('G', handle);
    builder.input('O', wood.accent());
    if (cauldron != null) builder.input('C', cauldron);
    List<Item> unlocks = new ArrayList<>(List.of(wood.unlocks(handle)));
    if (cauldron != null) unlocks.add(cauldron);
    unlockedBy(builder, unlocks.toArray(Item[]::new)).offerTo(exporter, recipeId(target));
  }

  //Kitchen Stoves
  private static final Item[] STOVE_BODY_MATERIALS = {Items.IRON_INGOT, Items.CHARCOAL, Items.QUARTZ};
  private static final Item[] STOVE_TRIM_MATERIALS = {Items.GOLD_INGOT, Items.AMETHYST_SHARD, Items.DIAMOND,
      Items.EMERALD, Items.LAPIS_LAZULI, Items.REDSTONE};

  private void offerStoveRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (int body = 0; body < ModBlocks.KITCHEN_STOVES_BY_BODY.length; body++) {
      Block[] bodyStoves = ModBlocks.KITCHEN_STOVES_BY_BODY[body];
      Item material = STOVE_BODY_MATERIALS[body];
      unlockedBy(ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, bodyStoves[0], 1)
          .pattern(" M ")
          .pattern("MSM")
          .pattern(" M ")
          .input('M', material)
          .input('S', Items.SMOKER), material, Items.SMOKER)
          .offerTo(exporter, recipeId(bodyStoves[0]));

      for (int trim = 0; trim < bodyStoves.length; trim++) {
        Block target = bodyStoves[trim];
        Block[] others = Arrays.stream(bodyStoves).filter(stove -> stove != target).toArray(Block[]::new);
        unlockedBy(ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, target, 1)
            .input(Ingredient.ofItems(others))
            .input(STOVE_TRIM_MATERIALS[trim]), STOVE_TRIM_MATERIALS[trim])
            .offerTo(exporter, recipeId(target, "_from_trim"));
      }
    }
  }

  //Fridges
  private static final Item[] FRIDGE_BODY_MATERIALS = {Items.QUARTZ, Items.IRON_NUGGET, Items.CHARCOAL};
  private static final Ingredient ANY_NUGGET = Ingredient.ofItems(Items.IRON_NUGGET, Items.GOLD_NUGGET);
  private static final Item[] FRIDGE_HANDLE_MATERIALS = {Items.IRON_INGOT, Items.GOLD_INGOT};

  private void offerFridgeRecipes(Consumer<RecipeJsonProvider> exporter) {
    Block[][] fridges = ModBlocks.FRIDGES_BY_BODY;
    for (int body = 0; body < fridges.length; body++) {
      Item material = FRIDGE_BODY_MATERIALS[body];
      Ingredient top = material == Items.IRON_NUGGET ? ANY_NUGGET : Ingredient.ofItems(material);
      Block base = fridges[body][0];
      unlockedBy(ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, base, 1)
          .pattern("MMM")
          .pattern("ICN")
          .pattern("BCB")
          .input('M', top)
          .input('I', Items.IRON_INGOT)
          .input('N', ANY_NUGGET)
          .input('C', Items.CHEST)
          .input('B', Items.ICE), material, Items.CHEST)
          .offerTo(exporter, recipeId(base));

      for (int handle = 0; handle < fridges[body].length; handle++) {
        Block target = fridges[body][handle];
        int h = handle;
        Block[] others = Arrays.stream(fridges).map(row -> row[h]).filter(fridge -> fridge != target)
            .toArray(Block[]::new);
        unlockedBy(ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, target, 1)
            .pattern("MFM")
            .input('M', material)
            .input('F', Ingredient.ofItems(others)), material)
            .offerTo(exporter, recipeId(target, "_from_fridge"));

        Block other = fridges[body][1 - handle];
        unlockedBy(ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, target, 1)
            .input(other)
            .input(FRIDGE_HANDLE_MATERIALS[handle]), other)
            .offerTo(exporter, recipeId(target, "_from_handle"));
      }
    }
  }

  //Range Hoods
  private static final Item[] RANGE_HOOD_MATERIALS = {Items.QUARTZ, Items.IRON_INGOT, Items.CHARCOAL};

  private void offerRangeHoodRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (int i = 0; i < ModBlocks.RANGE_HOODS.length; i++) {
      Block target = ModBlocks.RANGE_HOODS[i];
      Item material = RANGE_HOOD_MATERIALS[i];
      unlockedBy(ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, target, 1)
          .pattern(" M ")
          .pattern(" M ")
          .pattern("MGM")
          .input('M', material)
          .input('G', Items.GLASS_PANE), material, Items.GLASS_PANE)
          .offerTo(exporter, recipeId(target));
    }
  }

  //Wallpapers
  private static final Map<String, Item[]> FLORAL_WALLPAPERS = Map.ofEntries(
      Map.entry("black", new Item[]{Items.DANDELION, Items.BLACK_DYE}),
      Map.entry("blue", new Item[]{Items.CORNFLOWER, Items.BLUE_DYE}),
      Map.entry("gray", new Item[]{Items.AZURE_BLUET, Items.GRAY_DYE}),
      Map.entry("green", new Item[]{Items.PEONY, Items.GREEN_DYE}),
      Map.entry("magenta", new Item[]{Items.LILAC, Items.MAGENTA_DYE}),
      Map.entry("purple", new Item[]{Items.LILY_OF_THE_VALLEY, Items.PURPLE_DYE}),
      Map.entry("red", new Item[]{Items.POPPY, Items.RED_DYE}),
      Map.entry("white", new Item[]{Items.BLUE_ORCHID, Items.WHITE_DYE}));

  private static final Map<String, Item> FRUITY_WALLPAPERS = Map.ofEntries(
      Map.entry("lemon", Items.YELLOW_DYE),
      Map.entry("lime", Items.LIME_DYE),
      Map.entry("orange", Items.ORANGE_DYE),
      Map.entry("strawberry", Items.PINK_DYE));

  private void offerWallpaperRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (int i = 0; i < ModBlocks.FLORAL_WALLPAPERS.length; i++) {
      offerWallpaper(exporter, ModBlocks.FLORAL_WALLPAPERS[i],
          wallpaperMaterial(FLORAL_WALLPAPERS, ModBlocks.FLORAL_WALLPAPER_COLOURS[i]));
    }
    for (int i = 0; i < ModBlocks.FRUITY_WALLPAPERS.length; i++) {
      offerWallpaper(exporter, ModBlocks.FRUITY_WALLPAPERS[i],
          wallpaperMaterial(FRUITY_WALLPAPERS, ModBlocks.FRUITY_WALLPAPER_FRUITS[i]));
    }
    offerWallpaper(exporter, ModBlocks.MUSHROOM_WALLPAPER, Items.BLACK_DYE, Items.RED_MUSHROOM);
  }

  private static <T> T wallpaperMaterial(Map<String, T> materials, String name) {
    T material = materials.get(name);
    if (material == null) throw new IllegalStateException("No wallpaper recipe ingredients for " + name);
    return material;
  }

  private static void offerWallpaper(Consumer<RecipeJsonProvider> exporter, Block target, Item... extras) {
    ShapelessRecipeJsonBuilder builder = ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, target, 4)
        .input(Items.PAPER);
    for (Item item : extras) builder.input(item);
    unlockedBy(builder, Items.PAPER);
    unlockedBy(builder, extras).offerTo(exporter, recipeId(target));
  }

  //Tiles
  private static final Map<String, Item> TILE_MATERIALS = Map.ofEntries(
      Map.entry("amethyst", Items.AMETHYST_SHARD),
      Map.entry("black", Items.BLACK_DYE),
      Map.entry("blue", Items.BLUE_DYE),
      Map.entry("brown", Items.BROWN_DYE),
      Map.entry("crimson", Items.CRIMSON_FUNGUS),
      Map.entry("cyan", Items.CYAN_DYE),
      Map.entry("diamond", Items.DIAMOND),
      Map.entry("emerald", Items.EMERALD),
      Map.entry("gold", Items.GOLD_INGOT),
      Map.entry("gray", Items.GRAY_DYE),
      Map.entry("green", Items.GREEN_DYE),
      Map.entry("light_blue", Items.LIGHT_BLUE_DYE),
      Map.entry("light_gray", Items.LIGHT_GRAY_DYE),
      Map.entry("lime", Items.LIME_DYE),
      Map.entry("magenta", Items.MAGENTA_DYE),
      Map.entry("nether_brick", Items.NETHER_BRICK),
      Map.entry("nether_brick_red", Items.RED_NETHER_BRICKS),
      Map.entry("orange", Items.ORANGE_DYE),
      Map.entry("pink", Items.PINK_DYE),
      Map.entry("purple", Items.PURPLE_DYE),
      Map.entry("red", Items.RED_DYE),
      Map.entry("warped", Items.WARPED_FUNGUS),
      Map.entry("white", Items.WHITE_DYE),
      Map.entry("yellow", Items.YELLOW_DYE));

  private void offerTileRecipes(Consumer<RecipeJsonProvider> exporter) {
    for (Block block : Registries.BLOCK) {
      Identifier id = Registries.BLOCK.getId(block);
      if (!id.getNamespace().equals(CottageKitchen.MOD_ID) || block instanceof SlabBlock) continue;
      String path = id.getPath();

      if (path.startsWith("large_tile_")) {
        Item material = TILE_MATERIALS.get(path.substring("large_tile_".length()));
        if (material == null) throw new IllegalStateException("No tile material for " + path);
        unlockedBy(ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, block, 4)
            .input(Items.QUARTZ_BLOCK)
            .input(material), Items.QUARTZ_BLOCK, material)
            .offerTo(exporter, recipeId(block));
      } else if (path.startsWith("tile_")) {
        List<Item> materials = tileMaterials(path);
        ShapedRecipeJsonBuilder builder = ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, block, 4)
            .pattern("1Q")
            .pattern(materials.size() == 1 ? "Q1" : "Q2")
            .input('Q', Items.QUARTZ_SLAB);
        for (int i = 0; i < materials.size(); i++) {
          builder.input((char) ('1' + i), materials.get(i));
        }
        unlockedBy(builder, Items.QUARTZ_SLAB);
        unlockedBy(builder, materials.toArray(Item[]::new)).offerTo(exporter, recipeId(block));
      }
    }

    ModBlocks.TILE_SLABS.forEach((tile, slab) -> {
      unlockedBy(ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, slab, 6)
          .pattern("TTT")
          .input('T', tile), tile)
          .offerTo(exporter, recipeId(slab));
      unlockedBy(SingleItemRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(tile),
          RecipeCategory.BUILDING_BLOCKS, slab, 2), tile)
          .offerTo(exporter, recipeId(slab, "_from_stonecutting"));
    });
  }

  private static List<Item> tileMaterials(String path) {
    List<Item> materials = new ArrayList<>();
    String rest = path.substring("tile_".length());
    while (!rest.isEmpty()) {
      String match = null;
      for (String name : TILE_MATERIALS.keySet()) {
        if ((rest.equals(name) || rest.startsWith(name + "_")) && (match == null || name.length() > match.length())) {
          match = name;
        }
      }
      if (match == null) throw new IllegalStateException("No tile material for " + path);
      materials.add(TILE_MATERIALS.get(match));
      rest = rest.substring(Math.min(rest.length(), match.length() + 1));
    }
    if (materials.size() > 2) throw new IllegalStateException("Too many tile materials in " + path);
    return materials;
  }

  //Curtains
  private static final Item[] CURTAIN_ROD_MATERIALS = {Items.GOLD_INGOT, Items.IRON_INGOT, Items.CHARCOAL};

  private static final Map<String, Item[]> PLAID_CARPETS = Map.ofEntries(
      Map.entry("plaid_crimson", new Item[]{Items.RED_CARPET, Items.BLACK_CARPET}),
      Map.entry("plaid_cyan", new Item[]{Items.CYAN_CARPET, Items.WHITE_CARPET}),
      Map.entry("plaid_gray", new Item[]{Items.GRAY_CARPET, Items.WHITE_CARPET}),
      Map.entry("plaid_green", new Item[]{Items.GREEN_CARPET, Items.WHITE_CARPET}),
      Map.entry("plaid_light_gray", new Item[]{Items.LIGHT_GRAY_CARPET, Items.WHITE_CARPET}),
      Map.entry("plaid_magenta_green", new Item[]{Items.MAGENTA_CARPET, Items.GREEN_CARPET}),
      Map.entry("plaid_periwinkle", new Item[]{Items.LIGHT_BLUE_CARPET, Items.WHITE_CARPET}),
      Map.entry("plaid_pink", new Item[]{Items.PINK_CARPET, Items.WHITE_CARPET}),
      Map.entry("plaid_warped", new Item[]{Items.CYAN_CARPET, Items.BROWN_CARPET}),
      Map.entry("plaid_yellow", new Item[]{Items.YELLOW_CARPET, Items.WHITE_CARPET}));

  private static final Map<String, Item[]> PRINT_CARPETS = Map.ofEntries(
      Map.entry("bee", new Item[]{Items.YELLOW_CARPET, Items.BLACK_CARPET}),
      Map.entry("lace_black", new Item[]{Items.BLACK_CARPET, Items.BLACK_CARPET}),
      Map.entry("lace_white", new Item[]{Items.WHITE_CARPET, Items.WHITE_CARPET}),
      Map.entry("lemon", new Item[]{Items.WHITE_CARPET, Items.YELLOW_CARPET}),
      Map.entry("lime", new Item[]{Items.WHITE_CARPET, Items.LIME_CARPET}),
      Map.entry("orange", new Item[]{Items.WHITE_CARPET, Items.ORANGE_CARPET}),
      Map.entry("polka_dot", new Item[]{Items.YELLOW_CARPET, Items.WHITE_CARPET}),
      Map.entry("strawberry", new Item[]{Items.WHITE_CARPET, Items.RED_CARPET}));

  private void offerCurtainRecipes(Consumer<RecipeJsonProvider> exporter) {
    int rods = ModBlocks.CURTAIN_RODS.length;
    for (int p = 0; p < ModBlocks.CURTAIN_PATTERNS.length; p++) {
      String pattern = ModBlocks.CURTAIN_PATTERNS[p];
      Item[] plaid = PLAID_CARPETS.get(pattern);
      Item[] print = PRINT_CARPETS.get(pattern);
      if (plaid == null && print == null) {
        throw new IllegalStateException("No curtain recipe ingredients for pattern " + pattern);
      }
      Block[] variants = Arrays.copyOfRange(ModBlocks.CURTAINS, p * rods, (p + 1) * rods);

      for (int r = 0; r < rods; r++) {
        Block target = variants[r];
        Item rod = CURTAIN_ROD_MATERIALS[r];
        ShapedRecipeJsonBuilder builder = ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, target, 2)
            .input('I', rod);
        Item[] carpets = plaid != null ? plaid : print;
        if (plaid != null) {
          builder.pattern("AIB").pattern("B A");
        } else {
          builder.pattern("AIA").pattern("B B");
        }
        builder.input('A', carpets[0]).input('B', carpets[1]);
        unlockedBy(builder, carpets[0]).offerTo(exporter, recipeId(target));

        Block[] others = Arrays.stream(variants).filter(curtain -> curtain != target).toArray(Block[]::new);
        unlockedBy(ShapelessRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, target, 1)
            .input(Ingredient.ofItems(others))
            .input(rod), others[0])
            .offerTo(exporter, recipeId(target, "_from_rod"));
      }
    }
  }
}
