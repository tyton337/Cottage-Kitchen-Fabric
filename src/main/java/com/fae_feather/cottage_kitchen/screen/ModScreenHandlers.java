package com.fae_feather.cottage_kitchen.screen;

import com.fae_feather.cottage_kitchen.CottageKitchen;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class ModScreenHandlers {
  public static final ScreenHandlerType<StoveScreenHandler> STOVE_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(CottageKitchen.MOD_ID, "stove_cooking"),
          new ExtendedScreenHandlerType<>(StoveScreenHandler::new));
  public static final ScreenHandlerType<FridgeScreenHandler> FRIDGE_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(CottageKitchen.MOD_ID, "fridge"),
          new ExtendedScreenHandlerType<>(FridgeScreenHandler::new));
  public static final ScreenHandlerType<CabinetScreenHandler> CABINET_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(CottageKitchen.MOD_ID, "kitchen_cabinet"),
          new ExtendedScreenHandlerType<>(CabinetScreenHandler::new));
  public static final ScreenHandlerType<CounterScreenHandler> COUNTER_SCREEN_HANDLER =
      Registry.register(Registries.SCREEN_HANDLER, new Identifier(CottageKitchen.MOD_ID, "kitchen_counter"),
          new ExtendedScreenHandlerType<>(CounterScreenHandler::new));

  public static void registerScreenHandlers() {
    CottageKitchen.LOGGER.info("Registering Screen Handlers");
  }
}
