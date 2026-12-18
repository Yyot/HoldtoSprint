# Hold to Sprint

**Hold to Sprint** is a lightweight, client-side Minecraft mod that automatically starts sprinting after you hold forward for a configurable delay. It adds a few quality-of-life options without changing Minecraft's normal movement controls.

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

The settings screen has controls for the master toggle, sprint delay, wall reset, sneak/item reset, sprint-swimming, and auto run.

Settings are saved to `config/holdtosprint.properties`.

## Compatibility

All versions require **Java 25 or newer**. This is a **client-side mod**; install it in your Minecraft client. It does not need to be installed on a dedicated server.

Install the build matching **both** your Minecraft version and mod loader. Do not mix Fabric, Forge, and NeoForge JARs.

### Fabric

| Minecraft | Fabric Loader | Fabric API |
|---|---:|---:|
| **26.3** | 0.19.5 or newer | 0.169.4+26.3 or newer |
| **26.4** | 0.20.1 or newer | 0.169.2+26.4 or newer |
| **26.4.1** | 0.20.1 or newer | 0.169.5+26.4.1 or newer |

[Mod Menu](https://modrinth.com/mod/modmenu) is optional. When installed, it adds an entry for opening the settings screen.

### Forge

| Minecraft | Forge |
|---|---:|
| **26.3** | 66.1.11 |
| **26.4** | 67.0.7 |

### NeoForge

| Minecraft | NeoForge |
|---|---:|
| **26.3** | 26.3.0.119 |
| **26.4** | 26.4.0.34-beta |

## Building from source

The repository root is the Fabric project. Its default build target is **Minecraft 26.4.1**.

Use the Gradle wrapper from the repository root:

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
./gradlew -p forge-26.3 clean build
./gradlew -p forge-26.4 clean build
```

**NeoForge**
```bash
./gradlew -p neoforge-26.3 clean build
./gradlew -p neoforge clean build
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

Build artifacts are written to the relevant project's `build/libs/` directory.

## License

MIT. See [LICENSE](LICENSE).
