package com.arrowtolook;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

/** Client-side command: /atl (alias /arrowtolook). */
public final class ATLCommand {
    private ATLCommand() {}

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        LiteralArgumentBuilder<FabricClientCommandSource> root = literal("atl")
                .executes(ATLCommand::help)
                .then(literal("help").executes(ATLCommand::help))
                .then(literal("speed")
                        .executes(c -> send(c, ChatFormatting.YELLOW, "atl.cmd.speed.current", fmt(ATLConfig.speed)))
                        .then(argument("value", FloatArgumentType.floatArg(ATLConfig.MIN_SPEED, ATLConfig.MAX_SPEED))
                                .executes(c -> {
                                    ATLConfig.setSpeed(FloatArgumentType.getFloat(c, "value"));
                                    return send(c, ChatFormatting.GREEN, "atl.cmd.speed.set", fmt(ATLConfig.speed));
                                })))
                .then(literal("invert")
                        .executes(c -> invert(c, !ATLConfig.invertPitch))
                        .then(literal("on").executes(c -> invert(c, true)))
                        .then(literal("off").executes(c -> invert(c, false)))
                        .then(literal("toggle").executes(c -> invert(c, !ATLConfig.invertPitch))))
                .then(literal("reset").executes(c -> {
                    ATLConfig.speed = ATLConfig.DEFAULT_SPEED;
                    ATLConfig.setInvertPitch(false);
                    return send(c, ChatFormatting.GREEN, "atl.cmd.reset", fmt(ATLConfig.DEFAULT_SPEED));
                }));
        LiteralCommandNode<FabricClientCommandSource> node = dispatcher.register(root);
        dispatcher.register(literal("arrowtolook").executes(ATLCommand::help).redirect(node));
    }

    private static int help(CommandContext<FabricClientCommandSource> c) {
        String min = fmt(ATLConfig.MIN_SPEED), max = fmt(ATLConfig.MAX_SPEED);
        c.getSource().sendFeedback(Component.translatable("atl.cmd.help.title").withStyle(ChatFormatting.GOLD));
        c.getSource().sendFeedback(Component.translatable("atl.cmd.help.speed"));
        c.getSource().sendFeedback(Component.translatable("atl.cmd.help.speedset", min, max));
        c.getSource().sendFeedback(Component.translatable("atl.cmd.help.invert"));
        c.getSource().sendFeedback(Component.translatable("atl.cmd.help.reset"));
        return 1;
    }

    private static int invert(CommandContext<FabricClientCommandSource> c, boolean value) {
        ATLConfig.setInvertPitch(value);
        return send(c, ChatFormatting.GREEN, "atl.cmd.invert.set",
                Component.translatable(value ? "atl.on" : "atl.off"));
    }

    private static int send(CommandContext<FabricClientCommandSource> c, ChatFormatting color, String key, Object... args) {
        c.getSource().sendFeedback(Component.translatable(key, args).withStyle(color));
        return 1;
    }

    private static String fmt(float f) {
        return f == (int) f ? Integer.toString((int) f) : Float.toString(f);
    }
}
