# BronzeOnyxiumCrafting — Changelog

## v2.9 — 2026-10-20

### Changed
- Updated the build target and minimum supported Hytale server version to **0.7.2**.
- Migrated ore generation to Hytale 0.7.2 chunk columns and block sections.
- Ore placement now uses the full native chunk width instead of hard-coded 16-block bounds.
- Stopped packaging obsolete copies of vanilla biome definitions to avoid overriding current world-generation assets and other mods.
- Updated the startup version banner.

---


## v2.8 — 2026-09-06

### Changed
- Rebuilt for Hytale server **0.6.2** (source and assets were already compatible; recompiled against the real 0.6.2 server jar).

---

## v2.7 — 2026-07-24

### Fixed
- **Mod now loads on Hytale server 0.5.7** — fixed the armor `DamageResistance.CalculationType` value (`Multiplicative` → `Percent`) that failed server asset validation and blocked the whole mod from loading.
- **Ore icons fixed** — coal / tin / onyxium ore variants render their icons again (added top-level `Model` / `Texture` / `IconProperties`, which 0.5.7 uses to render item icons from the model).

### Changed
- The build now compiles against the real 0.5.7 server jar, and the manifest's target `ServerVersion` is now `>=0.5.0`.
