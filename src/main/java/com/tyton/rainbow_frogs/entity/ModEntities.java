package com.tyton.rainbow_frogs.entity;

import com.tyton.rainbow_frogs.RainbowFrogs;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.passive.FishEntity;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
  public static final EntityType<RainbowFrogEntity> RAINBOW_FROG = Registry.register(
      Registries.ENTITY_TYPE,
      new Identifier(RainbowFrogs.MOD_ID, "rainbow_frog"),
      FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, RainbowFrogEntity::new)
          .dimensions(EntityDimensions.changing(0.5f, 0.5f))
          .build()
  );

  public static final EntityType<RainbowTadpoleEntity> RAINBOW_TADPOLE = Registry.register(
      Registries.ENTITY_TYPE,
      new Identifier(RainbowFrogs.MOD_ID, "rainbow_tadpole"),
      FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, RainbowTadpoleEntity::new)
          .dimensions(EntityDimensions.changing(0.5f, 0.5f))
          .build()
  );

  public static void registerModEntities() {
    RainbowFrogs.LOGGER.info("Registering Entities for " + RainbowFrogs.MOD_ID);
    FabricDefaultAttributeRegistry.register(ModEntities.RAINBOW_FROG, FrogEntity.createFrogAttributes());
    FabricDefaultAttributeRegistry.register(ModEntities.RAINBOW_TADPOLE, FishEntity.createFishAttributes());

  }

}
