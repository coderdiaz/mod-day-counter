package com.coderdiaz.moddaycounter;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ModDayCounter implements ModInitializer {
    public static final String MOD_ID = "mod_day_counter";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Mod Day Counter...");

        // Register custom payload for Server-to-Client (S2C) using the modern clientboundPlay() method
        PayloadTypeRegistry.clientboundPlay().register(SleepCountPayload.TYPE, SleepCountPayload.CODEC);

        // Sync day counter state when a player joins the server
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer player = handler.player;
            ServerLevel world = (ServerLevel) player.level();
            int count = SleepDayCounterState.get(world).getCount();
            
            LOGGER.info("Player {} joined. Syncing day counter value: {}", player.getName().getString(), count);
            ServerPlayNetworking.send(player, new SleepCountPayload(count));
        });
    }

    public static void incrementCounter(ServerLevel world) {
        SleepDayCounterState state = SleepDayCounterState.get(world);
        state.increment();
        int count = state.getCount();
        LOGGER.info("Night skipped by sleep. Count incremented to: {}", count);

        // Sync new count to all players
        for (ServerPlayer player : world.getServer().getPlayerList().getPlayers()) {
            ServerPlayNetworking.send(player, new SleepCountPayload(count));
        }
    }
}
