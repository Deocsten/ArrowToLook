package com.arrowtolook.mixin;

import com.arrowtolook.ATLCommand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Target: net.minecraft.client.network.ClientPlayerEntity (Yarn) / LocalPlayer (Mojang), intermediary names
 * (identical in Minecraft 1.16.1 - 1.16.5):
 * <ul>
 *   <li>class_746 = ClientPlayerEntity</li>
 *   <li>method_3142 = sendChatMessage(String)</li>
 * </ul>
 * Every chat line (and slash command) the player sends goes through here; ATL commands never reach the server.
 */
@Mixin(targets = "net.minecraft.class_746", remap = false)
public abstract class LocalPlayerMixin {
    @Inject(method = "method_3142", at = @At("HEAD"), cancellable = true, remap = false)
    private void atl$command(String message, CallbackInfo ci) {
        if (ATLCommand.handle(message)) ci.cancel();
    }
}
