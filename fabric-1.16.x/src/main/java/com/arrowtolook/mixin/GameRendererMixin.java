package com.arrowtolook.mixin;

import com.arrowtolook.ArrowToLook;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Target: net.minecraft.client.render.GameRenderer (Yarn) / GameRenderer (Mojang).
 * <p>
 * The target is written with its Fabric <b>intermediary</b> names, which are what Fabric Loader uses at runtime
 * and which are identical in Minecraft 1.16.1 - 1.16.5 (checked against FabricMC/intermediary):
 * <ul>
 *   <li>class_757 = GameRenderer</li>
 *   <li>method_3192 = render(float, long, boolean)</li>
 * </ul>
 * Using intermediary names directly means no refmap is needed. (The mixin therefore does not apply inside the dev
 * environment, which uses named mappings - only the released jar is meant to run it.)
 */
@Mixin(targets = "net.minecraft.class_757", remap = false)
public abstract class GameRendererMixin {
    /** Start of every rendered frame. */
    @Inject(method = "method_3192", at = @At("HEAD"), remap = false)
    private void atl$onFrame(CallbackInfo ci) {
        ArrowToLook.onFrame();
    }
}
