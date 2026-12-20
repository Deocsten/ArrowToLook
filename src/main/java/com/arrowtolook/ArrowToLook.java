package com.arrowtolook;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.ClientCommandHandler;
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
import org.lwjgl.input.Mouse;

import java.io.File;

@Mod(modid = ArrowToLook.MODID, name = ArrowToLook.NAME, version = ArrowToLook.VERSION,
        clientSideOnly = true, acceptedMinecraftVersions = "[1.12,1.12.2]",
        guiFactory = "com.arrowtolook.ATLGuiFactory")
public class ArrowToLook {
    public static final String MODID = "atl";
    public static final String MC_VERSION = "1.12.2";
    public static final String NAME = "Arrow To Look (ATL) " + MC_VERSION;
    public static final String VERSION = Tags.VERSION;
    public static final String CATEGORY = "key.categories.atl";

    public static final float DEFAULT_SPEED = 180.0F;
    public static final float MIN_SPEED = 1.0F;
    public static final float MAX_SPEED = 1080.0F;
    private static final String KEY_SPEED = "rotationSpeed";
    private static final String KEY_INVERT = "invertPitch";

    public static Configuration config;
    /** Rotation speed in degrees per second. */
    public static float speed = DEFAULT_SPEED;
    public static boolean invertPitch = false;

    public static final KeyBinding KEY_UP = new KeyBinding("key.atl.up", Keyboard.KEY_UP, CATEGORY);
    public static final KeyBinding KEY_DOWN = new KeyBinding("key.atl.down", Keyboard.KEY_DOWN, CATEGORY);
    public static final KeyBinding KEY_LEFT = new KeyBinding("key.atl.left", Keyboard.KEY_LEFT, CATEGORY);
    public static final KeyBinding KEY_RIGHT = new KeyBinding("key.atl.right", Keyboard.KEY_RIGHT, CATEGORY);

    private long lastNanos = -1L;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        config = new Configuration(new File(event.getModConfigurationDirectory(), "ArrowToLook.cfg"));
        syncConfig();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        ClientRegistry.registerKeyBinding(KEY_UP);
        ClientRegistry.registerKeyBinding(KEY_DOWN);
        ClientRegistry.registerKeyBinding(KEY_LEFT);
        ClientRegistry.registerKeyBinding(KEY_RIGHT);
        ClientCommandHandler.instance.registerCommand(new ATLCommand());
        MinecraftForge.EVENT_BUS.register(this);
    }

    public static void syncConfig() {
        speed = config.getFloat(KEY_SPEED, Configuration.CATEGORY_GENERAL, DEFAULT_SPEED, MIN_SPEED, MAX_SPEED,
                "Camera rotation speed in degrees per second while an arrow key is held. Also: /atl speed <value>");
        invertPitch = config.getBoolean(KEY_INVERT, Configuration.CATEGORY_GENERAL, false,
                "Swap the Look Up / Look Down directions. Also: /atl invert");
        if (config.hasChanged()) config.save();
    }

    public static void setSpeed(float value) {
        config.getCategory(Configuration.CATEGORY_GENERAL).get(KEY_SPEED).set(Float.toString(value));
        config.save();
        syncConfig();
    }

    public static void setInvertPitch(boolean value) {
        config.getCategory(Configuration.CATEGORY_GENERAL).get(KEY_INVERT).set(value);
        config.save();
        syncConfig();
    }

    @SubscribeEvent
    public void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (MODID.equals(event.getModID())) syncConfig();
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
        EntityPlayerSP player = mc.player;
        if (player == null || mc.currentScreen != null || !mc.inGameHasFocus) return;

        float yaw = 0F, pitch = 0F;
        if (isDown(KEY_LEFT)) yaw -= 1F;
        if (isDown(KEY_RIGHT)) yaw += 1F;
        if (isDown(KEY_UP)) pitch += 1F;
        if (isDown(KEY_DOWN)) pitch -= 1F;
        if (invertPitch) pitch = -pitch;
        if (yaw == 0F && pitch == 0F) return;

        float step = speed * dt;
        // Entity.turn multiplies by 0.15 and also updates prevRotation (same path as mouse look),
        // so the camera turns smoothly without interpolation jitter. Positive pitch = look up.
        player.turn(yaw * step / 0.15F, pitch * step / 0.15F);
    }

    private static boolean isDown(KeyBinding key) {
        int code = key.getKeyCode();
        if (code == 0 || !key.getKeyModifier().isActive(key.getKeyConflictContext())) return false;
        // Read the physical key state so it works every frame, not only on game ticks.
        return code < 0 ? Mouse.isButtonDown(code + 100) : Keyboard.isKeyDown(code);
    }
}
