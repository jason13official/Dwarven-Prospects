package io.github.jason13official.dwarven_prospects.impl.registry;

import io.github.jason13official.dwarven_prospects.DwarvenProspects;
import io.github.jason13official.dwarven_prospects.impl.content.item.hammer.ProspectorHammerItem;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;

public class ModItems {

  public static Item PROSPECTOR_HAMMER;

  public static void register(BiConsumer<Item, ResourceLocation> consumer) {

    PROSPECTOR_HAMMER = construct("prospector_hammer", ProspectorHammerItem::new, new Properties(), consumer);
  }

  private static Item construct(String name, Function<Properties, Item> constructor, Properties properties, BiConsumer<Item, ResourceLocation> consumer) {

    ResourceLocation id = DwarvenProspects.id(name);
    Item item = constructor.apply(properties);
    consumer.accept(item, id);
    return item;
  }
}
