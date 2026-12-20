package com.arrowcamera;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

import java.io.File;

@Mod(modid = ArrowCamera.MODID, name = "Arrow Camera", version = "1.0.0",
        clientSideOnly = true, acceptedMinecraftVersions = "[1.8.9]",
        guiFactory = "com.arrowcamera.ArrowCameraGuiFactory")
public class ArrowCamera {
    public static final String MODID = "arrowcamera";
    public static final String CATEGORY = "key.categories.arrowcamera";

    public static Configuration config;
    /** Rotation speed in degrees per second. */
    public static float speed = 180.0F;
    public static boolean invertPitch = false;

    public static final KeyBinding KEY_UP = new KeyBinding("key.arrowcamera.up", Keyboard.KEY_UP, CATEGORY);
    public static final KeyBinding KEY_DOWN = new KeyBinding("key.arrowcamera.down", Keyboard.KEY_DOWN, CATEGORY);
    public static final KeyBinding KEY_LEFT = new KeyBinding("key.arrowcamera.left", Keyboard.KEY_LEFT, CATEGORY);
    public static final KeyBinding KEY_RIGHT = new KeyBinding("key.arrowcamera.right", Keyboard.KEY_RIGHT, CATEGORY);

    private long lastNanos = -1L;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        config = new Configuration(new File(event.getModConfigurationDirectory(), "arrowcamera.cfg"));
        syncConfig();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        ClientRegistry.registerKeyBinding(KEY_UP);
        ClientRegistry.registerKeyBinding(KEY_DOWN);
        ClientRegistry.registerKeyBinding(KEY_LEFT);
        ClientRegistry.registerKeyBinding(KEY_RIGHT);
        MinecraftForge.EVENT_BUS.register(this);
    }

    public static void syncConfig() {
        speed = config.getFloat("rotationSpeed", Configuration.CATEGORY_GENERAL, 180.0F, 1.0F, 1080.0F,
                "Camera rotation speed in degrees per second while an arrow key is held.");
        invertPitch = config.getBoolean("invertPitch", Configuration.CATEGORY_GENERAL, false,
                "Swap the Look Up / Look Down directions.");
        if (config.hasChanged()) config.save();
    }

    @SubscribeEvent
    public void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (MODID.equals(event.modID)) syncConfig();
    }

    /** Runs every rendered frame so rotation is smooth regardless of FPS. */
    @SubscribeEvent
    public void onRenderTick(TickEvent.RenderTickEvent event) {
        if (event.phase != TickEvent.Phase.START) return;

        long now = System.nanoTime();
        float dt = lastNanos < 0 ? 0F : (now - lastNanos) / 1.0E9F;
        lastNanos = now;
        if (dt > 0.1F) dt = 0.1F; // avoid big jumps after lag spikes

        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayerSP player = mc.thePlayer;
        if (player == null || mc.currentScreen != null || !mc.inGameHasFocus) return;

        float yaw = 0F, pitch = 0F;
        if (isDown(KEY_LEFT)) yaw -= 1F;
        if (isDown(KEY_RIGHT)) yaw += 1F;
        if (isDown(KEY_UP)) pitch += 1F;
        if (isDown(KEY_DOWN)) pitch -= 1F;
        if (invertPitch) pitch = -pitch;
        if (yaw == 0F && pitch == 0F) return;

        float step = speed * dt;
        // Entity.setAngles multiplies by 0.15 and updates prevRotation too (same path as mouse look),
        // so the camera turns smoothly without interpolation jitter. Positive pitch = look up.
        player.setAngles(yaw * step / 0.15F, pitch * step / 0.15F);
    }

    private static boolean isDown(KeyBinding key) {
        int code = key.getKeyCode();
        if (code == 0) return false;
        // Read the physical key state so it works every frame, not only on game ticks.
        return code < 0 ? org.lwjgl.input.Mouse.isButtonDown(code + 100) : Keyboard.isKeyDown(code);
    }
}
