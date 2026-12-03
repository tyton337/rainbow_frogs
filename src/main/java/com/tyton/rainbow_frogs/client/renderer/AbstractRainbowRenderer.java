package com.tyton.rainbow_frogs.client.renderer;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

public abstract class AbstractRainbowRenderer<T extends MobEntity, M extends EntityModel<T>> extends MobEntityRenderer<T, M> {

  private final String keywordFilter;

  public AbstractRainbowRenderer(EntityRendererFactory.Context context, M model, float shadowRadius,
                                 String keywordFilter) {
    super(context, model, shadowRadius);
    this.keywordFilter = keywordFilter;
  }

  @Override
  public void render(T entity, float f, float g, MatrixStack matrixStack,
                     VertexConsumerProvider vertexConsumerProvider, int i) {
    final long time = System.currentTimeMillis();
    Identifier texture = this.getTexture(entity);

    VertexConsumerProvider smartProvider = layer -> {
      if (!layer.toString().contains(keywordFilter)) {
        return vertexConsumerProvider.getBuffer(layer);
      }
      VertexConsumer standardConsumer = vertexConsumerProvider.getBuffer(
          RenderLayer.getEntityCutoutNoCull(texture)
      );
      return new GradientVertexConsumer(standardConsumer, time);
    };

    super.render(entity, f, g, matrixStack, smartProvider, i);
  }
}