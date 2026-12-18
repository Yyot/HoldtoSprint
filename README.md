# Hold to Sprint

A lightweight client-side Minecraft mod that starts sprinting after you hold forward for a configurable delay. Includes auto-run, sprint-swimming, optional reset conditions, persistent settings, and an in-game settings screen.

## Features

- **Hold to sprint:** Start sprinting after holding forward for the configured delay.
- **Configurable delay:** 0–10 seconds in half-second increments (default: 3 seconds).
- **Auto run:** Continue sprinting after the initial sprint starts; press any directional key (W, A, S, or D) to stop.
- **Wall reset:** Optionally restart the timer after hitting a wall.
- **Sneak/item reset:** Optionally restart the timer after sneaking or using an item.
- **Sprint-swimming:** Optionally enable the automatic sprint behavior while swimming.
- **Quick toggle:** Rebindable key to toggle the mod ON/OFF.
- **Settings screen:** Configure all options in-game. Fabric also supports an optional Mod Menu entry.
- **Persistent settings:** Preferences are saved between sessions.

## Controls

Default keybinds are registered under **Hold to Sprint** in **Options → Controls → Key Binds**.

| Default key | Action |
|---|---|
| **O** | Open Hold to Sprint Settings |
| **Backspace** | Toggle Hold to Sprint ON/OFF |

The settings screen includes Hold to sprint, Sprint delay, Restart timer after wall, Restart after sneak/item, Sprint-swim, and Auto run, plus **Reset to defaults** and **Done**.

Settings are stored in `config/holdtosprint.properties`.

## Compatibility

All builds require **Java 25 or newer**. Install the JAR matching both your Minecraft version and mod loader.

### Fabric

| Minecraft | Fabric Loader | Fabric API |
|---|---:|---:|
| **26.3** | 0.19.5 or newer | 0.169.4+26.3 or newer |
| **26.4** | 0.20.1 or newer | 0.169.2+26.4 or newer |
| **26.4.1** | 0.20.1 or newer | 0.169.5+26.4.1 or newer |

Mod Menu is optional and adds a configuration entry.

### NeoForge

| Minecraft | NeoForge |
|---|---:|
| **26.3** | 26.3.0.119 |
| **26.4** | 26.4.0.34-beta |

### Forge

| Minecraft | Forge |
|---|---:|
| **26.3** | 66.1.11 |
| **26.4** | 67.0.7 |

## Building from source

The root Gradle project builds Fabric. Its default target is Minecraft 26.4.1.

**Windows**
```powershell
.\gradlew.bat build
```

**macOS / Linux**
```bash
./gradlew build
```

Build loader-specific projects:

```bash
./gradlew -p neoforge-26.3 clean build
./gradlew -p neoforge clean build
./gradlew -p forge-26.3 clean build
./gradlew -p forge-26.4 clean build
```

Built JARs are placed in each project's `build/libs/` directory.

## License

MIT. See [LICENSE](LICENSE).
