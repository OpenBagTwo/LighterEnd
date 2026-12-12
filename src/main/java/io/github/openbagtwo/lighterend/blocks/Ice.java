package io.github.openbagtwo.lighterend.blocks;

import io.github.openbagtwo.lighterend.registries.LighterEndBlocks;
import java.util.Arrays;
import java.util.List;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class Ice {

  public final String baseName;
  public final Block baseBlock;
  public final Block bricks;
  public final Block brickStairs;
  public final Block brickSlab;
  public final Block brickWall;
  public final Block chiseled;
  public final Block pedestal;
  public final List<Block> blocks;
  private final MapColor mapColor;

  public Ice(String name, MapColor mapColor) {
    this.baseName = name;
    this.mapColor = mapColor;

    baseBlock = LighterEndBlocks.register(baseName, settings -> new Block(
            settings
                .mapColor(this.mapColor)
                .instrument(NoteBlockInstrument.CHIME)
                .friction(0.95F)
                .strength(0.75F)
                .sound(BlockSoundSets.BRITTLE_ICE)
                .requiresCorrectToolForDrops()
                .noOcclusion()
        )
    );

    bricks = LighterEndBlocks.register(baseName + "_bricks",
        settings -> new Block(this.applyBrickSettings(settings))
    );
    brickStairs = LighterEndBlocks.register(
        baseName + "_brick_stairs",
        settings -> new StairBlock(
            bricks.defaultBlockState(),
            this.applyBrickSettings(settings).isViewBlocking(Blocks.NEAR_PLANE_INTERSECTS_OUTLINE)
        )
    );
    brickSlab = LighterEndBlocks.register(baseName + "_brick_slab",
        settings -> new SlabBlock(
            this.applyBrickSettings(settings).isViewBlocking(Blocks.NEAR_PLANE_INTERSECTS_BOUNDS))
    );
    brickWall = LighterEndBlocks.register(baseName + "_brick_wall",
        settings -> new WallBlock(this.applyBrickSettings(settings).forceSolidOn())
    );
    chiseled = LighterEndBlocks.register("chiseled_" + baseName,
        settings -> new Block(this.applyBrickSettings(settings))
    );
    pedestal = LighterEndBlocks.register(baseName + "_pedestal",
        settings -> new Pedestal(applyBrickSettings(settings))
    );
    blocks = Arrays.asList(
        baseBlock, bricks, brickStairs, brickSlab, brickWall, pedestal, chiseled
    );
  }


  private Properties applyBrickSettings(Properties settings) {
    return settings
        .instrument(NoteBlockInstrument.CHIME)
        .requiresCorrectToolForDrops()
        .friction(0.55F)
        .strength(0.88F)
        .sound(BlockSoundSets.PACKED_ICE)
        .mapColor(this.mapColor);
  }

}
