package com.arrowtolook;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.TranslatableComponent;

import java.util.Locale;

/**
 * Client-side command: /atl (alias /arrowtolook). It is intercepted from chat (see LocalPlayerMixin) because
 * the client command API only exists in the newest 1.16 Fabric API builds. Colours are section-sign codes
 * in the language files.
 */
public final class ATLCommand {
    private ATLCommand() {}

    /** @return true if the chat line was an ATL command (and must not be sent to the server). */
    public static boolean handle(String raw) {
        if (raw == null) return false;
        String msg = raw.trim();
        String lower = msg.toLowerCase(Locale.ROOT);
        String rest;
        if (lower.equals("/atl") || lower.startsWith("/atl ")) {
            rest = msg.substring(4).trim();
        } else if (lower.equals("/arrowtolook") || lower.startsWith("/arrowtolook ")) {
            rest = msg.substring(12).trim();
        } else {
            return false;
        }
        run(rest.isEmpty() ? new String[0] : rest.split("\\s+"));
        return true;
    }

    private static void run(String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            send("atl.cmd.help.title");
            send("atl.cmd.help.speed");
            send("atl.cmd.help.speedset", fmt(ATLConfig.MIN_SPEED), fmt(ATLConfig.MAX_SPEED));
            send("atl.cmd.help.invert");
            send("atl.cmd.help.reset");
            return;
        }
        String sub = args[0].toLowerCase(Locale.ROOT);
        if (sub.equals("speed") || sub.equals("s")) {
            if (args.length < 2) {
                send("atl.cmd.speed.current", fmt(ATLConfig.speed));
                return;
            }
            float v;
            try {
                v = Float.parseFloat(args[1].replace(',', '.'));
            } catch (NumberFormatException e) {
                v = Float.NaN;
            }
            if (Float.isNaN(v) || v < ATLConfig.MIN_SPEED || v > ATLConfig.MAX_SPEED) {
                send("atl.cmd.speed.invalid", fmt(ATLConfig.MIN_SPEED), fmt(ATLConfig.MAX_SPEED));
                return;
            }
            ATLConfig.setSpeed(v);
            send("atl.cmd.speed.set", fmt(ATLConfig.speed));
        } else if (sub.equals("invert")) {
            boolean value;
            if (args.length < 2 || args[1].equalsIgnoreCase("toggle")) value = !ATLConfig.invertPitch;
            else value = args[1].equalsIgnoreCase("on") || args[1].equalsIgnoreCase("true");
            ATLConfig.setInvertPitch(value);
            send("atl.cmd.invert.set", new TranslatableComponent(value ? "atl.on" : "atl.off"));
        } else if (sub.equals("reset")) {
            ATLConfig.setSpeed(ATLConfig.DEFAULT_SPEED);
            ATLConfig.setInvertPitch(false);
            send("atl.cmd.reset", fmt(ATLConfig.DEFAULT_SPEED));
        } else {
            send("atl.cmd.usage");
        }
    }

    private static void send(String key, Object... args) {
        Minecraft.getInstance().gui.getChat().addMessage(new TranslatableComponent(key, args));
    }

    private static String fmt(float f) {
        return f == (int) f ? Integer.toString((int) f) : Float.toString(f);
    }
}
