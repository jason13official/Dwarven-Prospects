package io.github.jason13official.dwarven_prospects.platform.services;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;

public interface IRegistryHelper {

  CreativeModeTab.Builder tabBuilder();

  // <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void menuScreen(MenuType<? extends M> menuType, MenuScreens.ScreenConstructor<M, U> screenConstructor);
}
