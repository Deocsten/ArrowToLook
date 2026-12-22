package com.arrowtolook.mixin;

import com.arrowtolook.ArrowToLook;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    /** Start of every rendered frame. */
    @Inject(method = "render", at = @At("HEAD"))
    private void atl$onFrame(float partialTicks, long finishTimeNano, boolean renderLevel, CallbackInfo ci) {
        ArrowToLook.onFrame();
    }
}
