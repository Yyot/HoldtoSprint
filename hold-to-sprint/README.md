# Hold to Sprint

A client-side Fabric mod for Minecraft 26.4. Hold **W** and you start sprinting automatically after a delay you choose.

*Made with AI (Claude).*

## Features
- Configurable delay before sprinting starts (0 to 10 seconds, 0.5 s steps; default 3 s)
- Optional timer restart after hitting a wall
- Optional timer restart after sneaking or using an item
- Optional sprint-swimming
- In-game settings screen and an on/off toggle key (both rebindable in Controls)

Settings are stored in `config/holdtosprint.properties`.

## Requirements
- Minecraft 26.4
- Fabric Loader 0.19.0+
- Fabric API
- Java 25+

## Building
```
./gradlew build
```
The jar is written to `build/libs/`.

## License
MIT, see [LICENSE](LICENSE).
