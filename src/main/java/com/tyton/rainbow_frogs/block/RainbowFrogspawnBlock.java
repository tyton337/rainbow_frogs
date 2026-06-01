package com.tyton.rainbow_frogs.block;

import com.tyton.rainbow_frogs.block.entity.RainbowFrogspawnBlockEntity;
import com.tyton.rainbow_frogs.entity.ModEntities;
import com.tyton.rainbow_frogs.entity.RainbowTadpoleEntity;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.FrogspawnBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.Nullable;

public class RainbowFrogspawnBlock extends FrogspawnBlock implements BlockEntityProvider {

  public RainbowFrogspawnBlock(Settings settings) {
    super(settings);
  }

  @Nullable
  @Override
  public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
    return new RainbowFrogspawnBlockEntity(pos, state);
  }

  @Override
  public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
    if (!this.canPlaceAt(state, world, pos)) {
      this.breakWithoutDrop(world, pos);
    } else {
      this.customHatch(world, pos, random);
    }
  }

  private void customHatch(ServerWorld world, BlockPos pos, Random random) {
    this.breakWithoutDrop(world, pos);
    world.playSound((PlayerEntity) null, pos, SoundEvents.BLOCK_FROGSPAWN_HATCH, SoundCategory.BLOCKS, 1.0F, 1.0F);
    this.spawnRainbowTadpoles(world, pos, random);
  }

  private void breakWithoutDrop(ServerWorld world, BlockPos pos) {
    world.breakBlock(pos, false);
  }

  private void spawnRainbowTadpoles(ServerWorld world, BlockPos pos, Random random) {
    int maxBoundExclusive = 6;
    int minBoundInclusive = 2;
    int i = random.nextInt(maxBoundExclusive - minBoundInclusive) + minBoundInclusive;

    for (int j = 1; j <= i; ++j) {
      RainbowTadpoleEntity tadpole = ModEntities.RAINBOW_TADPOLE.create(world);
      if (tadpole != null) {
        double d = (double) pos.getX() + this.getCustomSpawnOffset(random);
        double e = (double) pos.getZ() + this.getCustomSpawnOffset(random);

        int k = random.nextBetweenExclusive(1, 361);

        tadpole.refreshPositionAndAngles(d, (double) pos.getY() - 0.5F, e, (float) k, 0.0F);
        tadpole.setPersistent();
        world.spawnEntity(tadpole);
      }
    }
  }

  private double getCustomSpawnOffset(Random random) {
    float tadpoleWidth = 0.4F;
    double d = (double) (tadpoleWidth / 2.0F);
    return MathHelper.clamp(random.nextDouble(), d, 1.0D - d);
  }
}