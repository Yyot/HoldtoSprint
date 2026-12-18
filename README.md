# Hold to Sprint

A lightweight, client-side Fabric mod that automatically starts sprinting after you hold forward for a configurable amount of time. It also includes optional auto-run, sprint-swimming, and an in-game settings menu.

## Features

- **Hold to sprint:** Hold forward and the mod starts sprinting after your configured delay.
- **Configurable delay:** Set the start delay from 0 to 10 seconds in half-second increments. Default: 3 seconds.
- **Auto run:** Optionally keep sprinting after the initial sprint starts. Press any directional movement key (W, A, S, or D) to stop auto run.
- **Wall reset:** Optionally restart the sprint timer after hitting a wall.
- **Sneak/item reset:** Optionally restart the timer after sneaking or using an item.
- **Sprint-swimming:** Optionally allow the automatic sprint behavior while swimming underwater.
- **Quick toggle:** Toggle the mod on or off with a rebindable key. A subtle gray action-bar message confirms whether Hold to Sprint is ON or OFF.
- **Settings screen:** Configure all options in-game, from the dedicated keybind or through Mod Menu when installed.
- **Persistent settings:** Your preferences are saved between sessions.

## Controls

Default keybinds are registered under the **Hold to Sprint** category in **Options → Controls → Key Binds**. Both keys can be rebound.

| Default key | Action |
|---|---|
| **O** | Open Hold to Sprint Settings |
| **Backspace** | Toggle Hold to Sprint ON/OFF |

The settings screen includes:

| Setting | Description |
|---|---|
| Hold to sprint | Master on/off setting |
| Sprint delay | Time to hold forward before sprinting starts |
| Restart timer after wall | Reset the delay after colliding with a wall |
| Restart after sneak/item | Reset the delay after sneaking or using an item |
| Sprint-swim | Enable sprinting while swimming underwater |
| Auto run | Continue sprinting until any directional key is pressed |

The settings screen also includes **Reset to defaults** and **Done** controls.

Settings are stored in:

```
config/holdtosprint.properties
```

## Compatibility

This is a client-side Fabric mod. It does not need to be installed on a server.

| Minecraft | Fabric Loader | Fabric API |
|---|---:|---:|
| **26.3** | 0.19.5 or newer | 0.169.4+26.3 or newer |
| **26.4** | 0.20.1 or newer | 0.169.2+26.4 or newer |
| **26.4.1** | 0.20.1 or newer | 0.169.5+26.4.1 or newer |

- **Java:** 25 or newer
- **Mod Menu:** Optional; adds a configuration entry to the Mod Menu screen.
- Separate builds are provided for Minecraft 26.3, 26.4, and 26.4.1. Install the JAR matching your Minecraft version.

## Building from source

The default Gradle properties target Minecraft 26.4.1.

**Windows**
```powershell
.\gradlew.bat build
```

**macOS / Linux**
```bash
./gradlew build
```

To build for Minecraft 26.3:

```bash
./gradlew -Pminecraft_version=26.3 -Ploader_version=0.19.5 -Ploom_version=1.17-SNAPSHOT -Pfabric_api_version=0.169.4+26.3 -Pmodmenu_version=21.0.3 build
```

Built JARs are placed in `build/libs/`.

## License

MIT. See [LICENSE](LICENSE).
