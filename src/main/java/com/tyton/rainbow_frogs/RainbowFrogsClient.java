package com.tyton.rainbow_frogs;

import com.tyton.rainbow_frogs.block.ModBlocks;
import com.tyton.rainbow_frogs.block.entity.ModBlockEntities;
import com.tyton.rainbow_frogs.client.renderer.RainbowFrogspawnBlockEntityRenderer;
import com.tyton.rainbow_frogs.entity.ModEntities;
import com.tyton.rainbow_frogs.client.renderer.RainbowFrogRenderer;
import com.tyton.rainbow_frogs.client.renderer.RainbowTadpoleRenderer;
import com.tyton.rainbow_frogs.item.ModItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;

import java.awt.*;
import java.util.List;

public class RainbowFrogsClient implements ClientModInitializer {

  @Override
  public void onInitializeClient() {
    EntityRendererRegistry.register(ModEntities.RAINBOW_FROG, RainbowFrogRenderer::new);
    EntityRendererRegistry.register(ModEntities.RAINBOW_TADPOLE, RainbowTadpoleRenderer::new);
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.RAINBOW_FROGSPAWN_BLOCK, RenderLayer.getCutout());

    BlockEntityRendererFactories.register(
        ModBlockEntities.RAINBOW_FROGSPAWN,
        RainbowFrogspawnBlockEntityRenderer::new
    );

    ColorProviderRegistry.ITEM.register((stack, tintIndex) -> {
      if (tintIndex != 0) return 0xFFFFFF;
      float hue = (System.currentTimeMillis() % 8000) / 8000.0f;
      return Color.HSBtoRGB(hue, 1.0f, 1.0f);
    }, ModBlocks.RAINBOW_FROGSPAWN_BLOCK.asItem());

    ColorProviderRegistry.ITEM.register((stack, tintIndex) -> {
      float hue = (System.currentTimeMillis() % 8000) / 8000.0f;
      if (tintIndex == 0) {
        return Color.HSBtoRGB(hue, 1.0f, 1.0f);
      } else if (tintIndex == 1) {
        return Color.HSBtoRGB((hue + 0.5f) % 1.0f, 1.0f, 1.0f);
      }
      return 0xFFFFFF;
    }, ModItems.RAINBOW_FROG_SPAWN_EGG);

    for (Item egg : List.of(
        ModItems.TEMPERATE_FROG_SPAWN_EGG,
        ModItems.WARM_FROG_SPAWN_EGG,
        ModItems.COLD_FROG_SPAWN_EGG,
        ModItems.RED_FROG_SPAWN_EGG,
        ModItems.BLUE_FROG_SPAWN_EGG,
        ModItems.YELLOW_FROG_SPAWN_EGG
    )) {
      SpawnEggItem egg2 = (SpawnEggItem) egg;
      ColorProviderRegistry.ITEM.register(
          (stack, tintIndex) -> tintIndex == 0 ? egg2.getColor(0) : egg2.getColor(1),
          egg
      );
    }
  }
}