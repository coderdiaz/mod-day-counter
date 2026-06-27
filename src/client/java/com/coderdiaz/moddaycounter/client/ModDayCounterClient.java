package com.coderdiaz.moddaycounter.client;

import com.coderdiaz.moddaycounter.SleepCountPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ModDayCounterClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("mod_day_counter");
    private static int daysCount = 0;
    private static int lastLoggedCount = -1;

    public static void setDaysCount(int count) {
        daysCount = count;
    }

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing Mod Day Counter Client...");

        // Register receiver for day counter synchronization packets
        ClientPlayNetworking.registerGlobalReceiver(SleepCountPayload.TYPE, (payload, context) -> {
            LOGGER.info("Client received day counter sync packet. Updating count to: {}", payload.count());
            context.client().execute(() -> {
                setDaysCount(payload.count());
            });
        });

        // Register custom HUD overlay renderer using the modern HudElementRegistry
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath("mod_day_counter", "day_counter_hud"),
            (graphicsExtractor, deltaTracker) -> {
                Minecraft client = Minecraft.getInstance();
                if (client.gui == null || client.gui.hud == null) {
                    return;
                }

                if (lastLoggedCount != daysCount) {
                    LOGGER.info("HudElement rendering callback called. daysCount: {}, isHidden: {}", daysCount, client.gui.hud.isHidden());
                    lastLoggedCount = daysCount;
                }

                if (client.gui.hud.isHidden()) {
                    return;
                }

                Font font = client.font;
                String text = "Day " + daysCount;
                int textWidth = font.width(text);

                int screenWidth = client.getWindow().getGuiScaledWidth();

                // Render text at the top-right position
                // x: screenWidth - textWidth - 10 (10px margin from right)
                // y: 10 (10px margin from top)
                // Color: 0xFFFFFFFF (Opaque White) with drop shadow (true)
                graphicsExtractor.text(
                    font,
                    text,
                    screenWidth - textWidth - 10,
                    10,
                    0xFFFFFFFF,
                    true
                );
            }
        );
    }
}
