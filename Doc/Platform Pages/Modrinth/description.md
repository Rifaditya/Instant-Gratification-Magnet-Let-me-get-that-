<p align="center">
  <a href="https://discord.gg/EV99bgAFqb"><img src="https://img.shields.io/badge/Discord-Join_Community-5865F2?style=for-the-badge&logo=discord&logoColor=white" alt="Join Discord"></a>
  <a href="https://modrinth.com/mod/fabric-api"><img src="https://img.shields.io/badge/Requires-Fabric_API-blue?style=for-the-badge&logo=fabric" alt="Requires Fabric API"></a>
  <a href="https://modrinth.com/mod/dasik-library"><img src="https://img.shields.io/badge/Requires-Dasik_Library-purple?style=for-the-badge" alt="Requires Dasik Library"></a>
  <img src="https://img.shields.io/badge/Environment-Server_&_Client-success?style=for-the-badge" alt="Server & Client">
  <img src="https://img.shields.io/badge/Language-Java_17_to_25-orange?style=for-the-badge&logo=java" alt="Java 17 to 25">
  <a href="https://rifaditya.github.io/DSRL/license.html"><img src="https://img.shields.io/badge/License-DSRL_v1.0-green?style=for-the-badge" alt="License DSRL v1.0"></a>
  <img src="https://img.shields.io/badge/Minecraft-1.20.1_to_26.3-brightgreen?style=for-the-badge" alt="Minecraft 1.20.1 to 26.3">
</p>

# Magnet (Let Me Get That!)

> **"Intrinsic player item and XP magnet with line-of-sight checks, noclip phasing, and per-player toggle."**

**Magnet (Let Me Get That!)** gives each player an innate magnetic pickup radius for dropped items and experience orbs without occupying inventory or trinket slots.

Part of the **Instant Gratification Collection** — mods designed to streamline survival gameplay.

> [!NOTE]
> **1 Jar 1 Version Policy & Dependencies:**
> - **1 Jar 1 Version Policy:** I build **1 dedicated JAR for each Minecraft version** (`1.20.1`, `1.21.1`, `1.21.11`, `26.1.2`, `26.2`, `26.3`). Download the exact build matching your Minecraft installation.
> - **Required Dependencies:** Requires **[Fabric API](https://modrinth.com/mod/fabric-api)** and **[Dasik Library](https://modrinth.com/mod/dasik-library)** (`>=1.4.0` on `1.20.1`–`1.21.11`, `>=1.11.0` on `26.1.2`–`26.3`).
> - **Optional Client GUI:** Install **[ModMenu](https://modrinth.com/mod/modmenu)** and **[YetAnotherConfigLib (YACL v3)](https://modrinth.com/mod/yacl)** for graphical config editing.

---

## Features

### Intrinsic Vacuum Field

<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.53.38.png" alt="Items being vacuumed to player" width="85%"><br>
  <em>Dropped items pulled toward the player within the configured magnetic range</em><br><br>
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.53.41.png" alt="Items phasing through solid obstacles" width="85%"><br>
  <em>Noclip mode lets attracted items pass through solid blocks</em>
</p>

- **No Item Slot Required:** Works as an intrinsic player toggle (`ig_magnet_enabled` stored in player NBT across deaths and dimensions).
- **Phase Shifting (NoClip):** With `ig:magnet_noclip` enabled (`true` default), pulled items pass directly through solid blocks.
- **Line-of-Sight Checks:** Respects line of sight (`ig:magnet_los_only` `true` default) with separate toggles for transparent blocks, flora, and block entities, plus `ig:magnet_keep_moving_if_unseen`.
- **Configurable Flight vs. Instant Pickup:** Moves items toward the player (`ig:magnet_speed` `80`, `ig:magnet_acceleration` `10`), or teleports drops immediately when `ig:magnet_instant` is `true`.
- **Experience Orb Attraction:** Pulls nearby XP orbs when `ig:magnet_affects_xp` is `true`.

### Personal Toggle & Keybinding
- **Keybind:** Press **`\` (Backslash)** in-game (rebindable via Controls -> `key.ig_magnet.toggle`) to toggle your personal magnet.
- **Commands:** Run `/magnet toggle` or `/ig_magnet toggle` (`1.3.18` / `1.0.1` public releases support `toggle`, `debug`, and `debug log`; upcoming `1.3.19+` adds `help`, `status`, `get`, `set`, `reset`, and `reload`).

### Particle Trails & Source Cap

<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.32.18.png" alt="Cosmetic particle trails on magnetized items" width="85%"><br>
  <em>Electric spark particle trails following magnetized items</em>
</p>

Spawns `ELECTRIC_SPARK` particles every `4` ticks up to `ig:magnet_particle_count` per item (`1` default) and `ig:magnet_max_particle_sources` concurrent sources (`5` default).

---

## Native GameRules & Configuration

> [!IMPORTANT]
> **Config vs. In-Game GameRules:** `config/ig_magnet.json` defines defaults for newly created worlds (and YACL singleplayer editing). In existing worlds, adjust settings live via **Edit Game Rules** or `/gamerule`.

| GameRule Key | Type | Default | Description |
| :--- | :---: | :---: | :--- |
| `ig:magnet_enabled` | `Boolean` | `true` | Global server toggle for Magnet. |
| `ig:magnet_range` | `Integer` | `12` | Attraction radius in blocks (`>= 1`). |
| `ig:magnet_noclip` | `Boolean` | `true` | Allows attracted items to pass through solid blocks. |
| `ig:magnet_affects_xp` | `Boolean` | `true` | Attracts nearby experience orbs. |
| `ig:magnet_instant` | `Boolean` | `false` | Enables instant pickup inside range via `Player.aiStep`. |
| `ig:magnet_speed` | `Integer` | `80` | Velocity factor for magnetized items. |
| `ig:magnet_acceleration` | `Integer` | `10` | Acceleration rate toward max magnet speed. |
| `ig:magnet_particles` | `Boolean` | `true` | Toggles cosmetic spark trails on attracted items. |
| `ig:magnet_particle_count` | `Integer` | `1` | Particle count per emission (`>= 0`). |
| `ig:magnet_max_particle_sources` | `Integer` | `5` | Max simultaneous item particle trails (`>= 0`). |
| `ig:magnet_los_only` | `Boolean` | `true` | Requires line of sight before attracting items. |
| `ig:magnet_keep_moving_if_unseen` | `Boolean` | `true` | Keeps attracting if line of sight breaks mid-flight. |
| `ig:magnet_blocked_by_transparent` | `Boolean` | `false` | Makes glass/transparent blocks block LOS checks. |
| `ig:magnet_blocked_by_flora` | `Boolean` | `false` | Makes grass and flowers block LOS checks. |
| `ig:magnet_blocked_by_block_entities` | `Boolean` | `false` | Makes chests and block entities block LOS checks. |

---

## Setup & Commands

1. Install **Fabric Loader**, **[Fabric API](https://modrinth.com/mod/fabric-api)**, and **[Dasik Library](https://modrinth.com/mod/dasik-library)**.
2. Place `ig_magnet-*.jar` into your `mods/` folder.
3. Press **`\`** or use `/magnet toggle` to switch your personal magnet state at any time.

| Command | Permission | Description |
| :--- | :---: | :--- |
| `/magnet toggle` (or `/ig_magnet toggle`) | All Players | Toggles your personal magnetic state. |
| `/magnet debug` | All Players | Displays magnet range, LOS state, and nearby item info. |
| `/magnet debug log` | OP (Level 2) | Toggles detailed debug logging. |

---

## Recommended Sister Mods

- [**Item Clumps**](https://modrinth.com/mod/ig-item-clumps): Merges dropped item stacks on the ground to reduce entity counts.
- [**Ore Amplifier**](https://modrinth.com/mod/instant-gratification-ore-amplifier): Scales vanilla and modded ore generation rates in newly generated chunks.
- [**Stack Size Adjuster**](https://modrinth.com/mod/ig-stack-size-adjuster): Raises inventory and container item stack limits.

---

## Support & Credits

<p align="center">
  <a href="https://ko-fi.com/dasikigaijin/tip"><img src="https://img.shields.io/badge/Ko--fi-Support%20Me-FF5E5B?style=for-the-badge&logo=ko-fi&logoColor=white" alt="Ko-fi"></a>
  <a href="https://sociabuzz.com/dasikigaijin/tribe"><img src="https://img.shields.io/badge/SocioBuzz-Local_Support-7BB32E?style=for-the-badge" alt="SocioBuzz"></a>
  <a href="https://saweria.co/DasikIgaijinn"><img src="https://img.shields.io/badge/Saweria-Local_Support-FFA500?style=for-the-badge" alt="Saweria"></a>
</p>

> [!NOTE]
> **Indonesian Users:** SocioBuzz and Saweria support local payment methods (Gopay, OVO, Dana, etc.) if you want to support me without using PayPal or Ko-fi.

| Property | Value |
| :--- | :--- |
| **Creator / Author** | **Dasik** (Rifaditya) |
| **Community** | [Official Discord](https://discord.gg/EV99bgAFqb) |
| **Collection** | Instant Gratification Collection |
| **License** | [Dasik Source-on-Request License (DSRL v1.0)](https://rifaditya.github.io/DSRL/license.html) |
| **Documentation** | [Official Studio Docs](https://dasik-mc-studio.pages.dev/instant-gratification-magnet,-let-me-get-that!/) |

> [!IMPORTANT]
> **Modpack Permissions & Distribution:**<br>
> You are welcome to include this mod in any modpack on active official platforms. However, the mod file must be downloaded directly through official distribution channels (**Modrinth** or **CurseForge**). Re-uploading, mirroring, or redistributing the original mod JAR to third-party mirror sites, scraper portals, or unauthorized launchers is prohibited.
> <br><br>
> **License & Fork Guidelines (DSRL v1.0):**<br>
> This project is licensed under [**DSRL v1.0**](https://rifaditya.github.io/DSRL/license.html). Substantial forks or community ports must credit Dasik (Rifaditya), remain under **DSRL v1.0**, and use a distinct name, ID, and icon.<br>
> **Zero-change 1:1 re-uploads or clone forks without meaningful functional changes are not permitted.**

---

<p align="center">
  <strong>Made for the Minecraft community</strong><br>
  <em>Part of the Instant Gratification Collection</em><br>
  <em>Last updated: December 9, 2026</em><br>
  <em>Description last updated: December 9, 2026</em>
</p>
