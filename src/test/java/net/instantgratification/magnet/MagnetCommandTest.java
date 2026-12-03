// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3
package net.instantgratification.magnet;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.dasik.social.api.command.GameRuleCommandBridge;
import net.dasik.social.api.command.ModCommandDispatcher;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.instantgratification.magnet.config.MagnetConfig;
import net.minecraft.SharedConstants;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.Bootstrap;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.*;

class MagnetCommandTest {

    private static CommandDispatcher<CommandSourceStack> dispatcher;

    private static final Set<String> EXPECTED_BRIDGE_KEYS = Set.of(
            "enabled",
            "noclip",
            "affects_xp",
            "particles",
            "instant",
            "los_only",
            "keep_moving_if_unseen",
            "blocked_by_transparent",
            "blocked_by_flora",
            "blocked_by_block_entities",
            "range",
            "particle_count",
            "max_particle_sources",
            "speed",
            "acceleration"
    );

    private static class RecordingSource implements CommandSource {
        final List<Component> messages = new ArrayList<>();

        @Override
        public void sendSystemMessage(Component message) {
            this.messages.add(message);
        }

        @Override
        public boolean acceptsSuccess() {
            return true;
        }

        @Override
        public boolean acceptsFailure() {
            return true;
        }

        @Override
        public boolean shouldInformAdmins() {
            return false;
        }
    }

    private static CommandSourceStack createSource(RecordingSource sink, boolean isOp) {
        PermissionSet permissions = isOp ? PermissionSet.ALL_PERMISSIONS : PermissionSet.NO_PERMISSIONS;
        String name = isOp ? "Admin" : "Player";
        return new CommandSourceStack(
                sink,
                Vec3.ZERO,
                Vec2.ZERO,
                null,
                permissions,
                name,
                Component.literal(name),
                null,
                null
        );
    }

    @BeforeAll
    static void setup() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        ModCommandDispatcher.clearForTesting();
        MagnetCommand.register();
        dispatcher = new CommandDispatcher<>();
        CommandRegistrationCallback.EVENT.invoker().register(dispatcher, null, null);
    }

    @AfterAll
    static void tearDown() {
        MagnetCommand.getBridge().resetToDefaults(null);
        ModCommandDispatcher.clearForTesting();
    }

    private void assertAllNineSubcommands(CommandDispatcher<CommandSourceStack> targetDispatcher) {
        for (String rootLiteral : List.of("magnet", "ig_magnet")) {
            CommandNode<CommandSourceStack> root = targetDispatcher.getRoot().getChild(rootLiteral);
            assertNotNull(root, "Root literal /" + rootLiteral + " must exist in dispatcher");
            assertNotNull(root.getCommand(), "Root literal /" + rootLiteral + " must have an executable hint handler");

            CommandNode<CommandSourceStack> helpNode = root.getChild("help");
            assertNotNull(helpNode, "Subcommand /" + rootLiteral + " help must exist");
            assertNotNull(helpNode.getCommand(), "Subcommand /" + rootLiteral + " help must be executable");

            CommandNode<CommandSourceStack> statusNode = root.getChild("status");
            assertNotNull(statusNode, "Subcommand /" + rootLiteral + " status must exist");
            assertNotNull(statusNode.getCommand(), "Subcommand /" + rootLiteral + " status must be executable");

            CommandNode<CommandSourceStack> getNode = root.getChild("get");
            assertNotNull(getNode, "Subcommand /" + rootLiteral + " get must exist");
            CommandNode<CommandSourceStack> getKeyNode = getNode.getChild("key");
            assertNotNull(getKeyNode, "Subcommand /" + rootLiteral + " get <key> must exist");
            assertNotNull(getKeyNode.getCommand(), "Subcommand /" + rootLiteral + " get <key> must be executable");

            CommandNode<CommandSourceStack> setNode = root.getChild("set");
            assertNotNull(setNode, "Subcommand /" + rootLiteral + " set must exist");
            CommandNode<CommandSourceStack> setKeyNode = setNode.getChild("key");
            assertNotNull(setKeyNode, "Subcommand /" + rootLiteral + " set <key> must exist");
            CommandNode<CommandSourceStack> setValueNode = setKeyNode.getChild("value");
            assertNotNull(setValueNode, "Subcommand /" + rootLiteral + " set <key> <value> must exist");
            assertNotNull(setValueNode.getCommand(), "Subcommand /" + rootLiteral + " set <key> <value> must be executable");

            CommandNode<CommandSourceStack> resetNode = root.getChild("reset");
            assertNotNull(resetNode, "Subcommand /" + rootLiteral + " reset must exist");
            assertNotNull(resetNode.getCommand(), "Subcommand /" + rootLiteral + " reset must be executable");

            CommandNode<CommandSourceStack> reloadNode = root.getChild("reload");
            assertNotNull(reloadNode, "Subcommand /" + rootLiteral + " reload must exist");
            assertNotNull(reloadNode.getCommand(), "Subcommand /" + rootLiteral + " reload must be executable");

            CommandNode<CommandSourceStack> toggleNode = root.getChild("toggle");
            assertNotNull(toggleNode, "Subcommand /" + rootLiteral + " toggle must exist");
            assertNotNull(toggleNode.getCommand(), "Subcommand /" + rootLiteral + " toggle must be executable");

            CommandNode<CommandSourceStack> debugNode = root.getChild("debug");
            assertNotNull(debugNode, "Subcommand /" + rootLiteral + " debug must exist");
            assertNotNull(debugNode.getCommand(), "Subcommand /" + rootLiteral + " debug must be executable");

            CommandNode<CommandSourceStack> logNode = debugNode.getChild("log");
            assertNotNull(logNode, "Subcommand /" + rootLiteral + " debug log must exist");
            assertNotNull(logNode.getCommand(), "Subcommand /" + rootLiteral + " debug log must be executable");
        }
    }

    @Test
    @DisplayName("Pillar 3: Verify all 9 subcommands on /magnet and /ig_magnet via ModCommandDispatcher and direct register")
    void testCommandTreeHierarchyAndDirectRegistration() {
        assertAllNineSubcommands(dispatcher);

        CommandDispatcher<CommandSourceStack> isolatedDispatcher = new CommandDispatcher<>();
        MagnetCommand.register(isolatedDispatcher);
        assertAllNineSubcommands(isolatedDispatcher);
    }

    @Test
    @DisplayName("Pillar 3: Verify permission predicates for LEVEL_ALL vs LEVEL_GAMEMASTERS")
    void testPermissionGates() throws Exception {
        RecordingSource nonOpSink = new RecordingSource();
        RecordingSource opSink = new RecordingSource();
        CommandSourceStack nonOpSource = createSource(nonOpSink, false);
        CommandSourceStack opSource = createSource(opSink, true);

        for (String rootLiteral : List.of("magnet", "ig_magnet")) {
            CommandNode<CommandSourceStack> root = dispatcher.getRoot().getChild(rootLiteral);
            assertNotNull(root);

            assertTrue(root.getChild("help").canUse(nonOpSource), "/" + rootLiteral + " help must allow LEVEL_ALL");
            assertTrue(root.getChild("status").canUse(nonOpSource), "/" + rootLiteral + " status must allow LEVEL_ALL");
            assertTrue(root.getChild("get").canUse(nonOpSource), "/" + rootLiteral + " get must allow LEVEL_ALL");
            assertTrue(root.getChild("toggle").canUse(nonOpSource), "/" + rootLiteral + " toggle must allow LEVEL_ALL");
            assertTrue(root.getChild("debug").canUse(nonOpSource), "/" + rootLiteral + " debug must allow LEVEL_ALL");

            assertFalse(root.getChild("set").canUse(nonOpSource), "/" + rootLiteral + " set must reject non-OP");
            assertFalse(root.getChild("reset").canUse(nonOpSource), "/" + rootLiteral + " reset must reject non-OP");
            assertFalse(root.getChild("reload").canUse(nonOpSource), "/" + rootLiteral + " reload must reject non-OP");
            assertFalse(root.getChild("debug").getChild("log").canUse(nonOpSource),
                    "/" + rootLiteral + " debug log must reject non-OP");

            assertTrue(root.getChild("set").canUse(opSource), "/" + rootLiteral + " set must allow LEVEL_GAMEMASTERS");
            assertTrue(root.getChild("reset").canUse(opSource), "/" + rootLiteral + " reset must allow LEVEL_GAMEMASTERS");
            assertTrue(root.getChild("reload").canUse(opSource), "/" + rootLiteral + " reload must allow LEVEL_GAMEMASTERS");
            assertTrue(root.getChild("debug").getChild("log").canUse(opSource),
                    "/" + rootLiteral + " debug log must allow LEVEL_GAMEMASTERS");
        }

        // Headless execution of non-OP status & get queries (level == null safe fallback)
        assertEquals(1, dispatcher.execute("magnet status", nonOpSource));
        assertFalse(nonOpSink.messages.isEmpty(), "status must emit output");
        assertTrue(nonOpSink.messages.get(0).getString().contains("Master Toggle:"), "status must include custom lines");

        nonOpSink.messages.clear();
        assertEquals(1, dispatcher.execute("ig_magnet get range", nonOpSource));
        assertEquals(1, nonOpSink.messages.size());
        assertTrue(nonOpSink.messages.get(0).getString().contains("range"), "get must report queried key");
    }

    @Test
    @DisplayName("Pillar 1 & 4: Verify all 15 bridge keys, saturation, parse errors, saveCallback, and resetToDefaults")
    void testBridgeKeysSaturationAndConfigSync(@TempDir Path tempDir) {
        MagnetConfig.load(tempDir);
        GameRuleCommandBridge bridge = MagnetCommand.getBridge();
        bridge.resetToDefaults(null);

        assertEquals(EXPECTED_BRIDGE_KEYS, bridge.getRegisteredKeys(),
                "Bridge must register exact 15 Magnet configuration keys");

        // Negative parity & Freedom Over Anti-Crash saturation
        GameRuleCommandBridge.SetResult lowRange = bridge.setValue(null, "range", "0");
        assertEquals(GameRuleCommandBridge.Status.SATURATED_WARNING, lowRange.getStatus());
        assertEquals(1, lowRange.getValue());

        GameRuleCommandBridge.SetResult overflowRange = bridge.setValue(null, "range", "99999999999999");
        assertEquals(GameRuleCommandBridge.Status.SATURATED_WARNING, overflowRange.getStatus());
        assertEquals(Integer.MAX_VALUE, overflowRange.getValue());

        GameRuleCommandBridge.SetResult parseError = bridge.setValue(null, "range", "abc");
        assertEquals(GameRuleCommandBridge.Status.ERROR_PARSE, parseError.getStatus());

        // Set all 15 keys via bridge and verify saveCallback syncs into MagnetConfig.get()
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "enabled", "false").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "range", "24").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "noclip", "false").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "affects_xp", "false").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "particles", "false").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "particle_count", "7").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "max_particle_sources", "15").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "speed", "250").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "acceleration", "45").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "instant", "true").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "los_only", "false").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "keep_moving_if_unseen", "false").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "blocked_by_transparent", "true").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "blocked_by_flora", "true").getStatus());
        assertEquals(GameRuleCommandBridge.Status.SUCCESS, bridge.setValue(null, "blocked_by_block_entities", "true").getStatus());

        MagnetConfig cfg = MagnetConfig.get();
        assertFalse(cfg.isEnabled());
        assertEquals(24, cfg.getRange());
        assertFalse(cfg.isNoClip());
        assertFalse(cfg.isAffectsXp());
        assertFalse(cfg.isParticles());
        assertEquals(7, cfg.getParticleCount());
        assertEquals(15, cfg.getMaxParticleSources());
        assertEquals(250, cfg.getSpeed());
        assertEquals(45, cfg.getAcceleration());
        assertTrue(cfg.isInstant());
        assertFalse(cfg.isLosOnly());
        assertFalse(cfg.isKeepMovingIfUnseen());
        assertTrue(cfg.isBlockedByTransparent());
        assertTrue(cfg.isBlockedByFlora());
        assertTrue(cfg.isBlockedByBlockEntities());

        // Verify reload() reloads persisted values from disk
        cfg.range = 99;
        MagnetConfig.reload();
        assertEquals(24, MagnetConfig.get().getRange(), "MagnetConfig.reload() must restore persisted config from disk");

        // Verify resetToDefaults restores factory defaults and syncs via saveCallback
        bridge.resetToDefaults(null);
        MagnetConfig resetCfg = MagnetConfig.get();
        assertTrue(resetCfg.isEnabled());
        assertEquals(12, resetCfg.getRange());
        assertTrue(resetCfg.isNoClip());
        assertTrue(resetCfg.isAffectsXp());
        assertTrue(resetCfg.isParticles());
        assertEquals(1, resetCfg.getParticleCount());
        assertEquals(5, resetCfg.getMaxParticleSources());
        assertEquals(80, resetCfg.getSpeed());
        assertEquals(10, resetCfg.getAcceleration());
        assertFalse(resetCfg.isInstant());
        assertTrue(resetCfg.isLosOnly());
        assertTrue(resetCfg.isKeepMovingIfUnseen());
        assertFalse(resetCfg.isBlockedByTransparent());
        assertFalse(resetCfg.isBlockedByFlora());
        assertFalse(resetCfg.isBlockedByBlockEntities());
    }

    @Test
    @DisplayName("Pillar 5: Verify MagnetCommand.java contains zero bare Component.translatable( and zero client imports")
    void testMagnetCommandSourceHygiene() throws IOException {
        Path cmdPath = Paths.get("src/main/java/net/instantgratification/magnet/MagnetCommand.java");
        assertTrue(Files.exists(cmdPath), "MagnetCommand.java must exist");
        String content = Files.readString(cmdPath, StandardCharsets.UTF_8);

        assertTrue(content.startsWith("// Copyright (C) 2026 Dasik (Rifaditya) | GNU GPLv3"),
                "MagnetCommand.java must start with GPLv3 header");
        assertFalse(content.contains("net.minecraft.client."),
                "MagnetCommand.java must contain zero client imports");
        assertFalse(content.contains("Component.translatable("),
                "MagnetCommand.java must not contain bare Component.translatable( calls");
        assertTrue(content.contains("Component.translatableWithFallback("),
                "MagnetCommand.java must use Component.translatableWithFallback( for toggle messages");
    }
}
