package com.tyton.rainbow_frogs.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;

public class RainbowFrogspawnBlockEntity extends BlockEntity {
  public RainbowFrogspawnBlockEntity(BlockPos pos, BlockState state) {
    super(ModBlockEntities.RAINBOW_FROGSPAWN, pos, state);
  }
}