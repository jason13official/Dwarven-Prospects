package io.github.jason13official.dwarven_prospects.impl.registry;

import io.github.jason13official.dwarven_prospects.DwarvenProspects;
import io.github.jason13official.dwarven_prospects.impl.content.block.attuner.AttunerTile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.BlockState;

public class ModTiles {

  public static BlockEntityType<AttunerTile> ATTUNER;

  public static void register(BiConsumer<BlockEntityType<?>, ResourceLocation> consumer) {

//    ATTUNER = BlockEntityType.Builder.of(AttunerTile::new, ModBlocks.ATTUNER).build(null);
//    consumer.accept(ATTUNER, DwarvenProspects.id("attuner"));

    ATTUNER = construct("attuner",
        (blockEntitySupplier, blocks) ->
            BlockEntityType.Builder.of(blockEntitySupplier, blocks).build(null),
        AttunerTile::new,
        new Block[]{ModBlocks.ATTUNER},
        consumer);
  }

  private static <T extends BlockEntity> BlockEntityType<T> construct(
      String name,
      BiFunction<BlockEntityType.BlockEntitySupplier<T>, Block[], BlockEntityType<T>> constructor,
      BlockEntityType.BlockEntitySupplier<T> tileSupplier,
      Block[] validBlocks,
      BiConsumer<BlockEntityType<?>, ResourceLocation> consumer) {

    ResourceLocation id = DwarvenProspects.id(name);
    BlockEntityType<T> tile = constructor.apply(tileSupplier, validBlocks);
    consumer.accept(tile, id);

    return tile;
  }
}
