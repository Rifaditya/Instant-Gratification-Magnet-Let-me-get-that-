// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
// Verified against: FabricLoader.java (26.2+)
package net.instantgratification.magnet;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.instantgratification.magnet.config.MagnetConfig;
import net.instantgratification.magnet.registry.ModGameRules;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MagnetMod implements ModInitializer {
    public static final String MOD_ID = "ig_magnet";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {

        LOGGER.info("Magnet, Let me get that! Initializing...");
        MagnetConfig.load(FabricLoader.getInstance().getConfigDir());
        ModGameRules.register();

        // Register Networking Payloads
        PayloadTypeRegistry.serverboundPlay().register(MagnetTogglePayload.TYPE, MagnetTogglePayload.CODEC);
        PayloadTypeRegistry.clientboundPlay().register(MagnetTogglePayload.TYPE, MagnetTogglePayload.CODEC);

        // Register Server-side Packet Receiver (C2S)
        ServerPlayNetworking.registerGlobalReceiver(MagnetTogglePayload.TYPE, (payload, context) -> {
            context.server().execute(() -> {
                MagnetDebugLogger.log("MagnetMod: Server received packet from %s (%s) enabled=%b", context.player().getScoreboardName(), context.player().getUUID(), payload.enabled());
                ((IMagnetPlayer) context.player()).ig_magnet$setMagnetEnabled(payload.enabled());
            });
        });

        net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            boolean isEnabled = ((IMagnetPlayer) handler.player).ig_magnet$isMagnetEnabled();
            MagnetDebugLogger.log("MagnetMod: Player %s (%s) joined. Syncing enabled=%b", handler.player.getScoreboardName(), handler.player.getUUID(), isEnabled);
            syncMagnetState(handler.player, isEnabled);
        });

        // Copy player toggle state across death, respawn, and dimension travel
        net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
            boolean isEnabled = ((IMagnetPlayer) oldPlayer).ig_magnet$isMagnetEnabled();
            ((IMagnetPlayer) newPlayer).ig_magnet$setMagnetEnabled(isEnabled);
            MagnetDebugLogger.log("MagnetMod: COPY_FROM from %s to %s (alive=%b) value=%b", oldPlayer.getScoreboardName(), newPlayer.getScoreboardName(), alive, isEnabled);
        });

        // Sync magnet state to client after respawn (new player entity needs fresh sync)
        net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            boolean isEnabled = ((IMagnetPlayer) newPlayer).ig_magnet$isMagnetEnabled();
            MagnetDebugLogger.log("MagnetMod: AFTER_RESPAWN for %s (%s) enabled=%b", newPlayer.getScoreboardName(), newPlayer.getUUID(), isEnabled);
            syncMagnetState(newPlayer, isEnabled);
        });

        // Register Commands
        MagnetCommand.register();
    }

    public static boolean syncMagnetState(ServerPlayer player, boolean enabled) {
        if (player == null || player.connection == null) {
            return false;
        }
        try {
            if (!ServerPlayNetworking.canSend(player, MagnetTogglePayload.TYPE)) {
                MagnetDebugLogger.log("MagnetMod: Skipping S2C sync for unmodded/vanilla client %s (%s)", player.getScoreboardName(), player.getUUID());
                return false;
            }
            ServerPlayNetworking.send(player, new MagnetTogglePayload(enabled));
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }
}

