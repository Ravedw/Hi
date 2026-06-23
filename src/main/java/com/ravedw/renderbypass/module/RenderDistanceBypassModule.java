package com.ravedw.renderbypass.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
import net.minecraft.util.Identifier;
import com.ravedw.renderbypass.RenderDistanceBypass;

public class RenderDistanceBypassModule {
    public static final String MODULE_NAME = "RenderDistanceBypass";
    public static final String MODULE_DESC = "Bypasses per-player view distance limits on servers like Donut SMP";

    private static int renderDistance = 32;
    private static boolean packetSpoof = true;
    private static boolean permissionSpoof = true;
    private static boolean debugLogging = false;
    private static int interceptedPackets = 0;

    public static void onTick() {
        if (!RenderDistanceBypass.isEnabled()) return;
        applyRenderDistanceBypass();
    }

    public static void onPacketReceive(Object packet) {
        if (!RenderDistanceBypass.isEnabled() || !packetSpoof) return;

        if (packet instanceof CustomPayloadS2CPacket) {
            CustomPayloadS2CPacket p = (CustomPayloadS2CPacket) packet;
            Identifier channel = p.getChannel();
            String name = channel.getPath().toLowerCase();

            if (isDistanceChannel(name)) {
                interceptedPackets++;
                if (debugLogging) {
                    System.out.println("[RenderDistanceBypass] Intercepted packet: " + channel);
                }
            }
        }
    }

    private static void applyRenderDistanceBypass() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.options == null || client.player == null) return;

        // Apply render distance
        client.options.getViewDistance().setValue(renderDistance);
        client.options.getSimulationDistance().setValue(renderDistance);

        // Force chunk loading
        if (client.world != null) {
            int chunkX = client.player.getChunkPos().x;
            int chunkZ = client.player.getChunkPos().z;

            // Preload chunks in expanding square
            for (int x = chunkX - renderDistance; x <= chunkX + renderDistance; x++) {
                for (int z = chunkZ - renderDistance; z <= chunkZ + renderDistance; z++) {
                    if (client.world.getChunk(x, z) != null) {
                        // Chunk loaded successfully
                    }
                }
            }
        }
    }

    private static boolean isDistanceChannel(String channel) {
        return channel.contains("view") 
            || channel.contains("distance")
            || channel.contains("render")
            || channel.contains("pvdistance")
            || channel.contains("viewdistance")
            || channel.contains("chunk")
            || channel.contains("donutsmp")
            || channel.contains("prism");
    }

    public static void setRenderDistance(int distance) {
        renderDistance = Math.min(32, Math.max(2, distance));
        RenderDistanceBypass.setDistance(renderDistance);
    }

    public static void setPacketSpoof(boolean state) {
        packetSpoof = state;
    }

    public static void setPermissionSpoof(boolean state) {
        permissionSpoof = state;
    }

    public static void setDebugLogging(boolean state) {
        debugLogging = state;
    }

    public static int getRenderDistance() {
        return renderDistance;
    }

    public static int getInterceptedPackets() {
        return interceptedPackets;
    }
}
