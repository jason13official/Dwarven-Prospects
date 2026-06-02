package io.github.jason13official.dwarven_prospects;

import java.util.function.Consumer;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

public class DwarvenProspectsClientNeoForge {

  public DwarvenProspectsClientNeoForge(IEventBus modEventBus) {

    DwarvenProspectsClient.preInitClient();

    modEventBus.addListener((Consumer<FMLCommonSetupEvent>) event -> {
      DwarvenProspectsClient.initClient();
    });
  }
}
