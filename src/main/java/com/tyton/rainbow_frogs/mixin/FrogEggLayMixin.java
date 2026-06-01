package com.tyton.rainbow_frogs.mixin;

import com.tyton.rainbow_frogs.entity.RainbowFrogEntity;
import com.tyton.rainbow_frogs.util.PendingMutations;
import com.tyton.rainbow_frogs.variant.ModVariants;
import net.minecraft.block.Blocks;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.entity.passive.FrogVariant;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FrogEntity.class)
public class FrogEggLayMixin {

  @Unique
  private FrogVariant rainbow_frogs$mateVariant = null;

  @Unique
  private boolean rainbow_frogs$wasPregnant = false;

  @Unique
  private String rainbow_frogs$pendingMateVariantId = null;

  @Inject(method = "breed", at = @At("HEAD"))
  private void captureMateVariant(ServerWorld world, AnimalEntity other, CallbackInfo ci) {
    FrogEntity frog = (FrogEntity) (Object) this;
    if (frog instanceof RainbowFrogEntity) return;
    if (other instanceof FrogEntity mate) {
      rainbow_frogs$mateVariant = mate.getVariant();
    }
  }

  @Inject(method = "tick", at = @At("TAIL"))
  private void detectEggLay(CallbackInfo ci) {
    FrogEntity frog = (FrogEntity) (Object) this;
    if (frog instanceof RainbowFrogEntity) return;
    if (!(frog.getWorld() instanceof ServerWorld serverWorld)) return;

    if (rainbow_frogs$mateVariant == null && rainbow_frogs$pendingMateVariantId != null && !rainbow_frogs$pendingMateVariantId.isEmpty()) {
      try {
        Identifier variantId = new Identifier(rainbow_frogs$pendingMateVariantId);
        var registry = serverWorld.getRegistryManager().get(RegistryKeys.FROG_VARIANT);
        rainbow_frogs$mateVariant = registry.get(RegistryKey.of(RegistryKeys.FROG_VARIANT, variantId));
        rainbow_frogs$pendingMateVariantId = null;
      } catch (Exception e) {
        rainbow_frogs$pendingMateVariantId = null;
      }
    }

    boolean isPregnantNow = frog.getBrain().hasMemoryModule(
        MemoryModuleType.IS_PREGNANT
    );

    if (rainbow_frogs$wasPregnant && !isPregnantNow && rainbow_frogs$mateVariant != null) {
      FrogVariant myVariant = frog.getVariant();
      FrogVariant mateVariant = rainbow_frogs$mateVariant;
      rainbow_frogs$mateVariant = null;

      BlockPos origin = frog.getBlockPos();
      for (BlockPos candidate : BlockPos.iterate(
          origin.add(-3, -1, -3), origin.add(3, 1, 3))) {
        if (!serverWorld.getBlockState(candidate).isOf(Blocks.FROGSPAWN)) continue;
        if (PendingMutations.hasTag(candidate)) continue;

        Registry<FrogVariant> registry = serverWorld.getRegistryManager()
            .get(RegistryKeys.FROG_VARIANT);
        String tag = resolveTag(registry, myVariant, mateVariant);
        if (tag != null) {
          PendingMutations.set(candidate.toImmutable(), tag);
        }
        break;
      }
    }

    rainbow_frogs$wasPregnant = isPregnantNow;
  }

  @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
  private void savePregnancyState(NbtCompound nbt, CallbackInfo ci) {
    if ((FrogEntity)(Object)this instanceof RainbowFrogEntity) return;
    nbt.putBoolean("rainbow_frogs$wasPregnant", rainbow_frogs$wasPregnant);
    if (rainbow_frogs$mateVariant != null) {
      FrogEntity frog = (FrogEntity) (Object) this;
      if (frog.getWorld() instanceof ServerWorld serverWorld) {
        var registry = serverWorld.getRegistryManager().get(RegistryKeys.FROG_VARIANT);
        registry.getKey(rainbow_frogs$mateVariant).ifPresent(key ->
            nbt.putString("rainbow_frogs$mateVariant", key.getValue().toString())
        );
      }
    }
  }

  @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
  private void loadPregnancyState(NbtCompound nbt, CallbackInfo ci) {
    if ((FrogEntity)(Object)this instanceof RainbowFrogEntity) return;
    if (nbt.contains("rainbow_frogs$wasPregnant")) {
      rainbow_frogs$wasPregnant = nbt.getBoolean("rainbow_frogs$wasPregnant");
    }
    if (nbt.contains("rainbow_frogs$mateVariant")) {
      rainbow_frogs$pendingMateVariantId = nbt.getString("rainbow_frogs$mateVariant");
    }
  }

  private String resolveTag(Registry<FrogVariant> registry, FrogVariant a, FrogVariant b) {
    FrogVariant cold = FrogVariant.COLD;
    FrogVariant warm = FrogVariant.WARM;
    FrogVariant temperate = FrogVariant.TEMPERATE;

    FrogVariant blueDart  = registry.get(ModVariants.BLUE_POISON_DART);
    FrogVariant redPoison = registry.get(ModVariants.RED_POISON);
    FrogVariant bumblebee = registry.get(ModVariants.BUMBLEBEE);

    if (hasParent(a, b, blueDart))  return "blue_poison_dart";
    if (hasParent(a, b, redPoison)) return "red_poison";
    if (hasParent(a, b, bumblebee)) return "bumblebee";

    if (matchesPair(a, b, cold, warm))       return "blue_poison_dart";
    if (matchesPair(a, b, warm, temperate))  return "red_poison";
    if (matchesPair(a, b, cold, temperate))  return "bumblebee";

    return null;
  }

  private boolean matchesPair(FrogVariant a, FrogVariant b, FrogVariant x, FrogVariant y) {
    return (a.equals(x) && b.equals(y)) || (a.equals(y) && b.equals(x));
  }

  private boolean hasParent(FrogVariant a, FrogVariant b, FrogVariant target) {
    return target != null && (a.equals(target) || b.equals(target));
  }
}