package com.tyton.rainbow_frogs.util;

import net.minecraft.util.math.BlockPos;

import java.util.HashMap;
import java.util.Map;

public class PendingMutations {
  private static final Map<BlockPos, String> pendingTags = new HashMap<>();

  public static void set(BlockPos pos, String tag) {
    pendingTags.put(pos, tag);
  }

  public static boolean hasTag(BlockPos pos) {
    return pendingTags.containsKey(pos);
  }

  public static String consume(BlockPos pos) {
    return pendingTags.remove(pos);
  }
}