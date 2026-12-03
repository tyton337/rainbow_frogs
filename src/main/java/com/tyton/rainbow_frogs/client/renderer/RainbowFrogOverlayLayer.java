package com.tyton.rainbow_frogs.client.renderer;

import com.tyton.rainbow_frogs.RainbowFrogs;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.FrogEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.FrogEntity;
import net.minecraft.util.Identifier;

public class RainbowFrogOverlayLayer extends FeatureRenderer<FrogEntity, FrogEntityModel<FrogEntity>> {
  private static final Identifier OVERLAY_TEXTURE = new Identifier(RainbowFrogs.MOD_ID, "textures/entity/frog" +
      "/rainbow_frog_overlay.png");

  public RainbowFrogOverlayLayer(FeatureRendererContext<FrogEntity, FrogEntityModel<FrogEntity>> context) {
    super(context);
  }

  @Override
  public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, FrogEntity entity,
                     float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw,
                     float headPitch) {
    if (!entity.isInvisible()) {
      VertexConsumer vertexConsumer = vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(OVERLAY_TEXTURE));
      this.getContextModel().render(matrices, vertexConsumer, light, OverlayTexture.DEFAULT_UV, 1.0f, 1.0f, 1.0f, 1.0f);
    }
  }
}
