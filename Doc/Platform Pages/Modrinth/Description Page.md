<p align="center">
    <a href="https://discord.gg/EV99bgAFqb"><img src="https://img.shields.io/badge/Discord-Join_Community-5865F2?style=for-the-badge&logo=discord&logoColor=white" alt="Join Discord"></a>
    <a href="https://modrinth.com/mod/fabric-api"><img src="https://img.shields.io/badge/Requires-Fabric_API-blue?style=for-the-badge&logo=fabric" alt="Requires Fabric API"></a>
    <a href="https://modrinth.com/mod/dasik-library"><img src="https://img.shields.io/badge/Requires-Dasik_Library-orange?style=for-the-badge&logo=modrinth" alt="Modrinth: Dasik Library"></a>
    <img src="https://img.shields.io/badge/Language-Java_25-orange?style=for-the-badge&logo=java" alt="Java 25">
    <a href="https://rifaditya.github.io/DSRL/license.html"><img src="https://img.shields.io/badge/License-DSRL%20v1.0-blue?style=for-the-badge" alt="License DSRL v1.0"></a>
    <img src="https://img.shields.io/badge/Minecraft-26.2+-brightgreen?style=for-the-badge" alt="Minecraft 26.2+">
</p>

# 🧲 Magnet, Let me get that!

> **"If you can see it, you should have it."**

**Magnet, Let me get that!** is an intrinsic extension of your will. It creates a constant, powerful vacuum that pulls items and XP orbs directly to you. No items to hold, no energy to charge — just pure convenience.

Part of the **Instant Gratification Collection** — mods that respect the player's time.

---

## ✨ Features

### 🌪️ The Vacuum Field
Command the materials around you with surgical precision.

<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.53.38.png" width="45%" alt="Items being vacuumed to player (Particles: OFF)">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.53.41.png" width="45%" alt="Items phasing through walls (Particles: OFF)">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.32.18.png" width="45%" alt="Items being vacuumed to player (Particles: ON)">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.32.09.png" width="45%" alt="Items flowing with particle trails (Particles: ON)">
</p>

- **Intrinsic Magnetism**: No need to craft, hold, or equip a special item. The vacuum effect is tied directly to your player.
- **Phase Shifting (NoClip)**: Items don't get stuck on walls or under floors. They phase through terrain to reach your inventory.
- **LOS Awareness**: Magnetism respects Line of Sight to keep exploration challenging.
- **Terminal Velocity**: Items accelerate smoothly but aggressively towards you.
- **XP Sync**: Experience Orbs obey the same physical laws. Leave nothing behind.

### 🎯 Individual Player Toggles
You have full control over your personal vacuum field.
- **Dedicated Hotkey**: Press **`\` (backslash)** to instantly toggle your magnet on or off in-game. Fully rebindable via the standard Minecraft Controls menu.
- **Chat Command**: You can also use the `/magnet toggle` or `/ig_magnet toggle` command to switch your status.
- **Save State Persistence**: Your preference is saved directly to your player NBT save file (`level.dat`). It persists through deaths, dimension travel (Nether/End), and server restarts.
- **Login Auto-Sync**: The server automatically synchronizes your toggle status to your client upon joining, keeping HUD overlays in perfect sync.

### ⚙️ Pure GameRules Control
Configure every aspect of the vacuum field via the vanilla **Edit Game Rules** screen or commands.

<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.27.56.png" alt="Minecraft Game Rules screen showing the Magnet category">
</p>

- **Radius Control**: Adjust the pull distance (Default: 12 blocks).
- **Instant Warp Mode**: Toggle between smooth flight or instant teleportation to inventory.
- **Visual Trails & Source Throttling**: Optional cosmetic particles to track magnetized items, capped per-tick to eliminate lag on high-item drops.
- **Occlusion Settings**: Configure whether the magnet is blocked by transparent blocks, flora, or interactive furniture.

---

## ⚙️ Configuration (Native Game Rules)

> [!IMPORTANT]
> **Config vs. In-Game GameRules:**
> The global configuration file (`ig_magnet.json`) only defines **default values for new worlds** at creation time.
> If you have **already created/opened a world**, changing the config file will have no effect. You must change the settings in-game using the **Edit Game Rules** UI screen or the `/gamerule` command.

No messy config files. The mod uses the **Native Minecraft Game Rules** system. All mod parameters are grouped into a dedicated **"Magnet"** category in the official UI.

### 📋 Quick Commands
```sql
/gamerule ig:magnet_range 24         → Double the range
/gamerule ig:magnet_instant true     → Warp items directly to inventory
/gamerule ig:magnet_los_only true    → Require line-of-sight
/gamerule ig:magnet_affects_xp false → Disable XP magnetism
/magnet toggle                       → Toggle personal magnet field (or press '\')
/magnet debug                        → View player UUID, GameRules, and LOS check details
/magnet debug log                    → Toggle persistent log files in logs/ig_magnet_debug.log
```

---

## 💻 Server-Side Optional & Client Gating
- **Server-Side Optional**: "Magnet, Let me get that!" is fully compatible with vanilla clients! Vanilla clients can connect to servers running the mod without installing it.
- **Dedicated Server Support**: Client-only rendering logic is isolated to prevent classloading crashes on headless dedicated servers.
- **Performance Hardened**: Scan algorithms are highly optimized. Heavy spatial queries are cached to ensure zero TPS impact.

---

### 💬 Join the Community & Get Support
Looking for help, want to test early beta builds, or vote on upcoming features? Join our official Discord community!
<p align="center">
  <a href="https://discord.gg/EV99bgAFqb">
    <img src="https://img.shields.io/badge/💬_Discord-Join_Community-5865F2?style=for-the-badge&logo=discord&logoColor=white" alt="Join Official Discord">
  </a>
</p>

---

## ☕ Support

If you enjoy the **Instant Gratification Collection**, consider fueling future updates!

<p align="center">
  <a href="https://ko-fi.com/dasikigaijin/tip"><img src="https://img.shields.io/badge/Ko--fi-Support%20Me-FF5E5B?style=for-the-badge&logo=ko-fi&logoColor=white" alt="Ko-fi"></a>
  <a href="https://sociabuzz.com/dasikigaijin/tribe"><img src="https://img.shields.io/badge/SocioBuzz-Local_Support-7BB32E?style=for-the-badge" alt="SocioBuzz"></a>
  <a href="https://saweria.co/DasikIgaijinn"><img src="https://img.shields.io/badge/Saweria-Local_Support-FFA500?style=for-the-badge" alt="Saweria"></a>
</p>

> [!NOTE]
> **🇮🇩 Indonesian Users:** SocioBuzz and Saweria support local payment methods (Gopay, OVO, Dana, etc.) if you want to support me without using PayPal/Ko-fi!

---

## 📜 Credits & Modpack Permissions

| Role / Property | Author / Link |
| :--- | :--- |
| **Creator / Author** | **Dasik** (Rifaditya) |
| **Community** | [Official Discord](https://discord.gg/EV99bgAFqb) |
| **Collection** | Instant Gratification |
| **License** | [Dasik Source-on-Request License (DSRL v1.0)](https://rifaditya.github.io/DSRL/license.html) |
| **Source Code** | [GitHub - Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-](https://github.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-) |
| **Issue Tracker** | [GitHub Issues](https://github.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/issues) |
| **Documentation / Wiki** | [GitHub Wiki](https://github.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/wiki) |

> [!IMPORTANT]
> **📦 Modpack Permissions & Distribution:**<br>
> You are fully welcome to include this mod in any modpack on any platform! However, the mod file must be downloaded directly through official distribution channels (**Modrinth** or **CurseForge**). Re-uploading, mirroring, or redistributing the original mod JAR to third-party mirror sites, scraper portals, or unauthorized launchers is strictly prohibited.
> <br><br>
> **⚖️ License & Fork Guidelines (No Zero-Change Re-uploads):**<br>
> This project is licensed under the **[Dasik Source-on-Request License (DSRL v1.0)](https://rifaditya.github.io/DSRL/license.html)** (Copyleft, Source-on-Request). You are free to request the source code for inspection, learn from it, and build genuine, substantial modifications or community ports—provided your derivative remains licensed under DSRL v1.0 with proper attribution and source availability.<br>
> **However, straight 1:1 re-uploads, clone forks with no meaningful functional changes, or re-publishing identical builds under different project names (e.g. to farm downloads or rewards) are strictly forbidden.**

---

<div align="center">

**Made with ❤️ for the Minecraft community**

*Part of the Instant Gratification Collection*

</div>
