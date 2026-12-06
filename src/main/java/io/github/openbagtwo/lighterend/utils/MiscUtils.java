package io.github.openbagtwo.lighterend.utils;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;

public class MiscUtils {

  public static Boolean replaceableOrPlant(BlockState state) {
    final Block block = state.getBlock();

    if (state.getPistonPushReaction() == PushReaction.POPPED && block.defaultDestroyTime() == 0) {
      return true;
    }

    if (state.getSounds().isPresent()) {
      var sound = state.getSounds().get();
      if (sound == BlockSoundSets.GRASS
          || sound == BlockSoundSets.WET_GRASS
          || sound == BlockSoundSets.CROP
          || sound == BlockSoundSets.CAVE_VINES
      ) {
        return true;
      }
    }

    return state.canBeReplaced();
  }
}
