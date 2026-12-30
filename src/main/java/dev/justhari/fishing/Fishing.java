package dev.justhari.fishing;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import java.util.stream.Collectors;

public final class Fishing implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registries, environment) ->
            dispatcher.register(CommandManager.literal("fishbiome").executes(context -> {
                var source = context.getSource();
                var biome = source.getWorld().getBiome(BlockPos.ofFloored(source.getPosition()));
                String groups = biome.streamTags().map(tag -> tag.id())
                    .filter(id -> id.getNamespace().equals("simplexity"))
                    .map(id -> id.getPath()).sorted().collect(Collectors.joining(", "));
                String name = biome.getKey().map(key -> key.getValue().toString()).orElse("unknown");
                source.sendFeedback(() -> Text.literal(name + " | Fishing groups: "
                    + (groups.isEmpty() ? "fallback only" : groups + " + fallback")), false);
                return Command.SINGLE_SUCCESS;
            })));
    }
}
