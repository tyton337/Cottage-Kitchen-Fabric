package com.faefeather.cottagekitchen.item;

import com.faefeather.cottagekitchen.CottageKitchen;
import com.faefeather.cottagekitchen.sound.ModSounds;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.item.MusicDiscItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
  public static final Item COTTAGE_KITCHEN_MUSIC_DISC = registerDisc("cottage_kitchen", ModSounds.COTTAGE_KITCHEN, 78);
  public static final Item PEACE_MUSIC_DISC = registerDisc("peace", ModSounds.PEACE, 73);
  public static final Item SAUDADE_MUSIC_DISC = registerDisc("saudade", ModSounds.SAUDADE, 116);
  public static final Item SUNDAY_MUSIC_DISC = registerDisc("sunday", ModSounds.SUNDAY, 37);
  public static final Item THE_JOURNEY_BEGINS_MUSIC_DISC = registerDisc("the_journey_begins",
      ModSounds.THE_JOURNEY_BEGINS, 92);
  public static final Item THE_JOURNEY_HOME_MUSIC_DISC = registerDisc("the_journey_home", ModSounds.THE_JOURNEY_HOME,
      144);
  public static final Item VELLICHOR_MUSIC_DISC = registerDisc("vellichor", ModSounds.VELLICHOR, 35);

  private static Item registerDisc(String name, SoundEvent sound, int lengthInSeconds) {
    Item disc = new MusicDiscItem(15, sound, new FabricItemSettings().maxCount(1).rarity(Rarity.RARE), lengthInSeconds);
    return Registry.register(Registries.ITEM, new Identifier(CottageKitchen.MOD_ID, name), disc);
  }

  public static void registerModItems() {
    CottageKitchen.LOGGER.info("Registering Mod Items for " + CottageKitchen.MOD_ID);
  }
}