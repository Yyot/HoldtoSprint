# Hold to Sprint 1.1.1

## Compatibility
- Added Minecraft 1.21.11 projects for Fabric, Forge, and NeoForge using Java 21.
- Retained all existing 26.x loader projects and Java 25 toolchains.
- Updated CI matrices and compatibility documentation for all supported targets.
- Preserved the current settings-screen design.

## Maintenance and reliability
- Restrict Forge and NeoForge client entrypoints to the client distribution and mark loader metadata as server-compatible for this client-only mod.
- Harden config loading against malformed values and create the config directory before saving.
- Wire settings and quick-toggle messages through localization keys across all loader builds.
- Correct the keybinding category translation key across loader variants.
- Cancel superseded CI runs and avoid running Fabric builds for Forge-only or NeoForge-only changes.
