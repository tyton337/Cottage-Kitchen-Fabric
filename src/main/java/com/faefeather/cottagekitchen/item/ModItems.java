package com.faefeather.cottagekitchen.item;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.sound.ModSounds;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.minecraft.item.Item;
import net.minecraft.item.MusicDiscItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
  public static final Item COTTAGE_KITCHEN_MUSIC_DISC = registerItem("cottage_kitchen", new MusicDiscItem(15, ModSounds.COTTAGE_KITCHEN, new FabricItemSettings().maxCount(1), 78));
  public static final Item PEACE_MUSIC_DISC = registerItem("peace", new MusicDiscItem(15, ModSounds.PEACE, new FabricItemSettings().maxCount(1), 73));
  public static final Item SAUDADE_MUSIC_DISC = registerItem("saudade", new MusicDiscItem(15, ModSounds.SAUDADE, new FabricItemSettings().maxCount(1), 116));
  public static final Item SUNDAY_MUSIC_DISC = registerItem("sunday", new MusicDiscItem(15, ModSounds.SUNDAY, new FabricItemSettings().maxCount(1), 37));
  public static final Item THE_JOURNEY_BEGINS_MUSIC_DISC = registerItem("the_journey_begins", new MusicDiscItem(15, ModSounds.THE_JOURNEY_BEGINS, new FabricItemSettings().maxCount(1), 92));
  public static final Item THE_JOURNEY_HOME_MUSIC_DISC = registerItem("the_journey_home", new MusicDiscItem(15, ModSounds.THE_JOURNEY_HOME, new FabricItemSettings().maxCount(1), 144));
  public static final Item VELLICHOR_MUSIC_DISC = registerItem("vellichor", new MusicDiscItem(15, ModSounds.VELLICHOR, new FabricItemSettings().maxCount(1), 35));

  private static void addItemsToIngredientTabItemGroup(FabricItemGroupEntries entries) {
  }

  private static Item registerItem(String name, Item item) {
    return Registry.register(Registries.ITEM, new Identifier(CottageKitchen.MOD_ID, name), item);
  }

  public static void registerModItems() {
    CottageKitchen.LOGGER.info("Registering Mod Items for " + CottageKitchen.MOD_ID);
  }
}
