# Hold to Sprint

A client-side Fabric mod for Minecraft 26.4. Hold **W** and you start sprinting automatically after a delay you choose.

## Features
- Configurable delay before sprinting starts (0 to 10 seconds, 0.5 s steps; default 3 s)
- Optional keep-running mode: after auto-sprint activates, maintain sprint until you press a directional key (W/A/S/D)
- Optional timer restart after hitting a wall
- Optional timer restart after sneaking or using an item
- Optional sprint-swimming
- In-game settings screen and an on/off toggle key (both rebindable in Controls, under Miscellaneous)

Settings are stored in `config/holdtosprint.properties`.

## Requirements
- Minecraft 26.4
- Fabric Loader 0.20.1+
- Fabric API 0.169.2+26.4
- Java 25+

## Building
On Windows:
```bat
gradlew.bat build
```

On macOS/Linux:
```sh
./gradlew build
```

The jar is written to `build/libs/`.

## License
MIT, see [LICENSE](LICENSE).
