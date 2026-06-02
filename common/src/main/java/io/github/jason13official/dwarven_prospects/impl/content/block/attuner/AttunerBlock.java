package io.github.jason13official.dwarven_prospects.impl.content.block.attuner;

import io.github.jason13official.dwarven_prospects.Constants;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

public class AttunerBlock extends Block implements EntityBlock {

  public AttunerBlock(Properties properties) {
    super(properties);
  }

  @Override
  protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {

    if (!level.isClientSide()) {
      Constants.LOG.info("AttunerBlock#useWithoutItem");
      player.openMenu(new SimpleMenuProvider((i, inventory, player1) -> new AttunerMenu(i, player1.getInventory()), Component.literal("Test")));
    }

    return super.useWithoutItem(state, level, pos, player, hitResult);
  }

  @Override
  public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
    return new AttunerTile(blockPos, blockState);
  }

  @Override
  public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
    return null;
  }
}
