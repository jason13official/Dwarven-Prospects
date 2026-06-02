package io.github.jason13official.dwarven_prospects.impl.content.item.hammer;

import io.github.jason13official.dwarven_prospects.Constants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class HammerLogging {

  public static void useOn(UseOnContext context) {

    Level level = context.getLevel();

    if (level.isClientSide()) {
      return;
    }

    ResourceKey<Level> dimension = level.dimension();
    BlockPos clickedPos = context.getClickedPos();
    Player player = context.getPlayer();
    Direction clickedFaceDir = context.getClickedFace();

    Constants.LOG.info("ProspectorHammerItem#useOn");

    Constants.LOG.info("Dimension and Position: {} {}", dimension.location().toString(), clickedPos.toShortString());

    Constants.LOG.info("Interaction from player? {}", player != null ? player.getScoreboardName() : "N/A");

    Constants.LOG.info("Clicked Face: {}", clickedFaceDir.getSerializedName());
    Constants.LOG.info("Clicked Face Opposite: {}", clickedFaceDir.getOpposite().getSerializedName());
  }
}
