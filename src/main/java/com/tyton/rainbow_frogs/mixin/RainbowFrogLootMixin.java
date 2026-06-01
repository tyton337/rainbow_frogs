package com.tyton.rainbow_frogs.mixin;

import com.tyton.rainbow_frogs.block.ModBlocks;
import com.tyton.rainbow_frogs.entity.RainbowFrogEntity;
import com.tyton.rainbow_frogs.variant.ModVariants;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MagmaCubeEntity;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.entity.passive.FrogVariant;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class RainbowFrogLootMixin {

  @Inject(method = "onDeath", at = @At("HEAD"))
  private void interceptMagmaCubeDeath(DamageSource damageSource, CallbackInfo ci) {
    LivingEntity victim = (LivingEntity) (Object) this;

    if (victim instanceof MagmaCubeEntity) {
      var attacker = damageSource.getAttacker();

      if (victim.getWorld() instanceof ServerWorld serverWorld) {
        ItemStack froglightToDrop = null;

        if (attacker instanceof RainbowFrogEntity rainbowFrog) {
          int roll = rainbowFrog.getRandom().nextInt(6);
          switch (roll) {
            case 0 -> froglightToDrop = new ItemStack(ModBlocks.VERMILLION_FROGLIGHT_BLOCK);
            case 1 -> froglightToDrop = new ItemStack(Items.OCHRE_FROGLIGHT);
            case 2 -> froglightToDrop = new ItemStack(ModBlocks.GOLDENROD_FROGLIGHT_BLOCK);
            case 3 -> froglightToDrop = new ItemStack(Items.VERDANT_FROGLIGHT);
            case 4 -> froglightToDrop = new ItemStack(ModBlocks.CERULEAN_FROGLIGHT_BLOCK);
            default -> froglightToDrop = new ItemStack(Items.PEARLESCENT_FROGLIGHT);
          }
        }
        else if (attacker instanceof FrogEntity standardFrog) {
          var frogVariantRegistry = serverWorld.getRegistryManager().get(RegistryKeys.FROG_VARIANT);
          FrogVariant blueVariantInstance = frogVariantRegistry.get(ModVariants.BLUE_POISON_DART);
          FrogVariant redVariantInstance = frogVariantRegistry.get(ModVariants.RED_POISON);
          FrogVariant yellowVariantInstance = frogVariantRegistry.get(ModVariants.BUMBLEBEE);

          if (standardFrog.getVariant().equals(blueVariantInstance)) {
            froglightToDrop = new ItemStack(ModBlocks.CERULEAN_FROGLIGHT_BLOCK);
          } else if (standardFrog.getVariant().equals(redVariantInstance)) {
            froglightToDrop = new ItemStack(ModBlocks.VERMILLION_FROGLIGHT_BLOCK);
          } else if (standardFrog.getVariant().equals(yellowVariantInstance)) {
            froglightToDrop = new ItemStack(ModBlocks.GOLDENROD_FROGLIGHT_BLOCK);
          }
        }

        if (froglightToDrop != null) {
          ItemEntity itemEntity = new ItemEntity(
              serverWorld,
              victim.getX(),
              victim.getY(),
              victim.getZ(),
              froglightToDrop
          );
          itemEntity.setToDefaultPickupDelay();
          serverWorld.spawnEntity(itemEntity);
        }
      }
    }
  }

  @Inject(method = "dropXp", at = @At("HEAD"), cancellable = true)
  private void cancelMagmaCubeXp(CallbackInfo ci) {
    LivingEntity victim = (LivingEntity) (Object) this;

    if (victim instanceof MagmaCubeEntity) {
      var attacker = victim.getPrimeAdversary();

      if (attacker != null) {
        if (attacker instanceof RainbowFrogEntity) {
          ci.cancel();
        }
        else if (attacker instanceof FrogEntity standardFrog && victim.getWorld() instanceof ServerWorld serverWorld) {
          var frogVariantRegistry = serverWorld.getRegistryManager().get(RegistryKeys.FROG_VARIANT);
          FrogVariant blueVariantInstance = frogVariantRegistry.get(ModVariants.BLUE_POISON_DART);
          FrogVariant redVariantInstance = frogVariantRegistry.get(ModVariants.RED_POISON);
          FrogVariant yellowVariantInstance = frogVariantRegistry.get(ModVariants.BUMBLEBEE);

          if (standardFrog.getVariant().equals(blueVariantInstance) ||
              standardFrog.getVariant().equals(redVariantInstance) ||
              standardFrog.getVariant().equals(yellowVariantInstance)) {
            ci.cancel();
          }
        }
      }
    }
  }
}