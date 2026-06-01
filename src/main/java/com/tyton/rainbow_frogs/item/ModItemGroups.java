package com.tyton.rainbow_frogs.item;

import com.tyton.rainbow_frogs.RainbowFrogs;
import com.tyton.rainbow_frogs.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
  public static final ItemGroup RAINBOW_FROGS_GROUP = Registry.register(Registries.ITEM_GROUP,
      new Identifier(RainbowFrogs.MOD_ID, "ruby"),
      FabricItemGroup.builder().displayName(Text.translatable("itemgroup.rainbow_frogs.rainbow_frogs_group"))
          .icon(() -> new ItemStack(ModBlocks.CERULEAN_FROGLIGHT_BLOCK)).entries((displayContext, entries) -> {
            entries.add(ModBlocks.CERULEAN_FROGLIGHT_BLOCK);
            entries.add(ModBlocks.GOLDENROD_FROGLIGHT_BLOCK);
            entries.add(ModBlocks.VERMILLION_FROGLIGHT_BLOCK);
            entries.add(ModBlocks.RAINBOW_FROGSPAWN_BLOCK);
            entries.add(ModItems.RAINBOW_TADPOLE_BUCKET);
            entries.add(ModItems.TEMPERATE_FROG_SPAWN_EGG);
            entries.add(ModItems.WARM_FROG_SPAWN_EGG);
            entries.add(ModItems.COLD_FROG_SPAWN_EGG);
            entries.add(ModItems.RED_FROG_SPAWN_EGG);
            entries.add(ModItems.BLUE_FROG_SPAWN_EGG);
            entries.add(ModItems.YELLOW_FROG_SPAWN_EGG);
            entries.add(ModItems.RAINBOW_FROG_SPAWN_EGG);
          }).build());


  public static void registerItemGroups() {
    RainbowFrogs.LOGGER.info("Registering Item Group for " + RainbowFrogs.MOD_ID);
  }
}
