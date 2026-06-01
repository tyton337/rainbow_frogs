package com.tyton.rainbow_frogs.datagen;

import com.tyton.rainbow_frogs.RainbowFrogs;
import com.tyton.rainbow_frogs.block.ModBlocks;
import com.tyton.rainbow_frogs.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.*;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {
  public ModModelProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
    registerCustomFroglight(blockStateModelGenerator, ModBlocks.CERULEAN_FROGLIGHT_BLOCK, "cerulean_froglight");
    registerCustomFroglight(blockStateModelGenerator, ModBlocks.GOLDENROD_FROGLIGHT_BLOCK, "goldenrod_froglight");
    registerCustomFroglight(blockStateModelGenerator, ModBlocks.VERMILLION_FROGLIGHT_BLOCK, "vermillion_froglight");

    Identifier blockModelId = ModelIds.getBlockModelId(ModBlocks.RAINBOW_FROGSPAWN_BLOCK);

    String particleTexture = "rainbow_frogs:block/rainbow_frogspawn";
    blockStateModelGenerator.modelCollector.accept(blockModelId, () -> {
      com.google.gson.JsonObject model = new com.google.gson.JsonObject();
      model.addProperty("parent", "minecraft:block/block");
      com.google.gson.JsonObject textures = new com.google.gson.JsonObject();
      textures.addProperty("particle", particleTexture);
      model.add("textures", textures);
      return model;
    });
    blockStateModelGenerator.blockStateCollector.accept(
        VariantsBlockStateSupplier.create(ModBlocks.RAINBOW_FROGSPAWN_BLOCK,
            BlockStateVariant.create().put(VariantSettings.MODEL, blockModelId)
        )
    );
  }

  @Override
  public void generateItemModels(ItemModelGenerator itemModelGenerator) {
    itemModelGenerator.register(ModItems.RAINBOW_TADPOLE_BUCKET, Models.HANDHELD);

    List<Item> spawnEggs = List.of(
        ModItems.TEMPERATE_FROG_SPAWN_EGG,
        ModItems.WARM_FROG_SPAWN_EGG,
        ModItems.COLD_FROG_SPAWN_EGG,
        ModItems.RED_FROG_SPAWN_EGG,
        ModItems.BLUE_FROG_SPAWN_EGG,
        ModItems.YELLOW_FROG_SPAWN_EGG,
        ModItems.RAINBOW_FROG_SPAWN_EGG
    );
    registerCustomSpawnEgg(spawnEggs, itemModelGenerator);

    new Model(
        Optional.of(new Identifier("minecraft", "item/generated")),
        Optional.empty(),
        TextureKey.LAYER0
    ).upload(
        ModelIds.getItemModelId(ModBlocks.RAINBOW_FROGSPAWN_BLOCK.asItem()),
        TextureMap.layer0(new Identifier(RainbowFrogs.MOD_ID, "block/rainbow_frogspawn")),
        itemModelGenerator.writer
    );
  }

  private void registerCustomFroglight(BlockStateModelGenerator generator, Block block, String baseName) {
    TextureMap textures = new TextureMap()
        .put(TextureKey.END, new Identifier(RainbowFrogs.MOD_ID, "block/" + baseName + "_top"))
        .put(TextureKey.SIDE, new Identifier(RainbowFrogs.MOD_ID, "block/" + baseName + "_side"));

    Identifier modelId = Models.CUBE_COLUMN.upload(block, textures, generator.modelCollector);

    generator.blockStateCollector.accept(
        BlockStateModelGenerator.createAxisRotatedBlockState(block, modelId)
    );
  }

  private void registerCustomSpawnEgg(List<Item> items, ItemModelGenerator itemModelGenerator) {
    Model spawnEggModel = new Model(
        Optional.of(new Identifier("minecraft", "item/template_spawn_egg")),
        Optional.empty()
    );
    for (Item item : items) {
      spawnEggModel.upload(
          ModelIds.getItemModelId(item),
          new TextureMap(),
          itemModelGenerator.writer
      );
    }
  }
}
