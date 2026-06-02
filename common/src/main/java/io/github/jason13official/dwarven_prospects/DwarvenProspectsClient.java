package io.github.jason13official.dwarven_prospects;

import io.github.jason13official.dwarven_prospects.impl.content.block.attuner.AttunerMenu;
import io.github.jason13official.dwarven_prospects.impl.content.block.attuner.client.AttunerScreen;
import io.github.jason13official.dwarven_prospects.impl.registry.ModMenus;
import java.util.function.BiConsumer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.world.inventory.MenuType;

public class DwarvenProspectsClient {

  public static void preInitClient() {
  }

  public static void initClient() {
  }

  @SuppressWarnings("all")
  public static void registerMenuScreens(BiConsumer<MenuType, MenuScreens.ScreenConstructor> consumer) {
    consumer.accept(ModMenus.ATTUNER, (m, i, c) -> new AttunerScreen((AttunerMenu) m, i, c));
  }
}