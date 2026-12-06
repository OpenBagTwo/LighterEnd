package io.github.openbagtwo.lighterend.blocks;

import io.github.openbagtwo.lighterend.registries.LighterEndBlockEntities;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.ShelfRenderer;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;
import net.minecraft.core.WritableRegistry;

public class BlockEntityRenderer {

  public static void initialize() {

    WritableRegistry<BlockEntityRendererProvider<?, ?>> blockEntityRenderer =
        (WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER;

    BlockEntityRenderers.register(
        blockEntityRenderer,
        LighterEndBlockEntities.SIGN,
        StandingSignRenderer::new
    );
    BlockEntityRenderers.register(
        blockEntityRenderer,
        LighterEndBlockEntities.HANGING_SIGN,
        HangingSignRenderer::new
    );
    BlockEntityRenderers.register(
        blockEntityRenderer,
        LighterEndBlockEntities.SHELF,
        ShelfRenderer::new
    );
    BlockEntityRenderers.register(
        blockEntityRenderer,
        LighterEndBlockEntities.PEDESTAL,
        PedestalRenderer::new
    );
  }

}
