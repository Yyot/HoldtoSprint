# CI build matrix

The GitHub Actions build workflow compiles each supported loader target independently.

| Loader | Minecraft versions |
| --- | --- |
| Fabric | 26.3, 26.4, 26.4.1 |
| Forge | 26.3, 26.4, 26.4.1 |
| NeoForge | 26.3, 26.4, 26.4.1 |

A successful workflow uploads a separate artifact for each loader and Minecraft version. Use artifacts from the latest successful run for the matching target; older artifacts may not contain the current source changes.
