package com.tyton.rainbow_frogs.block;

import com.tyton.rainbow_frogs.RainbowFrogs;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.PillarBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
  public static final Block CERULEAN_FROGLIGHT_BLOCK = registerBlock("cerulean_froglight_block",
      new PillarBlock(FabricBlockSettings.copyOf(Blocks.PEARLESCENT_FROGLIGHT).luminance(15)));
  public static final Block GOLDENROD_FROGLIGHT_BLOCK = registerBlock("goldenrod_froglight_block",
      new PillarBlock(FabricBlockSettings.copyOf(Blocks.PEARLESCENT_FROGLIGHT).luminance(15)));
  public static final Block VERMILLION_FROGLIGHT_BLOCK = registerBlock("vermillion_froglight_block",
      new PillarBlock(FabricBlockSettings.copyOf(Blocks.PEARLESCENT_FROGLIGHT).luminance(15)));
  public static final Block RAINBOW_FROGSPAWN_BLOCK = registerBlock("rainbow_frogspawn",
      new RainbowFrogspawnBlock(FabricBlockSettings.copyOf(Blocks.FROGSPAWN)));


  private static Block registerBlock(String name, Block block) {
    registerBlockItem(name, block);
    return Registry.register(Registries.BLOCK, new Identifier(RainbowFrogs.MOD_ID, name), block);
  }

  private static Item registerBlockItem(String name, Block block) {
    return Registry.register(Registries.ITEM, new Identifier(RainbowFrogs.MOD_ID, name),
        new BlockItem(block, new FabricItemSettings()));
  }

  public static void registerModBlocks() {
    RainbowFrogs.LOGGER.info("Registering Blocks for " + RainbowFrogs.MOD_ID);
  }
}
