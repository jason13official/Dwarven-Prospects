package io.github.jason13official.dwarven_prospects.impl.content.block.attuner;

import io.github.jason13official.dwarven_prospects.impl.registry.ModMenus;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

public class AttunerMenu extends AbstractContainerMenu {

  public AttunerMenu(int containerId, Inventory playerInventory) {
    super(ModMenus.ATTUNER, containerId);
  }

  @Override
  public ItemStack quickMoveStack(Player player, int i) {
    return ItemStack.EMPTY;
  }

  @Override
  public boolean stillValid(Player player) {
    return !player.isDeadOrDying();
  }
}
