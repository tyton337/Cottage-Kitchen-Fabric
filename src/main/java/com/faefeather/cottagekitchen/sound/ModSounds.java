package com.faefeather.cottagekitchen.sound;

import com.faefeather.cottagekitchen.CottageKitchen;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {

  public static final SoundEvent COTTAGE_KITCHEN = registerSoundEvent("cottage_kitchen");
  public static final SoundEvent PEACE = registerSoundEvent("peace");
  public static final SoundEvent SAUDADE = registerSoundEvent("saudade");
  public static final SoundEvent SUNDAY = registerSoundEvent("sunday");
  public static final SoundEvent THE_JOURNEY_BEGINS = registerSoundEvent("the_journey_begins");
  public static final SoundEvent THE_JOURNEY_HOME = registerSoundEvent("the_journey_home");
  public static final SoundEvent VELLICHOR = registerSoundEvent("vellichor");

  private static SoundEvent registerSoundEvent(String name) {
    Identifier id = new Identifier(CottageKitchen.MOD_ID, name);
    return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
  }

  public static void registerSounds() {
    CottageKitchen.LOGGER.info("Registering Sounds for " + CottageKitchen.MOD_ID);
  }
}
