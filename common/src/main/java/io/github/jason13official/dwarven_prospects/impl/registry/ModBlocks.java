package io.github.jason13official.dwarven_prospects.impl.registry;

import io.github.jason13official.dwarven_prospects.DwarvenProspects;
import io.github.jason13official.dwarven_prospects.impl.content.block.attuner.AttunerBlock;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class ModBlocks {

  public static Block ATTUNER;

  public static void register(BiConsumer<Block, ResourceLocation> consumer) {

    ATTUNER = construct("attuner", AttunerBlock::new, Properties.of(), consumer);
  }

  private static Block construct(String name, Function<Properties, Block> constructor, Properties properties, BiConsumer<Block, ResourceLocation> consumer) {

    ResourceLocation id = DwarvenProspects.id(name);
    Block block = constructor.apply(properties);
    consumer.accept(block, id);
    return block;
  }
}
