package com.tyton.rainbow_frogs.item;

import com.tyton.rainbow_frogs.RainbowFrogs;
import com.tyton.rainbow_frogs.entity.ModEntities;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.EntityBucketItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public class ModItems {
  public static final Item RAINBOW_TADPOLE_BUCKET = registerItem("rainbow_tadpole_bucket",
      new EntityBucketItem(
          ModEntities.RAINBOW_TADPOLE,
          Fluids.WATER,
          SoundEvents.ITEM_BUCKET_EMPTY_FISH,
          new FabricItemSettings().maxCount(1).recipeRemainder(Items.BUCKET)
      )
  );
  public static final Item TEMPERATE_FROG_SPAWN_EGG = registerItem("temperate_frog_spawn_egg",
      new VariantSpawnEggItem(0xCE7443, 0x4C3325,
          new Identifier("minecraft", "temperate")));

  public static final Item WARM_FROG_SPAWN_EGG = registerItem("warm_frog_spawn_egg",
      new VariantSpawnEggItem(0xD4D7D7, 0x6E6E75,
          new Identifier("minecraft", "warm")));

  public static final Item COLD_FROG_SPAWN_EGG = registerItem("cold_frog_spawn_egg",
      new VariantSpawnEggItem(0x5C9A57, 0x274A25,
          new Identifier("minecraft", "cold")));

  public static final Item RED_FROG_SPAWN_EGG = registerItem("red_poison_frog_spawn_egg",
      new VariantSpawnEggItem(0xE62A19, 0x0B0C10,
          new Identifier(RainbowFrogs.MOD_ID, "red_poison")));

  public static final Item BLUE_FROG_SPAWN_EGG = registerItem("blue_poison_dart_frog_spawn_egg",
      new VariantSpawnEggItem(0x1233D2, 0x0A0A12,
          new Identifier(RainbowFrogs.MOD_ID, "blue_poison_dart")));

  public static final Item YELLOW_FROG_SPAWN_EGG = registerItem("bumblebee_frog_spawn_egg",
      new VariantSpawnEggItem(0xF5C400, 0x111215,
          new Identifier(RainbowFrogs.MOD_ID, "bumblebee")));

  public static final Item RAINBOW_FROG_SPAWN_EGG = registerItem("rainbow_frog_spawn_egg",
      new SpawnEggItem(ModEntities.RAINBOW_FROG, 0xFFFFFF, 0xFFFFFF, new FabricItemSettings()));


  private static Item registerItem(String name, Item item) {
    return Registry.register(Registries.ITEM, new Identifier(RainbowFrogs.MOD_ID, name), item);
  }

  public static void registerModItems() {
    RainbowFrogs.LOGGER.info("Registering Items for " + RainbowFrogs.MOD_ID);
  }
}
