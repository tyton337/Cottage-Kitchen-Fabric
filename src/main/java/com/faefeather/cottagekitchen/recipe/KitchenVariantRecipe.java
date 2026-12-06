package com.faefeather.cottagekitchen.recipe;

import com.faefeather.cottagekitchen.block.custom.FridgeBlock;
import com.faefeather.cottagekitchen.block.custom.StoveBlock;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialCraftingRecipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;


public class KitchenVariantRecipe extends SpecialCraftingRecipe {
  public KitchenVariantRecipe(Identifier id, CraftingRecipeCategory category) {
    super(id, category);
  }

  private record Change(String property, String value, String defaultValue) {
  }

  @Nullable
  private static Change change(ItemStack appliance, ItemStack material) {
    if (!(appliance.getItem() instanceof BlockItem item)) return null;
    if (item.getBlock() instanceof StoveBlock) {
      StoveBlock.Trim trim = StoveBlock.Trim.fromItem(material.getItem());
      return trim == null ? null : new Change("trim", trim.asString(), StoveBlock.Trim.GOLD.asString());
    }
    if (item.getBlock() instanceof FridgeBlock) {
      FridgeBlock.Handle handle = FridgeBlock.Handle.fromItem(material.getItem());
      return handle == null ? null : new Change("handle", handle.asString(), FridgeBlock.Handle.IRON.asString());
    }
    return null;
  }

  @Nullable
  private static int[] find(RecipeInputInventory inv) {
    int items = 0;
    for (int i = 0; i < inv.size(); i++) {
      if (!inv.getStack(i).isEmpty()) items++;
    }
    if (items != 3) return null;

    for (int row = 0; row < inv.getHeight(); row++) {
      for (int col = 1; col < inv.getWidth() - 1; col++) {
        int middle = col + row * inv.getWidth();
        ItemStack left = inv.getStack(middle - 1);
        ItemStack right = inv.getStack(middle + 1);
        if (left.getItem() == right.getItem() && change(inv.getStack(middle), left) != null) {
          return new int[]{middle, middle - 1};
        }
      }
    }
    return null;
  }

  private static String currentValue(ItemStack appliance, Change change) {
    NbtCompound tag = appliance.getSubNbt("BlockStateTag");
    return tag != null && tag.contains(change.property()) ? tag.getString(change.property()) : change.defaultValue();
  }

  @Override
  public boolean matches(RecipeInputInventory inv, World world) {
    int[] slots = find(inv);
    if (slots == null) return false;
    ItemStack appliance = inv.getStack(slots[0]);
    Change change = change(appliance, inv.getStack(slots[1]));
    return change != null && !currentValue(appliance, change).equals(change.value());
  }

  @Override
  public ItemStack craft(RecipeInputInventory inv, DynamicRegistryManager registryManager) {
    int[] slots = find(inv);
    if (slots == null) return ItemStack.EMPTY;
    ItemStack result = inv.getStack(slots[0]).copyWithCount(1);
    Change change = change(result, inv.getStack(slots[1]));
    if (change == null) return ItemStack.EMPTY;
    result.getOrCreateSubNbt("BlockStateTag").putString(change.property(), change.value());
    return result;
  }

  @Override
  public boolean fits(int width, int height) {
    return width >= 3;
  }

  @Override
  public RecipeSerializer<?> getSerializer() {
    return ModRecipes.KITCHEN_VARIANT_SERIALIZER;
  }
}
