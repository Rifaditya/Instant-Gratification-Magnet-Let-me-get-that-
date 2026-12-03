# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

## [1.0.3+1.20.1] - 2026-12-03

### Fixed
- **Vanilla-Client Server Join Sync**: Guarded toggle state network synchronization (`MagnetTogglePayload`) with `ServerPlayNetworking.canSend` so unmodded vanilla clients can join, respawn, and toggle magnet state cleanly on dedicated servers without channel errors while modded clients retain keybind/HUD sync.
- **Legacy GameRule Category Fallback**: Replaced bare `Component.translatable` in `ModGameRules.MAGNET_CATEGORY` with `Component.translatableWithFallback` so unmodded vanilla clients render `"Magnet, Let me get that!"` cleanly.

## [1.0.2+1.20.1] - 2026-12-03

### Changed
- **Universal Command Suite Migration**: Migrated `/magnet` and `/ig_magnet` to DasikLibrary's `ModCommandDispatcher`, `UniversalCommandRegistry`, and `GameRuleCommandBridge`, adding `help`, `status`, `get`, `set`, `reset`, and `reload` subcommands with 2-way `MagnetConfig` persistence and live world `GameRules` synchronization.

### Fixed
- **Admin Permission Guard**: Restricted `/magnet debug log` and `/ig_magnet debug log` to `LEVEL_GAMEMASTERS` (OPs) while preserving `LEVEL_ALL` access for `toggle` and read-only `debug` diagnostics.
- **Vanilla-Client Toggle Feedback**: Replaced bare `Component.translatable` calls in `toggle` with `Component.translatableWithFallback` so unmodded vanilla clients render readable status messages.

## [1.0.1+1.20.1] - 2026-10-23

### Fixed
- **Player Initialization Crash**: Resolved fatal startup crash during player initialization by correcting the mixin injection target on `Player.aiStep` to `Level.getEntities(Entity, AABB)` descriptor.

## [1.0.0+1.20.1] - 2026-10-20

### Added
- **Multi-Era Anchor Support**: Ground-zero initial release for Minecraft 1.20.1 (Java 17).
- **Intrinsic Item Magnetism**: Pull items and XP orbs toward the player with customizable velocity, acceleration, and LOS awareness.
- **Dynamic GameRules Suite**: Configurable via `/gamerule ig:magnet_*` with real-time GameRule synchronization.
- **UniversalConfigScreen Integration**: Full client configuration GUI powered by DasikLibrary and ModMenu.
- **LOS-Aware Line of Sight Raycasting**: Powered by DasikLibrary's 360° spherical raytracing engine.
- **Toggle Keybinding**: Client-side toggle keybinding (`\`) with instant status HUD overlay message.
