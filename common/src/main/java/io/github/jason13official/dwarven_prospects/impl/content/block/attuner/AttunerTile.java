package io.github.jason13official.dwarven_prospects.impl.content.block.attuner;

import io.github.jason13official.dwarven_prospects.impl.registry.ModTiles;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class AttunerTile extends BlockEntity {

  public AttunerTile(BlockPos pos, BlockState blockState) {
    super(ModTiles.ATTUNER, pos, blockState);
  }
}
