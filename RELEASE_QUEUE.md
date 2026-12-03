# 📋 Magnet, Let me get that! Release Queue & Backlog

This file tracks which built versions (from the central archive folder "E:\Minecraft Project\Instant Gratification Collection\Magnet Let me get that\Archive Jar of all versions") have been manually uploaded to Modrinth/CurseForge.
Open this file in your editor and change `[ ]` to `[x]` when you publish a version.

## 🚀 Published & Backlog Queue

- [ ] **Magnet 1.3.19+26.1.2** - Migrate Command Suite to Universal Brigadier Command Framework (BL-MAG-004)
- [x] **1.3.18+26.1.2** (2026-10-23) - - **Crash Fix**: Corrected PlayerMixin injection target descriptor on Level.getEntities to resolve startup player initialization crash.

- [x] **1.3.17+26.1.2** (2026-10-20) - - **Velocity Synchronization**: Restored `entity.hurtMarked = true;` during item pull vectors. - - **Runtime Safety**: Purged `ModVersionGuard` reflection in compliance with Knot ClassLoader runtime safety. - - **UniversalConfigScreen Migration**: Migrated in-game configuration GUI to DasikLibrary UniversalConfigScreen and @ConfigOption architecture. - - **Dependency Alignment**: Upgraded to DasikLibrary 1.11.2 and Fabric Loader 0.19.5.
- [x] **1.1.4+26.1.2** (2026-09-05) - - **Config Uniformity**: Added top-pinned Ko-fi creator support button across Speeds, LOS, and Visuals categories. - - **Localization Polish**: Reframed config warning and removed repetitive notice boilerplate from option descriptions in `en_us.json`.
- [x] **1.1.3+26.1.2** (2026-09-05) - - **YACL v3 Migration**: Migrated in-game configuration GUI from Cloth Config to YetAnotherConfigLib v3 (YACL) for unified cross-version consistency. - - **Creator Support**: Integrated top-pinned Ko-fi support button into General configuration category. - - **Dependency Alignment**: Upgraded DasikLibrary dependency to 1.8.38.
- [x] **1.1.2+26.1.2** (2026-08-19) - - **Modernized Raytracing & LOS Engine**: Upgraded to DasikLibrary 1.8.23 on-demand vision engine, removed obsolete per-tick listener registrations, and enabled 360° spherical line-of-sight checks.
