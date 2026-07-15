# Changelog

## 1.19.1

- Split Fabric distributions into target-specific jars for Minecraft 26.1, 26.1.1, 26.1.2, and 26.2 instead of shipping one 26.2-built jar for the full range.
- Restrict each Fabric jar's Minecraft dependency metadata to its exact build target.
- Update the README with the per-version jar names and target build command.

## 1.19.0

- Port the Fabric build target to Minecraft 26.2.
- Mark the Fabric mod as compatible with Minecraft 26.1, 26.1.1, 26.1.2, and 26.2.
- Update the Fabric Loader target to 0.19.3, use Java 25 for Minecraft 26.x, bump Fabric ProGuard to 7.9.1, and keep this Null Tweaks build Fabric-only.
- Rewrite the README for NullKeeper-dev's Fabric port, including the supported Minecraft versions and standalone dist jar.
- Fix the Fabric ItemStack and Minecraft tick mixins for the Minecraft 26.x client class layout.
- Fix the Fabric LevelRenderer mixin across the 26.1 through 26.2 renderer method rename.
- Rename the compiled Fabric mod and artifacts to Null Baritone / `null-baritone`, with NullKeeper-dev as the mod author.
- Shut down Baritone pathing and Elytra worker threads during Minecraft client close so normal game exit is not reported as a crash by watchdog tooling.
