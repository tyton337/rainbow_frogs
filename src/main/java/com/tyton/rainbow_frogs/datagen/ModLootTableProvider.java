package com.tyton.rainbow_frogs.datagen;

import com.tyton.rainbow_frogs.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;


public class ModLootTableProvider extends FabricBlockLootTableProvider {
  public ModLootTableProvider(FabricDataOutput dataOutput) {
    super(dataOutput);
  }

  @Override
  public void generate() {
    addDrop(ModBlocks.CERULEAN_FROGLIGHT_BLOCK);
    addDrop(ModBlocks.GOLDENROD_FROGLIGHT_BLOCK);
    addDrop(ModBlocks.VERMILLION_FROGLIGHT_BLOCK);
    addDrop(ModBlocks.RAINBOW_FROGSPAWN_BLOCK, dropsWithSilkTouch(ModBlocks.RAINBOW_FROGSPAWN_BLOCK));

  }
}
