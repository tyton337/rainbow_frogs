package com.tyton.rainbow_frogs.variant;

import com.tyton.rainbow_frogs.RainbowFrogs;
import net.minecraft.entity.passive.FrogVariant;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModVariants {
  public static final RegistryKey<FrogVariant> BLUE_POISON_DART = RegistryKey.of(
      RegistryKeys.FROG_VARIANT,
      new Identifier(RainbowFrogs.MOD_ID, "blue_poison_dart")
  );
  public static final RegistryKey<FrogVariant> RED_POISON = RegistryKey.of(
      RegistryKeys.FROG_VARIANT,
      new Identifier(RainbowFrogs.MOD_ID, "red_poison")
  );
  public static final RegistryKey<FrogVariant> BUMBLEBEE = RegistryKey.of(
      RegistryKeys.FROG_VARIANT,
      new Identifier(RainbowFrogs.MOD_ID, "bumblebee")
  );

  public static void registerVariants() {
    RainbowFrogs.LOGGER.info("Registering Frog Variants for " + RainbowFrogs.MOD_ID);

    registerFrogVariant(BLUE_POISON_DART, "blue_poison_dart");
    registerFrogVariant(RED_POISON, "red_poison");
    registerFrogVariant(BUMBLEBEE, "bumblebee");
  }

  private static void registerFrogVariant(RegistryKey<FrogVariant> variant, String name) {
    Registry.register(
        Registries.FROG_VARIANT,
        variant,
        new FrogVariant(new Identifier(RainbowFrogs.MOD_ID, "textures/entity/frog/" + name + ".png"))
    );
  }

}
