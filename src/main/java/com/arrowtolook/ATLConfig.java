package com.arrowtolook;

import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Simple properties config stored at config/ArrowToLook.properties. */
public final class ATLConfig {
    public static final float DEFAULT_SPEED = 180.0F;
    public static final float MIN_SPEED = 1.0F;
    public static final float MAX_SPEED = 1080.0F;

    /** Rotation speed in degrees per second. */
    public static float speed = DEFAULT_SPEED;
    public static boolean invertPitch = false;

    private ATLConfig() {}

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("ArrowToLook.properties");
    }

    public static void load() {
        Path f = file();
        if (Files.exists(f)) {
            Properties p = new Properties();
            try (Reader r = Files.newBufferedReader(f)) {
                p.load(r);
                speed = clamp(Float.parseFloat(p.getProperty("rotationSpeed", Float.toString(DEFAULT_SPEED))));
                invertPitch = Boolean.parseBoolean(p.getProperty("invertPitch", "false"));
            } catch (Exception e) {
                speed = DEFAULT_SPEED;
                invertPitch = false;
            }
        }
        save();
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("rotationSpeed", Float.toString(speed));
        p.setProperty("invertPitch", Boolean.toString(invertPitch));
        try {
            Files.createDirectories(file().getParent());
            try (Writer w = Files.newBufferedWriter(file())) {
                p.store(w, "Arrow To Look (ATL) - rotationSpeed in degrees/second (" + (int) MIN_SPEED + "-" + (int) MAX_SPEED + ")");
            }
        } catch (Exception ignored) {
        }
    }

    public static float clamp(float v) {
        if (Float.isNaN(v)) return DEFAULT_SPEED;
        return Math.max(MIN_SPEED, Math.min(MAX_SPEED, v));
    }

    public static void setSpeed(float v) { speed = clamp(v); save(); }
    public static void setInvertPitch(boolean v) { invertPitch = v; save(); }
}
