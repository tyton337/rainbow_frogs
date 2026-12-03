package com.tyton.rainbow_frogs.client.renderer;

import net.minecraft.client.render.VertexConsumer;

import java.awt.Color;

public class GradientVertexConsumer implements VertexConsumer {
  private final VertexConsumer parent;
  private final long worldTime;
  private static final double WAVE_DENSITY = 4.0;

  private float rainbow_frogs$lastU;

  public GradientVertexConsumer(VertexConsumer parent, long worldTime) {
    this.parent = parent;
    this.worldTime = worldTime;
  }

  @Override
  public VertexConsumer vertex(double x, double y, double z) {
    return this.parent.vertex(x, y, z);
  }

  @Override
  public VertexConsumer texture(float u, float v) {
    this.rainbow_frogs$lastU = u;
    return this.parent.texture(u, v);
  }

  @Override
  public VertexConsumer color(int r, int g, int b, int a) {
    double waveOffset = rainbow_frogs$lastU * WAVE_DENSITY;
    double timeFactor = (worldTime % 8000L) / 8000.0;
    float hue = (float) ((timeFactor + waveOffset) % 1.0);

    int rgb = Color.HSBtoRGB(hue, 1.0f, 1.0f);
    int rainbowR = (rgb >> 16) & 0xFF;
    int rainbowG = (rgb >> 8) & 0xFF;
    int rainbowB = (rgb & 0xFF);

    return this.parent.color(rainbowR, rainbowG, rainbowB, 255);
  }

  @Override
  public VertexConsumer overlay(int u, int v) {
    return this.parent.overlay(u, v);
  }

  @Override
  public VertexConsumer light(int u, int v) {
    return this.parent.light(u, v);
  }

  @Override
  public VertexConsumer normal(float x, float y, float z) {
    return this.parent.normal(x, y, z);
  }

  @Override
  public void next() {
    this.parent.next();
  }

  @Override
  public void fixedColor(int r, int g, int b, int a) {
    this.parent.fixedColor(r, g, b, a);
  }

  @Override
  public void unfixColor() {
    this.parent.unfixColor();
  }
}
