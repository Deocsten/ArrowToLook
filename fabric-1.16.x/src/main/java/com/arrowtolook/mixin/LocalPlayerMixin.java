package com.arrowtolook.mixin;

import com.arrowtolook.ATLCommand;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
    /** Every chat line (and slash command) the player sends goes through here; ATL commands never reach the server. */
    @Inject(method = "chat", at = @At("HEAD"), cancellable = true)
    private void atl$command(String message, CallbackInfo ci) {
        if (ATLCommand.handle(message)) ci.cancel();
    }
}
