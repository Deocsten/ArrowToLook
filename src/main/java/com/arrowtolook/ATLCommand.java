package com.arrowtolook;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StatCollector;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Client-side command: /atl (alias /arrowtolook). */
public class ATLCommand extends CommandBase {
    @Override public String getCommandName() { return "atl"; }
    @Override public List<String> getCommandAliases() { return Collections.singletonList("arrowtolook"); }
    @Override public String getCommandUsage(ICommandSender sender) { return "atl.cmd.usage"; }
    @Override public int getRequiredPermissionLevel() { return 0; }
    @Override public boolean canCommandSenderUseCommand(ICommandSender sender) { return true; }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            String help = StatCollector.translateToLocalFormatted("atl.cmd.help",
                    fmt(ArrowToLook.MIN_SPEED), fmt(ArrowToLook.MAX_SPEED));
            for (String line : help.split("\\\\n|\n")) {
                sender.addChatMessage(new net.minecraft.util.ChatComponentText(line));
            }
            return;
        }
        String sub = args[0].toLowerCase();
        if (sub.equals("speed") || sub.equals("s")) {
            if (args.length < 2) {
                send(sender, EnumChatFormatting.YELLOW, "atl.cmd.speed.current", fmt(ArrowToLook.speed));
                return;
            }
            float v;
            try {
                v = Float.parseFloat(args[1].replace(',', '.'));
            } catch (NumberFormatException e) {
                v = Float.NaN;
            }
            if (Float.isNaN(v) || v < ArrowToLook.MIN_SPEED || v > ArrowToLook.MAX_SPEED) {
                send(sender, EnumChatFormatting.RED, "atl.cmd.speed.invalid",
                        fmt(ArrowToLook.MIN_SPEED), fmt(ArrowToLook.MAX_SPEED));
                return;
            }
            ArrowToLook.setSpeed(v);
            send(sender, EnumChatFormatting.GREEN, "atl.cmd.speed.set", fmt(ArrowToLook.speed));
        } else if (sub.equals("invert")) {
            boolean value;
            if (args.length < 2 || args[1].equalsIgnoreCase("toggle")) value = !ArrowToLook.invertPitch;
            else value = args[1].equalsIgnoreCase("on") || args[1].equalsIgnoreCase("true");
            ArrowToLook.setInvertPitch(value);
            send(sender, EnumChatFormatting.GREEN, "atl.cmd.invert.set",
                    StatCollector.translateToLocal(value ? "atl.on" : "atl.off"));
        } else if (sub.equals("reset")) {
            ArrowToLook.setSpeed(ArrowToLook.DEFAULT_SPEED);
            ArrowToLook.setInvertPitch(false);
            send(sender, EnumChatFormatting.GREEN, "atl.cmd.reset", fmt(ArrowToLook.DEFAULT_SPEED));
        } else {
            send(sender, EnumChatFormatting.RED, "atl.cmd.usage");
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos) {
        if (args.length == 1) return getListOfStringsMatchingLastWord(args, "speed", "invert", "reset", "help");
        if (args.length == 2 && args[0].equalsIgnoreCase("invert"))
            return getListOfStringsMatchingLastWord(args, "on", "off", "toggle");
        if (args.length == 2 && args[0].equalsIgnoreCase("speed"))
            return getListOfStringsMatchingLastWord(args, Arrays.asList("90", "180", "270", "360"));
        return null;
    }

    private static void send(ICommandSender sender, EnumChatFormatting color, String key, Object... a) {
        IChatComponent msg = new ChatComponentTranslation(key, a);
        msg.getChatStyle().setColor(color);
        sender.addChatMessage(msg);
    }

    private static String fmt(float f) {
        return f == (int) f ? Integer.toString((int) f) : Float.toString(f);
    }
}
