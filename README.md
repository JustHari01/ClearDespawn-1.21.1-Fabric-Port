# ClearDespawn (UNOFFICIAL)

Fabric 1.21.1 port of ClearDespawn by StrikerRocker and contributors.
Dropped items flash as they approach their despawn time. Configure the
flash start time, expected despawn time, and urgent flashing in the
Cloth Config screen (via Mod Menu when installed).

## Requirements

Minecraft 1.21.1, Java 21, Fabric Loader 0.16.10 or newer,
Fabric API and Cloth Config 15. Mod Menu is optional. This is a client mod.
The configured despawn time must match the server's actual item lifetime.

## Source and license

Upstream source is [ClearDespawn](https://github.com/StrikerRockers-Mods/ClearDespawn/tree/1.20).
The original MIT license and copyright notices are retained in LICENSE.
This community port is independent of the upstream authors.

## Existing alternatives

[ClearDespawn Reworked](https://modrinth.com/mod/clear-despawn-reworked)
already supports Fabric 1.21.1. [ClearDespawn Reborn](https://www.curseforge.com/minecraft/mc-mods/cleardespawn-reborn)
also lists 1.21.1 releases. This compatibility experiment remains available
as source for reference and has not been submitted to either mod platform.

## Verification

The Fabric Loom build and flash timing comparison test succeed. Client rendering and in-game flashing have
not yet been verified in a running Minecraft client.

AI tools assisted with compatibility work and preparation of documentation.
