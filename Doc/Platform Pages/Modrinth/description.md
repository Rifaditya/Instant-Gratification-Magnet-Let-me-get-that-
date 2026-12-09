<p align="center">
  <a href="https://discord.gg/EV99bgAFqb"><img src="https://img.shields.io/badge/Discord-Join_Community-5865F2?style=for-the-badge&logo=discord&logoColor=white" alt="Join Discord"></a>
  <a href="https://modrinth.com/mod/fabric-api"><img src="https://img.shields.io/badge/Requires-Fabric_API-blue?style=for-the-badge&logo=fabric" alt="Requires Fabric API"></a>
  <a href="https://modrinth.com/mod/dasik-library"><img src="https://img.shields.io/badge/Requires-Dasik_Library_%3E%3D1.11.0-purple?style=for-the-badge" alt="Requires Dasik Library"></a>
  <img src="https://img.shields.io/badge/Environment-Server_%26_Client-success?style=for-the-badge" alt="Server & Client">
  <img src="https://img.shields.io/badge/Language-Java_25-orange?style=for-the-badge&logo=java" alt="Java 25">
  <img src="https://img.shields.io/badge/License-DSRL_v1.0-green?style=for-the-badge" alt="License DSRL v1.0">
</p>

# 🧲 Magnet (Let Me Get That!)

> **"If You Can See It, You Should Have It. Pure Magnetic Suction at Your Command."**

> [!NOTE]
> **1 Jar 1 Version Policy:** I build **1 dedicated JAR for each Minecraft version** (e.g. MC 26.2, MC 26.3). Please download the exact build that matches your Minecraft installation.
>
> **Required Dependencies:** Fabric API + [Dasik Library](https://modrinth.com/mod/dasik-library) `>=1.11.0`

Tired of watching your mined diamonds tumble into lava? Tired of swimming through water streams or digging through dirt piles just to retrieve scattered mob drops?

**Magnet (Let Me Get That!)** gives your player intrinsic magnetic attraction — a seamless, configurable vacuum field that draws ground items and XP orbs straight to you. No trinkets to equip, no batteries to charge, no inventory restrictions. Pure, effortless convenience.

Part of the **Instant Gratification Collection** — mods that respect your time.

---

## ✨ Features

### 🧲 The Intrinsic Vacuum Field

<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.53.38.png" alt="Items being vacuumed to player" width="85%"><br>
  <em>Smooth suction drawing dropped items directly toward the player</em><br><br>
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.53.41.png" alt="Items phasing through solid obstacles" width="85%"><br>
  <em>Noclip mode: items phase through solid blocks and walls to reach you</em>
</p>

- **No Equipment Needed** — Magnetism is an innate player capability. Keep your off-hand free for shields, torches, and weapons.
- **Phase Shifting (NoClip)** — With noclip enabled (default: on), items glide directly through solid terrain into your inventory. No more items stuck behind trees or under stairs.
- **Line of Sight (LOS) Physics** — By default, magnetism respects Line of Sight. Items behind solid dungeon walls remain undisturbed until you explore and see them.
- **Smooth Acceleration** — Items accelerate towards you with configurable speed and acceleration curves, not snapping instantly.
- **Experience Orb Vacuum** — XP orbs obey the same magnetic pull (default: on). Zero lost XP after boss battles and farm harvests.

### 🎮 Personal Player Toggle & Keybinding

- **Keybinding**: Press **`\` (Backslash)** in-game (rebindable in Controls menu) to toggle your personal magnetic field on or off instantly.
- **Chat Commands**: `/magnet toggle` or `/ig_magnet toggle`
- **Persistent State**: Your personal toggle is saved into player data and survives deaths, dimension transitions, and server reboots.
- **Action Bar Feedback**: Toggling shows a clean HUD overlay confirming your magnet's state.

### ⚡ Instant Teleport Pickup Mode

Enable `ig:magnet_instant true` to skip the travel animation entirely — items teleport directly into your inventory the moment they enter your magnetic radius.

### ✨ Cosmetic Particle Trails & Lag Guard

<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.32.18.png" alt="Cosmetic particle trails on magnetized items" width="85%"><br>
  <em>Particle trails tracing magnetized item flight paths</em>
</p>

Particle trails trace the flight path of magnetized loot (default: 1 particle/tick per item, max 5 simultaneous particle sources). Both particle count and max sources are GameRule-tunable to prevent lag on busy servers.

### 🔍 Advanced Line-of-Sight Configuration

Fine-tune what blocks LOS raycasting:

| Setting | Default | Description |
| :--- | :---: | :--- |
| `ig:magnet_los_only` | `true` | Requires line of sight to attract items |
| `ig:magnet_keep_moving_if_unseen` | `true` | Items keep momentum if LOS breaks mid-flight |
| `ig:magnet_blocked_by_transparent` | `false` | Glass & transparent blocks block LOS |
| `ig:magnet_blocked_by_flora` | `false` | Grass & flowers block LOS |
| `ig:magnet_blocked_by_block_entities` | `false` | Chests & block entities block LOS |

---

## 🎮 GameRule Reference

Configure the magnet in-game with `/gamerule <key> <value>`. No server restart needed.

| GameRule Key | Type | Default | Description |
| :--- | :---: | :---: | :--- |
| `ig:magnet_enabled` | `Boolean` | `true` | Master on/off toggle for the entire server |
| `ig:magnet_range` | `Integer` | `12` | Block radius the magnet attracts items from |
| `ig:magnet_noclip` | `Boolean` | `true` | Items phase through solid blocks |
| `ig:magnet_affects_xp` | `Boolean` | `true` | Also attract XP orbs |
| `ig:magnet_instant` | `Boolean` | `false` | Instant teleport pickup (skips flight animation) |
| `ig:magnet_speed` | `Integer` | `80` | Speed at which items fly toward the player |
| `ig:magnet_acceleration` | `Integer` | `10` | How quickly items reach maximum speed |
| `ig:magnet_particles` | `Boolean` | `true` | Show particle trails on magnetized items |
| `ig:magnet_particle_count` | `Integer` | `1` | Particles spawned per item per tick |
| `ig:magnet_max_particle_sources` | `Integer` | `5` | Max simultaneous particle sources (lag guard) |
| `ig:magnet_los_only` | `Boolean` | `true` | Require line of sight to attract items |
| `ig:magnet_keep_moving_if_unseen` | `Boolean` | `true` | Items keep momentum when LOS breaks |
| `ig:magnet_blocked_by_transparent` | `Boolean` | `false` | Transparent blocks block LOS |
| `ig:magnet_blocked_by_flora` | `Boolean` | `false` | Grass & flowers block LOS |
| `ig:magnet_blocked_by_block_entities` | `Boolean` | `false` | Block entities block LOS |

---

## 📦 Setup

1. Install **Fabric Loader** and **Fabric API**.
2. Install **[Dasik Library](https://modrinth.com/mod/dasik-library)** `>=1.11.0` (required dependency).
3. Drop `ig_magnet-x.y.z+<version>.jar` into your `mods/` folder and launch.
4. The magnet is **on by default** for all players. Each player can toggle their personal state with `\` or `/magnet toggle`.

### Commands

| Command | Description |
| :--- | :--- |
| `/magnet toggle` | Toggle your personal magnet on or off |
| `/magnet debug` | Show debug info: range, LOS status, nearby items |
| `/magnet debug log` | Toggle detailed debug file logging to `logs/ig_magnet_debug.log` |
| `/ig_magnet toggle` | Alias for `/magnet toggle` |

### Multiplayer Notes

- Each player's toggle is **independent** — your magnet state does not affect others.
- Server operators control global range, speed, LOS, and XP attraction via GameRules.
- Config is stored in `config/ig_magnet.json`. Install **ModMenu** + **YetAnotherConfigLib** for an in-game GUI.

---

## 🤝 Recommended Sister Mods

- 🔵 [**Item Clumps**](https://modrinth.com/mod/ig-item-clumps) — Condenses scattered ground items into mega-stacks, eliminating entity tick lag before the magnet vacuums them.
- ⛏️ [**Ore Amplifier**](https://modrinth.com/mod/instant-gratification-ore-amplifier) — Multiplies ore vein yields so your mining trips yield massive hauls.
- 📦 [**Stack Size Adjuster**](https://modrinth.com/mod/ig-stack-size-adjuster) — Scale inventory slot limits so your inventory never fills while vacuuming drops.

---

## 🤝 Support & Community

I'm an independent solo developer creating lightweight, vanilla-enhancing mods that respect your time. If Magnet saves your loot, consider supporting future development:

<p align="center">
  <a href="https://ko-fi.com/rifaditya"><img src="https://img.shields.io/badge/Ko--fi-Support_on_Ko--fi-F16061?style=for-the-badge&logo=ko-fi&logoColor=white" alt="Support on Ko-fi"></a>
  <a href="https://sociabuzz.com/rifaditya"><img src="https://img.shields.io/badge/SocioBuzz-Support_Creator-00A651?style=for-the-badge" alt="Support on SocioBuzz"></a>
  <a href="https://saweria.co/rifaditya"><img src="https://img.shields.io/badge/Saweria-Support_Local-FFA500?style=for-the-badge" alt="Support on Saweria"></a>
</p>

> [!TIP]
> 🇮🇩 Indonesian supporters can use GoPay, OVO, Dana, QRIS, or LinkAja via **Saweria** or **SocioBuzz**!

Join my official Discord community for live development updates, early test builds, and support:
- 💬 **Discord:** https://discord.gg/EV99bgAFqb

---

## 🗒️ Metadata & Permissions

| Property | Value |
| :--- | :--- |
| **Mod Name** | Magnet, Let me get that! |
| **Namespace / Mod ID** | `ig_magnet` |
| **License** | [Dasik Source-on-Request License (DSRL v1.0)](https://rifaditya.github.io/DSRL/) |
| **Side Safety** | Server & Client |
| **Required Dependency** | [Dasik Library](https://modrinth.com/mod/dasik-library) `>=1.11.0` |
| **Optional** | ModMenu, YetAnotherConfigLib (in-game GUI) |
| **Source Code** | Available on direct request via [Discord](https://discord.gg/EV99bgAFqb) or email (`dasikigaijinn.dev@gmail.com`) |
| **Issue Tracker** | [Discord Support](https://discord.gg/EV99bgAFqb) |

> [!IMPORTANT]
> **📦 Modpack Permissions:** You are fully welcome to include this mod in any modpack! The mod file must be downloaded directly through **Modrinth** or **CurseForge**. Re-uploading or redistributing the JAR to third-party sites is strictly prohibited.
>
> **🔑 License & Fork Guidelines:** Open-source under [**DSRL v1.0**](https://rifaditya.github.io/DSRL/). Fork and create genuine modifications — but keep your project open-source under **DSRL v1.0** with proper attribution. Zero-change re-uploads are forbidden.

---

<div align="center">

**Made with ❤️ for the Minecraft community**

*Part of the Instant Gratification Collection*

</div>
