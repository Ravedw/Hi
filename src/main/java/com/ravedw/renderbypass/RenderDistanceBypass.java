package com.ravedw.renderbypass;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;

public class RenderDistanceBypass {
    private static int targetDistance = 32;
    private static boolean enabled = false;

    public static void setEnabled(boolean state) {
        enabled = state;
        if (state) {
            applyBypass();
        }
    }

    public static void setDistance(int distance) {
        targetDistance = Math.min(32, Math.max(2, distance));
        if (enabled) {
            applyBypass();
        }
    }

    public static void applyBypass() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.options == null) return;

        GameOptions options = client.options;
        options.getViewDistance().setValue(targetDistance);
        options.getSimulationDistance().setValue(targetDistance);
    }

    public static int getTargetDistance() {
        return targetDistance;
    }

    public static boolean isEnabled() {
        return enabled;
    }
}
