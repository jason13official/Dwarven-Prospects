package io.github.jason13official.dwarven_prospects;

import net.fabricmc.api.ClientModInitializer;

public class DwarvenProspectsClientFabric implements ClientModInitializer {

  @Override
  public void onInitializeClient() {

    DwarvenProspectsClient.preInitClient();

    DwarvenProspectsClient.initClient();
  }
}
