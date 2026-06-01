package com.tyton.rainbow_frogs.block.entity;

import com.tyton.rainbow_frogs.RainbowFrogs;
import com.tyton.rainbow_frogs.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
  public static final BlockEntityType<RainbowFrogspawnBlockEntity> RAINBOW_FROGSPAWN = Registry.register(
      Registries.BLOCK_ENTITY_TYPE, new Identifier(RainbowFrogs.MOD_ID, "rainbow_frogspawn"),
      FabricBlockEntityTypeBuilder.create(RainbowFrogspawnBlockEntity::new,
          ModBlocks.RAINBOW_FROGSPAWN_BLOCK).build(null));

  public static void registerBlockEntities() {
    RainbowFrogs.LOGGER.info("Registering Block Entities for " + RainbowFrogs.MOD_ID);
  }
}