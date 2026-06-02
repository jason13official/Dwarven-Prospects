package io.github.jason13official.dwarven_prospects.impl.content.item.hammer;

import io.github.jason13official.dwarven_prospects.platform.Services;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

public class ProspectorHammerItem extends Item {

  public ProspectorHammerItem(Properties properties) {
    super(properties);
  }

  @Override
  public InteractionResult useOn(UseOnContext context) {

    if (Services.PLATFORM.isDevelopmentEnvironment()) {
      HammerLogging.useOn(context);
    }

    if (context.getPlayer() != null) {
      Player player = context.getPlayer();
      context.getLevel().playSound(player, player.blockPosition().above(), SoundEvents.BELL_BLOCK, SoundSource.MASTER, 0.4f, 0.2f);
      context.getLevel().playSound(player, player.blockPosition().above(), SoundEvents.BELL_RESONATE, SoundSource.MASTER, 0.4f, 0.2f);
      context.getPlayer().getCooldowns().addCooldown(this, 40);
    }

    return InteractionResult.SUCCESS;
  }

}
