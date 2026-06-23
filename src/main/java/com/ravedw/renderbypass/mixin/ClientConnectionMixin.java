package com.ravedw.renderbypass.mixin;

import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.ravedw.renderbypass.module.RenderDistanceBypassModule;

@Mixin(ClientConnection.class)
public abstract class ClientConnectionMixin {

    @Inject(method = "handlePacket", at = @At("HEAD"))
    private static void onPacketReceive(Packet<?> packet, CallbackInfo ci) {
        RenderDistanceBypassModule.onPacketReceive(packet);
    }
}
