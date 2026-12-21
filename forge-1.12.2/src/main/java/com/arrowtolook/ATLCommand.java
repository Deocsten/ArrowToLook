package com.arrowtolook;

import net.minecraft.client.resources.I18n;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/** Client-side command: /atl (alias /arrowtolook). */
public class ATLCommand extends CommandBase {
    @Override public String getName() { return "atl"; }
    @Override public List<String> getAliases() { return Collections.singletonList("arrowtolook"); }
    @Override public String getUsage(ICommandSender sender) { return "atl.cmd.usage"; }
    @Override public int getRequiredPermissionLevel() { return 0; }
    @Override public boolean checkPermission(MinecraftServer server, ICommandSender sender) { return true; }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            String help = I18n.format("atl.cmd.help", fmt(ArrowToLook.MIN_SPEED), fmt(ArrowToLook.MAX_SPEED));
            for (String line : help.split("\\\\n|\n")) sender.sendMessage(new TextComponentString(line));
            return;
        }
        String sub = args[0].toLowerCase();
        if (sub.equals("speed") || sub.equals("s")) {
            if (args.length < 2) {
                send(sender, TextFormatting.YELLOW, "atl.cmd.speed.current", fmt(ArrowToLook.speed));
                return;
            }
            float v;
            try {
                v = Float.parseFloat(args[1].replace(',', '.'));
            } catch (NumberFormatException e) {
                v = Float.NaN;
            }
            if (Float.isNaN(v) || v < ArrowToLook.MIN_SPEED || v > ArrowToLook.MAX_SPEED) {
                send(sender, TextFormatting.RED, "atl.cmd.speed.invalid",
                        fmt(ArrowToLook.MIN_SPEED), fmt(ArrowToLook.MAX_SPEED));
                return;
            }
            ArrowToLook.setSpeed(v);
            send(sender, TextFormatting.GREEN, "atl.cmd.speed.set", fmt(ArrowToLook.speed));
        } else if (sub.equals("invert")) {
            boolean value;
            if (args.length < 2 || args[1].equalsIgnoreCase("toggle")) value = !ArrowToLook.invertPitch;
            else value = args[1].equalsIgnoreCase("on") || args[1].equalsIgnoreCase("true");
            ArrowToLook.setInvertPitch(value);
            send(sender, TextFormatting.GREEN, "atl.cmd.invert.set", I18n.format(value ? "atl.on" : "atl.off"));
        } else if (sub.equals("reset")) {
            ArrowToLook.setSpeed(ArrowToLook.DEFAULT_SPEED);
            ArrowToLook.setInvertPitch(false);
            send(sender, TextFormatting.GREEN, "atl.cmd.reset", fmt(ArrowToLook.DEFAULT_SPEED));
        } else {
            send(sender, TextFormatting.RED, "atl.cmd.usage");
        }
    }

    @Override
    public List<String> getTabCompletions(MinecraftServer server, ICommandSender sender, String[] args,
                                          @Nullable BlockPos pos) {
        if (args.length == 1) return getListOfStringsMatchingLastWord(args, "speed", "invert", "reset", "help");
        if (args.length == 2 && args[0].equalsIgnoreCase("invert"))
            return getListOfStringsMatchingLastWord(args, "on", "off", "toggle");
        if (args.length == 2 && args[0].equalsIgnoreCase("speed"))
            return getListOfStringsMatchingLastWord(args, "90", "180", "270", "360");
        return Collections.emptyList();
    }

    private static void send(ICommandSender sender, TextFormatting color, String key, Object... a) {
        ITextComponent msg = new TextComponentTranslation(key, a);
        msg.getStyle().setColor(color);
        sender.sendMessage(msg);
    }

    private static String fmt(float f) {
        return f == (int) f ? Integer.toString((int) f) : Float.toString(f);
    }
}
