package com.sajmonoriginal.betterwithhands.util;

public class OffhandSwingHelper {
    private static float offhandSwingProgress = 0.0F;
    private static boolean hasOffhandItem = false;

    public static void setOffhandSwingProgress(float progress) {
        offhandSwingProgress = progress;
    }

    public static float getOffhandSwingProgress() {
        return offhandSwingProgress;
    }

    public static void setHasOffhandItem(boolean hasItem) {
        hasOffhandItem = hasItem;
    }

    public static boolean hasOffhandItem() {
        return hasOffhandItem;
    }
}
