package com.ravedw.renderbypass.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.class)
public abstract class ClientWorldMixin {

    @Inject(method = "getLoadedChunkCount", at = @At("HEAD"), cancellable = true)
    private void modifyChunkLoadDistance(CallbackInfoReturnable<Integer> cir) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && client.options != null) {
            int distance = Math.max(32, client.options.getViewDistance().getValue());
            cir.setReturnValue(distance * distance);
        }
    }
}
