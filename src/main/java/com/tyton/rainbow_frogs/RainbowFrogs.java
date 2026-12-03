package com.tyton.rainbow_frogs;

import com.tyton.rainbow_frogs.block.ModBlocks;
import com.tyton.rainbow_frogs.block.entity.ModBlockEntities;
import com.tyton.rainbow_frogs.entity.ModEntities;
import com.tyton.rainbow_frogs.item.ModItemGroups;
import com.tyton.rainbow_frogs.item.ModItems;
import com.tyton.rainbow_frogs.variant.ModVariants;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RainbowFrogs implements ModInitializer {
  public static final String MOD_ID = "rainbow_frogs";

  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

  @Override
  public void onInitialize() {
    ModBlocks.registerModBlocks();
    ModBlockEntities.registerBlockEntities();
    ModItems.registerModItems();
    ModItemGroups.registerItemGroups();
    ModEntities.registerModEntities();
    ModVariants.registerVariants();
  }
}