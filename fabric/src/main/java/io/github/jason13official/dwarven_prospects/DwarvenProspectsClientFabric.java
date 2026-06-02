package io.github.jason13official.dwarven_prospects;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;

public class DwarvenProspectsClientFabric implements ClientModInitializer {

  @Override
  public void onInitializeClient() {

    DwarvenProspectsClient.preInitClient();

    DwarvenProspectsClient.initClient();

    // MenuScreens.register(ModMenus.ATTUNER, AttunerScreen::new);
    DwarvenProspectsClient.registerMenuScreens(MenuScreens::register);
  }
}
