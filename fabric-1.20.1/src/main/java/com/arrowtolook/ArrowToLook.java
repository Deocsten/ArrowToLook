package com.arrowtolook;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.lwjgl.glfw.GLFW;

public class ArrowToLook implements ClientModInitializer {
    public static final String MODID = "atl";
    public static final String CATEGORY = "key.categories.atl";

    public static final KeyMapping KEY_UP = key("key.atl.up", GLFW.GLFW_KEY_UP);
    public static final KeyMapping KEY_DOWN = key("key.atl.down", GLFW.GLFW_KEY_DOWN);
    public static final KeyMapping KEY_LEFT = key("key.atl.left", GLFW.GLFW_KEY_LEFT);
    public static final KeyMapping KEY_RIGHT = key("key.atl.right", GLFW.GLFW_KEY_RIGHT);

    private static long lastNanos = -1L;

    private static KeyMapping key(String name, int code) {
        return new KeyMapping(name, InputConstants.Type.KEYSYM, code, CATEGORY);
    }

    @Override
    public void onInitializeClient() {
        ATLConfig.load();
        KeyBindingHelper.registerKeyBinding(KEY_UP);
        KeyBindingHelper.registerKeyBinding(KEY_DOWN);
        KeyBindingHelper.registerKeyBinding(KEY_LEFT);
        KeyBindingHelper.registerKeyBinding(KEY_RIGHT);
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> ATLCommand.register(dispatcher));
        // Fires once per rendered frame, so rotation is smooth regardless of FPS.
        WorldRenderEvents.START.register(context -> onFrame());
    }

    private static void onFrame() {
        long now = System.nanoTime();
        float dt = lastNanos < 0 ? 0F : (now - lastNanos) / 1.0E9F;
        lastNanos = now;
        if (dt > 0.1F) dt = 0.1F; // avoid big jumps after lag spikes

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || mc.screen != null || !mc.isWindowActive()) return;

        float yaw = 0F, pitch = 0F;
        if (KEY_LEFT.isDown()) yaw -= 1F;
        if (KEY_RIGHT.isDown()) yaw += 1F;
        if (KEY_UP.isDown()) pitch -= 1F;   // negative pitch = look up in modern versions
        if (KEY_DOWN.isDown()) pitch += 1F;
        if (ATLConfig.invertPitch) pitch = -pitch;
        if (yaw == 0F && pitch == 0F) return;

        float step = ATLConfig.speed * dt;
        // Entity.turn multiplies by 0.15 and also updates the previous rotation (same path as mouse look),
        // so the camera turns smoothly without interpolation jitter.
        player.turn(yaw * step / 0.15F, pitch * step / 0.15F);
    }
}
