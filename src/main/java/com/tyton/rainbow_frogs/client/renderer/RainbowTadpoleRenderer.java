package com.tyton.rainbow_frogs.client.renderer;

import com.tyton.rainbow_frogs.RainbowFrogs;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.TadpoleEntityModel;
import net.minecraft.entity.passive.TadpoleEntity;
import net.minecraft.util.Identifier;

public class RainbowTadpoleRenderer extends AbstractRainbowRenderer<TadpoleEntity, TadpoleEntityModel<TadpoleEntity>> {
  private static final String TEXTURE_FILTER = "rainbow_tadpole";
  private static final Identifier BASE_TEXTURE = new Identifier(RainbowFrogs.MOD_ID, "textures/entity/tadpole" +
      "/rainbow_tadpole.png");

  public RainbowTadpoleRenderer(EntityRendererFactory.Context context) {
    super(context, new TadpoleEntityModel<>(context.getPart(EntityModelLayers.TADPOLE)), 0.14F, TEXTURE_FILTER);
  }

  @Override
  public Identifier getTexture(TadpoleEntity tadpoleEntity) {
    return BASE_TEXTURE;
  }
}