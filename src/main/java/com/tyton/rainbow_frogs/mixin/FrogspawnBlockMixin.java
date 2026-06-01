package com.tyton.rainbow_frogs.mixin;

import com.tyton.rainbow_frogs.util.PendingMutations;
import net.minecraft.block.FrogspawnBlock;
import net.minecraft.entity.passive.TadpoleEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(FrogspawnBlock.class)
public class FrogspawnBlockMixin {

  @Inject(method = "hatch", at = @At("TAIL"))
  private void tagMutationTadpoles(ServerWorld world, BlockPos pos, Random random, CallbackInfo ci) {
    String mutationTag = PendingMutations.consume(pos);
    if (mutationTag == null) return;

    List<TadpoleEntity> newTadpoles = world.getEntitiesByClass(
        TadpoleEntity.class,
        new Box(pos).expand(2, 2, 2),
        tadpole -> true
    );
    for (TadpoleEntity tadpole : newTadpoles) {
      NbtCompound nbt = new NbtCompound();
      nbt.putString("MutationVariant", mutationTag);
      tadpole.readCustomDataFromNbt(nbt);
    }
  }
}