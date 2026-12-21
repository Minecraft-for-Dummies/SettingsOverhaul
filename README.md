# Settings Overhaul

A client-side replacement for the vanilla Options screen (NeoForge 1.21.1): searchable, categorised pages,
graphics presets, a first-launch preset picker, regrouped key bindings and per-mod integrations.

Extracted from **Cider Core** (Spiced Cider, <https://github.com/evanbones/Spiced-Cider>) by Evan Bowness.
The code is MIT licensed (see `LICENSE`). The original project's *assets* are all-rights-reserved, so none of
them are included here: the lang file and the reset icons are written from scratch.

## Integrations (all optional, compile-only)

Sodium, EMI, Controlify, Cirrus, Map Atlases, Item Descriptions, LambDynamicLights, Polytone (Sunbathing godrays),
No Man's Land. Each is only used when the mod is loaded.

## Config (`config/settingsoverhaul-client.toml`)

- `customOptionsScreen` (default `true`): replace the vanilla Options screen.
- `firstLaunchScreen` (default `true`): show the graphics preset picker on first launch.

## Left out of the extraction

Cider-only settings (render scale, wind, nether effects, cloud height, step-up, LOD/Voxy) and integrations with
mods that are not in the MFD pack (Particular, Treeliable, Music Tweaks, Presence Footsteps, Better Cloud Shadows).

## Status

Compiles (`./gradlew build`). Not yet tested in-game.
