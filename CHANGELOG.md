# Hold to Sprint 1.1.3

## Fixes
- Implemented continuous forward movement for Auto Run after the player releases W.
- Auto Run now cancels immediately when A, S, or D is pressed.
- Auto Run keeps reasserting forward input through wall collisions and failed auto-jumps, resuming movement when the obstacle clears. It releases its synthetic forward input when disabled, when a screen opens, or when the player becomes unavailable.
- Applied the fix across Fabric, Forge, and NeoForge for Minecraft 26.3, 26.4, and 26.4.1.

# Hold to Sprint 1.1.2

## Fixes
- Fixed Auto run repeatedly cancelling and reactivating while directional movement remains held; it now waits for directional input to be released before restarting the hold timer.
- Corrected the Controls keybinding category localization so it displays as “Hold to Sprint”.
- Applied the behavior and localization fixes across the supported Fabric, Forge, and NeoForge targets.

## Compatibility
- Retains Fabric support for Minecraft 26.3, 26.4, and 26.4.1.
- Adds Forge support for Minecraft 26.4.1 (Forge 68.0.0); retains 26.3 and 26.4.
- Adds NeoForge support for Minecraft 26.4.1 (NeoForge 26.4.1.0-beta); retains 26.3 and 26.4.

# Hold to Sprint 1.1.1

## Compatibility
- Added Fabric support for Minecraft 26.4.1.
- Retained Fabric builds for Minecraft 26.3 and 26.4.
- Consolidated NeoForge builds for Minecraft 26.3 and 26.4.
- Added Forge support for Minecraft 26.3 (Forge 66.1.11).
- Retained Forge support for Minecraft 26.4 (Forge 67.0.7).
- Updated the default Fabric build target to Minecraft 26.4.1.

## Build and repository maintenance
- Consolidated the supported Fabric, NeoForge, and Forge build workflows.
- Updated GitHub Actions to Node.js 24-compatible major versions.
- Standardized release version metadata at 1.1.1.
- Kept the latest agreed settings-screen palette: green ON and dark-red OFF.

Thanks for using Hold to Sprint!
