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
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(Constants.MOD_ID)
public class DwarvenProspectsNeoForge {

  public static IEventBus EVENT_BUS;

  public DwarvenProspectsNeoForge(IEventBus modEventBus) {

    EVENT_BUS = modEventBus; // earliest

    DwarvenProspects.preInit(); // before registration (i.e. config)

    // preserve ordering of fields in BuiltInRegistries
    bind(Registries.BLOCK, ModBlocks::register);
    bind(Registries.ENTITY_TYPE, ModEntities::register);
    bind(Registries.ITEM, ModItems::register);
    bind(Registries.PARTICLE_TYPE, ModParticles::register);
    bind(Registries.BLOCK_ENTITY_TYPE, ModTiles::register);
    bind(Registries.MENU, ModMenus::register);
    bind(Registries.CREATIVE_MODE_TAB, ModTabs::register);
    bind(Registries.DATA_COMPONENT_TYPE, ModComponents::register);

    modEventBus.addListener((Consumer<FMLCommonSetupEvent>) event -> {
      // after registration (i.e. entity attributes)
      DwarvenProspects.init();
    });

    // last
    if (FMLLoader.getDist() == Dist.CLIENT) {
      new DwarvenProspectsClientNeoForge(modEventBus);
    }
  }

  public <T> void bind(ResourceKey<Registry<T>> registry, Consumer<BiConsumer<T, ResourceLocation>> source) {
    EVENT_BUS.addListener((Consumer<RegisterEvent>) event -> {
      if (registry.equals(event.getRegistryKey())) {
        source.accept((t, id) -> event.register(registry, id, () -> t));
      }
    });
  }
}