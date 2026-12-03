package com.tyton.rainbow_frogs.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.entity.EntityType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;

public class VariantSpawnEggItem extends SpawnEggItem {

  private final Identifier variantId;

  public VariantSpawnEggItem(int primaryColor, int secondaryColor, Identifier variantId) {
    super(EntityType.FROG, primaryColor, secondaryColor, new FabricItemSettings());
    this.variantId = variantId;
  }

  @Override
  public ActionResult useOnBlock(ItemUsageContext context) {
    injectVariantNbt(context.getStack());
    return super.useOnBlock(context);
  }

  @Override
  public net.minecraft.util.TypedActionResult<ItemStack> use(net.minecraft.world.World world,
                                                             net.minecraft.entity.player.PlayerEntity user,
                                                             net.minecraft.util.Hand hand) {
    injectVariantNbt(user.getStackInHand(hand));
    return super.use(world, user, hand);
  }

  private void injectVariantNbt(ItemStack stack) {
    NbtCompound entityTag = stack.getOrCreateSubNbt("EntityTag");
    entityTag.putString("variant", variantId.toString());
  }
}