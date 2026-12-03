# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

## [1.3.20+26.2] - 2026-12-03

### Fixed
- **Vanilla-Client Server Join Sync**: Guarded toggle state network synchronization (`MagnetTogglePayload`) with `ServerPlayNetworking.canSend` so unmodded vanilla clients can join, respawn, and toggle magnet state cleanly on dedicated servers without channel errors while modded clients retain keybind/HUD sync.

## [1.3.19+26.2] - 2026-12-03

### Changed
- **Universal Command Suite Migration**: Migrated `/magnet` and `/ig_magnet` to DasikLibrary's `ModCommandDispatcher`, `UniversalCommandRegistry`, and `GameRuleCommandBridge`, adding `help`, `status`, `get`, `set`, `reset`, and `reload` subcommands with 2-way `MagnetConfig` persistence and live world `GameRule` synchronization.

### Fixed
- **Admin Permission Guard**: Restricted `/magnet debug log` and `/ig_magnet debug log` to `LEVEL_GAMEMASTERS` (OPs) while preserving `LEVEL_ALL` access for `toggle` and read-only `debug` diagnostics.
- **Vanilla-Client Toggle Feedback**: Replaced bare `Component.translatable` calls in `toggle` with `Component.translatableWithFallback` so unmodded vanilla clients render readable status messages.

## [1.3.18+26.2] - 2026-10-23

### Fixed
- **Player Initialization Crash**: Resolved fatal startup crash during player initialization by correcting the mixin injection target on `Player.aiStep` to `Level.getEntities(Entity, AABB)` descriptor.

## [1.3.17+26.2] - 2026-10-20

### Fixed
- **Runtime Safety & Anti-Reflection**: Purged obsolete `ModVersionGuard` reflection and `Class.forName` invocations in compliance with the Knot ClassLoader Runtime Safety Standard.
- **Platform Metadata**: Aligned Modrinth project metadata and source links in `fabric.mod.json`.
- **Distribution Integrity**: Fixed release archive output paths and enabled automated External Vault sync.

## [1.3.16+26.2] - 2026-10-18

### Changed
- **UniversalConfigScreen Migration**: Migrated in-game configuration screen to DasikLibrary's `UniversalConfigScreen` and `@ConfigOption` architecture, purging 270 lines of custom YACL boilerplate.
- **Automated Creator Support**: Embedded Ko-fi and Discord creator support touchpoints into all configuration categories.
- **Live GameRule Synchronization**: Adjusting client GUI sliders now synchronizes in real time with active world GameRules.
- **Dependency Update**: Upgraded to DasikLibrary 1.11.2.

## [1.3.14+26.2] - 2026-09-05

### Changed
- **DasikLibrary 1.8.39 Alignment**: Upgraded to DasikLibrary 1.8.39, adopting formal `@DasikApiStatus` / `@APIDasikStatus` API governance and client side-safety architecture.
- **License Normalization**: Standardized single-line GPLv3 headers across all source files.

## [1.3.13+26.2] - 2026-09-05

### Fixed
- **Client Side-Safety Annotations**: Annotated `YaclScreenHelper`, `ModMenuIntegration`, and `MagnetModClient` with `@Environment(EnvType.CLIENT)`, eliminating dedicated server classloading hazards and aligning with the Client Side-Safety Standard.

## [1.3.12+26.2] - 2026-09-05

### Changed
- **Mixin Modernization**: Refactored brittle ordinal `@ModifyVariable(at = @At("STORE"), ordinal = 0)` in `PlayerMixin` to targeted `@ModifyArg` on `Level.getEntitiesOfClass(...)`, eliminating local variable index fragility.
- **Player Agency & True Sandbox Freedom**: Unlocked `MAGNET_RANGE` to `.range(1, Integer.MAX_VALUE)`, and unlocked speeds, accelerations, and particle caps to `Integer.MAX_VALUE` (and `Integer.MIN_VALUE` for speeds enabling repulsive magnet physics).
- **License Header Standardization**: Normalized headers to single-line GPLv3 format.

## [1.3.9+26.2] - 2026-08-19

### Changed
- **Modernized Raytracing & LOS Engine**:
  - Upgraded to `dasik-library` 1.8.23 on-demand vision engine.
  - Removed obsolete background-polling listener registrations from `MagnetManager.tick()`, eliminating useless per-tick method invocations.
  - Upgraded `MagnetMovement.pull()` to 360° spherical Line-Of-Sight raycasting (`PlayerVisionTracker.canSee(player, entity, range, 360.0)`), allowing items in open rooms behind the player to be magnetized with 0.0001μs distance fast-failing.
  - Added null safety and pre-filtered distance checks to `SecondaryVisionCheck`.

## [1.3.8+26.2] - 2026-07-22

### Fixed
- **ModVersionGuard Protection Banner**: Updated `ModVersionGuard.java` to use Knot ClassLoader resolution (`Thread.currentThread().getContextClassLoader()`) and display explicit pre-release protection warnings upon an API mismatch.

## [1.3.7+26.2] - 2026-07-22

### Added
- **Forward Compatibility & Version Guard**: Configured `fabric.mod.json` with `"minecraft": ">=26.2-"` for open-ended forward compatibility. Added zero-dependency `ModVersionGuard` check on startup to display human-readable guidance if an incompatible Minecraft API version is encountered.

## [1.3.6-26.2+] - 2026-07-21

### Fixed
- **Cross-Version InputConstants Crash**: Resolved `NoSuchFieldError` crash during game startup on Minecraft 26.3 Snapshot 4 by replacing static `InputConstants.Type.KEYSYM` references with a dynamic runtime lookup helper. Supports both Minecraft 26.2 (`KEYSYM`) and 26.3+ (`KEYBOARD`) in a single unified JAR.

## [1.3.5-26.2] - 2026-07-21

### Refactored
- **State Storage Architecture Overhaul**: Replaced static `ConcurrentHashMap` with instance-scoped mixin fields on `Player`. Completely eliminated JVM static memory leaks on player disconnects and prevented singleplayer client/server thread state pollution.
- **Native Respawn State Copying**: Integrated Fabric's native `ServerPlayerEvents.COPY_FROM` hook to copy player toggle preferences directly from old to new entity instances upon death/respawn and dimension changes.

### Fixed
- **Instant Pickup Safety Gating**: Added spectator and dead checks to `PlayerMixin.ig_magnet$expandPickupArea` so dying or spectating players cannot vacuum items in instant mode.

## [1.3.4-26.2] - 2026-07-15

### Fixed
- **Post-Death Vision Desync**: Replaced fragile `PlayerVisionTracker` dependency with a robust, direct visual raycast (`level.clip(...)`) to fix the player magnet failing to pull items after respawn.

### Added
- **Dedicated Debug Logger File**: Implemented `MagnetDebugLogger` to record precise packet, tick, NBT, and pull events (along with rejection reasons) to `logs/ig_magnet_debug.log`.

## [1.3.3-26.2] - 2026-07-15

### Added
- **In-Game Debugging Command**: Registered `/magnet debug` and `/ig_magnet debug` to print internal state details (Player UUID, toggles, GameRules, spectator status, line-of-sight checks) directly to the in-game chat window.
- **Diagnostic Logging**: Added diagnostic logging to keybinds, packets, NBT reads, and player ticks to track down the player respawn toggle issue.

## [1.3.2-26.2] - 2026-07-15

### Fixed
- **Master Toggle Instant Pickup Bypass**: Fixed a bypass where the global `ig:magnet_enabled` GameRule being set to `false` did not disable the expanded bounding box in instant pickup mode.
- **Mixin Naming Compliance**: Renamed methods in `IMagnetEntity` and `MixinEntity` from `ig$` to `ig_magnet$` to ensure strict compliance with mixin prefix requirements.

### Performance
- **Zero Heap Allocations in Tick**: Refactored `SecondaryVisionCheck.java` to use a `ThreadLocal` mutable context class, eliminating garbage collector allocation pressure in the player tick loop.

## [1.3.1-26.2] - 2026-07-14

### Fixed
- **Instant Pickup Toggle Bypass**: Fixed player magnet toggle being ignored when the `ig:magnet_instant` GameRule was active. Instant pickup mode now respects each player's personal toggle status.
- **Double-Sync Command**: Removed redundant network sync packet when using the `/magnet toggle` command.

### Removed
- Unused import statement in `MagnetCommand.java`.

## [1.3.0-26.2] - 2026-07-12

### Fixed
- **Magnet Stuck Off After Death (Final Fix)**: Migrated player magnet toggle state storage from a per-entity instance field to a static UUID-keyed `ConcurrentHashMap`. Because player UUIDs persist across death/respawn/dimension-change entity recreation, toggle state is now inherently preserved without relying on `ServerPlayerEvents.COPY_FROM`.

### Removed
- **COPY_FROM Handler**: Removed the `ServerPlayerEvents.COPY_FROM` event listener, which is no longer needed with UUID-based state persistence.

## [1.2.0+26.2] - 2026-07-11

### Changed
- Migrated configuration screen GUI from Cloth Config to YetAnotherConfigLib (YACL) v3. Swapped all dependencies, suggested metadata, and ModMenu factory targets.

## [1.1.9+26.2] - 2026-07-11

### Added
- Appended `§6Notice:§r` warning notice to all config option descriptions inside `en_us.json` and wired them to `ClothConfigScreenHelper` tooltips to warn players about the config-only-defaults behavior.

## [1.1.8-26.2] - 2026-07-05

### Changed
- **Versioning Standard Alignment**: Removed alphanumeric suffixes from mod version (`1.1.7+A-26.2` ➔ `1.1.8-26.2`) to follow the clean hyphenated SemVer formatting across Vanilla Outsider Collections.

## [1.1.7+A-26.2] - 2026-07-05

### Fixed
- **Respawn State Desync & Lock**: Fixed player magnet toggle states being lost or becoming untoggleable after death/respawn.
- **Server Thread-Safe Packets**: Wrapped server-side C2S packet handling inside the main server thread scheduler (`context.server().execute()`) to resolve race conditions with player instance swapping during respawn transitions.
- **Unconditional Client Sync**: Removed transient `canSend` network gates in both login and respawn events. Added automatic state synchronization inside the server player instance setters to guarantee client alignment when toggles are changed.

## [1.1.6+A-26.2] - 2026-07-05

### Changed
- **Hotkey Interface Simplification**: Removed all hardcoded `Ctrl+Alt+Shift` keybinding modifiers from client input handling. Players can now toggle the magnet by directly pressing their bound key.
- **Default Keybind Relocation**: Changed default toggle keybind from `M` (which conflicts with standard map mods like JourneyMap or Xaero's) to `\` (backslash).

## [1.1.5+A-26.2] - 2026-07-03

### Fixed
- **Magnet Stuck Off After Death**: Fixed magnet toggle state being lost on death/respawn. When a player dies, Minecraft creates a new `Player` entity — the Mixin field was not being transferred. Added `ServerPlayerEvents.COPY_FROM` to carry the toggle state to the new player, and `ServerPlayerEvents.AFTER_RESPAWN` to sync the correct state back to the client. This also covers dimension changes (e.g. entering/leaving the Nether).

## [1.1.4+A-26.2] - 2026-07-03

### Fixed
- **Startup Crash (Mixin Descriptor Mismatch)**: Fixed a fatal `InvalidInjectionException` that crashed the game on launch. The `PlayerMixin` NBT save/load injectors were using the legacy `CompoundTag` parameter type, but 26.2 replaced it with the new `ValueOutput`/`ValueInput` storage API. Updated both `addAdditionalSaveData` and `readAdditionalSaveData` injectors to match the correct 26.2 method signatures.

## [1.1.3+A-26.2] - 2026-07-03

### Fixed
- **Ctrl+Alt+Shift+M Crash**: Resolved a `NoSuchMethodError` crash caused by calling the legacy `Gui.setOverlayMessage()` API. Now correctly uses the 26.2+ `Hud.setOverlayMessage()` path.

### Changed
- **NBT Toggle Persistence**: Replaced the static `ConcurrentHashMap`-based `MagnetPlayerState` with a Mixin-injected `IMagnetPlayer` interface on the `Player` entity. Individual magnet toggle states now persist to NBT (`level.dat`), surviving server restarts and re-logins.
- **Login State Synchronization**: Added a `ServerPlayConnectionEvents.JOIN` listener that sends the player's saved magnet state to the client on login, preventing desync after reconnecting.
- **26.2 NBT API Compliance**: Migrated `CompoundTag.getBoolean()` (now returns `Optional<Boolean>`) to `getBooleanOr()` for direct primitive access.
- **Memory Leak Elimination**: Removed `MagnetPlayerState.java` entirely, eliminating the unbounded memory growth from the static player UUID map.

## [1.1.2+A-26.2] - 2026-07-03

### Changed
- **Codebase Maintenance**: Removed an unused `Minecraft` import from `MagnetModClient.java` to align with standard code quality checks.

## [1.1.1+A-26.2] - 2026-06-25

### Changed
- **Client Magnet Toggle Hotkey**: Updated the default hotkey modifier pattern to require `Ctrl+Alt+Shift+M` to toggle the magnet state.
- **Window API Migration**: Modified key state queries to use the current client window instance directly, preventing null pointer crashes during initialization.

## [1.1.0+A-26.2] - 2026-06-19

### Added
- **Minecraft 26.2 Port**: Restructured the codebase and dependencies to target Minecraft 26.2-pre-1.
- **Client Magnet Toggle Hotkey**: Added a client-side keybinding (`Ctrl+M` by default) to toggle the item magnet on/off for the player.
- **Server Toggle Command**: Registered `/ig_magnet toggle` and `/magnet toggle` server-side commands, enabling vanilla clients (server-side only mod setup) to toggle their magnet state, while maintaining sync with modded clients.
