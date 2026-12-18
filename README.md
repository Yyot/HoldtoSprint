<div align="center">

![Hold to Sprint](holdtosprint-pixel-icon.png)

# Hold to Sprint

**A lightweight client-side Minecraft mod that starts sprinting after you hold forward.**

</div>

Hold to Sprint automatically starts sprinting after you hold forward for a configurable delay. It adds quality-of-life options without changing Minecraft's normal movement controls.

## Features

- **Hold to sprint:** Automatically start sprinting after holding forward for the configured delay.
- **Sprint delay:** Choose a delay from 0 to 10 seconds in half-second increments. Default: 3 seconds.
- **Auto run:** Keep sprinting after the initial sprint starts. Press any directional movement key (W, A, S, or D) to stop auto run.
- **Wall reset:** Optionally reset the sprint timer after colliding with a wall.
- **Sneak/item reset:** Optionally reset the timer after sneaking or using an item.
- **Sprint-swimming:** Optionally allow the automatic sprint behavior while swimming underwater.
- **Quick toggle:** Toggle the mod ON or OFF with a rebindable key. A subtle action-bar message confirms the current state.
- **In-game settings:** Change every option from the settings screen, including reset-to-defaults.
- **Saved preferences:** Settings persist between game sessions.

## Controls

Default keybinds are listed under **Hold to Sprint** in **Options → Controls → Key Binds**. Both keys can be rebound.

| Default key | Action |
|---|---|
| **O** | Open Hold to Sprint Settings |
| **Backspace** | Toggle Hold to Sprint ON/OFF |

The settings screen includes controls for the master toggle, sprint delay, wall reset, sneak/item reset, sprint-swimming, and auto run.

Settings are saved to `config/holdtosprint.properties`.

## Compatibility

Hold to Sprint **1.1.1** supports the Minecraft and loader combinations below. Install the JAR that matches your exact Minecraft version and mod loader.

| Minecraft | Mod loader | Required loader version | Additional requirement |
|---|---|---|---|
| **1.21.11** | Fabric | Fabric Loader **0.18.1+** | Fabric API **0.141.7+1.21.11**; Mod Menu optional (**17.0.1**) |
| **1.21.11** | Forge | Forge **61.2.5** | — |
| **1.21.11** | NeoForge | NeoForge **21.11.48** | — |
| **26.3** | Fabric | Fabric Loader **0.19.5+** | Fabric API **0.169.4+26.3** |
| **26.4** | Fabric | Fabric Loader **0.20.1+** | Fabric API **0.169.2+26.4** |
| **26.4.1** | Fabric | Fabric Loader **0.20.1+** | Fabric API **0.169.5+26.4.1** |
| **26.3** | Forge | Forge **66.1.11** | — |
| **26.4** | Forge | Forge **67.0.7** | — |
| **26.4.1** | Forge | Forge **68.0.0** | — |
| **26.3** | NeoForge | NeoForge **26.3.0.119** | — |
| **26.4** | NeoForge | NeoForge **26.4.0.34-beta** | — |
| **26.4.1** | NeoForge | NeoForge **26.4.1.0-beta** | — |

- **Java:** Java 21 is required for Minecraft 1.21.11. Java 25 or newer is required for the listed 26.x builds.
- **Client only:** Install the mod on the Minecraft client. A dedicated server does not need it.
- **Fabric API:** Required for Fabric builds. Use a version compatible with your Minecraft version and at least the version shown above.
- **Mod Menu:** Optional on Fabric. If installed, it adds a shortcut to the Hold to Sprint settings screen. It is not required for the mod to work.
- **Separate JARs:** Fabric, Forge, and NeoForge use different JARs. Do not install multiple loader variants together.

## Installation

1. Install the matching Minecraft mod loader.
2. Download the JAR for your exact Minecraft version and loader.
3. Place that single JAR in your Minecraft `mods` folder.
4. For Fabric, also install a compatible Fabric API version.

## Building from source

The repository root is the Fabric 26.x project. Minecraft 1.21.11 has a separate Fabric project.

**Fabric 1.21.11**
```bash
./gradlew -p fabric-1.21.11 clean build
```

**Fabric (default: Minecraft 26.4.1)**
```bash
./gradlew clean build
```

**Fabric 26.3**
```bash
./gradlew -Pminecraft_version=26.3 -Ploader_version=0.19.5 -Ploom_version=1.17-SNAPSHOT -Pfabric_api_version=0.169.4+26.3 -Pmodmenu_version=21.0.3 clean build
```

**Fabric 26.4**
```bash
./gradlew -Pminecraft_version=26.4 -Ploader_version=0.20.1 -Ploom_version=1.19-SNAPSHOT -Pfabric_api_version=0.169.2+26.4 -Pmodmenu_version=22.0.0-rc.1 clean build
```

**Forge**
```bash
./gradlew -p forge-1.21.11 clean build
./gradlew -p forge-26.3 clean build
./gradlew -p forge-26.4 clean build
./gradlew -p forge-26.4.1 clean build
```

**NeoForge**
```bash
./gradlew -p neoforge-1.21.11 clean build
./gradlew -p neoforge-26.3 clean build
./gradlew -p neoforge clean build
./gradlew -p neoforge-26.4.1 clean build
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

Build artifacts are written to the relevant project's `build/libs/` directory.

## License

MIT. See [LICENSE](LICENSE).
