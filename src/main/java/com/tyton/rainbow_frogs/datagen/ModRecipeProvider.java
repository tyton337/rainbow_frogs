package com.tyton.rainbow_frogs.datagen;

import com.tyton.rainbow_frogs.block.ModBlocks;
import com.tyton.rainbow_frogs.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.util.Identifier;

import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
  public ModRecipeProvider(FabricDataOutput output) {
    super(output);
  }

  @Override
  public void generate(Consumer<RecipeJsonProvider> exporter) {
    ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.RAINBOW_TADPOLE_BUCKET, 1)
        .pattern("R G")
        .pattern("OTB")
        .pattern("Y V")
        .input('R', ModBlocks.VERMILLION_FROGLIGHT_BLOCK)
        .input('O', Items.OCHRE_FROGLIGHT)
        .input('Y', ModBlocks.GOLDENROD_FROGLIGHT_BLOCK)
        .input('T', Items.TADPOLE_BUCKET)
        .input('G', Items.VERDANT_FROGLIGHT)
        .input('B', ModBlocks.CERULEAN_FROGLIGHT_BLOCK)
        .input('V', Items.PEARLESCENT_FROGLIGHT)
        .criterion("has_tadpole_bucket", conditionsFromItem(Items.TADPOLE_BUCKET))
        .offerTo(exporter, new Identifier(getRecipeName(ModItems.RAINBOW_TADPOLE_BUCKET)));
  }
}
