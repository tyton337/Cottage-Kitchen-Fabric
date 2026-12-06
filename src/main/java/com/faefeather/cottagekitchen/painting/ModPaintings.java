package com.faefeather.cottagekitchen.painting;

import com.faefeather.cottagekitchen.CottageKitchen;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModPaintings {
  public static final PaintingVariant AMETHYST_SKIES = registerPainting("amethyst_skies", new PaintingVariant(32, 32));
  public static final PaintingVariant BEST_OF_FRIENDS = registerPainting("best_of_friends", new PaintingVariant(48,
      48));
  public static final PaintingVariant BILLY_GOAT_OVERLOOK = registerPainting("billy_goat_overlook",
      new PaintingVariant(32, 32));
  public static final PaintingVariant CARAMEL_HILLS = registerPainting("caramel_hills", new PaintingVariant(32, 32));
  public static final PaintingVariant DAZZLING_NIGHT_SKY = registerPainting("dazzling_night_sky",
      new PaintingVariant(32, 32));
  public static final PaintingVariant FRIGID_VALLEY = registerPainting("frigid_valley", new PaintingVariant(32, 32));
  public static final PaintingVariant LEAVES_FROM_THE_VINE = registerPainting("leaves_from_the_vine",
      new PaintingVariant(32, 32));
  public static final PaintingVariant MIDNIGHT_HILLS = registerPainting("midnight_hills", new PaintingVariant(32, 32));
  public static final PaintingVariant PRIDE_ROCK = registerPainting("pride_rock", new PaintingVariant(32, 32));
  public static final PaintingVariant ROARING_WAVES = registerPainting("roaring_waves", new PaintingVariant(32, 32));
  public static final PaintingVariant ROSELIGHT_VALE = registerPainting("roselight_vale", new PaintingVariant(32, 32));
  public static final PaintingVariant SECOND_STAR_TO_THE_RIGHT = registerPainting("second_star_to_the_right",
      new PaintingVariant(32, 32));
  public static final PaintingVariant THE_BLIND_FOREST = registerPainting("the_blind_forest", new PaintingVariant(32,
      32));
  public static final PaintingVariant TRANS_MOUNTAIN = registerPainting("trans_mountain", new PaintingVariant(32, 32));
  public static final PaintingVariant WARRIORS_REST = registerPainting("warriors_rest", new PaintingVariant(32, 32));
  public static final PaintingVariant WITHER_CATS = registerPainting("wither_cats", new PaintingVariant(48, 48));

  public static PaintingVariant registerPainting(String name, PaintingVariant paintingVariant) {
    return Registry.register(Registries.PAINTING_VARIANT, new Identifier(CottageKitchen.MOD_ID, name), paintingVariant);
  }

  public static void registerPaintings() {
    CottageKitchen.LOGGER.info("Registering Paintings for " + CottageKitchen.MOD_ID);
  }
}
