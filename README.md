# Null Baritone

Null Baritone is NullKeeper-dev's Fabric-focused port of Baritone for the
Minecraft 26.x line. It keeps the familiar Baritone command and pathing
behavior while updating the build for the current Null Tweaks target versions.

This repository is maintained by NullKeeper-dev:
https://github.com/NullKeeper-dev

## Supported Versions

This build targets Fabric only.

| Minecraft version | Loader | Status |
| --- | --- | --- |
| 26.1 | Fabric Loader 0.19.3 or newer | Supported |
| 26.1.1 | Fabric Loader 0.19.3 or newer | Supported |
| 26.1.2 | Fabric Loader 0.19.3 or newer | Supported |
| 26.2 | Fabric Loader 0.19.3 or newer | Build target |

The jars in `dist/` are built against Minecraft 26.2, and their
`fabric.mod.json` metadata explicitly allows Minecraft `26.1`, `26.1.1`,
`26.1.2`, and `26.2`.

## Dist Jars

`dist/` contains the normal Fabric artifact for the same supported Minecraft range:

| Jar | Use |
| --- | --- |
| `null-baritone-standalone-fabric-1.19.0.jar` | Normal user-facing jar. Put this in your `mods` folder. |

## Troubleshooting

If Fabric reports that `mixins.baritone.json` could not be applied, make sure
you are using the latest jar from this repository's `dist/` folder. This port
targets the Minecraft 26.x client class layout; older jars can fail during
startup when Baritone's ItemStack or Minecraft tick mixins are applied.

If the launcher reports a crash after an otherwise normal game exit, update to
this build so Baritone's pathing and Elytra worker threads are stopped during
Minecraft client shutdown.

## Basic Usage

Baritone commands are entered in chat with the `#` prefix.

Examples:

```text
#goto 1000 500
#mine diamond_ore
#stop
```

More command documentation is available in [USAGE.md](USAGE.md), with feature
details in [FEATURES.md](FEATURES.md) and development notes in [SETUP.md](SETUP.md).

## Build

Use the Gradle wrapper:

```powershell
.\gradlew.bat build
```

Successful builds copy the distributable jars into `dist/` and update
`dist/checksums.txt`.

## Credits

Null Baritone is maintained and ported by NullKeeper-dev.

This project is based on the upstream Baritone project by leijurv, Brady, and
the Baritone contributors:
https://github.com/cabaletta/baritone

Baritone itself descends from MineBot:
https://github.com/leijurv/MineBot

## License

This project follows the repository license. See [LICENSE](LICENSE).
