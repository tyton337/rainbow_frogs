package com.tyton.rainbow_frogs.client.renderer;

import com.tyton.rainbow_frogs.block.entity.RainbowFrogspawnBlockEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

import java.awt.Color;

public class RainbowFrogspawnBlockEntityRenderer implements BlockEntityRenderer<RainbowFrogspawnBlockEntity> {

  private static final Identifier TEXTURE = new Identifier("rainbow_frogs", "textures/block/rainbow_frogspawn.png");
  private static final float Y = 0.09375f;

  public RainbowFrogspawnBlockEntityRenderer(BlockEntityRendererFactory.Context context) {}

  @Override
  public void render(RainbowFrogspawnBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {

    float timeFactor = (System.currentTimeMillis() % 8000L) / 8000.0f;

    VertexConsumer consumer = vertexConsumers.getBuffer(
        RenderLayer.getEntityCutoutNoCull(TEXTURE)
    );

    matrices.push();
    Matrix4f matrix = matrices.peek().getPositionMatrix();

    renderColoredQuad(consumer, matrix, light, overlay, false, timeFactor);
    renderColoredQuad(consumer, matrix, light, overlay, true, timeFactor);

    matrices.pop();
  }

  private void renderColoredQuad(VertexConsumer consumer, Matrix4f matrix, int light, int overlay,
                                 boolean flipWinding, float timeFactor) {
    float[] c0 = hsvToRgb(timeFactor % 1.0f);
    float[] c1 = hsvToRgb((timeFactor + 0.25f) % 1.0f);
    float ny = flipWinding ? -1f : 1f;

    if (!flipWinding) {
      vertex(consumer, matrix, light, overlay, 0, Y, 0, 0f, 0f, c0, ny);
      vertex(consumer, matrix, light, overlay, 0, Y, 1, 0f, 1f, c0, ny);
      vertex(consumer, matrix, light, overlay, 1, Y, 1, 1f, 1f, c1, ny);
      vertex(consumer, matrix, light, overlay, 1, Y, 0, 1f, 0f, c1, ny);
    } else {
      vertex(consumer, matrix, light, overlay, 0, Y, 0, 0f, 0f, c0, ny);
      vertex(consumer, matrix, light, overlay, 1, Y, 0, 1f, 0f, c1, ny);
      vertex(consumer, matrix, light, overlay, 1, Y, 1, 1f, 1f, c1, ny);
      vertex(consumer, matrix, light, overlay, 0, Y, 1, 0f, 1f, c0, ny);
    }
  }

  private void vertex(VertexConsumer consumer, Matrix4f matrix, int light, int overlay,
                      float x, float y, float z, float u, float v, float[] color, float ny) {
    consumer.vertex(matrix, x, y, z)
        .color(color[0], color[1], color[2], 1f)
        .texture(u, v)
        .overlay(overlay)
        .light(light)
        .normal(0, ny, 0)
        .next();
  }

  private float[] hsvToRgb(float hue) {
    int rgb = Color.HSBtoRGB(hue, 1.0f, 1.0f);
    return new float[]{
        ((rgb >> 16) & 0xFF) / 255.0f,
        ((rgb >> 8)  & 0xFF) / 255.0f,
        (rgb & 0xFF)          / 255.0f
    };
  }
}