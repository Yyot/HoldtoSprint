# Hold to Sprint

A client-side Minecraft mod. Hold **W** and you start sprinting automatically after a delay you choose.

## Features
- Configurable delay before sprinting starts (0 to 10 seconds, 0.5 s steps; default 3 s)
- Optional timer restart after hitting a wall
- Optional timer restart after sneaking or using an item
- Optional sprint-swimming
- In-game settings screen and an on/off toggle key (both rebindable in Controls)
- Separate Fabric and NeoForge builds with matching behavior, settings, and defaults

Settings are stored in `config/holdtosprint.properties` on both loaders.

## Requirements
- Minecraft 26.4
- Java 25+
- Fabric: Fabric Loader 0.20.1+ and Fabric API 0.169.2+26.4
- NeoForge: NeoForge 26.4.0.34-beta

## Building
From the repository root, build Fabric on Windows with:
```bat
gradlew.bat build
```

Build NeoForge on Windows with:
```bat
gradlew.bat -p neoforge build
```

On macOS/Linux, use `./gradlew` in place of `gradlew.bat`.

Fabric output: `build/libs/`
NeoForge output: `neoforge/build/libs/`

## License
MIT, see [LICENSE](LICENSE).
