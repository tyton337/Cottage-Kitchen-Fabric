package com.faefeather.cottagekitchen.recipe;

import com.faefeather.cottagekitchen.CottageKitchen;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialRecipeSerializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModRecipes {
  public static final SpecialRecipeSerializer<KitchenVariantRecipe> KITCHEN_VARIANT_SERIALIZER =
      Registry.register(Registries.RECIPE_SERIALIZER, new Identifier(CottageKitchen.MOD_ID, "kitchen_variant"),
          new SpecialRecipeSerializer<>(KitchenVariantRecipe::new));

  public static final RecipeSerializer<FridgeRecipe> FRIDGE_SERIALIZER =
      Registry.register(Registries.RECIPE_SERIALIZER, new Identifier(CottageKitchen.MOD_ID, "fridge"),
          new FridgeRecipe.Serializer());

  public static void registerRecipes() {
    CottageKitchen.LOGGER.info("Registering Recipes for " + CottageKitchen.MOD_ID);
  }
}