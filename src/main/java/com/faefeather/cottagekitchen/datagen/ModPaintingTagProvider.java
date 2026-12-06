package com.faefeather.cottagekitchen.datagen;

import com.faefeather.cottagekitchen.CottageKitchen;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.PaintingVariantTags;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;


public class ModPaintingTagProvider extends FabricTagProvider<PaintingVariant> {
  private static final String[] PAINTINGS = {
      "amethyst_skies", "best_of_friends", "billy_goat_overlook", "caramel_hills", "dazzling_night_sky",
      "frigid_valley",
      "leaves_from_the_vine", "midnight_hills", "pride_rock", "roaring_waves", "roselight_vale",
      "second_star_to_the_right", "the_blind_forest", "trans_mountain", "warriors_rest", "wither_cats"
  };

  public ModPaintingTagProvider(FabricDataOutput output,
                                CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
    super(output, RegistryKeys.PAINTING_VARIANT, registriesFuture);
  }

  @Override
  protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
    var tag = getOrCreateTagBuilder(PaintingVariantTags.PLACEABLE);
    for (String name : PAINTINGS) {
      tag.add(RegistryKey.of(RegistryKeys.PAINTING_VARIANT, new Identifier(CottageKitchen.MOD_ID, name)));
    }
  }
}