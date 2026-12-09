<p align="center">
  <a href="https://discord.gg/EV99bgAFqb"><img src="https://img.shields.io/badge/Discord-Join_Community-5865F2?style=for-the-badge&amp;logo=discord&amp;logoColor=white" alt="Join Discord"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/fabric-api"><img src="https://img.shields.io/badge/Requires-Fabric_API-blue?style=for-the-badge&amp;logo=fabric" alt="Requires Fabric API"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/dasik-libary"><img src="https://img.shields.io/badge/Requires-Dasik_Library_%3E%3D1.11.0-purple?style=for-the-badge" alt="Requires Dasik Library"></a>
  <img src="https://img.shields.io/badge/Environment-Server_%26_Client-success?style=for-the-badge" alt="Server &amp; Client">
  <img src="https://img.shields.io/badge/Language-Java_25-orange?style=for-the-badge&amp;logo=java" alt="Java 25">
  <img src="https://img.shields.io/badge/License-DSRL_v1.0-green?style=for-the-badge" alt="License DSRL v1.0">
</p>
<h2>🧲 Magnet (Let Me Get That!)</h2>
<blockquote><p><strong>"If You Can See It, You Should Have It. Pure Magnetic Suction at Your Command."</strong></p></blockquote>
<blockquote><p><strong>1 Jar 1 Version Policy:</strong> I build <strong>1 dedicated JAR for each Minecraft version</strong> (e.g. MC 26.2, MC 26.3). Please download the exact build that matches your Minecraft installation. <strong>Required Dependencies:</strong> Fabric API + <a href="https://www.curseforge.com/minecraft/mc-mods/dasik-libary">Dasik Library</a> <code>>=1.11.0</code></p></blockquote>
<p>Tired of watching your mined diamonds tumble into lava? Tired of swimming through water streams or digging through dirt piles just to retrieve scattered mob drops?</p>
<p><strong>Magnet (Let Me Get That!)</strong> gives your player intrinsic magnetic attraction — a seamless, configurable vacuum field that draws ground items and XP orbs straight to you. No trinkets to equip, no batteries to charge, no inventory restrictions. Pure, effortless convenience.</p>
<p>Part of the <strong>Instant Gratification Collection</strong> — mods that respect your time.</p>
<hr>
<h2>✨ Features</h2>
<h3>🧲 The Intrinsic Vacuum Field</h3>
<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.53.38.png" alt="Items being vacuumed to player" width="85%"><br>
  <em>Smooth suction drawing dropped items directly toward the player</em><br><br>
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.53.41.png" alt="Items phasing through solid obstacles" width="85%"><br>
  <em>Noclip mode: items phase through solid blocks and walls to reach you</em>
</p>
<ul>
  <li><strong>No Equipment Needed</strong> — Magnetism is an innate player capability. Keep your off-hand free for shields, torches, and weapons.</li>
  <li><strong>Phase Shifting (NoClip)</strong> — With noclip enabled (default: on), items glide directly through solid terrain into your inventory. No more items stuck behind trees or under stairs.</li>
  <li><strong>Line of Sight (LOS) Physics</strong> — By default, magnetism respects Line of Sight. Items behind solid dungeon walls remain undisturbed until you explore and see them.</li>
  <li><strong>Smooth Acceleration</strong> — Items accelerate towards you with configurable speed and acceleration curves, not snapping instantly.</li>
  <li><strong>Experience Orb Vacuum</strong> — XP orbs obey the same magnetic pull (default: on). Zero lost XP after boss battles and farm harvests.</li>
</ul>
<h3>🎮 Personal Player Toggle &amp; Keybinding</h3>
<ul>
  <li><strong>Keybinding</strong>: Press <strong><code>\</code> (Backslash)</strong> in-game (rebindable in Controls menu) to toggle your personal magnetic field on or off instantly.</li>
  <li><strong>Chat Commands</strong>: <code>/magnet toggle</code> or <code>/ig_magnet toggle</code></li>
  <li><strong>Persistent State</strong>: Your personal toggle is saved into player data and survives deaths, dimension transitions, and server reboots.</li>
  <li><strong>Action Bar Feedback</strong>: Toggling shows a clean HUD overlay confirming your magnet's state.</li>
</ul>
<h3>⚡ Instant Teleport Pickup Mode</h3>
<p>Enable <code>ig:magnet_instant true</code> to skip the travel animation entirely — items teleport directly into your inventory the moment they enter your magnetic radius.</p>
<h3>✨ Cosmetic Particle Trails &amp; Lag Guard</h3>
<p align="center">
  <img src="https://raw.githubusercontent.com/Rifaditya/Instant-Gratification-Magnet-Let-me-get-that-/main/images/2026-02-16_11.32.18.png" alt="Cosmetic particle trails on magnetized items" width="85%"><br>
  <em>Particle trails tracing magnetized item flight paths</em>
</p>
<p>Particle trails trace the flight path of magnetized loot (default: 1 particle/tick per item, max 5 simultaneous particle sources). Both particle count and max sources are GameRule-tunable to prevent lag on busy servers.</p>
<h3>🔍 Advanced Line-of-Sight Configuration</h3>
<p>Fine-tune what blocks LOS raycasting:</p>
<table>
  <thead>
    <tr>
      <th>Setting</th>
      <th>Default</th>
      <th>Description</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><code>ig:magnet_los_only</code></td>
      <td><code>true</code></td>
      <td>Requires line of sight to attract items</td>
    </tr>
    <tr>
      <td><code>ig:magnet_keep_moving_if_unseen</code></td>
      <td><code>true</code></td>
      <td>Items keep momentum if LOS breaks mid-flight</td>
    </tr>
    <tr>
      <td><code>ig:magnet_blocked_by_transparent</code></td>
      <td><code>false</code></td>
      <td>Glass &amp; transparent blocks block LOS</td>
    </tr>
    <tr>
      <td><code>ig:magnet_blocked_by_flora</code></td>
      <td><code>false</code></td>
      <td>Grass &amp; flowers block LOS</td>
    </tr>
    <tr>
      <td><code>ig:magnet_blocked_by_block_entities</code></td>
      <td><code>false</code></td>
      <td>Chests &amp; block entities block LOS</td>
    </tr>
  </tbody>
</table>
<hr>
<h2>🎮 GameRule Reference</h2>
<p>Configure the magnet in-game with <code>/gamerule <key> <value></code>. No server restart needed.</p>
<table>
  <thead>
    <tr>
      <th>GameRule Key</th>
      <th>Type</th>
      <th>Default</th>
      <th>Description</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><code>ig:magnet_enabled</code></td>
      <td><code>Boolean</code></td>
      <td><code>true</code></td>
      <td>Master on/off toggle for the entire server</td>
    </tr>
    <tr>
      <td><code>ig:magnet_range</code></td>
      <td><code>Integer</code></td>
      <td><code>12</code></td>
      <td>Block radius the magnet attracts items from</td>
    </tr>
    <tr>
      <td><code>ig:magnet_noclip</code></td>
      <td><code>Boolean</code></td>
      <td><code>true</code></td>
      <td>Items phase through solid blocks</td>
    </tr>
    <tr>
      <td><code>ig:magnet_affects_xp</code></td>
      <td><code>Boolean</code></td>
      <td><code>true</code></td>
      <td>Also attract XP orbs</td>
    </tr>
    <tr>
      <td><code>ig:magnet_instant</code></td>
      <td><code>Boolean</code></td>
      <td><code>false</code></td>
      <td>Instant teleport pickup (skips flight animation)</td>
    </tr>
    <tr>
      <td><code>ig:magnet_speed</code></td>
      <td><code>Integer</code></td>
      <td><code>80</code></td>
      <td>Speed at which items fly toward the player</td>
    </tr>
    <tr>
      <td><code>ig:magnet_acceleration</code></td>
      <td><code>Integer</code></td>
      <td><code>10</code></td>
      <td>How quickly items reach maximum speed</td>
    </tr>
    <tr>
      <td><code>ig:magnet_particles</code></td>
      <td><code>Boolean</code></td>
      <td><code>true</code></td>
      <td>Show particle trails on magnetized items</td>
    </tr>
    <tr>
      <td><code>ig:magnet_particle_count</code></td>
      <td><code>Integer</code></td>
      <td><code>1</code></td>
      <td>Particles spawned per item per tick</td>
    </tr>
    <tr>
      <td><code>ig:magnet_max_particle_sources</code></td>
      <td><code>Integer</code></td>
      <td><code>5</code></td>
      <td>Max simultaneous particle sources (lag guard)</td>
    </tr>
    <tr>
      <td><code>ig:magnet_los_only</code></td>
      <td><code>Boolean</code></td>
      <td><code>true</code></td>
      <td>Require line of sight to attract items</td>
    </tr>
    <tr>
      <td><code>ig:magnet_keep_moving_if_unseen</code></td>
      <td><code>Boolean</code></td>
      <td><code>true</code></td>
      <td>Items keep momentum when LOS breaks</td>
    </tr>
    <tr>
      <td><code>ig:magnet_blocked_by_transparent</code></td>
      <td><code>Boolean</code></td>
      <td><code>false</code></td>
      <td>Transparent blocks block LOS</td>
    </tr>
    <tr>
      <td><code>ig:magnet_blocked_by_flora</code></td>
      <td><code>Boolean</code></td>
      <td><code>false</code></td>
      <td>Grass &amp; flowers block LOS</td>
    </tr>
    <tr>
      <td><code>ig:magnet_blocked_by_block_entities</code></td>
      <td><code>Boolean</code></td>
      <td><code>false</code></td>
      <td>Block entities block LOS</td>
    </tr>
  </tbody>
</table>
<hr>
<h2>📦 Setup</h2>
<ol>
  <li>Install <strong>Fabric Loader</strong> and <strong>Fabric API</strong>.</li>
  <li>Install <strong><a href="https://www.curseforge.com/minecraft/mc-mods/dasik-libary">Dasik Library</a></strong> <code>>=1.11.0</code> (required dependency).</li>
  <li>Drop <code>ig_magnet-x.y.z+<version>.jar</code> into your <code>mods/</code> folder and launch.</li>
  <li>The magnet is <strong>on by default</strong> for all players. Each player can toggle their personal state with <code>\</code> or <code>/magnet toggle</code>.</li>
</ol>
<h3>Commands</h3>
<table>
  <thead>
    <tr>
      <th>Command</th>
      <th>Description</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><code>/magnet toggle</code></td>
      <td>Toggle your personal magnet on or off</td>
    </tr>
    <tr>
      <td><code>/magnet debug</code></td>
      <td>Show debug info: range, LOS status, nearby items</td>
    </tr>
    <tr>
      <td><code>/magnet debug log</code></td>
      <td>Toggle detailed debug file logging to <code>logs/ig_magnet_debug.log</code></td>
    </tr>
    <tr>
      <td><code>/ig_magnet toggle</code></td>
      <td>Alias for <code>/magnet toggle</code></td>
    </tr>
  </tbody>
</table>
<h3>Multiplayer Notes</h3>
<ul>
  <li>Each player's toggle is <strong>independent</strong> — your magnet state does not affect others.</li>
  <li>Server operators control global range, speed, LOS, and XP attraction via GameRules.</li>
  <li>Config is stored in <code>config/ig_magnet.json</code>. Install <strong>ModMenu</strong> + <strong>YetAnotherConfigLib</strong> for an in-game GUI.</li>
</ul>
<hr>
<h2>🤝 Recommended Sister Mods</h2>
<ul>
  <li>🔵 <a href="https://modrinth.com/mod/ig-item-clumps"><strong>Item Clumps</strong></a> — Condenses scattered ground items into mega-stacks, eliminating entity tick lag before the magnet vacuums them.</li>
  <li>⛏️ <a href="https://modrinth.com/mod/instant-gratification-ore-amplifier"><strong>Ore Amplifier</strong></a> — Multiplies ore vein yields so your mining trips yield massive hauls.</li>
  <li>📦 <a href="https://modrinth.com/mod/ig-stack-size-adjuster"><strong>Stack Size Adjuster</strong></a> — Scale inventory slot limits so your inventory never fills while vacuuming drops.</li>
</ul>
<hr>
<h2>🤝 Support &amp; Community</h2>
<p>I'm an independent solo developer creating lightweight, vanilla-enhancing mods that respect your time. If Magnet saves your loot, consider supporting future development:</p>
<p align="center">
  <a href="https://ko-fi.com/rifaditya"><img src="https://img.shields.io/badge/Ko--fi-Support_on_Ko--fi-F16061?style=for-the-badge&amp;logo=ko-fi&amp;logoColor=white" alt="Support on Ko-fi"></a>
  <a href="https://sociabuzz.com/rifaditya"><img src="https://img.shields.io/badge/SocioBuzz-Support_Creator-00A651?style=for-the-badge" alt="Support on SocioBuzz"></a>
  <a href="https://saweria.co/rifaditya"><img src="https://img.shields.io/badge/Saweria-Support_Local-FFA500?style=for-the-badge" alt="Support on Saweria"></a>
</p>
<blockquote><p>🇮🇩 Indonesian supporters can use GoPay, OVO, Dana, QRIS, or LinkAja via <strong>Saweria</strong> or <strong>SocioBuzz</strong>!</p></blockquote>
<p>Join my official Discord community for live development updates, early test builds, and support:</p>
<ul>
  <li>💬 <strong>Discord:</strong> https://discord.gg/EV99bgAFqb</li>
</ul>
<hr>
<h2>🗒️ Metadata &amp; Permissions</h2>
<table>
  <thead>
    <tr>
      <th>Property</th>
      <th>Value</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td><strong>Mod Name</strong></td>
      <td>Magnet, Let me get that!</td>
    </tr>
    <tr>
      <td><strong>Namespace / Mod ID</strong></td>
      <td><code>ig_magnet</code></td>
    </tr>
    <tr>
      <td><strong>License</strong></td>
      <td><a href="https://rifaditya.github.io/DSRL/">Dasik Source-on-Request License (DSRL v1.0)</a></td>
    </tr>
    <tr>
      <td><strong>Side Safety</strong></td>
      <td>Server &amp; Client</td>
    </tr>
    <tr>
      <td><strong>Required Dependency</strong></td>
      <td><a href="https://www.curseforge.com/minecraft/mc-mods/dasik-libary">Dasik Library</a> <code>>=1.11.0</code></td>
    </tr>
    <tr>
      <td><strong>Optional</strong></td>
      <td>ModMenu, YetAnotherConfigLib (in-game GUI)</td>
    </tr>
    <tr>
      <td><strong>Source Code</strong></td>
      <td>Available on direct request via <a href="https://discord.gg/EV99bgAFqb">Discord</a> or email (<code>dasikigaijinn.dev@gmail.com</code>)</td>
    </tr>
    <tr>
      <td><strong>Issue Tracker</strong></td>
      <td><a href="https://discord.gg/EV99bgAFqb">Discord Support</a></td>
    </tr>
  </tbody>
</table>
<blockquote><p><strong>📦 Modpack Permissions:</strong> You are fully welcome to include this mod in any modpack! The mod file must be downloaded directly through <strong>Modrinth</strong> or <strong>CurseForge</strong>. Re-uploading or redistributing the JAR to third-party sites is strictly prohibited. <strong>🔑 License &amp; Fork Guidelines:</strong> Open-source under <a href="https://rifaditya.github.io/DSRL/"><strong>DSRL v1.0</strong></a>. Fork and create genuine modifications — but keep your project open-source under <strong>DSRL v1.0</strong> with proper attribution. Zero-change re-uploads are forbidden.</p></blockquote>
<hr>
<div align="center">

<strong>Made with ❤️ for the Minecraft community</strong>

*Part of the Instant Gratification Collection*

</div>