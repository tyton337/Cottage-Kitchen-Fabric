package com.faefeather.cottagekitchen.recipe;

import com.faefeather.cottagekitchen.block.custom.FridgeBlock;
import com.google.gson.JsonObject;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.ShapedRecipe;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;


public class FridgeRecipe extends ShapedRecipe {
  public FridgeRecipe(ShapedRecipe base) {
    super(base.getId(), base.getGroup(), base.getCategory(), base.getWidth(), base.getHeight(),
        base.getIngredients(), base.getOutput(DynamicRegistryManager.EMPTY), base.showNotification());
  }

  @Override
  public ItemStack craft(RecipeInputInventory inv, DynamicRegistryManager registryManager) {
    ItemStack result = super.craft(inv, registryManager);
    for (int i = 0; i < inv.size(); i++) {
      if (inv.getStack(i).isOf(Items.GOLD_NUGGET)) {
        result.getOrCreateSubNbt("BlockStateTag").putString("handle", FridgeBlock.Handle.GOLD.asString());
        break;
      }
    }
    return result;
  }

  @Override
  public RecipeSerializer<?> getSerializer() {
    return ModRecipes.FRIDGE_SERIALIZER;
  }

  public static class Serializer implements RecipeSerializer<FridgeRecipe> {
    @Override
    public FridgeRecipe read(Identifier id, JsonObject json) {
      return new FridgeRecipe(RecipeSerializer.SHAPED.read(id, json));
    }

    @Override
    public FridgeRecipe read(Identifier id, PacketByteBuf buf) {
      return new FridgeRecipe(RecipeSerializer.SHAPED.read(id, buf));
    }

    @Override
    public void write(PacketByteBuf buf, FridgeRecipe recipe) {
      RecipeSerializer.SHAPED.write(buf, recipe);
    }
  }

  public static Consumer<RecipeJsonProvider> asFridgeRecipe(Consumer<RecipeJsonProvider> exporter) {
    return provider -> exporter.accept(new RecipeJsonProvider() {
      @Override
      public void serialize(JsonObject json) {
        provider.serialize(json);
      }

      @Override
      public Identifier getRecipeId() {
        return provider.getRecipeId();
      }

      @Override
      public RecipeSerializer<?> getSerializer() {
        return ModRecipes.FRIDGE_SERIALIZER;
      }

      @Override
      public @Nullable JsonObject toAdvancementJson() {
        return provider.toAdvancementJson();
      }

      @Override
      public @Nullable Identifier getAdvancementId() {
        return provider.getAdvancementId();
      }
    });
  }
}