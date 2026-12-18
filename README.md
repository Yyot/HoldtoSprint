# Hold to Sprint

A lightweight, client-side Minecraft mod that automatically starts sprinting after you hold forward for a configurable amount of time. It also includes optional auto-run, sprint-swimming, and an in-game settings menu.

## Features

- **Hold to sprint:** Hold forward and the mod starts sprinting after your configured delay.
- **Configurable delay:** Set the start delay from 0 to 10 seconds in half-second increments. Default: 3 seconds.
- **Auto run:** Optionally keep sprinting after the initial sprint starts. Press any directional movement key (W, A, S, or D) to stop auto run.
- **Wall reset:** Optionally restart the sprint timer after hitting a wall.
- **Sneak/item reset:** Optionally restart the timer after sneaking or using an item.
- **Sprint-swimming:** Optionally allow the automatic sprint behavior while swimming underwater.
- **Quick toggle:** Toggle the mod on or off with a rebindable key. A subtle gray action-bar message confirms whether Hold to Sprint is ON or OFF.
- **Settings screen:** Configure all options in-game from the dedicated keybind.
- **Persistent settings:** Your preferences are saved between sessions.

## Controls

Default keybinds are **O** to open settings and **Backspace** to toggle the mod. Both can be rebound in **Options → Controls → Key Binds**.

Settings include the sprint delay, wall reset, sneak/item reset, sprint-swimming, and auto run. The screen also includes **Reset to defaults** and **Done** controls.

Settings are stored in:

\`\`\`
config/holdtosprint.properties
\`\`\`

## Compatibility

This is a client-side mod. It does not need to be installed on a server.

| Minecraft | Loader | Loader version |
|---|---|---:|
| **26.3** | Fabric | 0.19.5 or newer |
| **26.4** | Fabric | 0.20.1 or newer |
| **26.4** | NeoForge | 26.4.0.34-beta |

- **Java:** 25 or newer
- **Fabric API:** Required for Fabric builds (0.169.4+26.3 for Minecraft 26.3; 0.169.2+26.4 for Minecraft 26.4).
- **Mod Menu:** Optional for Fabric; adds a configuration entry when installed.
- Install the JAR matching both your Minecraft version and mod loader.

## Building from source

The default root Gradle properties target Fabric on Minecraft 26.4.

**Windows — Fabric**
\`\`\`powershell
.\\gradlew.bat build
\`\`\`

**Windows — NeoForge**
\`\`\`powershell
.\\gradlew.bat -p neoforge build
\`\`\`

**macOS / Linux:** Use \`./gradlew\` in place of \`gradlew.bat\`.

Fabric JARs are placed in \`build/libs/\`. The NeoForge JAR is placed in \`neoforge/build/libs/\`.

## License

MIT. See [LICENSE](LICENSE).
