package io.github.jason13official.dwarven_prospects;

import java.util.function.Consumer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

public class DwarvenProspectsClientNeoForge {

  public DwarvenProspectsClientNeoForge(IEventBus modEventBus) {

    DwarvenProspectsClient.preInitClient();

    modEventBus.addListener((Consumer<FMLCommonSetupEvent>) event -> {
      DwarvenProspectsClient.initClient();
    });

    modEventBus.addListener((Consumer<RegisterMenuScreensEvent>) event -> {
      DwarvenProspectsClient.registerMenuScreens(event::register);
    });
  }
}
