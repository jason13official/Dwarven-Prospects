package io.github.jason13official.dwarven_prospects;

import net.minecraft.resources.ResourceLocation;

public class DwarvenProspects {

  public static void preInit() {
  }

  public static void init() {
  }

  public static ResourceLocation id(String path) {

    return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, path);
  }
}