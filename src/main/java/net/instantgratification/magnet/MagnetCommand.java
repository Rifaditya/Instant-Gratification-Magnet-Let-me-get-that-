// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.instantgratification.magnet;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import net.dasik.social.api.command.GameRuleCommandBridge;
import net.dasik.social.api.command.ModCommandDispatcher;
import net.dasik.social.api.command.UniversalCommandRegistry;
import net.dasik.social.api.vision.PlayerVisionTracker;
import net.instantgratification.magnet.config.MagnetConfig;
import net.instantgratification.magnet.registry.ModGameRules;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class MagnetCommand {

    private static final String MOD_NAME = "Magnet";
    private static final String ROOT_PRIMARY = "magnet";
    private static final String ROOT_ALIAS = "ig_magnet";

    private static final GameRuleCommandBridge BRIDGE = new GameRuleCommandBridge();
    private static volatile boolean bridgeBoundOnce = false;
    private static volatile GameRules.Key<GameRules.BooleanValue> boundEnabledRule;
    private static volatile GameRules.Key<GameRules.IntegerValue> boundRangeRule;

    public static synchronized GameRuleCommandBridge ensureBridgeBound() {
        GameRules.Key<GameRules.BooleanValue> currentEnabled = ModGameRules.MAGNET_ENABLED;
        GameRules.Key<GameRules.IntegerValue> currentRange = ModGameRules.MAGNET_RANGE;
        if (!bridgeBoundOnce || boundEnabledRule != currentEnabled || boundRangeRule != currentRange) {
            BRIDGE.registerBoolean("enabled", ModGameRules.MAGNET_ENABLED, true);
            BRIDGE.registerInteger("range", ModGameRules.MAGNET_RANGE, 12, 1, Integer.MAX_VALUE);
            BRIDGE.registerBoolean("noclip", ModGameRules.MAGNET_NOCLIP, true);
            BRIDGE.registerBoolean("affects_xp", ModGameRules.MAGNET_AFFECTS_XP, true);
            BRIDGE.registerBoolean("particles", ModGameRules.MAGNET_PARTICLES, true);
            BRIDGE.registerInteger("particle_count", ModGameRules.MAGNET_PARTICLE_COUNT, 1, 0, Integer.MAX_VALUE);
            BRIDGE.registerInteger("max_particle_sources", ModGameRules.MAGNET_MAX_PARTICLE_SOURCES, 5, 0, Integer.MAX_VALUE);
            BRIDGE.registerInteger("speed", ModGameRules.MAGNET_SPEED_PERCENT, 80, Integer.MIN_VALUE, Integer.MAX_VALUE);
            BRIDGE.registerInteger("acceleration", ModGameRules.MAGNET_ACCELERATION_PERCENT, 10, Integer.MIN_VALUE, Integer.MAX_VALUE);
            BRIDGE.registerBoolean("instant", ModGameRules.MAGNET_INSTANT, false);
            BRIDGE.registerBoolean("los_only", ModGameRules.MAGNET_LOS_ONLY, true);
            BRIDGE.registerBoolean("keep_moving_if_unseen", ModGameRules.MAGNET_KEEP_MOVING_IF_UNSEEN, true);
            BRIDGE.registerBoolean("blocked_by_transparent", ModGameRules.MAGNET_BLOCKED_BY_TRANSPARENT, false);
            BRIDGE.registerBoolean("blocked_by_flora", ModGameRules.MAGNET_BLOCKED_BY_FLORA, false);
            BRIDGE.registerBoolean("blocked_by_block_entities", ModGameRules.MAGNET_BLOCKED_BY_BLOCK_ENTITIES, false);

            BRIDGE.setSaveCallback(server -> syncBridgeToConfigAndSave());

            boundEnabledRule = currentEnabled;
            boundRangeRule = currentRange;
            bridgeBoundOnce = true;
        }
        return BRIDGE;
    }

    public static GameRuleCommandBridge getBridge() {
        return ensureBridgeBound();
    }

    public static void register() {
        ensureBridgeBound();
        ModCommandDispatcher.init();
        ModCommandDispatcher.registerSuite(ROOT_PRIMARY, builder -> configureBuilder(ROOT_PRIMARY, builder));
        ModCommandDispatcher.registerSuite(ROOT_ALIAS, builder -> configureBuilder(ROOT_ALIAS, builder));
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        ensureBridgeBound();
        configureBuilder(ROOT_PRIMARY, UniversalCommandRegistry.builder(ROOT_PRIMARY, dispatcher)).register();
        configureBuilder(ROOT_ALIAS, UniversalCommandRegistry.builder(ROOT_ALIAS, dispatcher)).register();
    }

    private static UniversalCommandRegistry.Builder configureBuilder(
            String literal,
            UniversalCommandRegistry.Builder builder
    ) {
        GameRuleCommandBridge bridge = ensureBridgeBound();
        return builder
                .withRootLiteral(literal)
                .withModName(MOD_NAME)
                .withBridge(bridge)
                .withStatusSupplier(MagnetCommand::buildStatusLines)
                .withReloadAction(MagnetCommand::syncConfigReloadToBridgeAndServer)
                .withCustomSubcommand(
                        Commands.literal("toggle")
                                .requires(source -> source.hasPermission(Commands.LEVEL_ALL))
                                .executes(context -> toggleMagnet(context.getSource()))
                )
                .withCustomSubcommand(
                        Commands.literal("debug")
                                .requires(source -> source.hasPermission(Commands.LEVEL_ALL))
                                .executes(context -> debugMagnet(context.getSource()))
                                .then(Commands.literal("log")
                                        .requires(source -> source.hasPermission(Commands.LEVEL_GAMEMASTERS))
                                        .executes(context -> toggleDebugLogging(context.getSource())))
                );
    }

    private static List<String> buildStatusLines(ServerLevel level) {
        GameRuleCommandBridge bridge = ensureBridgeBound();
        Object enabled = bridge.getValue(level, "enabled");
        Object range = bridge.getValue(level, "range");
        Object instant = bridge.getValue(level, "instant");
        Object losOnly = bridge.getValue(level, "los_only");
        return List.of(
                "Master Toggle: §b" + enabled + " §7| Range: §b" + range + " blocks",
                "Instant Pickup: §b" + instant + " §7| LOS Only: §b" + losOnly,
                "Debug File Logger: " + (MagnetDebugLogger.enabled ? "§aENABLED" : "§cDISABLED")
        );
    }

    private static void syncBridgeToConfigAndSave() {
        GameRuleCommandBridge bridge = ensureBridgeBound();
        MagnetConfig config = MagnetConfig.get();

        config.enabled = getBridgeBoolean(bridge, "enabled", config.enabled);
        config.range = getBridgeInt(bridge, "range", config.range);
        config.noClip = getBridgeBoolean(bridge, "noclip", config.noClip);
        config.affectsXp = getBridgeBoolean(bridge, "affects_xp", config.affectsXp);
        config.particles = getBridgeBoolean(bridge, "particles", config.particles);
        config.particleCount = getBridgeInt(bridge, "particle_count", config.particleCount);
        config.maxParticleSources = getBridgeInt(bridge, "max_particle_sources", config.maxParticleSources);
        config.speed = getBridgeInt(bridge, "speed", config.speed);
        config.acceleration = getBridgeInt(bridge, "acceleration", config.acceleration);
        config.instant = getBridgeBoolean(bridge, "instant", config.instant);
        config.losOnly = getBridgeBoolean(bridge, "los_only", config.losOnly);
        config.keepMovingIfUnseen = getBridgeBoolean(bridge, "keep_moving_if_unseen", config.keepMovingIfUnseen);
        config.blockedByTransparent = getBridgeBoolean(bridge, "blocked_by_transparent", config.blockedByTransparent);
        config.blockedByFlora = getBridgeBoolean(bridge, "blocked_by_flora", config.blockedByFlora);
        config.blockedByBlockEntities = getBridgeBoolean(bridge, "blocked_by_block_entities", config.blockedByBlockEntities);

        MagnetConfig.save();
    }

    private static void syncConfigReloadToBridgeAndServer(MinecraftServer server) {
        MagnetConfig.reload();
        MagnetConfig config = MagnetConfig.get();
        GameRuleCommandBridge bridge = ensureBridgeBound();

        setBridgeEntryValue(bridge, "enabled", config.isEnabled());
        setBridgeEntryValue(bridge, "range", config.getRange());
        setBridgeEntryValue(bridge, "noclip", config.isNoClip());
        setBridgeEntryValue(bridge, "affects_xp", config.isAffectsXp());
        setBridgeEntryValue(bridge, "particles", config.isParticles());
        setBridgeEntryValue(bridge, "particle_count", config.getParticleCount());
        setBridgeEntryValue(bridge, "max_particle_sources", config.getMaxParticleSources());
        setBridgeEntryValue(bridge, "speed", config.getSpeed());
        setBridgeEntryValue(bridge, "acceleration", config.getAcceleration());
        setBridgeEntryValue(bridge, "instant", config.isInstant());
        setBridgeEntryValue(bridge, "los_only", config.isLosOnly());
        setBridgeEntryValue(bridge, "keep_moving_if_unseen", config.isKeepMovingIfUnseen());
        setBridgeEntryValue(bridge, "blocked_by_transparent", config.isBlockedByTransparent());
        setBridgeEntryValue(bridge, "blocked_by_flora", config.isBlockedByFlora());
        setBridgeEntryValue(bridge, "blocked_by_block_entities", config.isBlockedByBlockEntities());

        if (server != null) {
            for (ServerLevel level : server.getAllLevels()) {
                applyBooleanRule(level, server, ModGameRules.MAGNET_ENABLED, config.isEnabled());
                applyIntRule(level, server, ModGameRules.MAGNET_RANGE, config.getRange());
                applyBooleanRule(level, server, ModGameRules.MAGNET_NOCLIP, config.isNoClip());
                applyBooleanRule(level, server, ModGameRules.MAGNET_AFFECTS_XP, config.isAffectsXp());
                applyBooleanRule(level, server, ModGameRules.MAGNET_PARTICLES, config.isParticles());
                applyIntRule(level, server, ModGameRules.MAGNET_PARTICLE_COUNT, config.getParticleCount());
                applyIntRule(level, server, ModGameRules.MAGNET_MAX_PARTICLE_SOURCES, config.getMaxParticleSources());
                applyIntRule(level, server, ModGameRules.MAGNET_SPEED_PERCENT, config.getSpeed());
                applyIntRule(level, server, ModGameRules.MAGNET_ACCELERATION_PERCENT, config.getAcceleration());
                applyBooleanRule(level, server, ModGameRules.MAGNET_INSTANT, config.isInstant());
                applyBooleanRule(level, server, ModGameRules.MAGNET_LOS_ONLY, config.isLosOnly());
                applyBooleanRule(level, server, ModGameRules.MAGNET_KEEP_MOVING_IF_UNSEEN, config.isKeepMovingIfUnseen());
                applyBooleanRule(level, server, ModGameRules.MAGNET_BLOCKED_BY_TRANSPARENT, config.isBlockedByTransparent());
                applyBooleanRule(level, server, ModGameRules.MAGNET_BLOCKED_BY_FLORA, config.isBlockedByFlora());
                applyBooleanRule(level, server, ModGameRules.MAGNET_BLOCKED_BY_BLOCK_ENTITIES, config.isBlockedByBlockEntities());
            }
        }
    }

    private static boolean getBridgeBoolean(GameRuleCommandBridge bridge, String key, boolean fallback) {
        GameRuleCommandBridge.RuleEntry entry = bridge.getRuleEntry(key);
        if (entry != null && entry.getCurrentValue() instanceof Boolean value) {
            return value;
        }
        return fallback;
    }

    private static int getBridgeInt(GameRuleCommandBridge bridge, String key, int fallback) {
        GameRuleCommandBridge.RuleEntry entry = bridge.getRuleEntry(key);
        if (entry != null && entry.getCurrentValue() instanceof Number value) {
            return value.intValue();
        }
        return fallback;
    }

    private static void setBridgeEntryValue(GameRuleCommandBridge bridge, String key, Object value) {
        GameRuleCommandBridge.RuleEntry entry = bridge.getRuleEntry(key);
        if (entry != null) {
            entry.setCurrentValue(value);
        }
    }

    private static void applyBooleanRule(
            ServerLevel level,
            MinecraftServer server,
            GameRules.Key<GameRules.BooleanValue> key,
            boolean value
    ) {
        if (level != null && key != null) {
            level.getGameRules().getRule(key).set(value, server);
        }
    }

    private static void applyIntRule(
            ServerLevel level,
            MinecraftServer server,
            GameRules.Key<GameRules.IntegerValue> key,
            int value
    ) {
        if (level != null && key != null) {
            level.getGameRules().getRule(key).set(value, server);
        }
    }

    private static int toggleMagnet(CommandSourceStack source) throws CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        boolean newState = ((IMagnetPlayer) player).ig_magnet$toggleMagnet();

        if (newState) {
            source.sendSuccess(() -> Component.translatableWithFallback("chat.ig_magnet.enabled", "Item Magnet: Enabled"), false);
        } else {
            source.sendSuccess(() -> Component.translatableWithFallback("chat.ig_magnet.disabled", "Item Magnet: Disabled"), false);
        }

        return 1;
    }

    private static int toggleDebugLogging(CommandSourceStack source) {
        MagnetDebugLogger.enabled = !MagnetDebugLogger.enabled;
        boolean newState = MagnetDebugLogger.enabled;
        source.sendSuccess(() -> Component.literal("§e[Magnet] Debug file logging is now " + (newState ? "§aENABLED" : "§cDISABLED")), true);
        return 1;
    }

    private static int debugMagnet(CommandSourceStack source) throws CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        boolean masterEnabled = ModGameRules.getBoolean(player.level(), ModGameRules.MAGNET_ENABLED);
        boolean personalEnabled = ((IMagnetPlayer) player).ig_magnet$isMagnetEnabled();
        int range = ModGameRules.getInt(player.level(), ModGameRules.MAGNET_RANGE);
        boolean instant = ModGameRules.getBoolean(player.level(), ModGameRules.MAGNET_INSTANT);
        boolean losOnly = ModGameRules.getBoolean(player.level(), ModGameRules.MAGNET_LOS_ONLY);
        boolean logEnabled = MagnetDebugLogger.enabled;

        source.sendSuccess(() -> Component.literal("§e--- Magnet Debug Info ---"), false);
        source.sendSuccess(() -> Component.literal("Player Name: " + player.getScoreboardName()), false);
        source.sendSuccess(() -> Component.literal("Player UUID: " + player.getUUID().toString()), false);
        source.sendSuccess(() -> Component.literal("Global Master Toggle: " + masterEnabled), false);
        source.sendSuccess(() -> Component.literal("Player Toggle State: " + personalEnabled), false);
        source.sendSuccess(() -> Component.literal("Range: " + range), false);
        source.sendSuccess(() -> Component.literal("Instant Pickup: " + instant), false);
        source.sendSuccess(() -> Component.literal("LOS Only: " + losOnly), false);
        source.sendSuccess(() -> Component.literal("Spectator: " + player.isSpectator()), false);
        source.sendSuccess(() -> Component.literal("Dead/Dying: " + player.isDeadOrDying()), false);
        source.sendSuccess(() -> Component.literal("Debug File Logger: " + (logEnabled ? "§aENABLED" : "§cDISABLED") + " (Toggle with /magnet debug log)"), false);

        AABB area = player.getBoundingBox().inflate(10);
        List<ItemEntity> items = player.level().getEntitiesOfClass(ItemEntity.class, area, Entity::isAlive);
        source.sendSuccess(() -> Component.literal("Nearby Items (10 blocks): " + items.size()), false);
        if (!items.isEmpty()) {
            ItemEntity nearest = items.get(0);
            source.sendSuccess(() -> Component.literal("Nearest Item ID: " + nearest.getId()), false);
            if (losOnly) {
                boolean trackerCanSee = PlayerVisionTracker.canSee(player, nearest);

                Vec3 start = player.getEyePosition();
                Vec3 end = new Vec3(nearest.getX(), nearest.getY() + nearest.getBbHeight() / 2.0, nearest.getZ());
                ClipContext clipContext = new ClipContext(
                        start, end, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, player
                );
                BlockHitResult hitResult = player.level().clip(clipContext);
                boolean vanillaCanSee = hitResult.getType() == HitResult.Type.MISS;

                source.sendSuccess(() -> Component.literal("PlayerVisionTracker.canSee: " + trackerCanSee), false);
                source.sendSuccess(() -> Component.literal("Vanilla Raycast canSee: " + vanillaCanSee), false);
            }
        }
        source.sendSuccess(() -> Component.literal("§e-------------------------"), false);

        return 1;
    }
}
