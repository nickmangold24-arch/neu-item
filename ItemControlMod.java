package de.nixmc.itemcontrol;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.Level;

import java.util.Set;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;

public class ItemControlMod implements ModInitializer {
    public static final Set<ResourceLocation> DISABLED_ITEMS = ConcurrentHashMap.newKeySet();
    public static volatile boolean NETHER_DISABLED = false;
    public static volatile boolean END_DISABLED = false;

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(Commands.literal("itemcontrol")
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("item")
                    .then(Commands.argument("item", StringArgumentType.word())
                        .then(Commands.literal("off").executes(ctx -> setItem(ctx.getSource(), StringArgumentType.getString(ctx, "item"), true)))
                        .then(Commands.literal("on").executes(ctx -> setItem(ctx.getSource(), StringArgumentType.getString(ctx, "item"), false)))))
                .then(Commands.literal("dimension")
                    .then(Commands.literal("nether")
                        .then(Commands.literal("off").executes(ctx -> setDimension(ctx.getSource(), Level.NETHER, true)))
                        .then(Commands.literal("on").executes(ctx -> setDimension(ctx.getSource(), Level.NETHER, false))))
                    .then(Commands.literal("end")
                        .then(Commands.literal("off").executes(ctx -> setDimension(ctx.getSource(), Level.END, true)))
                        .then(Commands.literal("on").executes(ctx -> setDimension(ctx.getSource(), Level.END, false)))))
                .then(Commands.literal("list").executes(ctx -> {
                    var source = ctx.getSource();
                    source.sendSuccess(() -> Component.literal("Deaktivierte Items: " + DISABLED_ITEMS), false);
                    source.sendSuccess(() -> Component.literal("Nether: " + (NETHER_DISABLED ? "AUS" : "AN") + " | End: " + (END_DISABLED ? "AUS" : "AN")), false);
                    return 1;
                }))));
    }

    private static int setItem(CommandSourceStack source, String rawId, boolean disabled) {
        ResourceLocation id = ResourceLocation.tryParse(rawId);
        if (id == null || !BuiltInRegistries.ITEM.containsKey(id)) {
            source.sendFailure(Component.literal("Unbekanntes Item: " + rawId + " (Format: minecraft:diamond)"));
            return 0;
        }
        if (disabled) DISABLED_ITEMS.add(id); else DISABLED_ITEMS.remove(id);
        source.sendSuccess(() -> Component.literal(id + (disabled ? " wurde deaktiviert." : " wurde aktiviert.")), true);
        return 1;
    }

    private static int setDimension(CommandSourceStack source, ResourceLocation dimension, boolean disabled) {
        if (dimension.equals(Level.NETHER)) NETHER_DISABLED = disabled;
        else END_DISABLED = disabled;
        String name = dimension.equals(Level.NETHER) ? "Nether" : "End";
        source.sendSuccess(() -> Component.literal(name + (disabled ? " wurde gesperrt." : " wurde freigegeben.")), true);
        return 1;
    }

    public static boolean isDimensionDisabled(ResourceLocation key) {
        return (NETHER_DISABLED && Level.NETHER.equals(key)) || (END_DISABLED && Level.END.equals(key));
    }
}
