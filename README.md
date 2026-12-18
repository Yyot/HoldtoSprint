<div align="center">

![Hold to Sprint](holdtosprint-pixel-icon.png)

# Hold to Sprint

**A lightweight client-side Minecraft mod that starts sprinting after you hold forward.**

</div>

Hold to Sprint automatically starts sprinting after you hold forward for a configurable delay.

## Features
- Hold to sprint after a configurable delay (0–10 seconds).
- Auto run, stopped by pressing any directional key.
- Optional wall, sneak/item, and sprint-swimming behavior.
- Rebindable settings and toggle keys; preferences persist between sessions.

## Controls

| Default key | Action |
|---|---|
| **O** | Open Hold to Sprint Settings |
| **Backspace** | Toggle Hold to Sprint ON/OFF |

## Compatibility

| Minecraft | Loader | Loader version | Additional requirement |
|---|---|---|---|
| **1.21.11** | Fabric | 0.18.1+ | Fabric API 0.141.7+1.21.11; Mod Menu optional 17.0.1 |
| **1.21.11** | Forge | 61.2.5 | — |
| **1.21.11** | NeoForge | 21.11.48 | — |
| **26.3** | Fabric | 0.19.5+ | Fabric API 0.169.4+26.3 |
| **26.4** | Fabric | 0.20.1+ | Fabric API 0.169.2+26.4 |
| **26.4.1** | Fabric | 0.20.1+ | Fabric API 0.169.5+26.4.1 |
| **26.3 / 26.4 / 26.4.1** | Forge | 66.1.11 / 67.0.7 / 68.0.0 | — |
| **26.3 / 26.4 / 26.4.1** | NeoForge | 26.3.0.119 / 26.4.0.34-beta / 26.4.1.0-beta | — |

Java 21 is required for 1.21.11; Java 25 is required for 26.x. Install only the JAR matching your Minecraft version and loader. This is a client-only mod.

## Building

Fabric 1.21.11: ./gradlew -p fabric-1.21.11 clean build

Forge 1.21.11: ./gradlew -p forge-1.21.11 clean build

NeoForge 1.21.11: ./gradlew -p neoforge-1.21.11 clean build

The repository root remains the Fabric 26.x project. Windows users should run gradlew.bat instead.

## License

MIT. See LICENSE.
