package com.tyton.rainbow_frogs.client.renderer;

import com.tyton.rainbow_frogs.RainbowFrogs;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.FrogEntityModel;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.util.Identifier;

public class RainbowFrogRenderer extends AbstractRainbowRenderer<FrogEntity, FrogEntityModel<FrogEntity>> {
  private static final String TEXTURE_FILTER = "rainbow_frog_base";
  private static final Identifier BASE_TEXTURE = new Identifier(RainbowFrogs.MOD_ID, "textures/entity/frog" +
      "/rainbow_frog_base.png");

  public RainbowFrogRenderer(EntityRendererFactory.Context context) {
    super(context, new FrogEntityModel<>(context.getPart(EntityModelLayers.FROG)), 0.3F, TEXTURE_FILTER);
    this.addFeature(new RainbowFrogOverlayLayer(this));
  }

  @Override
  public Identifier getTexture(FrogEntity frogEntity) {
    return BASE_TEXTURE;
  }
}