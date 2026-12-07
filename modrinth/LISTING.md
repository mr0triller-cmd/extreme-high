# EXTREME HIGH - LISTING DETAILS (Modrinth + CurseForge)

## Name
Extreme High

## URL / slug (Modrinth: modrinth.com/mod/<slug>)
extreme-high
(if taken, try: extreme-high-fps  or  extremehigh-fps)

## Summary (Modrinth max 256 characters; CurseForge max 250)
Keeps your FPS smooth on low-end PCs, laptops and phones. When the game starts to lag, it automatically lowers render distance, entity distance and particles, then restores them when FPS recovers. Needs Sodium and Fabric API.

## Categories / tags
Modrinth: Optimization, Utility        (Environment: Client required, Server unsupported)
CurseForge: Performance, Client-side   (Category: Mods > Performance)
Loader: Fabric      Game version: 1.20.1      Java: 17
License: MIT

## Dependencies to add when uploading the jar
- Fabric API  -> Required
- Sodium      -> Required

## Version page
Version number: 0.0.1
Version title: Extreme High 0.0.1 (1.20.1)
Release channel: Alpha (first test release) -> change to Release after players confirm it works
File name: Extreme-HIGH-mc1.20.1-0.0.1.jar
Changelog:
  - First release.
  - Adaptive render distance, entity distance and particles.
  - Memory guard.
  - Config file: config/extremehigh.json

## Logo
logo-512.png (use this on both sites; logo-128.png is a small version)

## Full description (paste into the Modrinth description box; Markdown is supported)

# Extreme High
**Smoother Minecraft on weak PCs, old laptops and phones.**

Requires **Fabric API** and **Sodium**. Nothing else.

Extreme High watches your FPS while you play. When the game starts to struggle, it lowers the settings that cost the most, one step at a time. When your FPS is good again, it gives everything back, never above what you picked yourself.

## What it does
1. **Render distance:** goes down one chunk at a time, to a minimum you choose.
2. **Entity distance:** lowered if FPS is still low.
3. **Particles:** set to Minimal as the last step.
4. **Memory guard:** if Java uses more than 85% of its RAM, it triggers a cleanup (at most once per minute).
5. **Safe:** any internal error is caught and ignored, so the mod itself does not crash your game.
6. **Respects you:** if you change a setting by hand, Extreme High accepts it.

## Made for
- Intel HD Graphics (HD 3000 / 4000 / 4600), NVIDIA GT 710, Quadro K600, AMD Radeon R5 240, or better
- Low-end laptops
- Phones running Minecraft Java through a launcher that supports Fabric

## Install
1. Install Fabric Loader for Minecraft 1.20.1
2. Install **Fabric API** and **Sodium**
3. Put Extreme High in your `mods` folder

## Config
`config/extremehigh.json` is created on first launch. You can change the FPS thresholds, the minimum render distance, and turn each feature on or off.

## Tips for low-end PCs
- Give Minecraft 2 GB of RAM (3 GB if you have 8 GB or more)
- Render distance 6-8, simulation distance 5
- Keep Sodium's settings on the defaults

## Honest notes
- Extreme High does not rewrite the renderer or the chunk system. Sodium does that part.
- It cannot fix crashes caused by other mods or damaged worlds.
- Results depend on your hardware.

Not an official Minecraft product. Not approved by or associated with Mojang or Microsoft.

## Description for CurseForge
CurseForge accepts the same text. If the headings look wrong, paste it in the Source/HTML view or just remove the # symbols.
