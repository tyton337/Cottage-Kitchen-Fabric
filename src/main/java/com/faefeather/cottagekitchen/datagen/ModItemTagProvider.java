package com.faefeather.cottagekitchen.datagen;

import com.faefeather.cottagekitchen.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
  public ModItemTagProvider(FabricDataOutput output,
                            CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
    super(output, completableFuture);
  }

  @Override
  protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
    getOrCreateTagBuilder(ItemTags.MUSIC_DISCS)
        .add(ModItems.COTTAGE_KITCHEN_MUSIC_DISC)
        .add(ModItems.PEACE_MUSIC_DISC)
        .add(ModItems.SAUDADE_MUSIC_DISC)
        .add(ModItems.SUNDAY_MUSIC_DISC)
        .add(ModItems.THE_JOURNEY_BEGINS_MUSIC_DISC)
        .add(ModItems.THE_JOURNEY_HOME_MUSIC_DISC)
        .add(ModItems.VELLICHOR_MUSIC_DISC)
    ;

    getOrCreateTagBuilder(ItemTags.CREEPER_DROP_MUSIC_DISCS)
        .add(ModItems.COTTAGE_KITCHEN_MUSIC_DISC)
        .add(ModItems.PEACE_MUSIC_DISC)
        .add(ModItems.SAUDADE_MUSIC_DISC)
        .add(ModItems.SUNDAY_MUSIC_DISC)
        .add(ModItems.THE_JOURNEY_BEGINS_MUSIC_DISC)
        .add(ModItems.THE_JOURNEY_HOME_MUSIC_DISC)
        .add(ModItems.VELLICHOR_MUSIC_DISC)
    ;
  }
}
