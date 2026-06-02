package io.github.jason13official.dwarven_prospects.impl.registry;

import io.github.jason13official.dwarven_prospects.DwarvenProspects;
import io.github.jason13official.dwarven_prospects.impl.content.block.attuner.AttunerMenu;
import java.util.function.BiConsumer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

public class ModMenus {

  public static MenuType<AttunerMenu> ATTUNER;

  public static void register(BiConsumer<MenuType<?>, ResourceLocation> consumer) {

    ATTUNER = new MenuType<>(AttunerMenu::new, FeatureFlags.VANILLA_SET);
    consumer.accept(ATTUNER, DwarvenProspects.id("attuner"));
  }
}
