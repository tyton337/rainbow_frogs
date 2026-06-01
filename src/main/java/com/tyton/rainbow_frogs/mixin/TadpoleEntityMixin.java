package com.tyton.rainbow_frogs.mixin;

import com.tyton.rainbow_frogs.RainbowFrogs;
import com.tyton.rainbow_frogs.entity.ModEntities;
import com.tyton.rainbow_frogs.entity.RainbowFrogEntity;
import com.tyton.rainbow_frogs.entity.RainbowTadpoleEntity;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.entity.passive.FrogVariant;
import net.minecraft.entity.passive.TadpoleEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TadpoleEntity.class)
public abstract class TadpoleEntityMixin {

  @Unique
  private static final TrackedData<String> MUTATION_VARIANT = DataTracker.registerData(
      TadpoleEntity.class,
      TrackedDataHandlerRegistry.STRING
  );

  @Unique
  private String rainbow_frogs$mutationVariantCache = "none";

  @Inject(method = "<init>", at = @At("TAIL"))
  private void initMutationDataSlot(EntityType<?> type, net.minecraft.world.World world, CallbackInfo ci) {
    TadpoleEntity tadpole = (TadpoleEntity) (Object) this;
    tadpole.getDataTracker().startTracking(MUTATION_VARIANT, "none");
  }

  @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
  private void writeMutationNbt(NbtCompound nbt, CallbackInfo ci) {
    nbt.putString("MutationVariant", rainbow_frogs$mutationVariantCache);
  }

  @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
  private void readMutationNbt(NbtCompound nbt, CallbackInfo ci) {
    if (nbt.contains("MutationVariant")) {
      String value = nbt.getString("MutationVariant");
      rainbow_frogs$mutationVariantCache = value;
      TadpoleEntity tadpole = (TadpoleEntity) (Object) this;
      tadpole.getDataTracker().set(MUTATION_VARIANT, value);
    }
  }

  @Inject(method = "growUp", at = @At("HEAD"), cancellable = true)
  private void handleTadpoleGrowth(CallbackInfo ci) {
    TadpoleEntity tadpole = (TadpoleEntity) (Object) this;

    if (tadpole instanceof RainbowTadpoleEntity rainbowTadpole) {
      if (rainbowTadpole.getWorld() instanceof ServerWorld serverWorld) {
        RainbowFrogEntity rainbowFrog = ModEntities.RAINBOW_FROG.create(serverWorld);
        if (rainbowFrog != null) {
          rainbowFrog.refreshPositionAndAngles(
              rainbowTadpole.getX(), rainbowTadpole.getY(), rainbowTadpole.getZ(),
              rainbowTadpole.getYaw(), rainbowTadpole.getPitch()
          );
          rainbowFrog.initialize(serverWorld,
              serverWorld.getLocalDifficulty(rainbowFrog.getBlockPos()),
              SpawnReason.CONVERSION, (EntityData) null, (NbtCompound) null);
          rainbowFrog.setAiDisabled(rainbowTadpole.isAiDisabled());

          if (rainbowTadpole.hasCustomName()) {
            rainbowFrog.setCustomName(rainbowTadpole.getCustomName());
            rainbowFrog.setCustomNameVisible(rainbowTadpole.isCustomNameVisible());
          }

          rainbowFrog.setPersistent();
          rainbowFrog.setBaby(true);

          serverWorld.spawnEntityAndPassengers(rainbowFrog);
          rainbowTadpole.discard();

          serverWorld.playSound(null,
              rainbowFrog.getX(), rainbowFrog.getY(), rainbowFrog.getZ(),
              SoundEvents.ENTITY_TADPOLE_GROW_UP, SoundCategory.NEUTRAL, 0.15F, 1.0F);

          ci.cancel();
        }
      }
      return;
    }

    if (tadpole.getWorld() instanceof ServerWorld serverWorld) {
      String variantString = rainbow_frogs$mutationVariantCache;

      if (!"none".equals(variantString) && !variantString.isEmpty()) {
        FrogEntity frog = EntityType.FROG.create(serverWorld);
        if (frog != null) {
          frog.refreshPositionAndAngles(
              tadpole.getX(), tadpole.getY(), tadpole.getZ(),
              tadpole.getYaw(), tadpole.getPitch()
          );

          var frogVariantRegistry = serverWorld.getRegistryManager().get(RegistryKeys.FROG_VARIANT);
          var targetKey = RegistryKey.of(
              RegistryKeys.FROG_VARIANT,
              new Identifier(RainbowFrogs.MOD_ID, variantString)
          );
          FrogVariant chosenVariant = frogVariantRegistry.get(targetKey);
          frog.setVariant(chosenVariant != null ? chosenVariant : FrogVariant.TEMPERATE);

          if (tadpole.hasCustomName()) {
            frog.setCustomName(tadpole.getCustomName());
            frog.setCustomNameVisible(tadpole.isCustomNameVisible());
          }
          frog.setPersistent();

          serverWorld.spawnEntityAndPassengers(frog);
          tadpole.discard();
          ci.cancel();
        }
      }
    }
  }
}