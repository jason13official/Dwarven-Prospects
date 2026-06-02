package io.github.jason13official.dwarven_prospects;

import io.github.jason13official.dwarven_prospects.impl.registry.ModBlocks;
import io.github.jason13official.dwarven_prospects.impl.registry.ModComponents;
import io.github.jason13official.dwarven_prospects.impl.registry.ModEntities;
import io.github.jason13official.dwarven_prospects.impl.registry.ModItems;
import io.github.jason13official.dwarven_prospects.impl.registry.ModMenus;
import io.github.jason13official.dwarven_prospects.impl.registry.ModParticles;
import io.github.jason13official.dwarven_prospects.impl.registry.ModTabs;
import io.github.jason13official.dwarven_prospects.impl.registry.ModTiles;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public class DwarvenProspectsFabric implements ModInitializer {

  @Override
  public void onInitialize() {

    DwarvenProspects.preInit();

    // preserve ordering of fields in BuiltInRegistries
    bind(BuiltInRegistries.BLOCK, ModBlocks::register);
    bind(BuiltInRegistries.ENTITY_TYPE, ModEntities::register);
    bind(BuiltInRegistries.ITEM, ModItems::register);
    bind(BuiltInRegistries.PARTICLE_TYPE, ModParticles::register);
    bind(BuiltInRegistries.BLOCK_ENTITY_TYPE, ModTiles::register);
    bind(BuiltInRegistries.MENU, ModMenus::register);
    bind(BuiltInRegistries.CREATIVE_MODE_TAB, ModTabs::register);
    bind(BuiltInRegistries.DATA_COMPONENT_TYPE, ModComponents::register);

    DwarvenProspects.init();
  }

  public <T> void bind(Registry<T> registry, Consumer<BiConsumer<T, ResourceLocation>> source) {
    source.accept((t, id) -> Registry.register(registry, id, t));
  }
}
