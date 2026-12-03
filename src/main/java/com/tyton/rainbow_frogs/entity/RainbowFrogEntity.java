package com.tyton.rainbow_frogs.entity;

import com.tyton.rainbow_frogs.block.ModBlocks;
import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Dynamic;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Unit;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;

public class RainbowFrogEntity extends FrogEntity {

  private int breedCheckCooldown = 0;

  public RainbowFrogEntity(EntityType<? extends FrogEntity> entityType, World world) {
    super(entityType, world);
  }

  @Override
  protected Brain.Profile<FrogEntity> createBrainProfile() {
    return Brain.createProfile(
        ImmutableList.of(MemoryModuleType.IS_PREGNANT, MemoryModuleType.BREED_TARGET, MemoryModuleType.WALK_TARGET),
        ImmutableList.of()
    );
  }

  @Override
  protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
    return this.createBrainProfile().deserialize(dynamic);
  }

  @Override
  public boolean isBreedingItem(ItemStack stack) {
    return stack.isOf(Items.SLIME_BALL);
  }

  @Override
  public void breed(ServerWorld world, AnimalEntity other) {
    this.breed(world, other, null);
    this.getBrain().remember(MemoryModuleType.IS_PREGNANT, Unit.INSTANCE);
  }

  @Override
  public void tick() {
    super.tick();

    if (this.getWorld().isClient()) return;

    if (this.breedCheckCooldown > 0) {
      this.breedCheckCooldown--;
      return;
    }

    this.breedCheckCooldown = 20;

    if (this.isInLove()) {
      this.findAndPathToPartner();
    }

    if (this.getBrain().hasMemoryModule(MemoryModuleType.IS_PREGNANT)) {
      this.findWaterAndLayEgg();
    }
  }

  private void findAndPathToPartner() {
    List<RainbowFrogEntity> nearbyPartners = this.getWorld().getEntitiesByClass(
        RainbowFrogEntity.class,
        this.getBoundingBox().expand(8.0, 4.0, 8.0),
        frog -> frog != this && frog.isInLove()
    );

    if (!nearbyPartners.isEmpty()) {
      RainbowFrogEntity partner = nearbyPartners.get(0);

      if (this.squaredDistanceTo(partner) < 2.5) {
        if (this.getWorld() instanceof ServerWorld serverWorld) {
          this.breed(serverWorld, partner);
          partner.breed(serverWorld, this);
          this.resetLoveTicks();
          partner.resetLoveTicks();
          this.getBrain().forget(MemoryModuleType.BREED_TARGET);
          partner.getBrain().forget(MemoryModuleType.BREED_TARGET);
        }
      } else {
        this.getNavigation().startMovingTo(partner, 1.25);
        partner.getNavigation().startMovingTo(this, 1.25);
      }
    }
  }

  private void findWaterAndLayEgg() {
    BlockPos currentPos = this.getBlockPos();
    BlockState spawnState = ModBlocks.RAINBOW_FROGSPAWN_BLOCK.getDefaultState();

    if (ModBlocks.RAINBOW_FROGSPAWN_BLOCK.canPlaceAt(spawnState, this.getWorld(), currentPos)) {
      this.executeEggPlacement(currentPos);
      return;
    }

    BlockPos waterTarget = null;
    for (BlockPos targetPos : BlockPos.iterate(currentPos.add(-8, -2, -8), currentPos.add(8, 2, 8))) {
      if (ModBlocks.RAINBOW_FROGSPAWN_BLOCK.canPlaceAt(spawnState, this.getWorld(), targetPos)) {
        waterTarget = targetPos;
        break;
      }
    }

    if (waterTarget != null) {
      if (currentPos.getSquaredDistance(waterTarget) <= 4.0) {
        this.executeEggPlacement(waterTarget);
      } else {
        this.getNavigation().startMovingTo(waterTarget.getX(), waterTarget.getY(), waterTarget.getZ(), 1.15);
      }
    }
  }

  private void executeEggPlacement(BlockPos targetPos) {
    if (this.getWorld() instanceof ServerWorld serverWorld) {
      if (serverWorld.getBlockState(targetPos).isAir() || serverWorld.getBlockState(targetPos).isOf(Blocks.WATER)) {
        serverWorld.setBlockState(targetPos, ModBlocks.RAINBOW_FROGSPAWN_BLOCK.getDefaultState(), 3);

        serverWorld.playSound(null, this.getX(), this.getY(), this.getZ(),
            SoundEvents.ENTITY_FROG_LAY_SPAWN, SoundCategory.NEUTRAL, 1.0F, 1.0F);

        this.getBrain().forget(MemoryModuleType.IS_PREGNANT);
        this.getNavigation().stop();
      }
    }
  }
}