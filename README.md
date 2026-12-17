# Hold to Sprint

A client-side Fabric mod for Minecraft **26.3 and 26.4**. Hold **W** and you start sprinting automatically after a delay you choose.

## Features
- Configurable delay before sprinting starts (0 to 10 seconds, 0.5 s steps; default 3 s)
- Optional keep-running mode: after auto-sprint activates, maintain sprint until you press a directional key (W/A/S/D)
- Optional timer restart after hitting a wall
- Optional timer restart after sneaking or using an item
- Optional sprint-swimming
- In-game settings screen and an on/off toggle key (both rebindable in Controls, under Miscellaneous)

Settings are stored in `config/holdtosprint.properties`.

## Supported versions

| Minecraft | Fabric Loader | Fabric API | Loom |
|---|---:|---:|---:|
| 26.3 | 0.19.5+ | 0.169.4+26.3 | 1.17-SNAPSHOT |
| 26.4 | 0.20.1+ | 0.169.2+26.4 | 1.19-SNAPSHOT |

The build workflow compiles each supported Minecraft version independently and publishes a separate JAR artifact for each.

## Building

The default local build targets Minecraft 26.4. To build Minecraft 26.3, override the version properties:

```sh
./gradlew -Pminecraft_version=26.3 -Ploader_version=0.19.5 -Ploom_version=1.17-SNAPSHOT -Pfabric_api_version=0.169.4+26.3 build
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

The JAR is written to `build/libs/`.

## License
MIT, see [LICENSE](LICENSE).
